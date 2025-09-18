package de.goodzclan.gooDzAttack;

import commands.*;
import de.goodzclan.yourplugin.commands.TrashCommand;
import listener.*;
import me.loving11ish.clans.api.ClansLiteAPI;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static de.goodzclan.gooDzAttack.CreateHead.createHead;


public final class GooDzAttack extends JavaPlugin {

    private LuckPerms luckPerms;
    private static GooDzAttack instance;

    private ScoreboardManager scoreboardManager;
    private ClansLiteAPI clansLiteAPI = null;
    private static final Map<Integer, ShopItem> shopItems = new HashMap<>();
    private WarpManager warpManager;
    private final EventManager eventManager = new EventManager();
    private ToggleManager toggleManager;

    @Override
    public void onLoad() {
        instance = this;
    }


    @Override
    public void onEnable() {
        if (!Bukkit.getPluginManager().isPluginEnabled("ClansLite")) {
            getLogger().severe("ClansLite not found!");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        RegisteredServiceProvider<ClansLiteAPI> rsp = Bukkit.getServicesManager().getRegistration(ClansLiteAPI.class);
        if (rsp != null) {
            clansLiteAPI = rsp.getProvider();
        } else {
            getLogger().severe("ClansLiteAPI not found!");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }
        toggleManager = new ToggleManager();
        warpManager = new WarpManager(getDataFolder());
        NamespacedKey invisibleFrameKey = new NamespacedKey(this, "invisible_frame");
        LootPoolManager manager = new LootPoolManager();


        // Event-Listener registrieren
        Bukkit.getPluginManager().registerEvents(new Wither(), this);
        Bukkit.getPluginManager().registerEvents(new Warden(), this);

        Bukkit.getPluginManager().registerEvents(new Sleep(), this);
        Bukkit.getPluginManager().registerEvents(new PlayerKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new DragonKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new GuardianKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new HeadClickListener(), this);
        Bukkit.getPluginManager().registerEvents(new DiamondMineListener(), this);
        Bukkit.getPluginManager().registerEvents(new JoinLeaveListener(), this);
        Bukkit.getPluginManager().registerEvents(new ZombieKillListener(), this);
        Bukkit.getPluginManager().registerEvents(new EnderDragonLevitationListener(this), this);
         Bukkit.getPluginManager().registerEvents(new AnvilUse(), this);
        Bukkit.getPluginManager().registerEvents(new SummonListener(), this);
        Bukkit.getPluginManager().registerEvents(new NoExplosionDamageListener(), this);
        Bukkit.getPluginManager().registerEvents(new OreDropListener(), this);
      Bukkit.getPluginManager().registerEvents(new InvSeeListener(), this);
      Bukkit.getPluginManager().registerEvents(new ShopProtectionListener(), this);
      Bukkit.getPluginManager().registerEvents(new MobKillListener(), this);
      Bukkit.getPluginManager().registerEvents(new PVPProtection(), this);
      Bukkit.getPluginManager().registerEvents(new AdminShopListener(), this);
      Bukkit.getPluginManager().registerEvents(new ItemFramePlaceListener(), this);
      Bukkit.getPluginManager().registerEvents(new Ak47Listener(), this);
      Bukkit.getPluginManager().registerEvents(new LuckyBlockListener(manager), this);
      Bukkit.getPluginManager().registerEvents(new ToggleListener(toggleManager), this);
      Bukkit.getPluginManager().registerEvents(new MinecartListener(), this);

        getLogger().info("BossBarPlugin wurde aktiviert!");
        this.luckPerms = LuckPermsProvider.get();
        getLogger().info("GooDzAttack Plugin ist nun einsatzbereit!");

        scoreboardManager = new ScoreboardManager(this);

        // Spielerereignisse registrieren
        Bukkit.getPluginManager().registerEvents(scoreboardManager, this);

        // Scoreboard bei allen Spielern initialisieren
        Bukkit.getOnlinePlayers().forEach(scoreboardManager::setScoreboard);
        Bukkit.getServer().getCommandMap().register("goodzattack", new EnderChestCommand("ec"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new Troll.TrollCommand("troll"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new InvSeeCommand("invsee"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new OnlineHeadsCommand("onlineHeads"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new SummonCommand("boss"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new ShopCommand(this));
        Bukkit.getServer().getCommandMap().register("goodzattack", new ArmorSeeCommand("armorsee"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new WhitelistCommand("fastwl"));
    //    Bukkit.getServer().getCommandMap().register("goodzattack", new SitCommand("sit"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new SignCommand("sign"));
     //   Bukkit.getServer().getCommandMap().register("goodzattack", new VanishCommand("v"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new Teamchat("tc"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new AdminShopCommand("as"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new WarpCommand("warp", warpManager));
        Bukkit.getServer().getCommandMap().register("goodzattack", new EventCommand("event", eventManager));
        Bukkit.getServer().getCommandMap().register("goodzattack", new GameModeCommand("gm"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new ToggleCommand("toggle", toggleManager));
        Bukkit.getServer().getCommandMap().register("goodzattack", new MotdCommand("motd"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new CountdownCommand("countdown"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new ActionBarCommand("actionbar"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new TrashCommand("trash"));
        Bukkit.getServer().getCommandMap().register("goodzattack", new RtpCommand("rtp"));


        // Erstelle einen LootPool mit dem Namen "examplePool"
        manager.createLootPool("examplePool");

        // Füge Items mit Wahrscheinlichkeiten hinzu
        manager.addItemToPool("examplePool", new ItemStack(Material.DIAMOND), 10.0); // 10% Wahrscheinlichkeit
        manager.addItemToPool("examplePool", new ItemStack(Material.GOLD_INGOT), 1.0); // 20% Wahrscheinlichkeit
        manager.addItemToPool("examplePool", new ItemStack(Material.IRON_INGOT), 69.0);// 70% Wahrscheinlichkeit
       manager.addItemToPool("examplePool", createHead(), 20.0);


        addShopItem(10, Material.LIGHT, "§bLightblock", List.of("§7Preis: 20 Diamanten", "§eLinksklick um zu kaufen"), 20, 1, Material.DIAMOND);
        addShopItem(11, Material.GLOW_ITEM_FRAME, "§bUnsichtbarer Glow Item Frame", List.of("§7Preis: 15 Diamanten", "§eLinksklick um zu kaufen"), 15, 1, Material.DIAMOND);
        addShopItem(12, Material.ITEM_FRAME, "§bUnsichtbarer Itemframe", List.of("§7Preis: 10 Diamanten", "§eLinksklick um zu kaufen"), 10, 1, Material.DIAMOND);
        addShopItem(13, Material.ARMOR_STAND, "§6ArmorStand mit Händen", List.of("§7Preis: 10", "§eLinksklick um zu kaufen"), 10, 1, Material.DIAMOND);
     //   addShopItem(13, Material.PLAYER_HEAD, "§bLuck Charm", List.of("§7Preis: 10 Diamanten", "§eLinksklick um zu kaufen"), 10, 1, Material.NETHERITE_INGOT);
    }


    @Override
    public void onDisable() {
        eventManager.disableEvents();
        getLogger().info("GooDzAttack Plugin wurde deaktiviert!");
    }



    public LuckPerms getLuckPerms() {
        return luckPerms;
    }

    public static GooDzAttack getInstance() {
        return instance;
    }

    public ClansLiteAPI getClansLiteAPI() {
        return clansLiteAPI;
    }

    // Methode zum Hinzufügen eines Shop-Items
    public static void addShopItem(int slot, Material material, String displayName, List<String> lore, int price, int amount, Material pricetype) {
        shopItems.put(Integer.valueOf(slot), new ShopItem(material, displayName, lore, price, amount, pricetype));
    }


    public static Map<Integer, ShopItem> getShopItems() {
        return shopItems;
    }
}


