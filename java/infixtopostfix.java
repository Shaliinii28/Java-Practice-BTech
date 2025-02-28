import java.io.*;
import java.util.*;
class Stack1 {
	private int max;
	private int top-1;
	private char arr[]=new char[50];
	public Stack1(int size) {
		max=size;
	}
	public void push(char item) {
		if(top<max){
			top=top+1;
			arr[top]=item;
		}
	}
	public char pop() {
		char item= arr[top];
		top=top-1;
		return item;
	}
	public isEmpty(){
		if(top==-1) {
			return 1;
		}
		else {
			return 0;
		}
	}
	public int isFull(){
		if(top==max){
			return 1;
		}
		else {
			return 0;
		}
	}
	public char peek() {
		return arr[top];
	}
}

public class infixtopostfix {
	public static int pty(char ch) {
		switch(ch) {
		case '^': return 3;
		case '*': return 2;
		case '/': return 2;
		case '+': return 1;
		case '-': return 1;
		}
		return 0;
	}
	public static void public static void main(String[] args)throws IOException {
		system.out.println("Enter the infix expression: ");
		Scanner in= new Scanner(System.in);
		String ifix= in.nextLine();
		String pfix="";
		int len= ifix.length();
		
		
	}

}