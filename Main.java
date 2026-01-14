package task2;

public class Main 
{
	public static void main(String[] args)
	{
		Smatphone s = new Smatphone();
		s.vcll();
		Phone p=s;
		p.call();
		p.sms();
		Camera c = s;
		c.click();
		c.record();
		ImusicPlay m= s;
		m.start();
		m.pause();
		m.stop();
	}

}
