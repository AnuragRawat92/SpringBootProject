package com.anurag.productlist;

import org.springframework.stereotype.Component;

@Component
public class MyComponent {
    public MyComponent(){
        System.out.println("Meesage from my component");
    }
    public void getMessage(){
        System.out.println("Message from result");
    }
}
