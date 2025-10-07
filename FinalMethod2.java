
class Base
{
    final public void fun()       // Defination
    {}
    final public void gun()       // Defination
    {}
}

class Derived extends Base
{
    public void run()       // Defination
    {}
    public void gun()       // Overriding (Error because we can't override a class method/Static Method)
    {}
}

class FinalMethod2
{
    public static void main(String A[])
    {

    }
}