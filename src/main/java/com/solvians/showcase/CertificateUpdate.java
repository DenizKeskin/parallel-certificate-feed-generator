package com.solvians.showcase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

public class CertificateUpdate {

    private long timestamp;
    private String isin;
    private BigDecimal bidPrice;
    private int bidSize;
    private BigDecimal askPrice;
    private int askSize;

    // no args constructow where the tests work on
    public CertificateUpdate() {
        //Generator will fill up
    }

    public CertificateUpdate(long timestamp,
                             String isin,
                             BigDecimal bidPrice, int bidSize,
                             BigDecimal askPrice, int askSize) {
        this.timestamp = timestamp;
        this.isin = isin;
        this.bidPrice = scale2(bidPrice);
        this.bidSize = bidSize;
        this.askPrice = scale2(askPrice);
        this.askSize = askSize;
    }

    private static BigDecimal scale2(BigDecimal v) {
        return (v == null) ? null : v.setScale(2, RoundingMode.HALF_UP);
    }

    // CSV : timestamp,ISIN,bid,bidSize,ask,askSize
    public String toCsv() {
        return String.format(Locale.ROOT, "%d,%s,%.2f,%d,%.2f,%d",
                timestamp,
                isin == null ? "" : isin,
                bidPrice == null ? 0.0 : bidPrice.doubleValue(),
                bidSize,
                askPrice == null ? 0.0 : askPrice.doubleValue(),
                askSize
        );
    }

    @Override
    public String toString() {
        return toCsv();
    }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public String getIsin() { return isin; }
    public void setIsin(String isin) { this.isin = isin; }

    public BigDecimal getBidPrice() { return bidPrice; }
    public void setBidPrice(BigDecimal bidPrice) { this.bidPrice = scale2(bidPrice); }

    public int getBidSize() { return bidSize; }
    public void setBidSize(int bidSize) { this.bidSize = bidSize; }

    public BigDecimal getAskPrice() { return askPrice; }
    public void setAskPrice(BigDecimal askPrice) { this.askPrice = scale2(askPrice); }

    public int getAskSize() { return askSize; }
    public void setAskSize(int askSize) { this.askSize = askSize; }
}
