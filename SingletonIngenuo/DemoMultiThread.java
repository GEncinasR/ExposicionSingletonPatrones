public class DemoMultiThread {
  public static void main(String[] args) {
    System.out.println("Si ves el mismo valor, entonces el singleton se reuso (wuuu!!)" + "\n" +
        "Si ves diferentes valores, entonces se crearon 2 singletons (chale)" + "\n\n" +
        "RESULTADO:" + "\n");
    Thread threadFoo = new Thread(new ThreadFoo());
    Thread threadBar = new Thread(new ThreadBar());
    threadFoo.start();
    threadBar.start();
  }

  static class ThreadFoo implements Runnable {
    @Override
    public void run() {
      Singleton singleton = Singleton.getInstance("FOO");
      System.out.println(singleton.value);
    }
  }

  static class ThreadBar implements Runnable {
    @Override
    public void run() {
      Singleton singleton = Singleton.getInstance("BAR");
      System.out.println(singleton.value);
    }
  }
}
