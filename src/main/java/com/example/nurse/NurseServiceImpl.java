package com.example.nurse;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NurseServiceImpl implements NurseService {

    private final NurseRepo nurseRepository;

    @Override
    public Nurse save(Nurse nurse) {
        return nurseRepository.save(nurse);
    }

    @Override
    public List<Nurse> getAll() {
        return nurseRepository.findAll();
    }

    @Override
    public Nurse getById(String id) {
        return nurseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nurse not found with id: " + id));
    }

    @Override
    public Nurse update(String id, Nurse nurse) {
        Nurse existing = getById(id);
        existing.setName(nurse.getName());
        existing.setEmail(nurse.getEmail());
        existing.setAge(nurse.getAge());
        return nurseRepository.save(existing);
    }

    @Override
    public void delete(String id) {
        nurseRepository.deleteById(id);
    }
}
