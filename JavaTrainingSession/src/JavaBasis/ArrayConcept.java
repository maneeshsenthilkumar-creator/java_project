package JavaBasis;

public class ArrayConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//array- to store a similar data type value in a array variable
		//lowest bound/index = 0
		//upper bound/index =n-1 (n is size of array)
		// one dimensional array
		//disadv of array= 
		//size is fixed( static array) to overcame this prblm we use collecyion(dynamic array)--arraylist,hashtable.
		// stores only similar data types--to overcome this prblm we use object array.
		
		//1. int array:
		int i[] = new int[4];
		 i[0]= 10;
		 i[1]= 20;
		 i[2]= 30;
		 i[3]= 40;
		System.out.println(i[3]);
		//System.out.println(i[4]); //Index 4 out of bounds for length 4
		System.out.println(i.length);
		//print all the values of array.
		for(int j=0;j<i.length;j++) {
			System.out.println(i[j]);
		}

		//Double array
		double d[] = new double [3];
		d[0] = 12.33;
		d[1] = 13.44;
		d[2] = 45.55;
		
		System.out.println(d[2]);
		
		
		//charc array:
		char c[] = new char[3];
		c[0] = 'j';
		c[1] = 2;
		c[2] = '$';
		
		//4. boolean array:
		
		boolean b[] = new boolean[2];
		b[0] = true;
		b[1] = false;
		
		//string array:
		
		String s[] = new String [3];
		s[0] = "test";
		s[1] = "hello";
		s[2] = "world";
		
		System.out.println(s.length);
		System.out.println(s[1]);
		
		//object array: it is class- it is used to store diff data types value.
		Object ob[] = new Object[6];
		ob[0] = "tom";
		ob[1] = 25;
		ob[2] = 12.22;
		ob[3] = "01/01/1990";
		ob[4] = 'm';
		ob[5] = "london";
		System.out.println(ob[5]);
		System.out.println(ob.length);
		
		
	}

}
