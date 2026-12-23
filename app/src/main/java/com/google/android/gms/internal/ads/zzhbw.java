package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhbw extends zzhby {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37795EcrQTnpuWeUzy() {
        return zzhca.f42081EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37796DjtfZs(InterfaceFutureC0647g3... interfaceFutureC0647g3Arr) {
        return new zzhbf(zzgwm.m37564hKqkFVOX(interfaceFutureC0647g3Arr), true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37797RSAaYb(Callable callable, Executor executor) {
        zzhcv zzhcvVar = new zzhcv(callable);
        executor.execute(zzhcvVar);
        return zzhcvVar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37798fZsNJMl(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzhbe zzhbeVar, Executor executor) {
        int i = zzhav.f42045EcrQTnpuWeU;
        zzhat zzhatVar = new zzhat(interfaceFutureC0647g3, zzhbeVar);
        interfaceFutureC0647g3.mo2251qkFVOXoB(zzhatVar, zzhcn.m37824RSAaYb(executor, zzhatVar));
        return zzhatVar;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static zzhbv m37799EcrQTnpuWeU(Iterable iterable) {
        return new zzhbv(true, zzgwm.m37556sNJMlCixm(iterable), null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37800lCixm(InterfaceFutureC0647g3 interfaceFutureC0647g3, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return interfaceFutureC0647g3.isDone() ? interfaceFutureC0647g3 : zzhcs.m37832jtfZsNJMlC(interfaceFutureC0647g3, j, timeUnit, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static Object m37801DjtfZsNJMl(Future future) {
        if (future.isDone()) {
            return zzhcx.m37837zyhKqkFVOX(future);
        }
        throw new IllegalStateException(zzgua.m37409RSAaYb("Future was expected to be done: %s", future));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static zzhbv m37802RSAaYbLdHgwGP(InterfaceFutureC0647g3... interfaceFutureC0647g3Arr) {
        return new zzhbv(true, zzgwm.m37564hKqkFVOX(interfaceFutureC0647g3Arr), null);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37803qkFVOXoB(Iterable iterable) {
        return new zzhbf(zzgwm.m37556sNJMlCixm(iterable), true);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static Object m37804ixm(Future future) {
        try {
            return zzhcx.m37837zyhKqkFVOX(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzhbm((Error) e.getCause());
            }
            throw new zzhcw(e.getCause());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37805ixm(Throwable th) {
        th.getClass();
        return new zzhbz(th);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37806puWeUzyhK(InterfaceFutureC0647g3 interfaceFutureC0647g3, Class cls, zzhbe zzhbeVar, Executor executor) {
        int i = zzhao.f42007Cixm;
        zzham zzhamVar = new zzham(interfaceFutureC0647g3, cls, zzhbeVar);
        interfaceFutureC0647g3.mo2251qkFVOXoB(zzhamVar, zzhcn.m37824RSAaYb(executor, zzhamVar));
        return zzhamVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37807zyhKqkFVOX(Object obj) {
        return obj == null ? zzhca.f42081EcrQTnpuWeUz : new zzhca(obj);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37808YbLdHgwGPDjtfZsN(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzgta zzgtaVar, Executor executor) {
        int i = zzhav.f42045EcrQTnpuWeU;
        zzhau zzhauVar = new zzhau(interfaceFutureC0647g3, zzgtaVar);
        interfaceFutureC0647g3.mo2251qkFVOXoB(zzhauVar, zzhcn.m37824RSAaYb(executor, zzhauVar));
        return zzhauVar;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static zzhbv m37809zyhKq(Iterable iterable) {
        return new zzhbv(false, zzgwm.m37556sNJMlCixm(iterable), null);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37810jtfZsNJMlC(zzhbd zzhbdVar, Executor executor) {
        zzhcv zzhcvVar = new zzhcv(zzhbdVar);
        executor.execute(zzhcvVar);
        return zzhcvVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37811qkFVOXoBRSAaY(InterfaceFutureC0647g3 interfaceFutureC0647g3, Class cls, zzgta zzgtaVar, Executor executor) {
        int i = zzhao.f42007Cixm;
        zzhan zzhanVar = new zzhan(interfaceFutureC0647g3, cls, zzgtaVar);
        interfaceFutureC0647g3.mo2251qkFVOXoB(zzhanVar, zzhcn.m37824RSAaYb(executor, zzhanVar));
        return zzhanVar;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m37812OXoBRSAaYbL(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzhbt zzhbtVar, Executor executor) {
        zzhbtVar.getClass();
        interfaceFutureC0647g3.mo2251qkFVOXoB(new zzhbu(interfaceFutureC0647g3, zzhbtVar), executor);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37813zyhKqkFVOX(InterfaceFutureC0647g3... interfaceFutureC0647g3Arr) {
        return new zzhbf(zzgwm.m37564hKqkFVOX(interfaceFutureC0647g3Arr), false);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37814oBRSAaY(Runnable runnable, Executor executor) {
        zzhcv zzhcvVarM37836jtfZsNJMlC = zzhcv.m37836jtfZsNJMlC(runnable, null);
        executor.execute(zzhcvVarM37836jtfZsNJMlC);
        return zzhcvVarM37836jtfZsNJMlC;
    }
}
