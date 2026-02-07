import Aggregation.Player;
import Aggregation.Team;
import Association.Customer;
import Association.Order;
import Composition.Car2;
import Dependency.Printer;
import Dependency.Report;
import Inheritance.Car;
import Realization.Bird;
import Realization.IFly;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        //--------Inheritance--------
        Car car = new Car();
        car.move();
        //Output===>  Vehicle is moving

        //--------Realization----------
        IFly bird = new Bird();
        bird.Fly();
        //Output===>Bird is flying

        //----------Association----------
        Customer customer = new Customer();
        customer.name="Ibrahim";
        Order order = new Order();
        order.placeOrder(customer);
        //Output===>Order placed by Ibrahim

        //-----------Aggregation-----------
        Player p1 = new Player(); p1.name = "Ali";
        Player p2 = new Player(); p2.name = "Omar";

        List<Player> players = List.of(p1, p2);
        Team team=new Team(players);
        System.out.println(team.players.size());
        //OutPut===> 2

        //---------Composition--------
        Car2 car2 = new Car2();
        car2.drive();
        //output==>Engine started  Car is driving

        //--------Dependency----------
        Printer printer = new Printer();
        Report report = new Report();
        report.generate(printer);
        //output==>Report generated

    }
}