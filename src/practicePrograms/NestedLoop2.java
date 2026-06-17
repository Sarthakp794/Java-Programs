package practicePrograms;

public class NestedLoop2 {
	
	public static void main(String[] args) {
	
	int k=3;
	for(int i=0;i<=4;i++) {
		for(int j=1;j<=k*2;j++) {
			System.out.print(k);
			k++;
		}
		System.out.println();
	}

}
}