package classandandproject;



	class pavis{
		int id;
		String name;
		int marks;
		pavis(int i,String n){
			id=i;
			name=n;
			marks=m;
		}
		void display() {
			System.out.println("ID :"+id);
			System.out.println("Name :"+name);
			System.out.println("Marks :"+marks);
			System.out.println();
		}
		
	}

	public class constructor_overloading {
		public static void main(String[] args) {
			pavis s1=new pavis(101,"Arun");
			pavis s2=new pavis(101,"Anant");
			pavis s3=new pavis(102,"Abi");
			
			s1.display();
			s2.display();
			s3.display();

		}

	}