package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgma implements zzglb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgox f41331EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean f41332DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ExecutorService f41333RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final long f41334fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long f41335lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public zzglz f41336qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgoe f41337ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f41338puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgfs f41339zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f41340YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgqh f41341jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Object f41342qkFVOXoBRSAaY = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgpc f41343oBRSAaY;

    public zzgma(zzgfs zzgfsVar, zzinj zzinjVar, zzgox zzgoxVar, zzgoe zzgoeVar, zzgpc zzgpcVar, zzgqh zzgqhVar, zzgdf zzgdfVar, ExecutorService executorService) {
        this.f41339zyhKqkFVOX = zzgfsVar;
        this.f41331EcrQTnpuWeUzy = zzgoxVar;
        this.f41337ixm = zzgoeVar;
        this.f41333RSAaYb = executorService;
        this.f41343oBRSAaY = zzgpcVar;
        this.f41341jtfZsNJMlC = zzgqhVar;
        this.f41338puWeUzyhK = zzgdfVar.m36830fZsNJMlCixm();
        this.f41335lCixm = zzgdfVar.m36834LdHgwGPDj();
        this.f41334fZsNJMl = zzgdfVar.m36854bLdHgwGPDjtfZs();
        this.f41340YbLdHgwGPDjtfZsN = zzgdfVar.m36846xm();
        this.f41332DjtfZs = zzgdfVar.m36847qkFVOXoB();
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo37087EcrQTnpuWeUzy() {
        if (this.f41332DjtfZs) {
            return m37111DjtfZsNJMl();
        }
        zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(this.f41337ixm.mo37137EcrQTnpuWeUzy());
        ExecutorService executorService = this.f41333RSAaYb;
        return (zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37798fZsNJMl((zzhbo) zzhbw.m37811qkFVOXoBRSAaY(zzhboVarM37791LdHgwGPDjtfZsNJM, Throwable.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzgly
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, executorService), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzglo
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f41295zyhKqkFVOX.m37109lCixm((zzgfq) obj);
            }
        }, executorService), Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzglp
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f41296zyhKqkFVOX.m37107fZsNJMl((Throwable) obj);
            }
        }, zzhcn.m37826zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ String m37106DjtfZs(final Context context, String str, final View view, final Activity activity) {
        final HashMap map = new HashMap();
        final String str2 = null;
        this.f41341jtfZsNJMlC.m37256jtfZsNJMlC(20106, new Runnable(map, context, view, activity, str2) { // from class: com.google.android.gms.internal.ads.zzglw

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final /* synthetic */ Context f41312VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public final /* synthetic */ View f41313RSAaY;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ Map f41314EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
            public final /* synthetic */ Activity f41315LdHgwGPDjtfZsNJM;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41316hKqkFVOX.m37119zyhKqkFVOX(this.f41314EcrQTnpuWeUz, this.f41312VOXoBRSAa, this.f41313RSAaY, this.f41315LdHgwGPDjtfZsNJM, null);
            }
        });
        String strM37110lCixm = m37110lCixm(map);
        map.clear();
        return strM37110lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final InterfaceFutureC0647g3 mo37088RSAaYb(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzhbw.m37797RSAaYb(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzglr

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final /* synthetic */ Context f41299EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final /* synthetic */ Activity f41300RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final /* synthetic */ View f41301ixm;

            {
                this.f41301ixm = view;
                this.f41300RSAaYb = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f41302zyhKqkFVOX.m37106DjtfZs(this.f41299EcrQTnpuWeUzy, null, this.f41301ixm, this.f41300RSAaYb);
            }
        }, this.f41333RSAaYb);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m37107fZsNJMl(Throwable th) {
        return this.f41340YbLdHgwGPDjtfZsN ? m37111DjtfZsNJMl() : zzhbw.m37805ixm(th);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m37108EcrQTnpuWeU(Map map, Context context) {
        map.putAll(this.f41343oBRSAaY.m37208EcrQTnpuWeUzy());
        m37115puWeUzyhK(map);
        map.put("f", "q");
        map.put("ctx", context);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m37109lCixm(zzgfq zzgfqVar) {
        if (zzgfqVar != null) {
            this.f41339zyhKqkFVOX.mo36939RSAaYb(zzgfqVar.m36965RSAaYbLdHg());
        }
        if (this.f41331EcrQTnpuWeUzy.mo37186EcrQTnpuWeUzy(zzgfqVar)) {
            return zzhbw.m37808YbLdHgwGPDjtfZsN(this.f41337ixm.mo37170ixm(), new zzgta() { // from class: com.google.android.gms.internal.ads.zzglt
                @Override // com.google.android.gms.internal.ads.zzgta
                public final /* synthetic */ Object apply(Object obj) {
                    this.f41307zyhKqkFVOX.m37117zyhKq((byte[]) obj);
                    return null;
                }
            }, zzhcn.m37826zyhKqkFVOX());
        }
        this.f41341jtfZsNJMlC.m37252EcrQTnpuWeUzy(20103);
        throw new zzglc(1);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final String m37110lCixm(Map map) {
        String strM37103EcrQTnpuWeUzy;
        zzgqh zzgqhVar = this.f41341jtfZsNJMlC;
        zzgqf zzgqfVarM37255zyhKqkFVOX = zzgqhVar.m37255zyhKqkFVOX(20110);
        try {
            zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
            synchronized (this.f41342qkFVOXoBRSAaY) {
                try {
                    zzglz zzglzVar = this.f41336qkFVOXoB;
                    if (zzglzVar == null) {
                        zzgqhVar.m37252EcrQTnpuWeUzy(20109);
                        strM37103EcrQTnpuWeUzy = "";
                    } else {
                        strM37103EcrQTnpuWeUzy = zzglzVar.m37103EcrQTnpuWeUzy(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            return strM37103EcrQTnpuWeUzy;
        } catch (Throwable th2) {
            try {
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(th2);
                throw th2;
            } catch (Throwable th3) {
                zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m37111DjtfZsNJMl() {
        return zzhbw.m37808YbLdHgwGPDjtfZsN(this.f41337ixm.mo37169RSAaYb(), new zzgta() { // from class: com.google.android.gms.internal.ads.zzglu
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                this.f41308zyhKqkFVOX.m37112RSAaYbLdHgwGP((byte[]) obj);
                return null;
            }
        }, zzhcn.m37826zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ Void m37112RSAaYbLdHgwGP(byte[] bArr) {
        m37114ixm(zzgmd.m37121ixm(), bArr, true);
        return null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ String m37113qkFVOXoB(final Context context, final String str, final View view, Activity activity) {
        final HashMap map = new HashMap();
        final Activity activity2 = null;
        this.f41341jtfZsNJMlC.m37256jtfZsNJMlC(20106, new Runnable(map, context, view, activity2, str) { // from class: com.google.android.gms.internal.ads.zzglx

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final /* synthetic */ Context f41317VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public final /* synthetic */ View f41318RSAaY;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ Map f41319EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
            public final /* synthetic */ String f41320LdHgwGPDjtfZsNJM;

            {
                this.f41320LdHgwGPDjtfZsNJM = str;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41321hKqkFVOX.m37118OXoBRSAaYbL(this.f41319EcrQTnpuWeUz, this.f41317VOXoBRSAa, this.f41318RSAaY, null, this.f41320LdHgwGPDjtfZsNJM);
            }
        });
        String strM37110lCixm = m37110lCixm(map);
        map.clear();
        return strM37110lCixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m37114ixm(zzaux zzauxVar, byte[] bArr, boolean z) {
        zzgqf zzgqfVarM37255zyhKqkFVOX = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20102);
        try {
            try {
                zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
                synchronized (this.f41342qkFVOXoBRSAaY) {
                    this.f41336qkFVOXoB = zzglz.m37102zyhKqkFVOX(zzauxVar, bArr, z);
                }
                zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            } catch (zzauv e) {
                e = e;
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                throw new zzglc(2, e);
            } catch (zzauz e2) {
                e = e2;
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                throw new zzglc(2, e);
            } catch (Throwable th) {
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(th);
                throw th;
            }
        } catch (Throwable th2) {
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final InterfaceFutureC0647g3 mo37089ixm(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzhbw.m37797RSAaYb(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgls

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final /* synthetic */ Context f41303EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final /* synthetic */ View f41304RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final /* synthetic */ String f41305ixm;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f41306zyhKqkFVOX.m37113qkFVOXoB(this.f41303EcrQTnpuWeUzy, this.f41305ixm, this.f41304RSAaYb, null);
            }
        }, this.f41333RSAaYb);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m37115puWeUzyhK(Map map) {
        String strM30551DjtfZsNJ;
        zzgqf zzgqfVarM37255zyhKqkFVOX;
        String str;
        map.put("v", this.f41338puWeUzyhK);
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) map.get("gs");
        InterfaceFutureC0647g3 interfaceFutureC0647g4 = (InterfaceFutureC0647g3) map.get("ai");
        byte[] bArrM39282fZsNJMl = null;
        long jM30557OXoBRSAaYbLdHg = -1;
        if (interfaceFutureC0647g3 != null) {
            zzgqf zzgqfVarM37255zyhKqkFVOX2 = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20107);
            try {
                try {
                    zzgqfVarM37255zyhKqkFVOX2.m37251zyhKqkFVOX();
                    zzaym zzaymVar = (zzaym) interfaceFutureC0647g3.get(this.f41334fZsNJMl, TimeUnit.MILLISECONDS);
                    if (zzaymVar != null) {
                        bArrM39282fZsNJMl = zzaymVar.m30527xb182ba07().m39282fZsNJMl();
                        strM30551DjtfZsNJ = zzaymVar.m30551DjtfZsNJ().length() > 1 ? zzaymVar.m30551DjtfZsNJ() : "E";
                        try {
                            if (zzaymVar.m30547sNJMlCi()) {
                                jM30557OXoBRSAaYbLdHg = zzaymVar.m30557OXoBRSAaYbLdHg();
                            }
                        } catch (ClassCastException e) {
                            e = e;
                            zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                        } catch (InterruptedException e2) {
                            e = e2;
                            zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                        } catch (ExecutionException e3) {
                            e = e3;
                            Throwable cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                        } catch (TimeoutException e4) {
                            e = e4;
                            zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                        }
                    } else {
                        strM30551DjtfZsNJ = "E";
                    }
                } catch (Throwable th) {
                    zzgqfVarM37255zyhKqkFVOX2.m37250ixm();
                    throw th;
                }
            } catch (ClassCastException e5) {
                e = e5;
                strM30551DjtfZsNJ = "E";
                zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                zzgqfVarM37255zyhKqkFVOX2.m37250ixm();
                if (strM30551DjtfZsNJ.equals("E")) {
                    zzgqfVarM37255zyhKqkFVOX = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20108);
                    try {
                        try {
                            zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
                            str = (String) interfaceFutureC0647g4.get(this.f41335lCixm, TimeUnit.MILLISECONDS);
                            if (true != zzgua.m37410ixm(str)) {
                                strM30551DjtfZsNJ = str;
                            }
                        } catch (ClassCastException e6) {
                            e = e6;
                            zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                        } catch (InterruptedException e7) {
                            e = e7;
                            zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                        } catch (ExecutionException e8) {
                            e = e8;
                            Throwable cause2 = e.getCause();
                            if (cause2 != null) {
                                e = cause2;
                            }
                            zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                        } catch (TimeoutException e9) {
                            e = e9;
                            zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
                        }
                        zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                    } catch (Throwable th2) {
                        zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                        throw th2;
                    }
                }
                map.put("int", strM30551DjtfZsNJ);
                if (bArrM39282fZsNJMl != null) {
                    map.put("att", bArrM39282fZsNJMl);
                }
                map.put("gv", Long.valueOf(jM30557OXoBRSAaYbLdHg));
            } catch (InterruptedException e10) {
                e = e10;
                strM30551DjtfZsNJ = "E";
                zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                zzgqfVarM37255zyhKqkFVOX2.m37250ixm();
                if (strM30551DjtfZsNJ.equals("E")) {
                    zzgqfVarM37255zyhKqkFVOX = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20108);
                    zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
                    str = (String) interfaceFutureC0647g4.get(this.f41335lCixm, TimeUnit.MILLISECONDS);
                    if (true != zzgua.m37410ixm(str)) {
                        strM30551DjtfZsNJ = str;
                    }
                    zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                }
                map.put("int", strM30551DjtfZsNJ);
                if (bArrM39282fZsNJMl != null) {
                    map.put("att", bArrM39282fZsNJMl);
                }
                map.put("gv", Long.valueOf(jM30557OXoBRSAaYbLdHg));
            } catch (ExecutionException e11) {
                e = e11;
                strM30551DjtfZsNJ = "E";
            } catch (TimeoutException e12) {
                e = e12;
                strM30551DjtfZsNJ = "E";
                zzgqfVarM37255zyhKqkFVOX2.m37249EcrQTnpuWeUzy(e);
                zzgqfVarM37255zyhKqkFVOX2.m37250ixm();
                if (strM30551DjtfZsNJ.equals("E")) {
                    zzgqfVarM37255zyhKqkFVOX = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20108);
                    zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
                    str = (String) interfaceFutureC0647g4.get(this.f41335lCixm, TimeUnit.MILLISECONDS);
                    if (true != zzgua.m37410ixm(str)) {
                        strM30551DjtfZsNJ = str;
                    }
                    zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                }
                map.put("int", strM30551DjtfZsNJ);
                if (bArrM39282fZsNJMl != null) {
                    map.put("att", bArrM39282fZsNJMl);
                }
                map.put("gv", Long.valueOf(jM30557OXoBRSAaYbLdHg));
            }
            zzgqfVarM37255zyhKqkFVOX2.m37250ixm();
        } else {
            strM30551DjtfZsNJ = "E";
        }
        if (strM30551DjtfZsNJ.equals("E") && interfaceFutureC0647g4 != null) {
            zzgqfVarM37255zyhKqkFVOX = this.f41341jtfZsNJMlC.m37255zyhKqkFVOX(20108);
            zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
            str = (String) interfaceFutureC0647g4.get(this.f41335lCixm, TimeUnit.MILLISECONDS);
            if (true != zzgua.m37410ixm(str)) {
                strM30551DjtfZsNJ = str;
            }
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
        }
        map.put("int", strM30551DjtfZsNJ);
        if (bArrM39282fZsNJMl != null) {
            map.put("att", bArrM39282fZsNJMl);
        }
        map.put("gv", Long.valueOf(jM30557OXoBRSAaYbLdHg));
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo37090zyhKqkFVOX() {
        synchronized (this.f41342qkFVOXoBRSAaY) {
            try {
                zzglz zzglzVar = this.f41336qkFVOXoB;
                if (zzglzVar == null) {
                    return "3.878096153.-1";
                }
                return zzglzVar.m37104RSAaYb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ String m37116YbLdHgwGPDjtfZsN(final Context context) {
        final HashMap map = new HashMap();
        this.f41341jtfZsNJMlC.m37256jtfZsNJMlC(20106, new Runnable() { // from class: com.google.android.gms.internal.ads.zzglv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41311hKqkFVOX.m37108EcrQTnpuWeU(map, context);
            }
        });
        String strM37110lCixm = m37110lCixm(map);
        map.clear();
        return strM37110lCixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ Void m37117zyhKq(byte[] bArr) {
        m37114ixm(zzgmd.m37121ixm(), bArr, false);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo37091jtfZsNJMlC(InputEvent inputEvent) {
        try {
            synchronized (this.f41342qkFVOXoBRSAaY) {
                try {
                    zzglz zzglzVar = this.f41336qkFVOXoB;
                    if (zzglzVar != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        zzglzVar.m37105ixm(map);
                    } else {
                        this.f41341jtfZsNJMlC.m37252EcrQTnpuWeUzy(20105);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (zzauv | zzauz e) {
            this.f41341jtfZsNJMlC.m37253RSAaYb(20104, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final InterfaceFutureC0647g3 mo37092qkFVOXoBRSAaY(final Context context) {
        return zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.internal.ads.zzglq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f41298zyhKqkFVOX.m37116YbLdHgwGPDjtfZsN(context);
            }
        }, this.f41333RSAaYb);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m37118OXoBRSAaYbL(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.f41343oBRSAaY.m37209RSAaYb());
        m37115puWeUzyhK(map);
        map.put("f", "c");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", null);
        map.put("bds", str);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m37119zyhKqkFVOX(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.f41343oBRSAaY.m37210ixm(context, view));
        m37115puWeUzyhK(map);
        map.put("f", "v");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", null);
    }

    @Override // com.google.android.gms.internal.ads.zzglb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo37093oBRSAaY() {
        return 4;
    }
}
