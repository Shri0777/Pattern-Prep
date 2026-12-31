import java.util.*;
void main(){
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	for(int i = 0; i < t; i++){
		String name = sc.next();
		int k = sc.nextInt();
		int sum = 0;
		int marks;
		System.out.print(name + ", ");
		for(int j = 0; j < k; j++){
			marks = sc.nextInt();
			sum += marks;
			System.out.print(marks);
			if(j < k-1){
				System.out.print(", ");
			}
		}
		double avg = (double) sum / k;
		System.out.printf(" (avg %.2f)%n", avg);
	}
}
