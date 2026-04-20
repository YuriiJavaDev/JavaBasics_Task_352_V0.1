### You're developing an advanced graphics editor and need to create objects that can not only be drawn but also easily erased from the virtual canvas.

#### - First, define two separate art contracts: Drawable with a void draw() method and Erasable with a void erase() method. Then, create a Sketch class. This Sketch should be a universal object that can perform the actions of both contracts.

#### - Implement the methods: when Sketch receives a draw() command, it should print "Drawing created." And when it receives an erase() command, it should report "Drawing erased."

```java
public class GraphicsLauncherApp {
    public static void main(String[] args) {
        // Create a universal object that can fulfill both contracts
        Sketch sketch = new Sketch();

        // Demonstration: first draw, then erase
        sketch.draw();
        sketch.erase();
    }
}
```
