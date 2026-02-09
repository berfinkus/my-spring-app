package com.berfinkus.projem.pattern;

public abstract class MesajFiltre {

	protected MesajFiltre sonraki;
	
    public void setSonraki(MesajFiltre sonraki) { 
    	
    	this.sonraki = sonraki; 
    	
    	}
    
    public abstract boolean uygunMu(String icerik);
    
}
