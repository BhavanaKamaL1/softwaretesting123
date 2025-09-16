package oops_concept;

interface Whatsapp{
	
	int a=90;                                                 //interface variables are static & final
	
	void mute();
	void call();
	void disconnect();
}

class VideoCall implements Whatsapp{

	@Override
	public void mute() {
		System.out.println("video call muted");
	}

	@Override
	public void call() {
		System.out.println("video call connected");
		
	}

	@Override
	public void disconnect() {
		System.out.println("video call disconnected");
		
	}
	
}

class AudioCall implements Whatsapp{

	@Override
	public void mute() {
		System.out.println("audio call muted");
		
	}

	@Override
	public void call() {
		System.out.println("audio call connected");
		
	}

	@Override
	public void disconnect() {
		System.out.println("audio call disconnected");
		
	}
	
}

public class InterfaceExample1 {

	public static void main(String[] args) {
		
		System.out.println("Normal object creation");
		VideoCall vc = new VideoCall();
		vc.mute();
		vc.call();
		vc.disconnect();
		AudioCall ac = new AudioCall();
		ac.mute();
		ac.call();
		ac.disconnect();
		
		System.out.println();
		System.out.println("give ref.name");
		Whatsapp obj = new VideoCall();								// USER INTERFACE CLASS REF.NAME TO CALL CHILD CALSSES
		obj.mute();
		obj.call();
		obj.disconnect();
		
		obj= new AudioCall();
		obj.mute();
		obj.call();
		obj.disconnect();
		
		System.out.println(Whatsapp.a);                            //don't have to create obj. to call interface variables

	}

}
