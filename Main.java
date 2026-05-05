import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        List<Leltar> leltar = new ArrayList<>();
        try(Scanner scanner = new Scanner(new File("leltar.csv"),"UTF-8")){
            scanner.nextLine();
            while (scanner.hasNextLine()){
                leltar.add(new Leltar(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        System.out.println("0) A beolvasott leltári tételek száma: " + leltar.size());

        int osszAr = 0;
        for(Leltar elem:leltar){
            osszAr+=elem.getDarab() * elem.getEgysegar();
        }

        System.out.printf(" A benne lévő eszközök összára: %,d,-Ft",osszAr);

        Leltar legdragabb = leltar.getFirst();
        for(Leltar elem:leltar){
            if(elem.getEgysegar()>legdragabb.getEgysegar()){
                legdragabb=elem;
            }
        }

        System.out.printf("\n1) A legdrágább eszköz: %s (%,d,-Ft)",legdragabb.getMenevezes(),legdragabb.getEgysegar());

        List<Integer> evek = leltar.stream().map(obj->obj.getBeszerzEv()).distinct().sorted().toList();
        System.out.printf("\n2) A leltár a %d-%d éveket tartalmazza",evek.getFirst(),evek.getLast());

        TreeMap<Integer,Integer> evente = new TreeMap<>();
        for(Leltar elem:leltar){
            if(!evente.containsKey(elem.getBeszerzEv())){
                evente.put(elem.getBeszerzEv(),1);
            }else{
                evente.merge(elem.getBeszerzEv(),1,(a,b)->a+b);
            }
        }

        for(var e:evente.entrySet()){
            System.out.printf("\n\t%d : %d darab eszköz",e.getKey(),e.getValue());
        }

        TreeMap<Integer,Integer> beszerzEvente = new TreeMap<>();
        for(Leltar elem:leltar){
            if(!beszerzEvente.containsKey(elem.getBeszerzEv())){
                beszerzEvente.put(elem.getBeszerzEv(),elem.getDarab()*elem.getEgysegar());
            }else{
                beszerzEvente.merge(elem.getBeszerzEv(),elem.getDarab()*elem.getEgysegar(),(a,b)->a+b);
            }
        }

        int legjobbBeszerzEv = 0;
        int legjobbBeszerzEvErtek = 0;
        for(var e:beszerzEvente.entrySet()){
            if(e.getKey()>legjobbBeszerzEvErtek){
                legjobbBeszerzEv = e.getKey();
                legjobbBeszerzEvErtek = e.getValue();
            }
        }

        System.out.println("\n4) A legnagyobb összértékű beszerzés éve: "+ legjobbBeszerzEv);
        System.out.printf("Ekkor a beszerzés összértéke: %,d,-Ft",legjobbBeszerzEvErtek);
        
        Leltar legNagyobbErteku = leltar.getFirst();
        for(Leltar elem:leltar){
            if(elem.getDarab()*elem.getEgysegar()>legNagyobbErteku.getDarab()*legNagyobbErteku.getEgysegar()){
                legNagyobbErteku=elem;
            }
        }

        System.out.println("\n5) A legnagyobb értékű beszerzés:");
        System.out.printf("\t%d darab %s = %,d,-Ft",legNagyobbErteku.getDarab(),legNagyobbErteku.getMenevezes(),legNagyobbErteku.getDarab()*legNagyobbErteku.getEgysegar());

        List<Leltar> elsoEv = leltar.stream().filter(obj->obj.getBeszerzEv()==evek.getFirst()).toList();
        List<String> elsoEvStr = elsoEv.stream().map(obj->obj.toString()).toList();

        try{
            Files.write(Paths.get("kezdes.txt"),elsoEvStr);
            System.out.println("\n6) Az első év adatai kiírva a kezdes.txt fájlba");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}