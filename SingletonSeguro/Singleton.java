public final class Singleton {
  private static volatile Singleton instance;
  // volatil para que funcione el chequeo doble
  // la keyword hace que los cambios se reflejen inmediatamente en todos los hilos
  public String value;

  private Singleton(String value) {
    this.value = value;
  }

  public static Singleton getInstance(String value) {
    // en esta implementacion se usa el chequeo doble para evitar la sincronizacion
    // cada vez que se llama al metodo
    // la variable result es una copia local de instance para evitar accesos
    // innecesarios a la variable estatica
    Singleton result = instance;
    if (result != null) {
      return result;
    }
    synchronized (Singleton.class) {
      // synchronized es un modificador que bloquea
      // para que solo un hilo pueda acceder a el a la vez
      if (instance == null) {
        instance = new Singleton(value);
      }
      return instance;
    }
  }
}
