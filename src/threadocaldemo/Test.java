package threadocaldemo;

public class Test {
	static String value1;
	
	static ThreadLocal<String> value =
            new ThreadLocal<>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r1 = () -> {
			  value1 =             Thread.currentThread()
	                            .getName();

	            System.out.println(value1);
			value.set(Thread.currentThread().getName() + " is executing");
			 System.out.println(value.get());
		};
		
		new Thread(r1).start();
		new Thread(r1).start();
		

	}

}
