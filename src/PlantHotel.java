import java.util.ArrayList;
import java.util.List;

public class PlantHotel {

    private List<Plant> plantList = new ArrayList<>();

    public PlantHotel() {
        
        plantList.add(new Palm("Laura", 5));
        plantList.add(new Palm("Olof", 1));
        plantList.add(new Cactus("Igge", 0.2));
        plantList.add(new CarnivorousPlant("Meatloaf", 0.7));
    }

    public Plant findByName(String name) {

        for (Plant plant : plantList) {
            if (plant.getName().equalsIgnoreCase(name.trim())) {
                return plant;
            }
        }
        return null;
    }
}


