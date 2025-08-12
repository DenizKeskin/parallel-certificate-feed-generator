package com.solvians.showcase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/**
 * Represents a single financial certificate update containing
 * timestamp, ISIN, bid/ask prices and sizes.
 */
public class CertificateUpdate {

    private long timestamp;
    private String isin;
    private BigDecimal bidPrice;
    private int bidSize;
    private BigDecimal askPrice;
    private int askSize;

    /**
     * No-args constructor (kept for tests and stream generation).
     * Fields will be populated by the generator.
     */
    public CertificateUpdate() {
        // Intentionally left blank
    }

    /**
     * Creates a fully populated certificate update.
     *
     * @param timestamp update timestamp in milliseconds
     * @param isin ISIN code
     * @param bidPrice bid price (2 decimal places)
     * @param bidSize bid size
     * @param askPrice ask price (2 decimal places)
     * @param askSize ask size
     */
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

    /**
     * Ensures the given BigDecimal is scaled to 2 decimal places (HALF_UP).
     */
    private static BigDecimal scale2(BigDecimal v) {
        return (v == null) ? null : v.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Returns a CSV representation of this update:
     * timestamp,ISIN,bid,bidSize,ask,askSize
     */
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

    // --- Getters and setters ---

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
