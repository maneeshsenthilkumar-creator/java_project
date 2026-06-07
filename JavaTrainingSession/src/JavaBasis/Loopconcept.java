package JavaBasis;

public class Loopconcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1. while loop: disadvantage it will generate infinite loop if we dont give incremental or decremental
		int i = 0; // initialization
		while(i<=10){ // condtional
			System.out.println(i);
			i= i+1; // incremental or decremental part
		}
		
		//for loop: //j++ is means j+1
		for(int j=1; j<=10; j++) { //initialization,condtional & incremental
			System.out.println(j);
			
		}
		
		//print 10-1
		
		for(int k=10; k>=1;k--) { //initialization,condtional & decremental
			System.out.println(k);
		}

	}

}
