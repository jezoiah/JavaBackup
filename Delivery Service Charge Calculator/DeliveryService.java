public class DeliveryService {
    String packageType, serviceType;
    double packageWeight, packageCharge;

    public void setPackageType(String pt){
        packageType = pt;
    }
    public void setServiceType(String st){
        serviceType = st;
    }
    public void setPackageWeight(double pw){
        packageWeight = pw;
    }
    public void setPackageCharge(double pc){
        packageCharge = pc;
    }

    public String getPackageType(){
      return packageType;
    }
    public String getServiceType(){
      return serviceType;
    }
    public double getPackageWeight(){
      return packageWeight;
    }
    public double getPackageCharge(){
      return packageCharge;
    }

}
