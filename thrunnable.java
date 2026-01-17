class TaskTwo implements Runnable {


public void run(){
System.out.println("this is a simple thread"+Thread.currentThread());

}
}

public class thrunnable {
public static void main(String[] args) {
Thread javaThread = new Thread(new TaskTwo());
javaThread.start();
}
}
