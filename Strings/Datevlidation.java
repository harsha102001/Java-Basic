package Strings;

public class Datevlidation
{
    public static void main(String[] args)
    {
        String date = "10-10-2001";
        String[] date1=date.split("-");
        
        String day=date1[0];
        String month=date1[1];
        String year=date1[2];

        boolean str1=day.matches("0[1-9]|1[0-9]|2[0-9]|30|31");

        boolean str2=month.matches("0[1-9]|1[0-2]");

        boolean str3=year.matches("[0-9]{4}");

        if(str1==true&&str2==true&&str3==true)
        {
            System.out.println("Date is validate");
        }
        else
        {
            System.out.println("date is not validate");
        }

    }

}
