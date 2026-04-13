import java.time.LocalDateTime;
import java.util.Scanner;

class Item {
    private int itemId;
    private String itemName;
    private double basePrice;
    private double highestBid;
    private Bidder highestBidder;
    private LocalDateTime auctionEndTime;

    public Item(int itemId, String itemName, double basePrice, LocalDateTime auctionEndTime) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.basePrice = basePrice;
        this.highestBid = basePrice;
        this.auctionEndTime = auctionEndTime;
    }

    public boolean isAuctionActive() {
        return LocalDateTime.now().isBefore(auctionEndTime);
    }

    public boolean updateBid(Bidder bidder, double bidAmount) {
        if (isAuctionActive() && bidAmount > highestBid) {
            highestBid = bidAmount;
            highestBidder = bidder;
            System.out.println(bidder.getBidderName() + " bids ₹" + bidAmount + " → Accepted");
            return true;
        } else {
            System.out.println(bidder.getBidderName() + " bids ₹" + bidAmount + " → Rejected");
            return false;
        }
    }

    public void displayResult() {
        System.out.println("\nAuction Ended!");
        if (highestBidder != null) {
            System.out.println("Winner: " + highestBidder.getBidderName());
            System.out.println("Final Price: ₹" + highestBid);
        } else {
            System.out.println("No bids placed.");
        }
    }

    public void startAuction() {
        System.out.println("Item: " + itemName);
        System.out.println("Base Price: ₹" + basePrice);
        System.out.println("Auction ends at: " + auctionEndTime);
    }
}

class Bidder {
    private int bidderId;
    private String bidderName;

    public Bidder(int bidderId, String bidderName) {
        this.bidderId = bidderId;
        this.bidderName = bidderName;
    }

    public String getBidderName() {
        return bidderName;
    }

    public void placeBid(Item item, double bidAmount) {
        item.updateBid(this, bidAmount);
    }
}

public class OnlineAuctionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Auction ends in 30 seconds for demo
        LocalDateTime endTime = LocalDateTime.now().plusSeconds(30);
        Item item = new Item(1, "Laptop", 50000, endTime);
        item.startAuction();

        while (item.isAuctionActive()) {
            System.out.print("\nEnter Bidder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Bidder ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Bid Amount: ₹");
            double amount = Double.parseDouble(sc.nextLine());

            Bidder bidder = new Bidder(id, name);
            bidder.placeBid(item, amount);
        }

        item.displayResult();
        sc.close();
    }
} 