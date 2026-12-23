package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzql;
import com.vungle.ads.internal.protos.Sdk;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzib implements zzjf {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static volatile zzib f48229zyhKqkFVO;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f48230EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzma f48231DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzal f48232RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzgm f48233fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final String f48234EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzpo f48235lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f48236VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f48237RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public zzlp f48238lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Boolean f48239sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public zzba f48240DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzln f48241RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzli f48242qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public zzgh f48243ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzae f48244ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile boolean f48245EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzob f48246puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f48247zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Clock f48248YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzd f48250zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public long f48251AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgt f48252jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzhy f48254qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public zznk f48255OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public zzgk f48256zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhg f48257oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f48258jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Boolean f48259hKqkFVOX;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f48253xm = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final AtomicInteger f48249LdHgwGPDjtfZsNJM = new AtomicInteger(0);

    public zzib(zzjr zzjrVar) {
        Preconditions.m28484qkFVOXoB(zzjrVar);
        Context context = zzjrVar.f48380zyhKqkFVOX;
        zzae zzaeVar = new zzae(context);
        this.f48244ixm = zzaeVar;
        zzfr.f47879zyhKqkFVOX = zzaeVar;
        this.f48247zyhKqkFVOX = context;
        this.f48230EcrQTnpuWeUzy = zzjrVar.f48383oBRSAaY;
        this.f48259hKqkFVOX = zzjrVar.f48377EcrQTnpuWeUzy;
        this.f48234EcrQTnpuWeU = zzjrVar.f48382qkFVOXoBRSAaY;
        this.f48245EcrQTnpuWeUz = true;
        com.google.android.gms.internal.measurement.zzkl.m43212EcrQTnpuWeUzy(context);
        Clock clockM28746ixm = DefaultClock.m28746ixm();
        this.f48248YbLdHgwGPDjtfZsN = clockM28746ixm;
        Long l = zzjrVar.f48381jtfZsNJMlC;
        this.f48258jtfZsNJMlC = l != null ? l.longValue() : clockM28746ixm.mo28736zyhKqkFVOX();
        this.f48232RSAaYb = new zzal(this);
        zzhg zzhgVar = new zzhg(this);
        zzhgVar.m45177qkFVOXoB();
        this.f48257oBRSAaY = zzhgVar;
        zzgt zzgtVar = new zzgt(this);
        zzgtVar.m45177qkFVOXoB();
        this.f48252jtfZsNJMlC = zzgtVar;
        zzpo zzpoVar = new zzpo(this);
        zzpoVar.m45177qkFVOXoB();
        this.f48235lCixm = zzpoVar;
        this.f48233fZsNJMl = new zzgm(new zzjq(zzjrVar, this));
        this.f48250zyhKq = new zzd(this);
        zzma zzmaVar = new zzma(this);
        zzmaVar.m44868YbLdHgwGPDjtfZsN();
        this.f48231DjtfZs = zzmaVar;
        zzli zzliVar = new zzli(this);
        zzliVar.m44868YbLdHgwGPDjtfZsN();
        this.f48242qkFVOXoB = zzliVar;
        zzob zzobVar = new zzob(this);
        zzobVar.m44868YbLdHgwGPDjtfZsN();
        this.f48246puWeUzyhK = zzobVar;
        zzln zzlnVar = new zzln(this);
        zzlnVar.m45177qkFVOXoB();
        this.f48241RSAaYbLdHgwGP = zzlnVar;
        zzhy zzhyVar = new zzhy(this);
        zzhyVar.m45177qkFVOXoB();
        this.f48254qkFVOXoBRSAaY = zzhyVar;
        com.google.android.gms.internal.measurement.zzdd zzddVar = zzjrVar.f48378RSAaYb;
        boolean z = zzddVar == null || zzddVar.f46259EcrQTnpuWeUz == 0;
        if (context.getApplicationContext() instanceof Application) {
            m45123ixm(zzliVar);
            if (zzliVar.f48345zyhKqkFVOX.f48247zyhKqkFVOX.getApplicationContext() instanceof Application) {
                Application application = (Application) zzliVar.f48345zyhKqkFVOX.f48247zyhKqkFVOX.getApplicationContext();
                if (zzliVar.f48495ixm == null) {
                    zzliVar.f48495ixm = new zzkx(zzliVar);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(zzliVar.f48495ixm);
                    application.registerActivityLifecycleCallbacks(zzliVar.f48495ixm);
                    zzgt zzgtVar2 = zzliVar.f48345zyhKqkFVOX.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar2);
                    zzgtVar2.m44922sNJMlCixm().m44911zyhKqkFVOX("Registered activity lifecycle callback");
                }
            }
        } else {
            m45121lCixm(zzgtVar);
            zzgtVar.m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Application context is not an Application");
        }
        zzhyVar.m45109ixm(new zzhz(this, zzjrVar));
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static zzib m45120xb13f1487(Context context, com.google.android.gms.internal.measurement.zzdd zzddVar, Long l) {
        Bundle bundle;
        if (zzddVar != null) {
            Bundle bundle2 = zzddVar.f46258RSAaY;
            zzddVar = new com.google.android.gms.internal.measurement.zzdd(zzddVar.f46261hKqkFVOX, zzddVar.f46259EcrQTnpuWeUz, zzddVar.f46257VOXoBRSAa, bundle2, null);
        }
        Preconditions.m28484qkFVOXoB(context);
        Preconditions.m28484qkFVOXoB(context.getApplicationContext());
        if (f48229zyhKqkFVO == null) {
            synchronized (zzib.class) {
                try {
                    if (f48229zyhKqkFVO == null) {
                        f48229zyhKqkFVO = new zzib(new zzjr(context, zzddVar, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzddVar != null && (bundle = zzddVar.f46258RSAaY) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.m28484qkFVOXoB(f48229zyhKqkFVO);
            f48229zyhKqkFVO.f48259hKqkFVOX = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.m28484qkFVOXoB(f48229zyhKqkFVO);
        return f48229zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final void m45121lCixm(zzje zzjeVar) {
        if (zzjeVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzjeVar.m45178YbLdHgwGPDjtfZsN()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zzjeVar.getClass())));
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final void m45122DjtfZsNJMl(zzjd zzjdVar) {
        if (zzjdVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final void m45123ixm(zzg zzgVar) {
        if (zzgVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzgVar.m44866lCixm()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zzgVar.getClass())));
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final void m45124OXoBRSAaYbL(zzf zzfVar) {
        if (zzfVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final void m45125zyhKqkFVOX() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhy mo45126EcrQTnpuWeUzy() {
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        return zzhyVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m45127DjtfZs() {
        this.f48249LdHgwGPDjtfZsNJM.incrementAndGet();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzln m45128lCixm() {
        zzln zzlnVar = this.f48241RSAaYbLdHgwGP;
        m45121lCixm(zzlnVar);
        return zzlnVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m45129RSAaYb() {
        return this.f48259hKqkFVOX != null && this.f48259hKqkFVOX.booleanValue();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m45130fZsNJMl() {
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        return this.f48245EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m45131EcrQTnpuWeU(zzjr zzjrVar) {
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        zzal zzalVar = this.f48232RSAaYb;
        zzalVar.m44678lCixm();
        zzba zzbaVar = new zzba(this);
        zzbaVar.m45177qkFVOXoB();
        this.f48240DjtfZsNJMl = zzbaVar;
        com.google.android.gms.internal.measurement.zzdd zzddVar = zzjrVar.f48378RSAaYb;
        zzgh zzghVar = new zzgh(this, zzjrVar.f48379ixm, zzddVar == null ? 0L : zzddVar.f46261hKqkFVOX);
        zzghVar.m44868YbLdHgwGPDjtfZsN();
        this.f48243ixm = zzghVar;
        zzgk zzgkVar = new zzgk(this);
        zzgkVar.m44868YbLdHgwGPDjtfZsN();
        this.f48256zyhKqkFVOX = zzgkVar;
        zznk zznkVar = new zznk(this);
        zznkVar.m44868YbLdHgwGPDjtfZsN();
        this.f48255OXoBRSAaYbL = zznkVar;
        zzpo zzpoVar = this.f48235lCixm;
        zzpoVar.m45179zyhKq();
        this.f48257oBRSAaY.m45179zyhKq();
        this.f48243ixm.m44864DjtfZs();
        zzlp zzlpVar = new zzlp(this);
        zzlpVar.m44868YbLdHgwGPDjtfZsN();
        this.f48238lCixm = zzlpVar;
        zzlpVar.m44864DjtfZs();
        zzgt zzgtVar = this.f48252jtfZsNJMlC;
        m45121lCixm(zzgtVar);
        zzgr zzgrVarM44920lCixm = zzgtVar.m44920lCixm();
        zzalVar.m44674VOXoBRSAa();
        zzgrVarM44920lCixm.m44908EcrQTnpuWeUzy("App measurement initialized, version", 130000L);
        m45121lCixm(zzgtVar);
        zzgtVar.m44920lCixm().m44911zyhKqkFVOX("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strM44884zyhKqkFVOX = zzghVar.m44884zyhKqkFVOX();
        m45122DjtfZsNJMl(zzpoVar);
        if (zzpoVar.m45650VOXoBRSAaYb(strM44884zyhKqkFVOX, zzalVar.m44672zyhKq())) {
            m45121lCixm(zzgtVar);
            zzgtVar.m44920lCixm().m44911zyhKqkFVOX("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            m45121lCixm(zzgtVar);
            zzgtVar.m44920lCixm().m44911zyhKqkFVOX("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM44884zyhKqkFVOX)));
        }
        m45121lCixm(zzgtVar);
        zzgtVar.m44927xm().m44911zyhKqkFVOX("Debug-level message logging enabled");
        int i = this.f48236VOXoBRSAa;
        AtomicInteger atomicInteger = this.f48249LdHgwGPDjtfZsNJM;
        if (i != atomicInteger.get()) {
            m45121lCixm(zzgtVar);
            zzgtVar.m44924RSAaYbLdHgwGP().m44910ixm("Not all components initialized", Integer.valueOf(this.f48236VOXoBRSAa), Integer.valueOf(atomicInteger.get()));
        }
        this.f48253xm = true;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final zzlp m45132OXoBRS() {
        m45124OXoBRSAaYbL(this.f48238lCixm);
        return this.f48238lCixm;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m45133lCixm(boolean z) {
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        this.f48245EcrQTnpuWeUz = z;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final String m45134EcrQTnpuWeU() {
        return this.f48234EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzhy m45135VOXoBRSAa() {
        return this.f48254qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzli m45136RSAaY() {
        zzli zzliVar = this.f48242qkFVOXoB;
        m45123ixm(zzliVar);
        return zzliVar;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zznk m45137XoBRSAaYbLdHgw() {
        m45123ixm(this.f48255OXoBRSAaYbL);
        return this.f48255OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzgk m45138zyhKqkFVO() {
        m45123ixm(this.f48256zyhKqkFVOX);
        return this.f48256zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final zzba m45139eUzyhK() {
        m45121lCixm(this.f48240DjtfZsNJMl);
        return this.f48240DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m45140ZsNJMlCixm() {
        return this.f48230EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final zzal m45141sNJMlCixm() {
        return this.f48232RSAaYb;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzgh m45142OXoBRSAa() {
        m45123ixm(this.f48243ixm);
        return this.f48243ixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ void m45143RSAaYbLdHgwGP(String str, int i, Throwable th, byte[] bArr, Map map) {
        int i2;
        if (i != 200 && i != 204) {
            i2 = Sdk.SDKError.Reason.AD_EXPIRED_VALUE;
            if (i != 304) {
                i2 = i;
            }
            zzgt zzgtVar = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar);
            zzgtVar.m44928OXoBRSAaYbL().m44910ixm("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
        }
        i2 = i;
        if (th == null) {
            zzhg zzhgVar = this.f48257oBRSAaY;
            m45122DjtfZsNJMl(zzhgVar);
            zzhgVar.f48157lCixm.m45031EcrQTnpuWeUzy(true);
            if (bArr == null || bArr.length == 0) {
                zzgt zzgtVar2 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar2);
                zzgtVar2.m44927xm().m44911zyhKqkFVOX("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(strOptString)) {
                    zzgt zzgtVar3 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar3);
                    zzgtVar3.m44927xm().m44911zyhKqkFVOX("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", "");
                String strOptString3 = jSONObject.optString("gbraid", "");
                String strOptString4 = jSONObject.optString("gad_source", "");
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                zzpo zzpoVar = this.f48235lCixm;
                m45122DjtfZsNJMl(zzpoVar);
                zzib zzibVar = zzpoVar.f48345zyhKqkFVOX;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = zzibVar.f48247zyhKqkFVOX;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f48242qkFVOXoB.m45253ixm("auto", "_cmp", bundle);
                        m45122DjtfZsNJMl(zzpoVar);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = zzpoVar.f48345zyhKqkFVOX.f48247zyhKqkFVOX;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e) {
                            zzgt zzgtVar4 = zzpoVar.f48345zyhKqkFVOX.f48252jtfZsNJMlC;
                            m45121lCixm(zzgtVar4);
                            zzgtVar4.m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to persist Deferred Deep Link. exception", e);
                            return;
                        }
                    }
                }
                zzgt zzgtVar5 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar5);
                zzgtVar5.m44928OXoBRSAaYbL().m44909RSAaYb("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e2) {
                zzgt zzgtVar6 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar6);
                zzgtVar6.m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to parse the Deferred Deep Link response. exception", e2);
                return;
            }
        }
        zzgt zzgtVar7 = this.f48252jtfZsNJMlC;
        m45121lCixm(zzgtVar7);
        zzgtVar7.m44928OXoBRSAaYbL().m44910ixm("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m45144qkFVOXoB() {
        if (!this.f48253xm) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        Boolean bool = this.f48239sNJMlCixm;
        if (bool == null || this.f48251AaYbLdHgwGPDjtfZ == 0 || (!bool.booleanValue() && Math.abs(this.f48248YbLdHgwGPDjtfZsN.mo28735EcrQTnpuWeUzy() - this.f48251AaYbLdHgwGPDjtfZ) > 1000)) {
            this.f48251AaYbLdHgwGPDjtfZ = this.f48248YbLdHgwGPDjtfZsN.mo28735EcrQTnpuWeUzy();
            zzpo zzpoVar = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar);
            boolean z = false;
            if (zzpoVar.m45637YbLdHgw("android.permission.INTERNET")) {
                m45122DjtfZsNJMl(zzpoVar);
                if (zzpoVar.m45637YbLdHgw("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f48247zyhKqkFVOX;
                    if (Wrappers.m28797zyhKqkFVOX(context).m28795qkFVOXoBRSAaY() || this.f48232RSAaYb.m44684qkFVOXoB() || (zzpo.m45598JMlC(context) && zzpo.m45594zyhKqkFVO(context, false))) {
                        z = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.f48239sNJMlCixm = boolValueOf;
            if (boolValueOf.booleanValue()) {
                m45122DjtfZsNJMl(zzpoVar);
                this.f48239sNJMlCixm = Boolean.valueOf(zzpoVar.m45628RSAaYbLdHgwGP(m45142OXoBRSAa().m44883OXoBRSAaYbL()));
            }
        }
        return this.f48239sNJMlCixm.booleanValue();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzma m45145Cixm() {
        zzma zzmaVar = this.f48231DjtfZs;
        m45123ixm(zzmaVar);
        return zzmaVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzae mo45146ixm() {
        return this.f48244ixm;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzob m45147EcrQTnpuWeUz() {
        zzob zzobVar = this.f48246puWeUzyhK;
        m45123ixm(zzobVar);
        return zzobVar;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final zzd m45148YbLdHgw() {
        zzd zzdVar = this.f48250zyhKq;
        m45124OXoBRSAaYbL(zzdVar);
        return zzdVar;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m45149puWeUzyhK() {
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        zzal zzalVar = this.f48232RSAaYb;
        if (zzalVar.m44683OXoBRSAa()) {
            return 1;
        }
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        if (!this.f48245EcrQTnpuWeUz) {
            return 8;
        }
        zzhg zzhgVar = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar);
        Boolean boolM45050ixm = zzhgVar.m45050ixm();
        if (boolM45050ixm != null) {
            return boolM45050ixm.booleanValue() ? 0 : 3;
        }
        zzae zzaeVar = zzalVar.f48345zyhKqkFVOX.f48244ixm;
        Boolean boolM44676XoBRSAaYbLdHgw = zzalVar.m44676XoBRSAaYbLdHgw("firebase_analytics_collection_enabled");
        if (boolM44676XoBRSAaYbLdHgw != null) {
            return boolM44676XoBRSAaYbLdHgw.booleanValue() ? 0 : 4;
        }
        return (this.f48259hKqkFVOX == null || this.f48259hKqkFVOX.booleanValue()) ? 0 : 7;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgt mo45150zyhKqkFVOX() {
        zzgt zzgtVar = this.f48252jtfZsNJMlC;
        m45121lCixm(zzgtVar);
        return zzgtVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m45151YbLdHgwGPDjtfZsN() {
        this.f48236VOXoBRSAa++;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzpo m45152LdHgwGPDjtfZsNJM() {
        zzpo zzpoVar = this.f48235lCixm;
        m45122DjtfZsNJMl(zzpoVar);
        return zzpoVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m45153zyhKq() {
        NetworkInfo activeNetworkInfo;
        Bundle bundle;
        zzaz zzazVarM44796puWeUzyhK;
        int i;
        String str;
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        zzln zzlnVar = this.f48241RSAaYbLdHgwGP;
        m45121lCixm(zzlnVar);
        m45121lCixm(zzlnVar);
        String strM44884zyhKqkFVOX = m45142OXoBRSAa().m44884zyhKqkFVOX();
        if (!this.f48232RSAaYb.m44689YbLdHgw()) {
            zzgt zzgtVar = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar);
            zzgtVar.m44922sNJMlCixm().m44911zyhKqkFVOX("ADID collection is disabled from Manifest. Skipping");
            return false;
        }
        zzhg zzhgVar = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar);
        Pair pairM45049RSAaYbLdHgwGP = zzhgVar.m45049RSAaYbLdHgwGP(strM44884zyhKqkFVOX);
        if (((Boolean) pairM45049RSAaYbLdHgwGP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairM45049RSAaYbLdHgwGP.first)) {
            zzgt zzgtVar2 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar2);
            zzgtVar2.m44922sNJMlCixm().m44911zyhKqkFVOX("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        m45121lCixm(zzlnVar);
        zzlnVar.m45176DjtfZs();
        ConnectivityManager connectivityManager = (ConnectivityManager) zzlnVar.f48345zyhKqkFVOX.f48247zyhKqkFVOX.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
                activeNetworkInfo = null;
            }
        } else {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            zzgt zzgtVar3 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar3);
            zzgtVar3.m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb = new StringBuilder();
        zznk zznkVarM45137XoBRSAaYbLdHgw = m45137XoBRSAaYbLdHgw();
        zznkVarM45137XoBRSAaYbLdHgw.mo44836puWeUzyhK();
        zznkVarM45137XoBRSAaYbLdHgw.m44865fZsNJMl();
        if (zznkVarM45137XoBRSAaYbLdHgw.m45361hKqkFVOX()) {
            zzpo zzpoVar = zznkVarM45137XoBRSAaYbLdHgw.f48345zyhKqkFVOX.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar);
            if (zzpoVar.m45652Cixm() >= 234200) {
                zzli zzliVar = this.f48242qkFVOXoB;
                m45123ixm(zzliVar);
                zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
                zzliVar.mo44836puWeUzyhK();
                zzao zzaoVarM45360jtfZsNJMl = zzibVar.m45137XoBRSAaYbLdHgw().m45360jtfZsNJMl();
                if (zzaoVarM45360jtfZsNJMl != null) {
                }
                if (bundle == null) {
                    i = this.f48237RSAaY;
                    this.f48237RSAaY = i + 1;
                    if (i < 10) {
                    }
                    zzgt zzgtVar4 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar4);
                    if (i < 10) {
                        str = "Retrying.";
                    } else {
                        str = "Skipping.";
                    }
                    zzgr zzgrVarM44927xm = zzgtVar4.m44927xm();
                    StringBuilder sb2 = new StringBuilder(str.length() + 60);
                    sb2.append("Failed to retrieve DMA consent from the service, ");
                    sb2.append(str);
                    sb2.append(" retryCount");
                    zzgrVarM44927xm.m44908EcrQTnpuWeUzy(sb2.toString(), Integer.valueOf(this.f48237RSAaY));
                    return z;
                }
                zzjk zzjkVarM45193oBRSAaY = zzjk.m45193oBRSAaY(bundle, 100);
                sb.append("&gcs=");
                sb.append(zzjkVarM45193oBRSAaY.m45201YbLdHgwGPDjtfZsN());
                zzazVarM44796puWeUzyhK = zzaz.m44796puWeUzyhK(bundle, 100);
                sb.append("&dma=");
                sb.append(!Objects.equals(zzazVarM44796puWeUzyhK.m44802fZsNJMl(), Boolean.FALSE) ? 1 : 0);
                if (!TextUtils.isEmpty(zzazVarM44796puWeUzyhK.m44804YbLdHgwGPDjtfZsN())) {
                    sb.append("&dma_cps=");
                    sb.append(zzazVarM44796puWeUzyhK.m44804YbLdHgwGPDjtfZsN());
                }
                int i2 = !Objects.equals(zzaz.m44795lCixm(bundle), Boolean.TRUE) ? 1 : 0;
                sb.append("&npa=");
                sb.append(i2);
                zzgt zzgtVar5 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar5);
                zzgtVar5.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Consent query parameters to Bow", sb);
            }
        } else {
            zzli zzliVar2 = this.f48242qkFVOXoB;
            m45123ixm(zzliVar2);
            zzib zzibVar2 = zzliVar2.f48345zyhKqkFVOX;
            zzliVar2.mo44836puWeUzyhK();
            zzao zzaoVarM45360jtfZsNJMl2 = zzibVar2.m45137XoBRSAaYbLdHgw().m45360jtfZsNJMl();
            bundle = zzaoVarM45360jtfZsNJMl2 != null ? zzaoVarM45360jtfZsNJMl2.f47688hKqkFVOX : null;
            if (bundle == null) {
                i = this.f48237RSAaY;
                this.f48237RSAaY = i + 1;
                boolean z = i < 10;
                zzgt zzgtVar6 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar6);
                if (i < 10) {
                    str = "Retrying.";
                } else {
                    str = "Skipping.";
                }
                zzgr zzgrVarM44927xm2 = zzgtVar6.m44927xm();
                StringBuilder sb3 = new StringBuilder(str.length() + 60);
                sb3.append("Failed to retrieve DMA consent from the service, ");
                sb3.append(str);
                sb3.append(" retryCount");
                zzgrVarM44927xm2.m44908EcrQTnpuWeUzy(sb3.toString(), Integer.valueOf(this.f48237RSAaY));
                return z;
            }
            zzjk zzjkVarM45193oBRSAaY2 = zzjk.m45193oBRSAaY(bundle, 100);
            sb.append("&gcs=");
            sb.append(zzjkVarM45193oBRSAaY2.m45201YbLdHgwGPDjtfZsN());
            zzazVarM44796puWeUzyhK = zzaz.m44796puWeUzyhK(bundle, 100);
            sb.append("&dma=");
            sb.append(!Objects.equals(zzazVarM44796puWeUzyhK.m44802fZsNJMl(), Boolean.FALSE) ? 1 : 0);
            if (!TextUtils.isEmpty(zzazVarM44796puWeUzyhK.m44804YbLdHgwGPDjtfZsN())) {
                sb.append("&dma_cps=");
                sb.append(zzazVarM44796puWeUzyhK.m44804YbLdHgwGPDjtfZsN());
            }
            int i3 = !Objects.equals(zzaz.m44795lCixm(bundle), Boolean.TRUE) ? 1 : 0;
            sb.append("&npa=");
            sb.append(i3);
            zzgt zzgtVar7 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar7);
            zzgtVar7.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Consent query parameters to Bow", sb);
        }
        zzpo zzpoVar2 = this.f48235lCixm;
        m45122DjtfZsNJMl(zzpoVar2);
        m45142OXoBRSAa().f48345zyhKqkFVOX.f48232RSAaYb.m44674VOXoBRSAa();
        String str2 = (String) pairM45049RSAaYbLdHgwGP.first;
        zzhg zzhgVar2 = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar2);
        URL urlM45619kFVOXoBRSAaY = zzpoVar2.m45619kFVOXoBRSAaY(130000L, strM44884zyhKqkFVOX, str2, zzhgVar2.f48170xm.m45036zyhKqkFVOX() - 1, sb.toString());
        if (urlM45619kFVOXoBRSAaY != null) {
            zzln zzlnVar2 = this.f48241RSAaYbLdHgwGP;
            m45121lCixm(zzlnVar2);
            zzlk zzlkVar = new zzlk() { // from class: com.google.android.gms.measurement.internal.zzia
                @Override // com.google.android.gms.measurement.internal.zzlk
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final /* synthetic */ void mo45119zyhKqkFVOX(String str3, int i4, Throwable th, byte[] bArr, Map map) {
                    this.f48228zyhKqkFVOX.m45143RSAaYbLdHgwGP(str3, i4, th, bArr, map);
                }
            };
            zzlnVar2.m45176DjtfZs();
            Preconditions.m28484qkFVOXoB(urlM45619kFVOXoBRSAaY);
            Preconditions.m28484qkFVOXoB(zzlkVar);
            zzhy zzhyVar2 = zzlnVar2.f48345zyhKqkFVOX.f48254qkFVOXoBRSAaY;
            m45121lCixm(zzhyVar2);
            zzhyVar2.m45106sNJMlCixm(new zzlm(zzlnVar2, strM44884zyhKqkFVOX, urlM45619kFVOXoBRSAaY, null, null, zzlkVar));
        }
        return false;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zzhg m45154AaYbLdHgwGPDjtfZ() {
        zzhg zzhgVar = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar);
        return zzhgVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Clock mo45155jtfZsNJMlC() {
        return this.f48248YbLdHgwGPDjtfZsN;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x006b  */
    /* JADX WARN: Code duplicated, block: B:20:0x00af  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032 A[DONT_INVERT] */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45156xm(com.google.android.gms.internal.measurement.zzdd zzddVar) {
        zzjk zzjkVarM45190zyhKqkFVOX;
        Bundle bundle;
        zzhy zzhyVar = this.f48254qkFVOXoBRSAaY;
        m45121lCixm(zzhyVar);
        zzhyVar.mo44836puWeUzyhK();
        com.google.android.gms.internal.measurement.zzin zzinVarM45282zyhKqkFVOX = m45132OXoBRS().m45282zyhKqkFVOX();
        com.google.android.gms.internal.measurement.zzin zzinVar = com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE;
        zzql.m43856zyhKqkFVOX();
        zzfw zzfwVar = zzfx.f47969npuWeUzy;
        zzal zzalVar = this.f48232RSAaYb;
        boolean zM44673EcrQTnpuWeU = zzalVar.m44673EcrQTnpuWeU(null, zzfwVar);
        boolean z = zzinVarM45282zyhKqkFVOX == zzinVar;
        if (zM44673EcrQTnpuWeU) {
            zzpo zzpoVar = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar);
            if (zzpoVar.m45623ZsNJMlCixm()) {
                zzpo zzpoVar2 = this.f48235lCixm;
                m45122DjtfZsNJMl(zzpoVar2);
                zzpoVar2.mo44836puWeUzyhK();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                zzw zzwVar = new zzw(zzpoVar2.f48345zyhKqkFVOX);
                zzib zzibVar = zzpoVar2.f48345zyhKqkFVOX;
                ContextCompat.m4026fZsNJMl(zzibVar.f48247zyhKqkFVOX, zzwVar, intentFilter, 2);
                zzgt zzgtVar = zzibVar.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar);
                zzgtVar.m44927xm().m44911zyhKqkFVOX("Registered app receiver");
                if (z) {
                    m45132OXoBRS().m45281RSAaYbLdHgwGP(((Long) zzfx.f47973LdHgwGPDjtfZsNJM.m44837EcrQTnpuWeUzy(null)).longValue());
                }
            } else if (z) {
                z = true;
                zzpo zzpoVar3 = this.f48235lCixm;
                m45122DjtfZsNJMl(zzpoVar3);
                zzpoVar3.mo44836puWeUzyhK();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                zzw zzwVar2 = new zzw(zzpoVar3.f48345zyhKqkFVOX);
                zzib zzibVar2 = zzpoVar3.f48345zyhKqkFVOX;
                ContextCompat.m4026fZsNJMl(zzibVar2.f48247zyhKqkFVOX, zzwVar2, intentFilter2, 2);
                zzgt zzgtVar2 = zzibVar2.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar2);
                zzgtVar2.m44927xm().m44911zyhKqkFVOX("Registered app receiver");
                if (z) {
                    m45132OXoBRS().m45281RSAaYbLdHgwGP(((Long) zzfx.f47973LdHgwGPDjtfZsNJM.m44837EcrQTnpuWeUzy(null)).longValue());
                }
            }
        } else if (z) {
            z = true;
            zzpo zzpoVar4 = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar4);
            zzpoVar4.mo44836puWeUzyhK();
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            zzw zzwVar3 = new zzw(zzpoVar4.f48345zyhKqkFVOX);
            zzib zzibVar3 = zzpoVar4.f48345zyhKqkFVOX;
            ContextCompat.m4026fZsNJMl(zzibVar3.f48247zyhKqkFVOX, zzwVar3, intentFilter3, 2);
            zzgt zzgtVar3 = zzibVar3.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar3);
            zzgtVar3.m44927xm().m44911zyhKqkFVOX("Registered app receiver");
            if (z) {
                m45132OXoBRS().m45281RSAaYbLdHgwGP(((Long) zzfx.f47973LdHgwGPDjtfZsNJM.m44837EcrQTnpuWeUzy(null)).longValue());
            }
        }
        zzhg zzhgVar = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar);
        zzjk zzjkVarM45047sNJMlCixm = zzhgVar.m45047sNJMlCixm();
        int iM45194EcrQTnpuWeUzy = zzjkVarM45047sNJMlCixm.m45194EcrQTnpuWeUzy();
        zzjh zzjhVarM44669xb13f1487 = zzalVar.m44669xb13f1487("google_analytics_default_allow_ad_storage", false);
        zzjh zzjhVarM44669xb13f1488 = zzalVar.m44669xb13f1487("google_analytics_default_allow_analytics_storage", false);
        zzjh zzjhVar = zzjh.UNINITIALIZED;
        if (zzjhVarM44669xb13f1487 == zzjhVar && zzjhVarM44669xb13f1488 == zzjhVar) {
            if (!TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL())) {
                zzli zzliVar = this.f48242qkFVOXoB;
                m45123ixm(zzliVar);
                zzliVar.m45274oBRSAaYb(new zzjk(null, null, -10), false);
            }
            zzjkVarM45190zyhKqkFVOX = null;
        } else {
            m45122DjtfZsNJMl(zzhgVar);
            if (zzhgVar.m45053xm(-10)) {
                zzjkVarM45190zyhKqkFVOX = zzjk.m45190zyhKqkFVOX(zzjhVarM44669xb13f1487, zzjhVarM44669xb13f1488, -10);
            } else {
                if (!TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL()) && (iM45194EcrQTnpuWeUzy == 0 || iM45194EcrQTnpuWeUzy == 30 || iM45194EcrQTnpuWeUzy == 10 || iM45194EcrQTnpuWeUzy == 40)) {
                    zzli zzliVar2 = this.f48242qkFVOXoB;
                    m45123ixm(zzliVar2);
                    zzliVar2.m45274oBRSAaYb(new zzjk(null, null, -10), false);
                }
                zzjkVarM45190zyhKqkFVOX = null;
            }
        }
        if (zzjkVarM45190zyhKqkFVOX != null) {
            zzli zzliVar3 = this.f48242qkFVOXoB;
            m45123ixm(zzliVar3);
            zzliVar3.m45274oBRSAaYb(zzjkVarM45190zyhKqkFVOX, true);
            zzjkVarM45047sNJMlCixm = zzjkVarM45190zyhKqkFVOX;
        }
        zzli zzliVar4 = this.f48242qkFVOXoB;
        m45123ixm(zzliVar4);
        zzliVar4.m45247RSAaYbLdHgwGP(zzjkVarM45047sNJMlCixm);
        m45122DjtfZsNJMl(zzhgVar);
        int iM44799EcrQTnpuWeUzy = zzhgVar.m45046lCixm().m44799EcrQTnpuWeUzy();
        zzjh zzjhVarM44669xb13f1489 = zzalVar.m44669xb13f1487("google_analytics_default_allow_ad_personalization_signals", true);
        if (zzjhVarM44669xb13f1489 != zzjhVar) {
            zzgt zzgtVar4 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar4);
            zzgtVar4.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Default ad personalization consent from Manifest", zzjhVarM44669xb13f1489);
        }
        zzjh zzjhVarM44669xb13f14810 = zzalVar.m44669xb13f1487("google_analytics_default_allow_ad_user_data", true);
        if (zzjhVarM44669xb13f14810 != zzjhVar && zzjk.m45187lCixm(-10, iM44799EcrQTnpuWeUzy)) {
            m45123ixm(zzliVar4);
            zzliVar4.m45229AaYbLdH(zzaz.m44797zyhKqkFVOX(zzjhVarM44669xb13f14810, -10), true);
        } else if (!TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL()) && (iM44799EcrQTnpuWeUzy == 0 || iM44799EcrQTnpuWeUzy == 30)) {
            m45123ixm(zzliVar4);
            zzliVar4.m45229AaYbLdH(new zzaz((Boolean) null, -10, (Boolean) null, (String) null), true);
        } else if (TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL()) && zzddVar != null && (bundle = zzddVar.f46258RSAaY) != null && zzjk.m45187lCixm(30, iM44799EcrQTnpuWeUzy)) {
            zzaz zzazVarM44796puWeUzyhK = zzaz.m44796puWeUzyhK(bundle, 30);
            if (zzazVarM44796puWeUzyhK.m44801RSAaYb()) {
                m45123ixm(zzliVar4);
                zzliVar4.m45229AaYbLdH(zzazVarM44796puWeUzyhK, true);
            }
        }
        Boolean boolM44676XoBRSAaYbLdHgw = zzalVar.m44676XoBRSAaYbLdHgw("google_analytics_tcf_data_enabled");
        if (boolM44676XoBRSAaYbLdHgw == null || boolM44676XoBRSAaYbLdHgw.booleanValue()) {
            zzgt zzgtVar5 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar5);
            zzgtVar5.m44927xm().m44911zyhKqkFVOX("TCF client enabled.");
            m45123ixm(zzliVar4);
            zzliVar4.m45243DjtfZsNJMl();
            m45123ixm(zzliVar4);
            zzliVar4.m45265OXoBRSAaYbL();
        }
        m45122DjtfZsNJMl(zzhgVar);
        zzhd zzhdVar = zzhgVar.f48169jtfZsNJMlC;
        if (zzhdVar.m45036zyhKqkFVOX() == 0) {
            zzgt zzgtVar6 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar6);
            long j = this.f48258jtfZsNJMlC;
            zzgtVar6.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Persisting first open", Long.valueOf(j));
            m45122DjtfZsNJMl(zzhgVar);
            zzhdVar.m45035EcrQTnpuWeUzy(j);
        }
        m45123ixm(zzliVar4);
        zzliVar4.f48502OXoBRSAaYbL.m45660ixm();
        if (m45144qkFVOXoB()) {
            if (!TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL())) {
                zzpo zzpoVar5 = this.f48235lCixm;
                m45122DjtfZsNJMl(zzpoVar5);
                String strM44883OXoBRSAaYbL = m45142OXoBRSAa().m44883OXoBRSAaYbL();
                m45122DjtfZsNJMl(zzhgVar);
                zzhgVar.mo44836puWeUzyhK();
                if (zzpoVar5.m45608EcrQTnpuWeU(strM44883OXoBRSAaYbL, zzhgVar.m45044EcrQTnpuWeU().getString("gmp_app_id", null))) {
                    zzgt zzgtVar7 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar7);
                    zzgtVar7.m44920lCixm().m44911zyhKqkFVOX("Rechecking which service to use due to a GMP App Id change");
                    m45122DjtfZsNJMl(zzhgVar);
                    zzhgVar.mo44836puWeUzyhK();
                    Boolean boolM45050ixm = zzhgVar.m45050ixm();
                    SharedPreferences.Editor editorEdit = zzhgVar.m45044EcrQTnpuWeU().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolM45050ixm != null) {
                        zzhgVar.m45048DjtfZsNJMl(boolM45050ixm);
                    }
                    m45138zyhKqkFVO().m44890RSAaYbLdHgwGP();
                    this.f48255OXoBRSAaYbL.m45324VOXoBRSAa();
                    this.f48255OXoBRSAaYbL.m45334sNJMlCixm();
                    m45122DjtfZsNJMl(zzhgVar);
                    zzhdVar.m45035EcrQTnpuWeUzy(this.f48258jtfZsNJMlC);
                    m45122DjtfZsNJMl(zzhgVar);
                    zzhgVar.f48165puWeUzyhK.m45041EcrQTnpuWeUzy(null);
                }
                m45122DjtfZsNJMl(zzhgVar);
                String strM44883OXoBRSAaYbL2 = m45142OXoBRSAa().m44883OXoBRSAaYbL();
                zzhgVar.mo44836puWeUzyhK();
                SharedPreferences.Editor editorEdit2 = zzhgVar.m45044EcrQTnpuWeU().edit();
                editorEdit2.putString("gmp_app_id", strM44883OXoBRSAaYbL2);
                editorEdit2.apply();
            }
            m45122DjtfZsNJMl(zzhgVar);
            if (!zzhgVar.m45047sNJMlCixm().m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
                m45122DjtfZsNJMl(zzhgVar);
                zzhgVar.f48165puWeUzyhK.m45041EcrQTnpuWeUzy(null);
            }
            m45123ixm(zzliVar4);
            m45122DjtfZsNJMl(zzhgVar);
            zzliVar4.m45236zyhKqkFVO(zzhgVar.f48165puWeUzyhK.m45042zyhKqkFVOX());
            zzpo zzpoVar6 = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar6);
            try {
                zzpoVar6.f48345zyhKqkFVOX.f48247zyhKqkFVOX.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            } catch (ClassNotFoundException unused) {
                zzhg zzhgVar2 = this.f48257oBRSAaY;
                m45122DjtfZsNJMl(zzhgVar2);
                zzhf zzhfVar = zzhgVar2.f48158sNJMlCixm;
                if (!TextUtils.isEmpty(zzhfVar.m45042zyhKqkFVOX())) {
                    zzgt zzgtVar8 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar8);
                    zzgtVar8.m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Remote config removed with active feature rollouts");
                    m45122DjtfZsNJMl(zzhgVar2);
                    zzhfVar.m45041EcrQTnpuWeUzy(null);
                }
            }
            if (!TextUtils.isEmpty(m45142OXoBRSAa().m44883OXoBRSAaYbL())) {
                boolean zM45157qkFVOXoBRSAaY = m45157qkFVOXoBRSAaY();
                zzhg zzhgVar3 = this.f48257oBRSAaY;
                m45122DjtfZsNJMl(zzhgVar3);
                if (!zzhgVar3.m45051EcrQTnpuWeUz() && !this.f48232RSAaYb.m44683OXoBRSAa()) {
                    m45122DjtfZsNJMl(zzhgVar3);
                    zzhgVar3.m45056hKqkFVOX(!zM45157qkFVOXoBRSAaY);
                }
                if (zM45157qkFVOXoBRSAaY) {
                    zzli zzliVar5 = this.f48242qkFVOXoB;
                    m45123ixm(zzliVar5);
                    zzliVar5.m45231EcrQTnpuWeU();
                }
                zzob zzobVar = this.f48246puWeUzyhK;
                m45123ixm(zzobVar);
                zzobVar.f48719oBRSAaY.m45384zyhKqkFVOX();
                m45137XoBRSAaYbLdHgw().m45354zyhKqkFVOX(new AtomicReference());
                zznk zznkVarM45137XoBRSAaYbLdHgw = m45137XoBRSAaYbLdHgw();
                m45122DjtfZsNJMl(zzhgVar3);
                zznkVarM45137XoBRSAaYbLdHgw.m45351xm(zzhgVar3.f48164EcrQTnpuWeUz.m45034zyhKqkFVOX());
            }
        } else if (m45157qkFVOXoBRSAaY()) {
            zzpo zzpoVar7 = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar7);
            if (!zzpoVar7.m45637YbLdHgw("android.permission.INTERNET")) {
                zzgt zzgtVar9 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar9);
                zzgtVar9.m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("App is missing INTERNET permission");
            }
            m45122DjtfZsNJMl(zzpoVar7);
            if (!zzpoVar7.m45637YbLdHgw("android.permission.ACCESS_NETWORK_STATE")) {
                zzgt zzgtVar10 = this.f48252jtfZsNJMlC;
                m45121lCixm(zzgtVar10);
                zzgtVar10.m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("App is missing ACCESS_NETWORK_STATE permission");
            }
            Context context = this.f48247zyhKqkFVOX;
            if (!Wrappers.m28797zyhKqkFVOX(context).m28795qkFVOXoBRSAaY() && !this.f48232RSAaYb.m44684qkFVOXoB()) {
                if (!zzpo.m45598JMlC(context)) {
                    zzgt zzgtVar11 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar11);
                    zzgtVar11.m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("AppMeasurementReceiver not registered/enabled");
                }
                if (!zzpo.m45594zyhKqkFVO(context, false)) {
                    zzgt zzgtVar12 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar12);
                    zzgtVar12.m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("AppMeasurementService not registered/enabled");
                }
            }
            zzgt zzgtVar13 = this.f48252jtfZsNJMlC;
            m45121lCixm(zzgtVar13);
            zzgtVar13.m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Uploading is not possible. App measurement disabled");
        }
        zzql.m43856zyhKqkFVOX();
        if (this.f48232RSAaYb.m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
            zzpo zzpoVar8 = this.f48235lCixm;
            m45122DjtfZsNJMl(zzpoVar8);
            if (zzpoVar8.m45623ZsNJMlCixm()) {
                long jMax = Math.max(500L, ((((long) ((Integer) zzfx.f47894yhKqkFVOX.m44837EcrQTnpuWeUzy(null)).intValue()) * 1000) + ((long) new Random().nextInt(Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE))) - this.f48248YbLdHgwGPDjtfZsN.mo28735EcrQTnpuWeUzy());
                if (jMax > 500) {
                    zzgt zzgtVar14 = this.f48252jtfZsNJMlC;
                    m45121lCixm(zzgtVar14);
                    zzgtVar14.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                }
                zzli zzliVar6 = this.f48242qkFVOXoB;
                m45123ixm(zzliVar6);
                zzliVar6.m45256qkFVOXoB(jMax);
            }
        }
        zzhg zzhgVar4 = this.f48257oBRSAaY;
        m45122DjtfZsNJMl(zzhgVar4);
        zzhgVar4.f48155EcrQTnpuWeU.m45031EcrQTnpuWeUzy(true);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m45157qkFVOXoBRSAaY() {
        return m45149puWeUzyhK() == 0;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context mo45158oBRSAaY() {
        return this.f48247zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m45159VOXoBRSAaYb(boolean z) {
        this.f48259hKqkFVOX = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzgm m45160jtfZsNJMlC() {
        return this.f48233fZsNJMl;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgt m45161hKqkFVOX() {
        zzgt zzgtVar = this.f48252jtfZsNJMlC;
        if (zzgtVar == null || !zzgtVar.m45178YbLdHgwGPDjtfZsN()) {
            return null;
        }
        return zzgtVar;
    }
}
