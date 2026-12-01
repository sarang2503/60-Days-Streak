public class Palindrome {
    public static void main(String[] args){
        String str="malayalam";
        String rev="";
        int Len=str.length();
        for(int i=Len-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("The given string is a palindrome");
        }
        else{
            System.out.println("The given string is not a palindrome");
        }

    }
    
    
}
