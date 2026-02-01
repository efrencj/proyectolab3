package cat.gencat.agaur.hexastock.adapter.in.webmodel;

import java.math.BigDecimal;

public record WatchlistEntryDTO(String ticker, BigDecimal thresholdPrice) {}
