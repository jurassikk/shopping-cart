public class Main {
    public static void main(String[] args) {
        // Создаём товары
        Product laptop = new Product("Ноутбук", 75000.0);
        Product mouse = new Product("Мышка", 1500.0);
        Product keyboard = new Product("Клавиатура", 3000.0);

        // Создаём корзину
        Cart cart = new Cart();

        // Добавляем товары
        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(keyboard);

        // Показываем корзину
        cart.printCart();

        // Удаляем один товар
        cart.removeProduct("Мышка");

        // Показываем обновлённую корзину
        cart.printCart();
    }
}