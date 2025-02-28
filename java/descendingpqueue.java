import java.io.*;
import java.util.*;

class Link{
  
 public int data;
 public Link next;

 public Link(int d)
 { 
     data=d;
 }
 public Link()
 {
     

 }
 public void displayLink()
 {  
     System.out.print("[ "+data+" ] ->");
 }
}

class Queue
{
    Link head;

public Queue()
{
    head=null;
}
public void push(int p)
{
    Link nl=new Link(p);
    if(head==null)
    {
       head=nl;
    }
    if(head!=null)
    {
        if(p>head.data)
    {
        nl.next=head;
         head=nl; }

         else if (p<head.data){
            Link temp=head;
            while(temp.next!=null&&p<temp.next.data)
            {
                temp=temp.next;
            }
            nl.next=temp.next;
            temp.next=nl;

         }
    }
}
public void pop()
{
    Link temp=head;
    head=head.next;
    System.out.print("Item Poped = "+temp.data);
    
}
public void top()
{
    System.out.println("Element at Top Priority = "+head.data);
}
public void display()
{ Link current=head;
	if(current!=null) {
    while(current!=null)
    {
      current.displayLink();
      current=current.next;
    }
	}
	else {
		System.out.println("Queue is Empty");
	}
}
}

 class descendingpqueue{
    public static void main(String[] args) throws NullPointerException
    { Queue priority=new Queue();
      Scanner sc=new Scanner(System.in);
      int a;
      do{	System.out.println("Menu");
          System.out.print("\n 1. Push Element into Priority queue\n 2. Pop Element from Priority queue \n 3. Display Queue ");
          System.out.println("\n \nEnter Your Choice: ");
          int choice=sc.nextInt();
          if(choice==1)
          { System.out.println("Enter the Element to Push: ");
           int key=sc.nextInt();
              priority.push(key);
          }
          if(choice==2)
          {
              priority.pop();
          }
          if(choice==3)
          {
              priority.display();
          }
     System.out.println("\n \nEnter 1 to Continue: \n");
     a=sc.nextInt();
      }
      while(a==1);
    }
}
