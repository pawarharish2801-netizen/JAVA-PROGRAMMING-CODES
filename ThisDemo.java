class Demo
{
    public int i;
    public static int j;
    static
    {
        j=21 ;
    }
    
    public  Demo() 
    {
        System.out.println("Inside Default Constructor");
        this.i=11; //FIRST USE  
    }

    public Demo(int a)
    {
        this(); //SECOND USE
        System.out.println("Inside Parametrised Constructor");
    }

    public void Display()
    {
        int i =111;
      System.out.println("Inside Display"+this.i);  //THIRD USE
    }
}

class ThisDemo 
{
    public static void main(String A[])
    {
        Demo dobj= new Demo(51);
        dobj.Display();
    }
}
