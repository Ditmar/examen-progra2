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
// el == compara si son el mismo objeto en memoria y no el texto por eso falla aveces
// por eso es mejor usar equals() para comparar el contenido del string
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}