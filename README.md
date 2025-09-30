
# ☕ Java Multithreading – Concepts & Online Food Delivery Simulation  

This repository contains **Java multithreading examples** and a **real-world Online Food Delivery System simulation**.  
It is designed to help learners understand **threading concepts step by step**, from **basic demos** to **practical applications**.

---

## 📂 Project Structure  

```

📁 BasicConcepts              # Small, focused examples of multithreading concepts
│
├── AtomicExample.java        # Demonstrates AtomicInteger for thread-safe counters
├── CallableFutureExample.java# Using Callable & Future to return results from threads
├── CompletableFutureExample.java # Async tasks with CompletableFuture
├── CountDownLatchExample.java # Synchronizing threads with CountDownLatch
├── DeadLock.java             # Example of Deadlock situation
├── ExecutorExample.java      # ExecutorService & Thread Pooling
├── ParallelStreamExample.java # Parallel Streams for faster data processing
├── ReentrantLockExample.java # Locking with ReentrantLock
├── RunnableDemo.java         # Creating threads using Runnable
├── SimpleDaemon.java         # Daemon thread demonstration
├── SynchronizationDemo.java  # synchronized keyword usage
├── ThreadDemo.java           # Creating threads by extending Thread
├── ThreadGroupExample.java   # Managing multiple threads in a ThreadGroup
├── ThreadLifecycleExample.java # Thread lifecycle states
├── ThreadMethodsExample.java # Methods like sleep(), join(), yield(), interrupt()
├── ThreadPriority.java       # Thread priority effects
├── VolatileExample.java      # volatile keyword demonstration
├── WaitNotifyExample.java    # Thread communication with wait(), notify(), notifyAll()
│
📁 OnlineFoodDeliverySystem    # Real-world Producer-Consumer simulation
│
├── AutoSaveDaemon.java       # Daemon thread – auto-save in background
├── DeliveryAgent.java        # Runnable – consumes/delivers orders
├── MainSimulation.java       # Main driver – runs the entire simulation
├── Order.java                # Order model (id, item, price, priority)
├── PriceCalculator.java      # Callable – calculates order price asynchronously
├── Restaurant.java           # Producer thread – prepares orders
├── SharedOrderQueue.java     # Shared resource (thread-safe order queue)

```

---

## 🚀 Concepts Covered  

- **Thread vs Process** → `ThreadDemo.java`  
- **Extending Thread / Runnable** → `ThreadDemo.java`, `RunnableDemo.java`  
- **Callable & Future** → `CallableFutureExample.java`  
- **Thread Lifecycle** → `ThreadLifecycleExample.java`  
- **Thread Methods** → `ThreadMethodsExample.java`  
- **Synchronization (`synchronized`)** → `SynchronizationDemo.java`  
- **Locks (ReentrantLock)** → `ReentrantLockExample.java`  
- **Thread Communication (wait/notify)** → `WaitNotifyExample.java`  
- **Executor Framework & Thread Pooling** → `ExecutorExample.java`  
- **CountDownLatch** → `CountDownLatchExample.java`  
- **Deadlock / Livelock / Starvation** → `DeadLock.java`  
- **Atomic & Volatile** → `AtomicExample.java`, `VolatileExample.java`  
- **Parallel Streams** → `ParallelStreamExample.java`  
- **CompletableFuture** → `CompletableFutureExample.java`  
- **Daemon Threads** → `SimpleDaemon.java`, `AutoSaveDaemon.java`  
- **Thread Priority & Groups** → `ThreadPriority.java`, `ThreadGroupExample.java`  

---

## 🍴 Online Food Delivery System – Simulation  

This simulation combines **all multithreading concepts** in one real-world scenario.  

- **Restaurants (Producers)** → `Restaurant.java` prepare orders.  
- **Delivery Agents (Consumers)** → `DeliveryAgent.java` deliver orders.  
- **Shared Queue** → `SharedOrderQueue.java` ensures thread-safe communication.  
- **Price Calculation** → `PriceCalculator.java` with Callable & Future.  
- **Revenue Calculation** → Parallel Streams for high-priority orders.  
- **Async Fetch** → CompletableFuture for user/menu/payment info.  
- **Daemon Thread** → `AutoSaveDaemon.java` runs background auto-save.  
- **AtomicInteger & volatile** → Safe counters and graceful shutdown.  

---

## 📊 Sample Output  

```

Resto-1 prepared Order{id=1, item='Item1', price=101.0, priority=2}
Agent-1 delivered Order{id=2, item='Item2', price=102.0, priority=3}
[Price] Order calculated: $101.00
[Price] Order calculated: $102.00

=== Total Revenue ===
$1055.00
High Priority Revenue (Parallel Stream): $310.00

=== Async Fetch Completed ===
User Info, Menu Info, Payment Info

*** Simulation Finished Successfully ***

````

---

## ▶️ Run Instructions  

### Run Basic Concept Demos  
```bash
cd BasicConcepts
javac ThreadDemo.java
java ThreadDemo
````

### Run Online Food Delivery Simulation

```bash
cd OnlineFoodDeliverySystem
javac *.java
java MainSimulation
```

---

## 🧑‍🏫 How to Use This Repo

* Use **BasicConcepts** for learning **one concept at a time**.
* Use **OnlineFoodDeliverySystem** to demonstrate a **complete real-world multithreading simulation**.
* Great for **college projects, viva, and interview preparation**.

---

## 📌 Key Learning

* How to **create and manage threads** in Java.
* How to use **synchronization, locks, and communication** between threads.
* How to work with **Executors, Thread Pools, Atomic variables, and CompletableFuture**.
* How to apply concepts in a **real-world problem (Food Delivery System)**.

---

👨‍💻 Author

Honey R Shetty

GitHub: Honey-R-Shetty


