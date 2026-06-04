/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import rs.ac.bg.fon.njtioc1.service.KnjigaService;

/**
 *
 * @author ThinkPad
 */
@Component
public class Application {

    public final KnjigaService jpaService;
    public final KnjigaService springJDBCService;
    public final KnjigaService hibernateService;

    public Application(@Qualifier("jpaService") KnjigaService jpaService, @Qualifier("springJDBCService") KnjigaService springJDBCService, @Qualifier("hibernateService") KnjigaService hibernateService) {
        this.jpaService = jpaService;
        this.springJDBCService = springJDBCService;
        this.hibernateService = hibernateService;
    }
}
