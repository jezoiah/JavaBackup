public class DeliveryServiceTest {
    public static void main(String[] args) {
        DeliveryService sp1 = new DeliveryService();
        DeliveryService sp2 = new DeliveryService();
        DeliveryService sp3 = new DeliveryService();

        sp1.setServiceType("Next Day Priority");
        sp2.setServiceType("Next Day Standard");
        sp3.setServiceType("Day-2");
    }   
}
