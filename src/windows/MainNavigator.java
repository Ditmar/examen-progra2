package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
         // Con == se comparan las referencias (si son el mismo objeto en memoria),
        // no el contenido. Dos String con el mismo texto pueden ser objetos
        // distintos (por ejemplo si vienen de new String(...), de un TextField o de
        // una concatenacion), y entonces == da false aunque el texto sea igual.
        // equals() compara el contenido. Se escribe "login".equals(x) para que
        // tampoco falle si actionRoute es null.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}