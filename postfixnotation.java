import java.util.*;
class Main{
    static int pre(char ch)
    {
        switch(ch)
        {
            case '+':
            case '-':return 1;
            case '*':
            case '/':return 2;
            case '^':return 3;
            default:return -1;
        }
    }
    static String infixtoPostfix(String str)
    {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(char ch:str.toCharArray())
        {
            if(Character.isLetterOrDigit(ch))
            {
                sb.append(ch);
            }
            else if(ch=='(')
            {
                st.push(ch);
            }
            else if(ch==')')
            {
                while(!st.isEmpty() && st.peek()!='(')
                {
                    sb.append(st.pop());
                }
                st.pop();
            }
            else{
                while(!st.isEmpty() && pre(ch) <= pre(st.peek()))
                {
                    sb.append(st.pop());
                }
                st.push(ch);
            }
        }//((A+B)*(C-D)+E)/(F+G*H)
        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }
        return sb.toString();
    }
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
       System.out.println(infixtoPostfix(str));
    }
}