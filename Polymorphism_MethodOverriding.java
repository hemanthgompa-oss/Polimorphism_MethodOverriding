package Com.Oops;
class ravi{
	void actor() {
		System.out.println("ravi is a good actor");
	}
}
class hemanth extends ravi{
	@Override
	void actor() {
		System.out.println("hemanth is a good actor");
	}
}
class prasad extends ravi{
	@Override
	void actor() {
		System.out.println("prasad is a good actor");
	}
}
public class Polymorphism_MethodOverriding {

	public static void main(String[] args) {
		hemanth h= new hemanth();
		h.actor();
		prasad p= new prasad();
		p.actor();

	}

}
