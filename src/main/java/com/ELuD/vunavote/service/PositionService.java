package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Position;
import java.util.List;

public interface PositionService {
    Position createPosition(Position position);
    List<Position> getAllPositions();
    List<Position> getPositionsByElection(Long electionId);
}
