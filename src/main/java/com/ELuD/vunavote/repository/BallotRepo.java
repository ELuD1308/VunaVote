package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Ballot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BallotRepo extends JpaRepository<Ballot, Long> {
}
