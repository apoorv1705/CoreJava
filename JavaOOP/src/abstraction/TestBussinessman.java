package abstraction;

public class TestBussinessman {
	
public static void main(String[] args) {
	
	RichMan  r = new Bussinessman();
	
	r.donation();
	r.earnMoney();
	r.party();
	
	SocialWorker  s = new Bussinessman();
	s.helpToOthers();
	
	Bussinessman b = new Bussinessman();
	b.donation();
	b.earnMoney();
	b.party();
	b.helpToOthers();
	
}
}
