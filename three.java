class FirstThread extends Thread {
public void run() {
System.out.println ("Simple thread is running"
                          +Thread.currentThread());
}
}
public class three{
public static void main(String[] args){
FirstThread thA= new FirstThread();
thA.start();
}
}
