package net.derpanddum.anothertune.sound;

import net.derpanddum.anothertune.AnotherTune;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, AnotherTune.MOD_ID);

    //VOLUME 1

    public static final RegistryObject<SoundEvent> BAR_BRAWL = registerSoundEvents("bar_brawl");
    public static final RegistryObject<SoundEvent> BIRDBRAIN = registerSoundEvents("birdbrain");
    public static final RegistryObject<SoundEvent> BITE_ME = registerSoundEvents("biteme");
    public static final RegistryObject<SoundEvent> BREAKTHROUGH = registerSoundEvents("breakthroughitall");
    public static final RegistryObject<SoundEvent> FINDYOURFLAME = registerSoundEvents("findyourflame");
    public static final RegistryObject<SoundEvent> HUMAN = registerSoundEvents("human");
    public static final RegistryObject<SoundEvent> IMHEREREVISITED = registerSoundEvents("imhererevisited");
    public static final RegistryObject<SoundEvent> ITHASTOBE = registerSoundEvents("ithastobethisway");
    public static final RegistryObject<SoundEvent> PIZZATIME = registerSoundEvents("itspizzatime");
    public static final RegistryObject<SoundEvent> FIGHTCRIME = registerSoundEvents("itstimetofightcrime");
    public static final RegistryObject<SoundEvent> LEMONMELONCOOKIE = registerSoundEvents("lemonmeloncookie");
    public static final RegistryObject<SoundEvent> LIVEANDLEARN = registerSoundEvents("liveandlearn");
    public static final RegistryObject<SoundEvent> LIVEANDLEARNTETO = registerSoundEvents("liveandlearntetomix");
    public static final RegistryObject<SoundEvent> LOVESHOT = registerSoundEvents("magicalcureloveshot");
    public static final RegistryObject<SoundEvent> MYWAY = registerSoundEvents("myway");
    public static final RegistryObject<SoundEvent> ORDER = registerSoundEvents("order");
    public static final RegistryObject<SoundEvent> PENUMBRAPHANTASM = registerSoundEvents("penumbraphantasm");
    public static final RegistryObject<SoundEvent> SOSORRY = registerSoundEvents("sosorry");
    public static final RegistryObject<SoundEvent> TENEBREROSSO = registerSoundEvents("tenebrerossosangue");
    public static final RegistryObject<SoundEvent> TRAVELERS = registerSoundEvents("travelers");
    public static final RegistryObject<SoundEvent> TRIPLEBAKA = registerSoundEvents("triplebaka");
    public static final RegistryObject<SoundEvent> UNDEFEATABLE = registerSoundEvents("undefeatable");
    public static final RegistryObject<SoundEvent> WAR = registerSoundEvents("war");
    public static final RegistryObject<SoundEvent> WARWITHOUTREASON = registerSoundEvents("warwithoutreason");
    public static final RegistryObject<SoundEvent> WINDOVERFLOWER = registerSoundEvents("windovertheflower");

    //VOLUME 2

    public static final RegistryObject<SoundEvent> ALLICANSEEISYOU = registerSoundEvents("allicanseeisyou");
    public static final RegistryObject<SoundEvent> AMYSTERIOUSPHONECALL = registerSoundEvents("amysteriousphonecall");
    public static final RegistryObject<SoundEvent> APRICOT = registerSoundEvents("apricot");
    public static final RegistryObject<SoundEvent> ASPOONFULOFSPELL = registerSoundEvents("aspoonfulofspell");
    public static final RegistryObject<SoundEvent> HEATABNORMAL = registerSoundEvents("heatabnormal");
    public static final RegistryObject<SoundEvent> HEAVENSBUG = registerSoundEvents("heavensbug");
    public static final RegistryObject<SoundEvent> KYUKURARIN = registerSoundEvents("kyukurarin");
    public static final RegistryObject<SoundEvent> LAGTRAIN = registerSoundEvents("lagtrain");
    public static final RegistryObject<SoundEvent> LIVINGMILLENNIUM = registerSoundEvents("livingmillennium");
    public static final RegistryObject<SoundEvent> LOSTUMBRELLA = registerSoundEvents("lostumbrella");
    public static final RegistryObject<SoundEvent> MIRARERUMIRROR = registerSoundEvents("mirarerumirror");
    public static final RegistryObject<SoundEvent> OTSUKARESUMMER = registerSoundEvents("otsukaresummer");
    public static final RegistryObject<SoundEvent> PANOPTICON = registerSoundEvents("panopticon");
    public static final RegistryObject<SoundEvent> RABBIT = registerSoundEvents("rabbit");
    public static final RegistryObject<SoundEvent> REDLANDMARKER = registerSoundEvents("redlandmarker");
    public static final RegistryObject<SoundEvent> SHUNRAN = registerSoundEvents("shunran");
    public static final RegistryObject<SoundEvent> THECRUELANGELSTHESIS = registerSoundEvents("thecruelangelsthesis");
    public static final RegistryObject<SoundEvent> WRITEOVERME = registerSoundEvents("writeoverme");

    public static final RegistryObject<SoundEvent> ONLITTLECATFEET = registerSoundEvents("onlittlecatfeet");
    public static final RegistryObject<SoundEvent> TEMSHOP = registerSoundEvents("tem_shop");
    public static final RegistryObject<SoundEvent> EGGMAN = registerSoundEvents("eggman");
    public static final RegistryObject<SoundEvent> MOONOVERTHECASTLE = registerSoundEvents("moonoverthecastle");
    public static final RegistryObject<SoundEvent> PLANETARYGO = registerSoundEvents("planetarygo");
    public static final RegistryObject<SoundEvent> HELLOMARINA = registerSoundEvents("hellomarina");
    public static final RegistryObject<SoundEvent> VERSUS = registerSoundEvents("versus");
    public static final RegistryObject<SoundEvent> DUEL = registerSoundEvents("duel");
    public static final RegistryObject<SoundEvent> DIVINEINTERVENTION = registerSoundEvents("divineintervention");
    public static final RegistryObject<SoundEvent> THEDEATHOFGODSWILL = registerSoundEvents("thedeathofgodswill");
    public static final RegistryObject<SoundEvent> GUSTYGARDENGALAXY = registerSoundEvents("gustygardengalaxy");
    public static final RegistryObject<SoundEvent> THEWORLDLOOKSWHITE = registerSoundEvents("theworldlookswhite");
    public static final RegistryObject<SoundEvent> THEWORLDLOOKSRED = registerSoundEvents("theworldlooksred");
    public static final RegistryObject<SoundEvent> BULLOFHELL = registerSoundEvents("bullofhell");
    public static final RegistryObject<SoundEvent> DOROBOTSDREAMOFETERNALSLEEP = registerSoundEvents("dorobotsdreamofeternalsleep");
    public static final RegistryObject<SoundEvent> HEARTHESIRENSONGCALLOFDEATH = registerSoundEvents("hearthesirensongcallofdeath");
    public static final RegistryObject<SoundEvent> SUFFERINGLEAVESSUFFERINGLEAVES = registerSoundEvents("sufferingleavessufferingleaves");
    public static final RegistryObject<SoundEvent> DANSEMACABRE = registerSoundEvents("dansemacabre");
    public static final RegistryObject<SoundEvent> WARWITHOUTREASONHESPERUSCOVER = registerSoundEvents("warwithoutreasonhesperuscover");
    public static final RegistryObject<SoundEvent> INABSENTIALOGOS = registerSoundEvents("inabsentialogos");
    public static final RegistryObject<SoundEvent> SPIRALOUT = registerSoundEvents("spiralout");
    public static final RegistryObject<SoundEvent> NEVERODDOREVEN = registerSoundEvents("neveroddoreven");
    public static final RegistryObject<SoundEvent> NODEVILLIVEDON = registerSoundEvents("nodevillivedon");
    public static final RegistryObject<SoundEvent> MIRRORRIM = registerSoundEvents("mirrorrim");
    public static final RegistryObject<SoundEvent> THEBREAK = registerSoundEvents("thebreak");
    public static final RegistryObject<SoundEvent> THESHATTERINGCIRCLE = registerSoundEvents("theshatteringcircle");
    public static final RegistryObject<SoundEvent> EVENTHORIZON = registerSoundEvents("eventhorizon");
    public static final RegistryObject<SoundEvent> THEFALL = registerSoundEvents("thefall");
    public static final RegistryObject<SoundEvent> ALTARSOFAPOSTASY = registerSoundEvents("altarsofapostasy");
    public static final RegistryObject<SoundEvent> NI4NI = registerSoundEvents("ni4ni");
    public static final RegistryObject<SoundEvent> MOSIMOSI = registerSoundEvents("mosimosi");
    public static final RegistryObject<SoundEvent> SUNSETOFSEVENSUNS = registerSoundEvents("sunsetofsevensuns");
    public static final RegistryObject<SoundEvent> DOUBLEDGASTERSTHEME = registerSoundEvents("doubledgasterstheme");
    public static final RegistryObject<SoundEvent> BOOMBOOMBOOMBOOM = registerSoundEvents("boomboomboomboom");
    public static final RegistryObject<SoundEvent> RUNNINGSKY = registerSoundEvents("runningsky");
    public static final RegistryObject<SoundEvent> TVTIME = registerSoundEvents("tvtime");
    public static final RegistryObject<SoundEvent> FLOWERMAN = registerSoundEvents("flowerman");
    public static final RegistryObject<SoundEvent> BLACKKNIFE = registerSoundEvents("blackknife");
    public static final RegistryObject<SoundEvent> FALLENANGEL = registerSoundEvents("fallenangel");
    public static final RegistryObject<SoundEvent> STORYOFAWARRIOR = registerSoundEvents("storyofawarrior");
    public static final RegistryObject<SoundEvent> PURPLECOINSGREENMIX = registerSoundEvents("purplecoinsgreenmix");
    public static final RegistryObject<SoundEvent> THECYBERGRIND = registerSoundEvents("thecybergrind");
    public static final RegistryObject<SoundEvent> BLOODSHEDSANCTUARY = registerSoundEvents("bloodshedsanctuary");
    public static final RegistryObject<SoundEvent> RUNNINGINTHENINTIES = registerSoundEvents("runningintheninties");
    public static final RegistryObject<SoundEvent> DEJAVU = registerSoundEvents("dejavu");
    public static final RegistryObject<SoundEvent> CHANGES = registerSoundEvents("changes");
    public static final RegistryObject<SoundEvent> WHENTHESUNGOESDOWN = registerSoundEvents("whenthesungoesdown");
    public static final RegistryObject<SoundEvent> HEARTBEAT = registerSoundEvents("heartbeat");
    public static final RegistryObject<SoundEvent> SPACEBOY = registerSoundEvents("spaceboy");
    public static final RegistryObject<SoundEvent> KILLINGMYLOVE = registerSoundEvents("killingmylove");
    public static final RegistryObject<SoundEvent> LIKEATHUNDER = registerSoundEvents("likeathunder");
    public static final RegistryObject<SoundEvent> LOVEISINDANGER = registerSoundEvents("loveisindanger");
    public static final RegistryObject<SoundEvent> SINGASONGABOUTHOPESANDDREAMS = registerSoundEvents("singasongabouthopesanddreams");
    public static final RegistryObject<SoundEvent> TWINSOULSCHANGETHEWORLD = registerSoundEvents("twinsoulschangetheworld");
    public static final RegistryObject<SoundEvent> SBURBANJUNGLE = registerSoundEvents("sburbanjungle");
    public static final RegistryObject<SoundEvent> ROCKINGWITHKEITH = registerSoundEvents("rockingwithkeith");
    public static final RegistryObject<SoundEvent> CUTIEMEWMEWMAGIC = registerSoundEvents("cutiemewmewmagic");
    public static final RegistryObject<SoundEvent> CUTIEGREENGREENMAGIC = registerSoundEvents("cutiegreengreenmagic");
    public static final RegistryObject<SoundEvent> SPACEISCOOL = registerSoundEvents("spaceiscool");
    public static final RegistryObject<SoundEvent> VESSELACHARASONG = registerSoundEvents("vesselacharasong");
    public static final RegistryObject<SoundEvent> WORNOUTTAPESTALLYHOVERSION = registerSoundEvents("wornouttapestallyhoversion");
    public static final RegistryObject<SoundEvent> BOWSETTE = registerSoundEvents("bowsette");
    public static final RegistryObject<SoundEvent> JOURNYTOTHEONE = registerSoundEvents("journytotheone");
    public static final RegistryObject<SoundEvent> BOOGIEBACK = registerSoundEvents("boogieback");
    public static final RegistryObject<SoundEvent> BELIEVE = registerSoundEvents("believe");
    public static final RegistryObject<SoundEvent> BACKU = registerSoundEvents("backu");
    public static final RegistryObject<SoundEvent> AFTERTHERAIN = registerSoundEvents("aftertherain");
    public static final RegistryObject<SoundEvent> MYFAVORITEWINGS = registerSoundEvents("myfavoritewings");
    public static final RegistryObject<SoundEvent> MIRAGE = registerSoundEvents("mirage");
    public static final RegistryObject<SoundEvent> LIKEABIRD = registerSoundEvents("likeabird");
    public static final RegistryObject<SoundEvent> LIBERTY = registerSoundEvents("liberty");
    public static final RegistryObject<SoundEvent> DREAMWORLD = registerSoundEvents("dreamworld");
    public static final RegistryObject<SoundEvent> PIANOLOGIC = registerSoundEvents("pianologic");
    public static final RegistryObject<SoundEvent> CHORDS = registerSoundEvents("chords");
    public static final RegistryObject<SoundEvent> LOTUSINDAM = registerSoundEvents("lotusindam");
    public static final RegistryObject<SoundEvent> EXPONENTIALTIMELINE = registerSoundEvents("exponentialtimeline");
    public static final RegistryObject<SoundEvent> LETMESEEYOURMIND = registerSoundEvents("letmeseeyourmind");
    public static final RegistryObject<SoundEvent> BADPIGGIES = registerSoundEvents("badpiggies");
















    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AnotherTune.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
