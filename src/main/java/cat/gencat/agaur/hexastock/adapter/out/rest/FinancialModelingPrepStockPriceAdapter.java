package cat.gencat.agaur.hexastock.adapter.out.rest;

import cat.gencat.agaur.hexastock.application.model.StockPrice;
import cat.gencat.agaur.hexastock.application.model.Ticker;
import cat.gencat.agaur.hexastock.application.model.exception.ExternalApiException;
import cat.gencat.agaur.hexastock.application.port.out.StockPriceProviderPort;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * FinancialModelingPrepStockPriceAdapter implements the stock price provider port
 * using Financial Modeling Prep's quote-short endpoint.
 */
@Component
@Profile("fmp")
public class FinancialModelingPrepStockPriceAdapter implements StockPriceProviderPort {
    @Value("${fmp.api.base-url}")
    private String baseUrl;

    @Value("${fmp.api.key}")
    private String apiKey;

    @Value("${fmp.api.timeout:5000}")
    private int timeout;

    @Override
    public StockPrice fetchStockPrice(Ticker ticker) {
        String url = String.format("%s/quote-short/%s?apikey=%s", baseUrl, ticker.value(), apiKey);
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(timeout);
        factory.setReadTimeout(timeout);
        RestClient restClient = RestClient.builder()
            .baseUrl(baseUrl)
            .requestFactory(factory)
            .build();
        JsonNode responseJson;
        try {
            responseJson = restClient.get()
                .uri(url)
                .retrieve()
                .body(JsonNode.class);
        } catch (Exception e) {
            throw new ExternalApiException("Error communicating with Financial Modeling Prep API. Please check fmp.api.key in application.properties", e);
        }
        if (responseJson == null || !responseJson.isArray() || responseJson.isEmpty() || responseJson.get(0).get("price") == null) {
            throw new ExternalApiException("Invalid response from Financial Modeling Prep API: missing or malformed price data");
        }
        double currentPrice;
        try {
            currentPrice = responseJson.get(0).get("price").asDouble();
        } catch (Exception e) {
            throw new ExternalApiException("Could not parse price from Financial Modeling Prep response", e);
        }
        return new StockPrice(ticker, currentPrice, LocalDateTime.now().atZone(ZoneId.of("Europe/Madrid")).toInstant(), "USD");
    }
}
