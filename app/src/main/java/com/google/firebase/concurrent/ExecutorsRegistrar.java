package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.dev47apps.obsdroidcam.BRSAaYb;
import com.dev47apps.obsdroidcam.C0711he;
import com.dev47apps.obsdroidcam.C1094q2;
import com.dev47apps.obsdroidcam.C2379GPDjtfZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC0364Yd;
import com.dev47apps.obsdroidcam.InterfaceC1349vo;
import com.dev47apps.obsdroidcam.InterfaceC1718gwGPDjtf;
import com.dev47apps.obsdroidcam.InterfaceC1807xm;
import com.dev47apps.obsdroidcam.InterfaceC2328lCixm;
import com.dev47apps.obsdroidcam.K2;
import com.dev47apps.obsdroidcam.ScheduledExecutorServiceC2596gwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.ThreadFactoryC2345gwGPDjtfZsNJMl;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C1094q2 f49749zyhKqkFVOX = new C1094q2(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ၜªᰙº㭥Eᡠc㤥rᬘîㄻQ㗠øዣTᲯnいÌᑹp㞃uẈW㯆õⴁeᦚUᐣÈ
        @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
        public final Object get() {
            return ExecutorsRegistrar.m46615qkFVOXoB(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m46619YbLdHgwGPDjtfZsN("Firebase Background", 10, ExecutorsRegistrar.m46614lCixm())));
        }
    });

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C1094q2 f49746EcrQTnpuWeUzy = new C1094q2(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ᱏgᑡw㗢á㤵GパPᬕDℾjᚖÇ㖚tᐽâᔍÛᦋfᶜÁ㒢à㘲Z㢤è㗌Ù㛈sὤN㩁JⱁÀ㣳ð㙼M㾵é㽥úᨥlᝆþ㺅ù㫒òትÿ㕻Cᨨµ
        @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
        public final Object get() {
            return ExecutorsRegistrar.m46615qkFVOXoB(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m46619YbLdHgwGPDjtfZsN("Firebase Lite", 0, ExecutorsRegistrar.m46611DjtfZs())));
        }
    });

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final C1094q2 f49748ixm = new C1094q2(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ㇿþᦌù㢪òᏛÿΰCጕµᕡñ㴥åᱴiᢊxṸmᡴË㷻ë㿉ሥṼᄉᶭⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ
        @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
        public final Object get() {
            return ExecutorsRegistrar.m46615qkFVOXoB(Executors.newCachedThreadPool(ExecutorsRegistrar.m46613fZsNJMl("Firebase Blocking", 11)));
        }
    });

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final C1094q2 f49747RSAaYb = new C1094q2(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.㫥ê㩔ãᓰæᐔYብÐ㾾b㓸Ó㔊Lᢟd㢏H㲤ìᵶg㴉w㾗áᅠGᕄP
        @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m46613fZsNJMl("Firebase Scheduler", 0));
        }
    });

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static StrictMode.ThreadPolicy m46611DjtfZs() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static ThreadFactory m46613fZsNJMl(String str, int i) {
        return new ThreadFactoryC2345gwGPDjtfZsNJMl(str, i, null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static StrictMode.ThreadPolicy m46614lCixm() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static ScheduledExecutorService m46615qkFVOXoB(ExecutorService executorService) {
        return new ScheduledExecutorServiceC2596gwGPDjtfZsNJMl(executorService, (ScheduledExecutorService) f49747RSAaYb.get());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ ScheduledExecutorService m46618zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
        return (ScheduledExecutorService) f49746EcrQTnpuWeUzy.get();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static ThreadFactory m46619YbLdHgwGPDjtfZsN(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC2345gwGPDjtfZsNJMl(str, i, threadPolicy);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static /* synthetic */ ScheduledExecutorService m46621qkFVOXoBRSAaY(InterfaceC1807xm interfaceC1807xm) {
        return (ScheduledExecutorService) f49749zyhKqkFVOX.get();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ ScheduledExecutorService m46622oBRSAaY(InterfaceC1807xm interfaceC1807xm) {
        return (ScheduledExecutorService) f49748ixm.get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C2379GPDjtfZsNJMlC.m25675RSAaYb(C0711he.m20424zyhKqkFVOX(InterfaceC1718gwGPDjtf.class, ScheduledExecutorService.class), C0711he.m20424zyhKqkFVOX(InterfaceC1718gwGPDjtf.class, ExecutorService.class), C0711he.m20424zyhKqkFVOX(InterfaceC1718gwGPDjtf.class, Executor.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.㑂îᄵQㄟøፘT㪜n㜚ÌⰗp㙢u㾡Wᝥõ㛭e㦘U㬸È㮺É㧸Ú㛾zᐓûዩy㥿Å㳂Ã
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return ExecutorsRegistrar.m46621qkFVOXoBRSAaY(interfaceC1807xm);
            }
        }).m25694ixm(), C2379GPDjtfZsNJMlC.m25675RSAaYb(C0711he.m20424zyhKqkFVOX(BRSAaYb.class, ScheduledExecutorService.class), C0711he.m20424zyhKqkFVOX(BRSAaYb.class, ExecutorService.class), C0711he.m20424zyhKqkFVOX(BRSAaYb.class, Executor.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.㲆îᆻQᵍøⳀTṴnḐÌ㵔p㹻uᣠWᗌõ㝯eងU㮸ÈṨÉ㥚Ú㠖z
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return ExecutorsRegistrar.m46622oBRSAaY(interfaceC1807xm);
            }
        }).m25694ixm(), C2379GPDjtfZsNJMlC.m25675RSAaYb(C0711he.m20424zyhKqkFVOX(K2.class, ScheduledExecutorService.class), C0711he.m20424zyhKqkFVOX(K2.class, ExecutorService.class), C0711he.m20424zyhKqkFVOX(K2.class, Executor.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.ᛵP㑗D㫃j㠣Ç㾩tጌâ㖙Ûᆯf㴃Áᑖà㮣ZⰾèᨻÙ㦝sᴥNᑫJⴍÀ
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return ExecutorsRegistrar.m46618zyhKqkFVOX(interfaceC1807xm);
            }
        }).m25694ixm(), C2379GPDjtfZsNJMlC.m25677ixm(C0711he.m20424zyhKqkFVOX(InterfaceC1349vo.class, Executor.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.㼊gᮕwᐇáᴯG㻛PᨣDᔨj㻍Ç㟶tᖆâ㽔ÛᨱfᄆÁルà㮕Z㔋èᱏÙᑡs㗢N㤵JパÀᬕð
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return EnumC1304uo.INSTANCE;
            }
        }).m25694ixm());
    }
}
