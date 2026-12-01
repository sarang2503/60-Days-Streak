public class Count {
    public static void main(String[] args){
        String str="we are checking the consonetnts and vovels fromt this string";
        int vovels=0, consonents=0;
        for(char c:str.toCharArray()){
                if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                    vovels++;
                }else{
                    consonents++;
                }

        }
        System.out.println("Vowels: " + vovels);
        System.out.println("Consonants: " + consonents);

    }
}
