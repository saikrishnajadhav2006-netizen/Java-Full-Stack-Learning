package com.example.demo.math.java;

public class f {
    public int fibs(int n){
        int a=0,b=1;
        for(int i=2,i<=n;i++){
            int c=a+b;
            a=b;
            b=c;
        }
        return c;
    }
    
}
