public class CreateArrayStack {
    public static void main(String[] args) {
        ListArray aray = new ListArray(3);
        aray.push(10);
        aray.push(20);
        aray.push(30);
        aray.push(40);
        aray.push(50);
        aray.displayElements();
        aray.removeitem();
        aray.displayElements();
        aray.returnLastElement();
        aray.displayElements();
    }
}
