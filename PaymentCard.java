public class PaymentCard {
    private String cardNumber;
    private String expDate;
    private String cvv;
    private String zipCode;

    public PaymentCard(String cardNumber, String expDate, String cvv, String zipCode){
        this.cardNumber = cardNumber;
        this.expDate = expDate;
        this.cvv = cvv;
        this.zipCode = zipCode;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getExpDate() {
        return expDate;
    }

    public String getCvv() {
        return cvv;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getMaskedCard(){
        if(cardNumber != null && cardNumber.length() >= 4){
            return "************" + cardNumber.substring(cardNumber.length() - 4);
        }
        return "************";
    }

}
