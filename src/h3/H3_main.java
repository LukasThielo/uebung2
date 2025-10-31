package h3;

public class H3_main {

	public static void main(String[] args) {
		int i = 200, j = 100, k =300 ;
		boolean ausdruck1 = i > j;
		boolean ausdruck2 = i > 200;
		boolean ausdruck3 = j > 100;
		k = -10;
		if(ausdruck1) {
			k = 1;
		}
		if(ausdruck1 && ausdruck2) {
			k = 2;
		}
		if(ausdruck1 && ausdruck2 && ausdruck3) {
			k = 3;
		}
		if(!ausdruck1 && !ausdruck2 && !ausdruck3) {
			k = 4;
		}
		System.out.println(k);
	}

}
