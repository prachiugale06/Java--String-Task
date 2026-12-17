package dec16HW;
import java.util.Scanner;
public class A {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String:");
		String s=sc.nextLine();
		
		A a1=new A();
		a1.title(s);
		a1.reverseWords(s);
		a1.reverseSentence(s);
		a1.removeSpace(s);
		a1.removeSpecialSymbol(s);
		
	}
	
	public void title(String str) {
		String res="";                                         //empty string res(result)
		for(int i=0;i<str.length();i++) {                      //visit every char of string one by one.
			char ch=str.charAt(i);                             //gets the character at the current index.
			if(i==0 || str.charAt(i-1)==' ') {                 //i==0-is this the first char of entire string
				if(ch>='a'&& ch<='z') {                        //i-1-is the previous char a space
					ch=(char)(ch-32);                          //if(convert into lowerCase.)(-32 lowerCase into upperCase)
				}
			}
				else {                                         //convert into upperCase.(+32 upperCase into lowerCase)
					if(ch>='A'&& ch<='Z') {
						ch=(char)(ch+32);
				}
			}
			res=res+ch;                                        //char we converted add to result(res)
		}
		System.out.println(res);
	}
	
	public void reverseWords(String str) {
		String[]words=str.split(" ");                         //cut sentence at every space
		String res="";
		for(int i=0;i<words.length;i++) {                     //outer loop picks one word at a time
			String rev="";                                    //reversed version of the current word
			for(int j=words[i].length()-1;j>=0;j--) {         //inner loop reverse that word
				rev=rev+words[i].charAt(j);                   //add each character to rev
			}
			res=res+rev+" ";
		}
		System.out.println(res.trim());                       //remove extra space from beginning to end of string
	}
	
	public void reverseSentence(String str) {
		String[] words=str.split(" ");
		String res=" ";
		for(int i=words.length-1;i>=0;i--) {
			res=res+words[i]+" ";
		}
		System.out.println(res.trim());
	}
	
	public void removeSpace(String str) {
		String res=" ";
		for(int i=0;i<str.length();i++) {                     //checks every character one by one
			char ch=str.charAt(i);                            //gets the char at the current index
			if(ch!=' ') {                                     //if(!=)Not equal to '' blank space not space accepted
				res=res+ch;
			}
		}
		System.out.println(res);
	}
	
	public void removeSpecialSymbol(String str) {
		String res="";
		for(int i=0;i<str.length();i++) {                   //checks every char one by one
			char ch=str.charAt(i);
			if((ch>='a'&& ch<='z')||(ch>='A' && ch<='Z')|| ch==' ') { //checks for small and capital letter and special symbol skipped
				res=res+ch;
			}
		}
		System.out.println(res);
	}
}
