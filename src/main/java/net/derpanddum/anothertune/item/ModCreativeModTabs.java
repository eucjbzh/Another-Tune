package net.derpanddum.anothertune.item;

import net.derpanddum.anothertune.AnotherTune;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AnotherTune.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("tutorial_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.HUMAN.get()))
                    .title(Component.translatable("creativetab.tutorial_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.BAR_BRAWL_MUSIC_DISC.get());

                        pOutput.accept(ModItems.UNDEFEATABLE.get());
                        pOutput.accept(ModItems.BREAK_THROUGH_IT_ALL_MUSIC_DISC.get());
                        pOutput.accept(ModItems.FIND_YOUR_FLAME.get());
                        pOutput.accept(ModItems.IM_HERE_REVISITED.get());

                        pOutput.accept(ModItems.BIRDBRAIN_MUSIC_DISC.get());
                        pOutput.accept(ModItems.HUMAN.get());
                        pOutput.accept(ModItems.LEMON_MELON_COOKIE.get());
                        pOutput.accept(ModItems.MAGICAL_CURE_LOVESHOT.get());
                        pOutput.accept(ModItems.SOSORRY.get());
                        pOutput.accept(ModItems.TRIPLE_BAKA.get());

                        pOutput.accept(ModItems.BITE_ME_MUSIC_DISC.get());
                        pOutput.accept(ModItems.IT_HAS_TO_BE_THIS_WAY.get());
                        pOutput.accept(ModItems.ITS_PIZZA_TIME.get());
                        pOutput.accept(ModItems.ITS_TIME_TO_FIGHT_CRIME.get());
                        pOutput.accept(ModItems.ONLITTLECATFEET.get());
                        pOutput.accept(ModItems.LIVE_AND_LEARN.get());
                        pOutput.accept(ModItems.LIVE_AND_LEARN_TETO_MIX.get());
                        pOutput.accept(ModItems.MY_WAY.get());
                        pOutput.accept(ModItems.PENUMBRA_PHANTASM.get());
                        pOutput.accept(ModItems.TENEBRE_ROSSO_SANGUE.get());
                        pOutput.accept(ModItems.TRAVELERS.get());
                        pOutput.accept(ModItems.WAR.get());
                        pOutput.accept(ModItems.WAR_WITHOUT_REASON.get());
                        pOutput.accept(ModItems.ORDER.get());
                        pOutput.accept(ModItems.WINDOVERFLOWER.get());

                        // VOLUME 2

                        pOutput.accept(ModItems.PANOPTICON.get());
                        pOutput.accept(ModItems.ALLICANSEEISYOU.get());
                        pOutput.accept(ModItems.AMYSTERIOUSPHONECALL.get());
                        pOutput.accept(ModItems.SPOONFULLOFSPELL.get());

                        pOutput.accept(ModItems.RABBIT.get());
                        pOutput.accept(ModItems.SHUNRAN.get());

                        pOutput.accept(ModItems.HEAVENSBUG.get());
                        pOutput.accept(ModItems.LIVING_MILLENNIUM.get());
                        pOutput.accept(ModItems.APRICOT.get());
                        pOutput.accept(ModItems.KYUKURARIN.get());
                        pOutput.accept(ModItems.HEATABNORMAL.get());
                        pOutput.accept(ModItems.WRITEOVERME.get());

                        pOutput.accept(ModItems.LAGTRAIN.get());
                        pOutput.accept(ModItems.LOSTUMBRELLA.get());

                        pOutput.accept(ModItems.MIRARERUMIRROR.get());
                        pOutput.accept(ModItems.REDLANDMARKER.get());
                        pOutput.accept(ModItems.OTSUKARE.get());
                        pOutput.accept(ModItems.THECRUELANGELSTHESIS.get());

                        pOutput.accept(ModItems.TEMSHOP.get());
                        pOutput.accept(ModItems.EGGMAN.get());
                        pOutput.accept(ModItems.MOONOVERTHECASTLE.get());
                        pOutput.accept(ModItems.PLANETARYGO.get());
                        pOutput.accept(ModItems.HELLOMARINA.get());
                        pOutput.accept(ModItems.VERSUS.get());
                        pOutput.accept(ModItems.DUEL.get());
                        pOutput.accept(ModItems.DIVINEINTERVENTION.get());
                        pOutput.accept(ModItems.THEDEATHOFGODSWILL.get());
                        pOutput.accept(ModItems.GUSTYGARDENGALAXY.get());
                        pOutput.accept(ModItems.THEWORLDLOOKSWHITE.get());
                        pOutput.accept(ModItems.THEWORLDLOOKSRED.get());
                        pOutput.accept(ModItems.BULLOFHELL.get());
                        pOutput.accept(ModItems.DOROBOTSDREAMOFETERNALSLEEP.get());
                        pOutput.accept(ModItems.HEARTHESIRENSONGCALLOFDEATH.get());
                        pOutput.accept(ModItems.SUFFERINGLEAVESSUFFERINGLEAVES.get());
                        pOutput.accept(ModItems.DANSEMACABRE.get());
                        pOutput.accept(ModItems.WARWITHOUTREASONHESPERUSCOVER.get());
                        pOutput.accept(ModItems.FRAUDBASE.get());
                        pOutput.accept(ModItems.INABSENTIALOGOS.get());
                        pOutput.accept(ModItems.SPIRALOUT.get());
                        pOutput.accept(ModItems.NEVERODDOREVEN.get());
                        pOutput.accept(ModItems.NODEVILLIVEDON.get());
                        pOutput.accept(ModItems.MIRRORRIM.get());
                        pOutput.accept(ModItems.THEBREAK.get());
                        pOutput.accept(ModItems.THESHATTERINGCIRCLE.get());
                        pOutput.accept(ModItems.EVENTHORIZON.get());
                        pOutput.accept(ModItems.THEFALL.get());
                        pOutput.accept(ModItems.ALTARSOFAPOSTASY.get());
                        pOutput.accept(ModItems.NI4NI.get());

                        pOutput.accept(ModItems.MOSIMOSI.get());
                        pOutput.accept(ModItems.SUNSETOFSEVENSUNS.get());
                        pOutput.accept(ModItems.DOUBLEDGASTERSTHEME.get());
                        pOutput.accept(ModItems.BOOMBOOMBOOMBOOM.get());
                        pOutput.accept(ModItems.RUNNINGSKY.get());
                        pOutput.accept(ModItems.TVTIME.get());
                        pOutput.accept(ModItems.FLOWERMAN.get());
                        pOutput.accept(ModItems.BLACKKNIFE.get());
                        pOutput.accept(ModItems.FALLENANGEL.get());
                        pOutput.accept(ModItems.STORYOFAWARRIOR.get());
                        pOutput.accept(ModItems.PURPLECOINSGREENMIX.get());
                        pOutput.accept(ModItems.THECYBERGRIND.get());
                        pOutput.accept(ModItems.BLOODSHEDSANCTUARY.get());
                        pOutput.accept(ModItems.RUNNINGINTHENINTIES.get());
                        pOutput.accept(ModItems.DEJAVU.get());
                        pOutput.accept(ModItems.CHANGES.get());
                        pOutput.accept(ModItems.WHENTHESUNGOESDOWN.get());
                        pOutput.accept(ModItems.HEARTBEAT.get());
                        pOutput.accept(ModItems.SPACEBOY.get());
                        pOutput.accept(ModItems.KILLINGMYLOVE.get());
                        pOutput.accept(ModItems.LIKEATHUNDER.get());
                        pOutput.accept(ModItems.LOVEISINDANGER.get());
                        pOutput.accept(ModItems.SINGASONGABOUTHOPESANDDREAMS.get());
                        pOutput.accept(ModItems.TWINSOULSCHANGETHEWORLD.get());
                        pOutput.accept(ModItems.SBURBANJUNGLE.get());
                        pOutput.accept(ModItems.ROCKINGWITHKEITH.get());
                        pOutput.accept(ModItems.CUTIEMEWMEWMAGIC.get());
                        pOutput.accept(ModItems.CUTIEGREENGREENMAGIC.get());
                        pOutput.accept(ModItems.SPACEISCOOL.get());
                        pOutput.accept(ModItems.VESSELACHARASONG.get());
                        pOutput.accept(ModItems.WORNOUTTAPESTALLYHOVERSION.get());
                        pOutput.accept(ModItems.BOWSETTE.get());
                        pOutput.accept(ModItems.JOURNYTOTHEONE.get());
                        pOutput.accept(ModItems.BOOGIEBACK.get());
                        pOutput.accept(ModItems.BELIEVE.get());
                        pOutput.accept(ModItems.BACKU.get());
                        pOutput.accept(ModItems.AFTERTHERAIN.get());
                        pOutput.accept(ModItems.MYFAVORITEWINGS.get());
                        pOutput.accept(ModItems.MIRAGE.get());
                        pOutput.accept(ModItems.LIKEABIRD.get());
                        pOutput.accept(ModItems.LIBERTY.get());
                        pOutput.accept(ModItems.DREAMWORLD.get());
                        pOutput.accept(ModItems.PIANOLOGIC.get());
                        pOutput.accept(ModItems.CHORDS.get());
                        pOutput.accept(ModItems.LOTUSINDAM.get());
                        pOutput.accept(ModItems.EXPONENTIALTIMELINE.get());
                        pOutput.accept(ModItems.LETMESEEYOURMIND.get());
                        pOutput.accept(ModItems.BADPIGGIES.get());















                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
