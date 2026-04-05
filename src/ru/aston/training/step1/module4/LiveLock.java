package ru.aston.training.step1.module4;

public class LiveLock {
    static class Resource {
        private volatile Worker owner;

        public Resource(Worker w) {
            this.owner = w;
        }

        public Worker getOwner() {
            return owner;
        }

        public synchronized void setOwner(Worker w) {
            owner = w;
        }
    }

    static class Worker {
        private final String name;
        private volatile boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public void work(Resource resource, Worker otherWorker) {
            while (active) {
                if (resource.getOwner() != this) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    continue;
                }

                if (otherWorker.active) {
                    System.out.println(name + ": Отдаю ресурс " + otherWorker.name);
                    resource.setOwner(otherWorker);
                    continue;
                }

                System.out.println(name + ": Работаю над ресурсом!");
                active = false;
                resource.setOwner(otherWorker);
            }
        }
    }

    public static void main(String[] args) {
        final Worker worker1 = new Worker("Рабочий 1");
        final Worker worker2 = new Worker("Рабочий 2");
        final Resource resource = new Resource(worker1);

        new Thread(() -> worker1.work(resource, worker2)).start();
        new Thread(() -> worker2.work(resource, worker1)).start();
    }
}
