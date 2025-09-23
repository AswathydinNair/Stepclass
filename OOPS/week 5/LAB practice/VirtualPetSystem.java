import java.util.*;

final class PetSpecies {
    private final String speciesName;
    private final String[] evolutionStages;
    private final int maxLifespan;
    private final String habitat;

    public PetSpecies(String speciesName,
                      String[] evolutionStages,
                      int maxLifespan,
                      String habitat) {
        if (speciesName == null || speciesName.isEmpty()
                || evolutionStages == null || evolutionStages.length == 0
                || maxLifespan <= 0
                || habitat == null || habitat.isEmpty()) {
            throw new IllegalArgumentException("Invalid species data");
        }
        this.speciesName = speciesName;
        this.evolutionStages = Arrays.copyOf(evolutionStages, evolutionStages.length);
        this.maxLifespan = maxLifespan;
        this.habitat = habitat;
    }

    public String getSpeciesName() { return speciesName; }
    public String[] getEvolutionStages() { return Arrays.copyOf(evolutionStages, evolutionStages.length); }
    public int getMaxLifespan() { return maxLifespan; }
    public String getHabitat() { return habitat; }

    @Override
    public String toString() { return "Species: " + speciesName + ", Habitat: " + habitat; }

    @Override
    public int hashCode() {
        return Objects.hash(speciesName, maxLifespan, habitat, Arrays.hashCode(evolutionStages));
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PetSpecies)) return false;
        PetSpecies p = (PetSpecies) o;
        return speciesName.equals(p.speciesName)
                && maxLifespan == p.maxLifespan
                && habitat.equals(p.habitat)
                && Arrays.equals(evolutionStages, p.evolutionStages);
    }
}

class VirtualPet {
    private final String petId;
    private final PetSpecies species;
    private final long birthTimestamp;
    private String petName;
    private int age;
    private int happiness;
    private int health;

    protected static final String[] DEFAULT_EVOLUTION_STAGES = {"Baby", "Teen", "Adult", "Elder"};
    static final int MAX_HAPPINESS = 100, MAX_HEALTH = 100;
    public static final String PET_SYSTEM_VERSION = "2.0";

    public VirtualPet() {
        this("Default",
             new PetSpecies("Dog", DEFAULT_EVOLUTION_STAGES, 15, "Land"),
             1, 50, 50);
    }

    public VirtualPet(String petName) {
        this(petName,
             new PetSpecies("Cat", DEFAULT_EVOLUTION_STAGES, 20, "Home"),
             1, 60, 60);
    }

    public VirtualPet(String petName, PetSpecies species) {
        this(petName, species, 1, 70, 70);
    }

    public VirtualPet(String petName, PetSpecies species, int age, int happiness, int health) {
        this.petId = UUID.randomUUID().toString();
        this.birthTimestamp = System.currentTimeMillis();
        this.species = species;
        this.petName = petName;
        setAge(age);
        setHappiness(happiness);
        setHealth(health);
    }

    public String getPetId() { return petId; }
    public PetSpecies getSpecies() { return species; }
    public long getBirthTimestamp() { return birthTimestamp; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = Math.max(0, age); }
    public int getHappiness() { return happiness; }
    public void setHappiness(int happiness) { this.happiness = validateStat(happiness); }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = validateStat(health); }

    @Override
    public String toString() {
        return petName + " (" + species.getSpeciesName() + ") Happiness:" + happiness + " Health:" + health;
    }

    @Override
    public int hashCode() {
        return Objects.hash(petId, species, petName, age, happiness, health);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VirtualPet)) return false;
        VirtualPet v = (VirtualPet) o;
        return petId.equals(v.petId);
    }

    private int validateStat(int stat) { return Math.min(Math.max(stat, 0), 100); }
    private void modifyHappiness(int delta) { happiness = validateStat(happiness + delta); }
    private void modifyHealth(int delta) { health = validateStat(health + delta); }
    private void updateEvolutionStage() { /* future logic */ }

    public void feedPet(String foodType) { modifyHealth(calculateFoodBonus(foodType)); }
    public void playWithPet(String gameType) { modifyHappiness(calculateGameEffect(gameType)); }

    protected int calculateFoodBonus(String foodType) {
        return foodType.equalsIgnoreCase("meat") ? 10 : 5;
    }

    protected int calculateGameEffect(String gameType) {
        return gameType.equalsIgnoreCase("fetch") ? 15 : 7;
    }

    int[] getInternalState() { return new int[]{age, happiness, health}; }
}

class DragonPet {
    private final String dragonType;
    private final String breathWeapon;
    private final VirtualPet pet;

    public DragonPet(String dragonType, String breathWeapon, String name) {
        this.dragonType = dragonType;
        this.breathWeapon = breathWeapon;
        this.pet = new VirtualPet(
                name,
                new PetSpecies("Dragon",
                        new String[]{"Hatchling", "Wyrmling", "Adult", "Ancient"},
                        200,
                        "Cave"),
                1, 80, 80);
    }

    public String getDragonType() { return dragonType; }
    public String getBreathWeapon() { return breathWeapon; }
    public VirtualPet getPet() { return pet; }

    @Override
    public String toString() {
        return dragonType + " Dragon with " + breathWeapon + " - " + pet.toString();
    }
}

class RobotPet {
    private boolean needsCharging;
    private int batteryLevel;
    private final VirtualPet pet;

    public RobotPet(String name) {
        this.pet = new VirtualPet(
                name,
                new PetSpecies("Robot",
                        new String[]{"Prototype", "ModelX", "AI-Companion"},
                        999,
                        "Lab"),
                1, 50, 90);
        this.needsCharging = false;
        this.batteryLevel = 100;
    }

    public boolean isNeedsCharging() { return needsCharging; }
    public void setNeedsCharging(boolean needsCharging) { this.needsCharging = needsCharging; }

    public int getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = Math.max(0, Math.min(batteryLevel, 100));
    }

    public VirtualPet getPet() { return pet; }

    @Override
    public String toString() {
        return "RobotPet [Battery=" + batteryLevel + "%, ChargingNeeded=" + needsCharging + "] " + pet.toString();
    }
}

public class VirtualPetSystem {
    public static void main(String[] args) {
        VirtualPet pet = new VirtualPet("Buddy");
        pet.feedPet("meat");
        pet.playWithPet("fetch");
        System.out.println(pet);

        DragonPet dragon = new DragonPet("Fire", "Flame Breath", "Smaug");
        System.out.println(dragon);

        RobotPet robot = new RobotPet("RoboDog");
        robot.setBatteryLevel(80);
        System.out.println(robot);
    }
}
