
class FinancialForecast{

    public double calculateFutureValue(double currentValue,double growthRate,int years){

        if(years==0){
            return currentValue;
        }

        return calculateFutureValue(currentValue+(currentValue*growthRate),growthRate,years-1);
    }
}

public class FinForecasting{

    public static void main(String[] args){

        double currentRevenue=100000;

        double growthRate=0.10;

        int years=5;

        FinancialForecast forecast=new FinancialForecast();

        double futureRevenue=forecast.calculateFutureValue(currentRevenue,growthRate,years);

        System.out.println("Current Revenue: "+currentRevenue);

        System.out.println("Growth Rate: "+(growthRate*100)+"%");

        System.out.println("Forecasted Revenue after "+years+" years: "+futureRevenue);

    }
}