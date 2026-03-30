package Ex10_6;

import java.util.ArrayList;
import java.util.List;

public class OrderManager implements Manage<Order> {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        orders.add(item);
        System.out.println(" Thêm đơn hàng thành công!");
    }

    @Override
    public void update(int index, Order item) {
        try {
            orders.set(index, item);
            System.out.println(" Sửa đơn hàng thành công!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Không tìm thấy đơn hàng để sửa!");
        }
    }

    @Override
    public void delete(int index) {
        try {
            orders.remove(index);
            System.out.println("✔ Xóa đơn hàng thành công!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(" Không tìm thấy đơn hàng để xóa!");
        }
    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            System.out.println(" Danh sách đơn hàng:");
            for (int i = 0; i < orders.size(); i++) {
                System.out.println(i + ". " + orders.get(i));
            }
        }
    }
}