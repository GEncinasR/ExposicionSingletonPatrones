public class DemoMultiThread {
  public static void main(String[] args) {
    System.out.println("Si ves el mismo valor, entonces el singleton se reuso (wuuu!!)" + "\n" +
        "Si ves diferentes valores, entonces se crearon multiples singletons (chale)" + "\n\n" +
        "RESULTADO:" + "\n");
    Thread threadFoo = new Thread(new ThreadFoo());
    Thread threadBar = new Thread(new ThreadBar());
    Thread threadHola = new Thread(new ThreadHola());
    Thread threadMundo = new Thread(new ThreadMundo());

    threadFoo.start();
    threadBar.start();
    threadHola.start();
    threadMundo.start();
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

  static class ThreadHola implements Runnable {
    @Override
    public void run() {
      Singleton singleton = Singleton.getInstance("HOLA");
      System.out.println(singleton.value);
    }
  }

  static class ThreadMundo implements Runnable {
    @Override
    public void run() {
      Singleton singleton = Singleton.getInstance("MUNDO");
      System.out.println(singleton.value);
    }
  }

}
