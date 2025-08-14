

public class IntersectionOfElements {
	public static void main(String[]args) {
			int[]a= {1,2,3,4,5};
			int[]b= {6,7,3,5,9};
			int[]c=new int[a.length+b.length];
			int count=0;
			for(int i=0;i<a.length;i++) {
				for (int j=0;j<b.length;j++) {
					if(a[i]==b[j]) {
						c[count]=a[i];
						count++;
						break;
					}
				}
				
			}
			System.out.println("intersection elements are ");
			for(int i=0;i<count;i++) {
				System.out.print(c[i]+" ,");
			}
	}

}
