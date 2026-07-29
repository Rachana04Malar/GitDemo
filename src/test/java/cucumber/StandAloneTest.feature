@tag
  Feature: Ordering items from LetsShop website
    
    
    
   Background: 
    Given I landed on Lets Shop page         
    
    
    
    @Regression
     Scenario Outline: Positive test of submitting the order
       Given Logged in with username <username> and password <password>
       When  I add product <producName> from Cart
       And checkout <productName> by selecting the country <country> and submit the order
       Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page
       Examples:
           |username             |password          |productName               |country            |
           |anaira@ggmail.com    | Anaira1234       |ZARA COAT 3              | india             |
           |rachanams60@gmail.com| *@*Google001     |IPHONE 13 PRO            |india              | 