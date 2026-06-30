package exceptionDemo;

public class TestDemo {
   
	public static void selectFund(String fund) throws InvalidFundException  {

        if(fund == null || fund.isEmpty()) {

            throw new InvalidFundException("Fund selection invalid");
        }

        System.out.println("Fund selected");
    }

    public static void main(String[] args) {

        try {

            selectFund("");

        } catch (InvalidFundException e) {

            System.out.println(e.getMessage());
        }
    }

}
