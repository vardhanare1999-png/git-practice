import java.math.BigDecimal;
import java.util.Objects;

public class Stock {
    private String tickerSymbol;
    private String tickerName;
    private int marketCap;
    private int sectorId;
    private int subsectorId;
    private String City;
    private String State;
    private int zipCode;
    private int ranking;
    private int digit3;
   private String num;
   


    public Stock(String tickerSymbol,
                 String tickerName,
                 int marketCap,
                 ) {
        this.tickerSymbol = tickerSymbol;
        this.tickerName = tickerName;
        this.marketCap = marketCap;
    }

    boolean hasGoodFundamentals() {
        boolean bool = this.currentRatio > 10;
        return bool;
    }

    void print() {
        System.out.println("Ticker Symbol: " + tickerSymbol);
        System.out.println("Ticker Name: " + tickerName);
        System.out.println("Market Cap: " + marketCap);
        System.out.println("Sector ID : " + sectorId);
    }

}
