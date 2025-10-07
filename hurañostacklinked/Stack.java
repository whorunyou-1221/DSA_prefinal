/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hurañostacklinked;



/**
 *
 * @author User
 */
public class Stack {
         private Node top;

    public Stack(Node top) {
        this.top = null;
    }

   public void push(Node data){
       if (top == null) {
           System.out.println("Empty.");
       }else{
           data.next = top;
           top = data;
       }
       System.out.println("Data value" + data + "Enter value");
   }
   
       public int pop(){
           if (top == null) {
               System.out.println("Empty.");
           }else{
               Node data = top.data;
               top = top.next;   
           }
          return -1;
       }  
    
         public void peek( ){
          if (isEmpty()) {
           return null;
       }
       
       return Data[top;]
   }
         
     public void isEmpty(Node data){
       if (isEmpty()) {
           System.out.println("");
       }
       return;
       
   }
   
 
   
   
   
   
   
  
   
   
   
}

    
    
    
    
   

