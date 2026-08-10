package com.example.nurse;

import java.util.List;

public interface NurseService {
    Nurse save(Nurse nurse);
    List<Nurse> getAll();
    Nurse getById(String id);
    Nurse update(String id, Nurse nurse);
    void delete(String id);
}
