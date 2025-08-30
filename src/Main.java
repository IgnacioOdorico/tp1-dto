import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<ProductoDTO> producto_para_publico=new HashSet<>();
        Producto p1 = new Producto("001","monitor",2500.00,"ASUS");
        Producto p2 = new Producto("002","teclado",5400.00,"redragon");
        Producto p3 = new Producto("003","mause",7800.00,"lenovo");

        ProductoDTO p1dto = new ProductoDTO(p1);
        ProductoDTO p2dto = new ProductoDTO(p2);
        ProductoDTO p3dto = new ProductoDTO(p3);

        producto_para_publico.add(p1dto);
        producto_para_publico.add(p2dto);
        producto_para_publico.add(p3dto);

        System.out.println("-------------------------------------------------------------");
        System.out.println("                          Productos                          ");
        System.out.println("-------------------------------------------------------------");

        for (ProductoDTO p :producto_para_publico){
            System.out.println(p);
        }
        
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("               Productos.info.sencible.acceso restringido                         ");
        System.out.println("----------------------------------------------------------------------------------");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}