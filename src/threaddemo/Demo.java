package threaddemo;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//   MyThread t1 = new MyThread();
//   t1.start();
//   
//   MyTask task = new MyTask();
//   Thread t2 = new Thread(task);
//   t2.start();
		
		  Runnable task = () -> {

	            for(int i=1; i<=5; i++) {

	                System.out.println(
	                        Thread.currentThread()
	                                .getName()
	                );
	            }
	        };

	        Thread t1 =
	                new Thread(task);

	        Thread t2 =
	                new Thread(task);

	        t1.start();
	        t2.start();
	    
	}

}
