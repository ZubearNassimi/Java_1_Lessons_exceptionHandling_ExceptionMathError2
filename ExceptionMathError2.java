package Lessons.exceptionHandling;

public class ExceptionMathError2
{
    public static void main(String[]args)
    {
        int num=13;
        int denom=0;
        int result=0;
        try
        {
            result=num/denom;           //stored into error object
        }
        catch (Exception e)     //error object will match catch block
        {
            System.out.println(e);
            System.out.println("this is a line in catch block");
        }
        finally         //this block is always executed this is also optional
        {
            System.out.println("This is from finally block");
        }
        System.out.println("Result= " +result);

    }
}