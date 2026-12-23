package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfb {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static volatile zzfb f46382fZsNJMl;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AppMeasurementSdk f46384RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile zzcr f46385lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ExecutorService f46386ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f46387puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f46389jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f46390qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f46391oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f46388zyhKqkFVOX = "FA";

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Clock f46383EcrQTnpuWeUzy = DefaultClock.m28746ixm();

    public zzfb(Context context, Bundle bundle) {
        zzcm.m42350zyhKqkFVOX();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzed(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f46386ixm = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f46384RSAaYb = new AppMeasurementSdk(this);
        this.f46391oBRSAaY = new ArrayList();
        try {
            if (com.google.android.gms.measurement.internal.zzls.m45287zyhKqkFVOX(context, "google_app_id", com.google.android.gms.measurement.internal.zzht.m45096zyhKqkFVOX(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, zzfb.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f46387puWeUzyhK = null;
                    this.f46390qkFVOXoBRSAaY = true;
                    Log.w(this.f46388zyhKqkFVOX, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f46387puWeUzyhK = "fa";
        m42385jtfZsNJMlC(new zzdr(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f46388zyhKqkFVOX, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new zzfa(this));
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static zzfb m42363RSAaYbLdHgwGP(Context context, Bundle bundle) {
        Preconditions.m28484qkFVOXoB(context);
        if (f46382fZsNJMl == null) {
            synchronized (zzfb.class) {
                try {
                    if (f46382fZsNJMl == null) {
                        f46382fZsNJMl = new zzfb(context, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f46382fZsNJMl;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m42364EcrQTnpuWeUzy() {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzea(this, zzcoVar));
        return zzcoVar.m42353AaYbLdH(500L);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m42385jtfZsNJMlC(zzeq zzeqVar) {
        this.f46386ixm.execute(zzeqVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m42366RSAaYb(int i, String str, Object obj, Object obj2, Object obj3) {
        m42385jtfZsNJMlC(new zzec(this, false, 5, str, obj, null, null));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zzcr m42367fZsNJMl() {
        return this.f46385lCixm;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final AppMeasurementSdk m42368EcrQTnpuWeU() {
        return this.f46384RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ boolean m42369lCixm() {
        return this.f46390qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String m42370VOXoBRSAa() {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzdw(this, zzcoVar));
        return zzcoVar.m42353AaYbLdH(500L);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String m42371RSAaY() {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzdx(this, zzcoVar));
        return zzcoVar.m42353AaYbLdH(50L);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m42372lCixm(String str, String str2, Bundle bundle) {
        m42385jtfZsNJMlC(new zzdj(this, str, str2, bundle));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m42373sNJMlCixm(zzdf zzdfVar, String str, String str2) {
        m42385jtfZsNJMlC(new zzdm(this, zzdfVar, str, str2));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m42374DjtfZsNJMl(String str, String str2, Bundle bundle) {
        m42383zyhKq(str, str2, bundle, true, true, null);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m42387qkFVOXoBRSAaY(Exception exc, boolean z, boolean z2) {
        zzfb zzfbVar;
        Exception exc2;
        this.f46390qkFVOXoBRSAaY |= z;
        if (z) {
            Log.w(this.f46388zyhKqkFVOX, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            zzfbVar = this;
            exc2 = exc;
            zzfbVar.m42366RSAaYb(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            zzfbVar = this;
            exc2 = exc;
        }
        Log.w(zzfbVar.f46388zyhKqkFVOX, "Error with data collection. Data lost.", exc2);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m42376ixm(Bundle bundle) {
        m42385jtfZsNJMlC(new zzdi(this, bundle));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map m42377ixm(String str, String str2, boolean z) {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzeb(this, str, str2, z, zzcoVar));
        Bundle bundleM42352xa7fb02d5 = zzcoVar.m42352xa7fb02d5(5000L);
        if (bundleM42352xa7fb02d5 == null || bundleM42352xa7fb02d5.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM42352xa7fb02d5.size());
        for (String str3 : bundleM42352xa7fb02d5.keySet()) {
            Object obj = bundleM42352xa7fb02d5.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m42378EcrQTnpuWeUz(Runnable runnable) {
        m42385jtfZsNJMlC(new zzdv(this, runnable));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ String m42379puWeUzyhK() {
        return this.f46388zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m42380zyhKqkFVOX() {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzdz(this, zzcoVar));
        return zzcoVar.m42353AaYbLdH(500L);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m42381YbLdHgwGPDjtfZsN(zzcr zzcrVar) {
        this.f46385lCixm = zzcrVar;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long m42382LdHgwGPDjtfZsNJM() {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzdy(this, zzcoVar));
        Long lM42355DjtfZsNJ = zzcoVar.m42355DjtfZsNJ(500L);
        if (lM42355DjtfZsNJ != null) {
            return lM42355DjtfZsNJ.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f46383EcrQTnpuWeUzy.mo28736zyhKqkFVOX()).nextLong();
        int i = this.f46389jtfZsNJMlC + 1;
        this.f46389jtfZsNJMlC = i;
        return jNextLong + ((long) i);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m42383zyhKq(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m42385jtfZsNJMlC(new zzep(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m42384AaYbLdHgwGPDjtfZ(String str) {
        m42385jtfZsNJMlC(new zzds(this, str));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final List m42386xm(String str, String str2) {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzdk(this, str, str2, zzcoVar));
        List list = (List) zzco.m42351ZsNJMlCi(zzcoVar.m42352xa7fb02d5(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m42388OXoBRSAaYbL(String str, Bundle bundle) {
        m42383zyhKq(null, str, bundle, false, true, null);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzcr m42389zyhKqkFVOX(Context context, boolean z) {
        try {
            return zzcq.asInterface(DynamiteModule.m28871oBRSAaY(context, z ? DynamiteModule.f26154oBRSAaY : DynamiteModule.f26146ixm, ModuleDescriptor.MODULE_ID).m28873RSAaYb("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            m42387qkFVOXoBRSAaY(e, true, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m42390oBRSAaY(String str) {
        zzco zzcoVar = new zzco();
        m42385jtfZsNJMlC(new zzef(this, str, zzcoVar));
        Integer num = (Integer) zzco.m42351ZsNJMlCi(zzcoVar.m42352xa7fb02d5(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m42391hKqkFVOX(String str) {
        m42385jtfZsNJMlC(new zzdt(this, str));
    }
}
