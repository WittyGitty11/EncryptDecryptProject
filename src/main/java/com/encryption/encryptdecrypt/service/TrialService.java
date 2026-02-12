package com.encryption.encryptdecrypt.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier(value = "trialService")
public class TrialService {

    public static int count = 0;
    public final int f = 0;


    public void run(){
        count++;
        System.out.println("running the method directly and still ran the applications");
        run1();
    }


    public static void run1(){
            //abx
        System.out.println("running static method");
    }
}
