//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import menus.PesoMenu;
import menus.SubMenus;
import repositories.*;
import services.*;
import utils.ConsoleUtils;


public class Main {
    public static void main(String[] args) {
// Infraestructura (DI manual):
        var personalRepo = new PersonalRepository();
        var especieRepo = new EspecieRepository();
        var presentacionRepo = new PresentacionRepository();
        var tallaRepo = new TallaRepository();
        var pesoRepo = new PesoRepository();


        var personalSrv = new PersonalService(personalRepo);
        var catalogSrv = new CatalogServices(especieRepo, presentacionRepo, tallaRepo);
        var pesoSrv = new PesoService(pesoRepo, personalRepo, especieRepo, presentacionRepo, tallaRepo);


        var io = new ConsoleUtils();
        var subMenus = new SubMenus(io, personalSrv, catalogSrv);
        var pesoMenu = new PesoMenu(io, pesoSrv);


        int op;
        do{
            System.out.println("\n===== SISTEMA DE REGISTRO DE PESOS =====");
            System.out.println("1. Personal");
            System.out.println("2. Especies");
            System.out.println("3. Presentaciones");
            System.out.println("4. Tallas");
            System.out.println("5. Pesajes");
            System.out.println("0. Salir");
            op = io.readInt("Opción");
            switch(op){
                case 1 -> subMenus.menuPersonal();
                case 2 -> subMenus.menuEspecie();
                case 3 -> subMenus.menuPresentacion();
                case 4 -> subMenus.menuTalla();
                case 5 -> pesoMenu.menu();
            }
        }while(op!=0);


        System.out.println("Hasta luego 👋");
    }
}