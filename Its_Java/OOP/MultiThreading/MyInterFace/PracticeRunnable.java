class Task1 implements Runnable{ 
	public void show(){
		System.out.println("Hi this task 1 \nand the thread name is: "+ Thread.currentThread().getName());
	}
	@Override 
	public void run(){
		show();
	}
}
class Task2 implements Runnable{ 
	public void show(){
		System.out.println("Hi this task 2 \nand the thread name is: "+ Thread.currentThread().getName());
	}
	@Override 
	public void run(){
		show();
	}
}
class Task3 implements Runnable{ 
	public void show(){
		System.out.println("Hi this task 3 \nand the thread name is: "+ Thread.currentThread().getName());
	}
	@Override 
	public void run(){
		show();
	}
}


public interface PracticeRunnable{
	public static void main(String[] args){
		Task1 task1 = new Task1();
		Task2 task2 = new Task2();
		Task3 task3 = new Task3();

		Thread t1 = new Thread(task1);
		Thread t2 = new Thread(task2);
		Thread t3 = new Thread(task3);
		
		t1.start();
		t2.start();
		t3.start();
	}
	
}