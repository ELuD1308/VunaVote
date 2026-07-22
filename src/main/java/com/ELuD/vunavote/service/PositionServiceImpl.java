package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Position;
import com.ELuD.vunavote.repository.PositionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {

    private final PositionRepo positionRepo;

    public PositionServiceImpl(PositionRepo positionRepo) {
        this.positionRepo = positionRepo;
    }

    @Override
    public Position createPosition(Position position) {
        return positionRepo.save(position);
    }

    @Override
    public List<Position> getAllPositions() {
        return positionRepo.findAll();
    }

    @Override
    public List<Position> getPositionsByElection(Long electionId) {
        return positionRepo.findByElectionId(electionId);
    }
}
