import java.util.*;
class Main{
    static int pre(char ch, int a,int b)
    {
        switch(ch)
        {
            case '+':
                return a+b;
            
            case '-':
                return a-b;
           
            case '*':
                return a*b;
            case '/':
                return a/b;
           
            default:return -1;
        }
        
    }
    static int postExpEval(String str)
    {
        Stack<Integer> st=new Stack<>();
        for(char ch:str.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                st.push(ch-'0');
            }
            else{
                int b=st.pop();
                int a=st.pop();
                int result=pre(ch,a,b);
                st.push(result);
            }
        }
        return st.pop();
       
    }
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
       System.out.println(postExpEval(str));
    }
}