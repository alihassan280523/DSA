package Packages;

import java.lang.reflect.Array;

public class Stack<E extends Comparable<E>>{
    private int top;
    private E[] values;
    
    @SuppressWarnings("unchecked")
    public Stack(E defaultValue){
        values= (E[]) Array.newInstance(defaultValue.getClass(),10);
        top=-1;
    }

    @SuppressWarnings("unchecked")
    public Stack(E defaultValue,int size){
        values= (E[]) Array.newInstance(defaultValue.getClass(), size);
        top=-1;
    }

    public void push(E value){
        if(top>=values.length-1){
            System.out.println("\nStack Overflow\n");
            return;
        }

        values[++top]=value;
    }

    public E getTopElement(){
        if(top==-1){
            System.out.println("Stack is Empty");
            return null;
        }

        return values[top];
    }



    public E pop(){
        if(top==-1){
            System.out.println("\nStack underflow\n");
            return null;
        }

        return values[top--];
    }


    @SuppressWarnings("unchecked")
    public void printStack(){
        if(top==-1){
            System.out.println("\nStack is empty,nothing to print");
            return;
        }

        E[] temp=(E[]) Array.newInstance(values[0].getClass(), top+1);
        int size=top;

        for(int i=0;i<=size;i++,top--){
            temp[i]=values[top];
            System.out.print(values[top]+" ");
        }

        for(int i=size;i>=0;i--){
            values[++top]=temp[i];
        }
    }

    @SuppressWarnings("unchecked")
    public E getMin(){
        if(top==-1){
            System.out.print("Stack is empty");
            return null;
        }

        E[] temp=(E[]) Array.newInstance(values[top].getClass(), top+1);

        E min=values[top];
        int size=top;
        temp[0]=values[top--];

        for(int i=1;i<=size;i++,top--){
            if(min.compareTo(values[top])>0){
                min=values[top];
            }
            temp[i]=values[top];
        }

        for(int i=size;i>=0;i--){
            values[++top]=temp[i];
        }

        return min;

    }

    // @Override 
    // public int compareTo(E value){
    //     return (value).compareTo(value);
    // }
}
