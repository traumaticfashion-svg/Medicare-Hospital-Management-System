package com.medicare.service;
import com.medicare.model.Doctor;
import java.util.*;

public class DoctorService {
    private final Map<Integer, Doctor> doctors = new LinkedHashMap<>();
    public boolean addDoctor(Doctor d) {
        if (d == null || doctors.containsKey(d.getId())) return false;
        doctors.put(d.getId(), d); return true;
    }
    public void viewDoctors() {
        if (doctors.isEmpty()) { System.out.println("No doctors found."); return; }
        doctors.values().forEach(Doctor::displayDoctorDetails);
    }
    public Doctor searchDoctor(int id) { return doctors.get(id); }
    public boolean updateDoctor(int id, String specialization, int experience, boolean available) {
        Doctor d = searchDoctor(id); if (d == null) return false;
        d.setSpecialization(specialization); d.setExperience(experience); d.setAvailable(available); return true;
    }
    public boolean deleteDoctor(int id) { return doctors.remove(id) != null; }
    public Collection<Doctor> getAllDoctors() { return Collections.unmodifiableCollection(doctors.values()); }
}