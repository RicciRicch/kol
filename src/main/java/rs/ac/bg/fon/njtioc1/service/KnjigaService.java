/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.service;

import rs.ac.bg.fon.njtioc1.dto.KnjigaDto;
import rs.ac.bg.fon.njtioc1.exception.KnjigaDoesNotExistException;
import rs.ac.bg.fon.njtioc1.exception.KnjigaExistException;

/**
 *
 * @author ThinkPad
 */
public interface KnjigaService {
    KnjigaDto save(KnjigaDto k) throws KnjigaExistException;
    void delete(KnjigaDto k) throws KnjigaDoesNotExistException;
}
