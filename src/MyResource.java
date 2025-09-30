class MyResource implements AutoCloseable {
    public MyResource() {
        System.out.println("Resource opened");
    }

    @Override
    public void close() {
        System.out.println("Resource closed");
    }

    public void doSomething() {
        System.out.println("Working with resource...");
    }
}