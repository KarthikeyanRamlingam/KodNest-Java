abstract class program
{
    abstract void meth1();
    abstract void meth2();
}
public class Main{
    public static void main(String[] args) {
        
        program p=new program()
        {

            @Override
            void meth1()
            {
                System.out.println("Hi");
            }
            @Override
            void meth2()
            {
                System.out.println("bye");
            }
        };

        p.meth1();
        p.meth2();
    }
}