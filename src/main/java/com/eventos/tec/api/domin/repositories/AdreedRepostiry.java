package com.eventos.tec.api.domin.repositories;

import com.eventos.tec.api.domin.adress.Adress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdreedRepostiry extends JpaRepository<Adress, UUID> {
}
