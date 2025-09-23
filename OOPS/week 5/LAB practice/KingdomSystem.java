import java.util.*;

final class KingdomConfig {
    private final String kingdomName;
    private final int foundingYear;
    private final String[] allowedStructureTypes;
    private final Map<String, Integer> resourceLimits;

    private KingdomConfig(String kingdomName, int foundingYear,
                          String[] allowedStructureTypes,
                          Map<String, Integer> resourceLimits) {
        if (kingdomName == null || kingdomName.isEmpty() ||
            foundingYear <= 0 ||
            allowedStructureTypes == null || allowedStructureTypes.length == 0 ||
            resourceLimits == null) {
            throw new IllegalArgumentException("Invalid kingdom config");
        }
        this.kingdomName = kingdomName;
        this.foundingYear = foundingYear;
        this.allowedStructureTypes = Arrays.copyOf(allowedStructureTypes,
                                                   allowedStructureTypes.length);
        this.resourceLimits = new HashMap<>(resourceLimits);
    }

    public static KingdomConfig createDefaultKingdom() {
        return new KingdomConfig("DefaultLand", 1000,
                new String[]{"Tower", "Castle", "Library", "Lair"},
                Map.of("Gold", 1000, "Food", 500));
    }

    public static KingdomConfig createFromTemplate(String type) {
        if (type.equalsIgnoreCase("Royal")) {
            return new KingdomConfig("RoyalKingdom", 1200,
                    new String[]{"Castle", "Library"},
                    Map.of("Gold", 2000, "Food", 1000));
        }
        return createDefaultKingdom();
    }

    public String getKingdomName() { return kingdomName; }
    public int getFoundingYear() { return foundingYear; }
    public String[] getAllowedStructureTypes() {
        return Arrays.copyOf(allowedStructureTypes, allowedStructureTypes.length);
    }
    public Map<String, Integer> getResourceLimits() {
        return new HashMap<>(resourceLimits);
    }
    public String toString() { return kingdomName + " founded in " + foundingYear; }
}

class MagicalStructure {
    private final String structureId;
    private final long constructionTimestamp;
    private final String structureName;
    private final String location;
    private int magicPower;
    private boolean isActive;
    private String currentMaintainer;

    static final int MIN_MAGIC_POWER = 0, MAX_MAGIC_POWER = 1000;
    public static final String MAGIC_SYSTEM_VERSION = "3.0";

    public MagicalStructure(String name, String location) {
        this(name, location, 100, true);
    }
    public MagicalStructure(String name, String location, int power) {
        this(name, location, power, true);
    }
    public MagicalStructure(String name, String location, int power, boolean active) {
        this.structureId = java.util.UUID.randomUUID().toString();
        this.constructionTimestamp = System.currentTimeMillis();
        this.structureName = name;
        this.location = location;
        setMagicPower(power);
        this.isActive = active;
    }

    public String getStructureName() { return structureName; }
    public String getLocation() { return location; }
    public int getMagicPower() { return magicPower; }
    public void setMagicPower(int power) {
        this.magicPower = Math.min(Math.max(power, MIN_MAGIC_POWER), MAX_MAGIC_POWER);
    }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    public String getCurrentMaintainer() { return currentMaintainer; }
    public void setCurrentMaintainer(String maintainer) { this.currentMaintainer = maintainer; }
    public String toString() {
        return structureName + " at " + location + " Power:" + magicPower + " Active:" + isActive;
    }
}

class WizardTower {
    private final int maxSpellCapacity;
    private java.util.List<String> knownSpells;
    private String currentWizard;
    private final MagicalStructure base;

    public WizardTower(String name, String location, int capacity) {
        this.base = new MagicalStructure(name, location);
        this.maxSpellCapacity = capacity;
        this.knownSpells = new java.util.ArrayList<>();
    }
    public String toString() {
        return "WizardTower " + base.toString() + " Spells:" + knownSpells;
    }
}

class EnchantedCastle {
    private final String castleType;
    private int defenseRating;
    private boolean hasDrawbridge;
    private final MagicalStructure base;

    public EnchantedCastle(String name, String location, String castleType) {
        this.base = new MagicalStructure(name, location, 300, true);
        this.castleType = castleType;
        this.defenseRating = 500;
        this.hasDrawbridge = true;
    }
    public String toString() {
        return "EnchantedCastle " + castleType + " " + base.toString();
    }
}

class MysticLibrary {
    private final java.util.Map<String, String> bookCollection;
    private int knowledgeLevel;
    private final MagicalStructure base;

    public MysticLibrary(String name, String location) {
        this.base = new MagicalStructure(name, location, 200, true);
        this.bookCollection = new java.util.HashMap<>();
        this.knowledgeLevel = 100;
    }
    public String toString() {
        return "MysticLibrary " + base.toString() + " Knowledge:" + knowledgeLevel;
    }
}

class DragonLair {
    private final String dragonType;
    private final long treasureValue;
    private int territorialRadius;
    private final MagicalStructure base;

    public DragonLair(String name, String location, String dragonType, long treasureValue) {
        this.base = new MagicalStructure(name, location, 800, true);
        this.dragonType = dragonType;
        this.treasureValue = treasureValue;
        this.territorialRadius = 50;
    }
    public String toString() {
        return "DragonLair of " + dragonType + " " + base.toString();
    }
}

class KingdomManager {
    private final java.util.List<Object> structures;
    private final KingdomConfig config;

    public KingdomManager(KingdomConfig config) {
        this.config = config;
        this.structures = new java.util.ArrayList<>();
    }
    public void addStructure(Object structure) { structures.add(structure); }
    public static boolean canStructuresInteract(Object s1, Object s2) {
        return s1.getClass().equals(s2.getClass());
    }
    public static String performMagicBattle(Object attacker, Object defender) {
        return attacker.getClass().getSimpleName() + " attacks " +
               defender.getClass().getSimpleName();
    }
    public static int calculateKingdomPower(Object[] structures) {
        return structures.length * 100;
    }
    private String determineStructureCategory(Object structure) {
        return structure.getClass().getSimpleName();
    }
}

public class KingdomSystem {
    public static void main(String[] args) {
        KingdomConfig config = KingdomConfig.createDefaultKingdom();
        KingdomManager manager = new KingdomManager(config);

        WizardTower tower = new WizardTower("Elder Tower", "North", 50);
        EnchantedCastle castle = new EnchantedCastle("Royal Castle", "Capital", "Royal");
        MysticLibrary library = new MysticLibrary("Ancient Library", "East");
        DragonLair lair = new DragonLair("Smaug's Lair", "Mountain", "Fire", 10000);

        manager.addStructure(tower);
        manager.addStructure(castle);
        manager.addStructure(library);
        manager.addStructure(lair);

        System.out.println(config);
        System.out.println(tower);
        System.out.println(castle);
        System.out.println(library);
        System.out.println(lair);
    }
}
