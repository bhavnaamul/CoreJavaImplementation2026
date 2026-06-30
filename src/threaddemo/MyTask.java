package threaddemo;

public class MyTask implements Runnable {
	@Override
	public void run() {
		System.out.println("Task is running: " + Thread.currentThread().getName());
	}

}
