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
        // equals()compara el contenido de las cadenas.
        // == compara las referencias de los objetos.
        if
         ("login".equals(actionRoute)) {
            showLogin();
        } else if
        ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}
