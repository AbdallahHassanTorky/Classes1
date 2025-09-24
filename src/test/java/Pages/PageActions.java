package Pages;

// ✅ Abstraction: ده العقد (Contract) اللي أي Page لازم تنفذه
public interface PageActions {
    void openPage();        // يفتح الصفحة
    boolean validatePage(); // يتأكد إن الصفحة الصحيحة اتفتحت
}
