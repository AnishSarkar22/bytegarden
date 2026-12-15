// Abstract Factory: the client holds one factory, so it can only ever get matching components.
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        render(new LightThemeFactory());
        render(new DarkThemeFactory());

        // Without the factory nothing stops this mix. It compiles and looks broken:
        Button button = new LightButton();
        TextField field = new DarkTextField();
        System.out.println("Mixed by hand: " + button.draw() + " + " + field.draw());
    }

    // The client sees only the factory and the product interfaces
    static void render(UiComponentFactory factory) {
        Button button = factory.createButton();
        TextField field = factory.createTextField();
        System.out.println(button.draw() + " + " + field.draw());
    }
}

interface Button { String draw(); }
interface TextField { String draw(); }

interface UiComponentFactory {
    Button createButton();
    TextField createTextField();
}

class LightButton implements Button { public String draw() { return "LightButton"; } }
class DarkButton implements Button { public String draw() { return "DarkButton"; } }
class LightTextField implements TextField { public String draw() { return "LightTextField"; } }
class DarkTextField implements TextField { public String draw() { return "DarkTextField"; } }

class LightThemeFactory implements UiComponentFactory {
    public Button createButton() { return new LightButton(); }
    public TextField createTextField() { return new LightTextField(); }
}

class DarkThemeFactory implements UiComponentFactory {
    public Button createButton() { return new DarkButton(); }
    public TextField createTextField() { return new DarkTextField(); }
}
