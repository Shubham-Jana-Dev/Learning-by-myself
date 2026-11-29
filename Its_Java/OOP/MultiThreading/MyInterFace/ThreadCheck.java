class TaskA extends Thread{
	void show(){
	for(int i = 0; i<100;i++){
		System.out.println("Hello this is thread A. \nThread Name: "+Thread.currentThread().getName());
	}
}
@Override 
public void run(){
	show();
}
}
class TaskB extends Thread{ 
	void show(){
	for(int i = 0; i<100;i++){
		System.out.println("Hello this is thread B.\nThread Name: "+Thread.currentThread().getName());
	}
	}
	@Override 
	public void run(){
		show();
	}
}
class TaskC extends Thread{
	void show(){
	for(int i = 0; i<100;i++){
		System.out.println("Hello this is thread C.\nThread Name: "+Thread.currentThread().getName());
	}
}
@Override 
public void run(){
	show();
}
}
public interface ThreadCheck{
	public static void main(String[] args){
		TaskA TsA = new TaskA();
		TaskB TsB = new TaskB();
		TaskC TsC = new TaskC();

		TsA.start();
		TsB.start();
		TsC.start();
	}
}