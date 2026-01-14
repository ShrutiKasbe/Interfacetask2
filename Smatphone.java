package task2;

public class Smatphone extends Phone implements Camera,ImusicPlay
{
	void vcll()
	{
		System.out.println("VedioCall ");
	}
	@Override
	public void click()
	{
		System.out.println("Click the photo");	
	}
	@Override
	public void record()
	{
		System.out.println("Recording is start ");
	}
	@Override
	public void start()
	{
		System.out.println("Start the music");
	}
	@Override
	public void pause()
	{
		System.out.println("pause the music");
	}
	@Override
	public void stop()
	{
		System.out.println("stop the music");
	}

	

}
