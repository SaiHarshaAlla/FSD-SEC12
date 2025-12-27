package com.Klu;

class Bank {
    public double getRateOfInterest() {
        return 0.0;
    }
}

class SBI extends Bank {
  
    public double getRateOfInterest() {
        return 6.5;  
    }
}

class HDFC extends Bank {
    
    public double getRateOfInterest() {
        return 7.0; 
    }
}

public class Bank482 {
    public static void main(String[] args) {
        Bank sbi = new SBI();
        Bank hdfc = new HDFC();
        
        System.out.println("SBI Rate of Interest: " + sbi.getRateOfInterest() + "%");
        System.out.println("HDFC Rate of Interest: " + hdfc.getRateOfInterest() + "%");
    }
}
