package FileManagement;

import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class HospitalManager {
    String filePath; 

    
    public HospitalManager() {
        filePath = "DataFiles/hospitals.txt";
    }

   
    public void writeHospital(Hospital h, boolean append) {
        File file = new File(filePath);
        try {
            FileWriter writer = new FileWriter(file, append);
            writer.write(h.getFileWriteFormat());
            writer.flush();
            writer.close();
        } catch (IOException ex) {
            
        }
    }

    
    public Hospital[] getAllHospitals() {
        File f = new File(filePath);
        Hospital[] hospitals = null;

        try {
            Scanner scanner = new Scanner(file);
            int count = 0;

           
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                count++;
            }

           
            hospitals = new Hospital[count];
            scanner = new Scanner(file); 
            count = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(";");
                Hospital hospital = new Hospital(data[0], data[1], data[2], Integer.parseInt(data[3]));
                hospitals[count] = hospital;
                count++;
            }

            scanner.close();
        } catch (Exception ex) {
           
        }

        return hospitals;
    }

  
    public Hospital searchHospital(int sl) {
        Hospital[] hospitals = getAllHospitals();
        for (Hospital hospital : hospitals) {
            if (hospital.getSl() == sl) {
                return hospital;
            }
        }
        return null;
    }

 
    public void deleteHospital(int sl) {
        Hospital[] hospitals = getAllHospitals();

        for (int i = 0; i < hospitals.length; i++) {
            if (hospitals[i].getSl() == sl) {
                hospitals[i] = null; 
            }
        }

        
        for (int i = 0; i < hospitals.length; i++) {
            if (hospitals[i] != null) {
                if (i == 0) writeHospital(hospitals[i], false); 
                else writeHospital(hospitals[i], true); 
            }
        }
    }

   
    public void updateHospital(Hospital updatedHospital) {
        Hospital[] hospitals = getAllHospitals();

        for (int i = 0; i < hospitals.length; i++) {
            if (hospitals[i].getSl() == updatedHospital.getSl()) {
                hospitals[i].setPackageName(updatedHospital.getPackageName());
                hospitals[i].setPackagePrice(updatedHospital.getPackagePrice());
                
            }
        }

        
        for (int i = 0; i < hospitals.length; i++) {
            if (i == 0) writeHospital(hospitals[i], false); 
            else writeHospital(hospitals[i], true); 
        }
    }
}

