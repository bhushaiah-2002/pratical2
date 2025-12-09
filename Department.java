interface Student implements College{
	public void studentDetail();
interface Faculty implements College{
	public void facultyDetails();
}
interface College{
	public void collegeDetails(){
		String college="BEC";
		String address="Hyd";
		System.out.println(college+ ", "+ address);
	}
}
public class Department  implements  Student,Faculty {
	public void deptDetails(){
		String branch="CSE";
		System.out.println(branch);
	}
	@Override
	public void studentDetail() {
		String name="Anu";
		int rollno=10;
		System.out.println(name+ ", " + rollno);
	}
	@Override
	public void facultyDetails() {
		String name="ABC";
		String sub="Java";
		System.out.println(name+ ", "+ sub);
	}
	public static void main(String[] args){
	College c=new College();
	c.collegeDetails();
	Department d=new Department();
	d.studentDetail();
	d.facultyDetails();
	d.deptDetails();
}
}
