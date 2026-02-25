package controller;

public class multi {

	public multi(){
		super();
	}
	
	public int multipli(int a, int b) {
		
	if(b==0) {
		return 0;
	} else {
		
		return a + multipli(a, b -1);
   }
		
 }
}
