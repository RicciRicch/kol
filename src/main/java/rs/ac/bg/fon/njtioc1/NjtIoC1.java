/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package rs.ac.bg.fon.njtioc1;

import java.util.Date;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;
import rs.ac.bg.fon.njtioc1.config.AppConfig;
import rs.ac.bg.fon.njtioc1.dto.KnjigaDto;
import rs.ac.bg.fon.njtioc1.exception.KnjigaDoesNotExistException;
import rs.ac.bg.fon.njtioc1.exception.KnjigaExistException;
import rs.ac.bg.fon.njtioc1.service.KnjigaService;

/**
 *
 * @author ThinkPad
 */
public class NjtIoC1 {
    
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        Application app = ctx.getBean(Application.class);
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Unesite 1-JPA,2-SpringJDBC,3-Hibernate");
        String izbor = scanner.nextLine();
        
        switch(izbor){
            case "1":
                test(app.jpaService);
                break;
            case "2":
                test(app.springJDBCService);
                break;
            case "3":
                test(app.hibernateService);
                break;
            default:
                System.out.println("Pogresno unet parametar");
        }
    }
    
    public static void test(KnjigaService service){
        
        System.out.println("-----------------SAVE--------------------");
        KnjigaDto dto = new KnjigaDto();
        dto.setNaziv("KNJIGA1");
        dto.setTiraz(100L);
        dto.setDatum_izdavanja(new Date());
        dto.setIdPisac(1L);
        dto.setIdIzdavac(1L);
        
        try {
            service.save(dto);
        } catch (KnjigaExistException ex) {
            System.getLogger(NjtIoC1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        KnjigaDto dto1 = new KnjigaDto();
        dto1.setNaziv("KNJIGA2");
        dto1.setTiraz(200L);
        dto1.setDatum_izdavanja(new Date());
        dto1.setIdPisac(2L);
        dto1.setIdIzdavac(2L);
        
        try {
            service.save(dto1);
        } catch (KnjigaExistException ex) {
            System.getLogger(NjtIoC1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println("-----------------DELETE--------------------");
        
        KnjigaDto brisanje = new KnjigaDto();
        brisanje.setId(5L);
        brisanje.setNaziv("KNJIGA1");
        brisanje.setTiraz(200L);
        
        try {
            service.delete(brisanje);
        } catch (KnjigaDoesNotExistException ex) {
            System.getLogger(NjtIoC1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        KnjigaDto brisanje2 = new KnjigaDto();
        brisanje2.setId(6L);
        brisanje2.setNaziv("RANDOMKNJIGA");
        brisanje2.setTiraz(200L);
        try {
            service.delete(brisanje2);
        } catch (KnjigaDoesNotExistException ex) {
            System.getLogger(NjtIoC1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
}
