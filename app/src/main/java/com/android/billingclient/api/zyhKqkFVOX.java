package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.fragment.app.zb.TmKfQlOa;
import com.android.billingclient.api.zyhKqkFVOX;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.C0705hG;
import com.dev47apps.obsdroidcam.C0756ie;
import com.dev47apps.obsdroidcam.C0799je;
import com.dev47apps.obsdroidcam.C0882lF;
import com.dev47apps.obsdroidcam.C1197sF;
import com.dev47apps.obsdroidcam.C1550yhKqkFVOXoB;
import com.dev47apps.obsdroidcam.C2543fZsNJMlCixm;
import com.dev47apps.obsdroidcam.CallableC0391aF;
import com.dev47apps.obsdroidcam.Do;
import com.dev47apps.obsdroidcam.GH;
import com.dev47apps.obsdroidcam.InterfaceC0443be;
import com.dev47apps.obsdroidcam.InterfaceC0487ce;
import com.dev47apps.obsdroidcam.InterfaceC0704hF;
import com.dev47apps.obsdroidcam.InterfaceC1248td;
import com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2389Cixm;
import com.dev47apps.obsdroidcam.KqkFVOXoBR;
import com.dev47apps.obsdroidcam.PF;
import com.dev47apps.obsdroidcam.QF;
import com.dev47apps.obsdroidcam.ServiceConnectionC1017oF;
import com.dev47apps.obsdroidcam.VF;
import com.dev47apps.obsdroidcam.YE;
import com.dev47apps.obsdroidcam.YF;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.internal.play_billing.zza;
import com.google.android.gms.internal.play_billing.zzam;
import com.google.android.gms.internal.play_billing.zzaz;
import com.google.android.gms.internal.play_billing.zzbh;
import com.google.android.gms.internal.play_billing.zzbk;
import com.google.android.gms.internal.play_billing.zzbs;
import com.google.android.gms.internal.play_billing.zzbx;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzct;
import com.google.android.gms.internal.play_billing.zzcy;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzio;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjt;
import com.google.android.gms.internal.play_billing.zzp;
import com.google.android.gms.internal.play_billing.zzr;
import com.google.android.gms.internal.play_billing.zzu;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class zyhKqkFVOX extends BillingClient {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile int f16282EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f16283DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f16284lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f16285RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public volatile ServiceConnectionC1017oF f16286fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f16287EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile zzam f16288lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ExecutorService f16289EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f16290VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f16291RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public zzbk f16292XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f16293zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f16294lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public volatile InterfaceC1920RSAaYbLdHgwGPDjt f16295ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f16296sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f16297DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f16298RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f16299qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Long f16300Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f16301ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f16302ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f16303EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public QF f16304puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f16305zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f16306YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f16307LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f16308zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f16309AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile GH f16310jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f16311xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Context f16312qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f16313OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f16314zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Handler f16315oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public RSAaYb f16316jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f16317hKqkFVOX;

    public zyhKqkFVOX(String str, Context context, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        this.f16305zyhKqkFVOX = new Object();
        this.f16282EcrQTnpuWeUzy = 0;
        this.f16315oBRSAaY = new Handler(Looper.getMainLooper());
        this.f16299qkFVOXoB = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f16300Cixm = lValueOf;
        this.f16292XoBRSAaYbLdHgw = zzaz.m43935zyhKqkFVOX();
        this.f16302ixm = "8.1.0";
        String strM16236Cixm = m16236Cixm();
        this.f16285RSAaYb = strM16236Cixm;
        this.f16312qkFVOXoBRSAaY = context.getApplicationContext();
        zzio zzioVarM44526sNJMlCixm = zziq.m44526sNJMlCixm();
        zzioVarM44526sNJMlCixm.m44500EcrQTnpuWeU("8.1.0");
        if (strM16236Cixm != null) {
            zzioVarM44526sNJMlCixm.m44505Cixm(strM16236Cixm);
        }
        zzioVarM44526sNJMlCixm.m44508AaYbLdHgwGPDjtfZ(this.f16312qkFVOXoBRSAaY.getPackageName());
        zzioVarM44526sNJMlCixm.m44503lCixm(lValueOf.longValue());
        zzioVarM44526sNJMlCixm.m44499lCixm(builder.f16197jtfZsNJMlC);
        zzioVarM44526sNJMlCixm.m44511zyhKqkFVOX(Build.VERSION.SDK_INT);
        zzioVarM44526sNJMlCixm.m44504sNJMlCixm(828052417L);
        m16243kFVOXoBRSAaY(zzioVarM44526sNJMlCixm, context);
        try {
            zzioVarM44526sNJMlCixm.m44510OXoBRSAaYbL(this.f16312qkFVOXoBRSAaY.getPackageManager().getPackageInfo(this.f16312qkFVOXoBRSAaY.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Error getting app version code.", th);
        }
        this.f16304puWeUzyhK = new VF(this.f16312qkFVOXoBRSAaY, (zziq) zzioVarM44526sNJMlCixm.m44219DjtfZs());
        this.f16312qkFVOXoBRSAaY.getPackageName();
        this.f16293zyhKqkFVO = builder.f16197jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m16233xb13f1487(zyhKqkFVOX zyhkqkfvox, int i) {
        zyhkqkfvox.f16299qkFVOXoB = i;
        zyhkqkfvox.f16307LdHgwGPDjtfZsNJM = i >= 26;
        zyhkqkfvox.f16291RSAaY = i >= 24;
        zyhkqkfvox.f16290VOXoBRSAa = i >= 23;
        zyhkqkfvox.f16303EcrQTnpuWeUz = i >= 22;
        zyhkqkfvox.f16317hKqkFVOX = i >= 21;
        zyhkqkfvox.f16309AaYbLdHgwGPDjtfZ = i >= 20;
        zyhkqkfvox.f16296sNJMlCixm = i >= 19;
        zyhkqkfvox.f16311xm = i >= 18;
        zyhkqkfvox.f16294lCixm = i >= 17;
        zyhkqkfvox.f16301ixm = i >= 16;
        zyhkqkfvox.f16297DjtfZsNJMl = i >= 15;
        zyhkqkfvox.f16313OXoBRSAaYbL = i >= 14;
        zyhkqkfvox.f16314zyhKqkFVOX = i >= 12;
        zyhkqkfvox.f16287EcrQTnpuWeU = i >= 9;
        zyhkqkfvox.f16298RSAaYbLdHgwGP = i >= 8;
        zyhkqkfvox.f16308zyhKq = i >= 6;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static /* synthetic */ void m16234EcrQTnpuWeU(zyhKqkFVOX zyhkqkfvox, InterfaceC1248td interfaceC1248td) {
        zzic zzicVar = zzic.EXECUTE_ASYNC_TIMEOUT;
        ixm ixmVar = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 7, ixmVar);
        interfaceC1248td.mo21451zyhKqkFVOX(ixmVar, new C0756ie(zzbs.m43973OXoBRSAaYbL(), zzbs.m43973OXoBRSAaYbL()));
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ ixm m16235LdHgwGPDj(Exception exc) {
        return exc instanceof DeadObjectException ? puWeUzyhK.f16254fZsNJMl : puWeUzyhK.f16268puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static String m16236Cixm() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static final void m16243kFVOXoBRSAaY(zzio zzioVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzioVar.m44502zyhKqkFVO((int) (memoryInfo.totalMem / 1048576));
                zzioVar.m44513hKqkFVOX(Build.BRAND);
                zzioVar.m44512jtfZsNJMlC(Build.MODEL);
                zzioVar.m44507LdHgwGPDjtfZsNJM(Build.MANUFACTURER);
                zzioVar.m44501VOXoBRSAa(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            zzc.m44000zyhKq("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static /* synthetic */ Object m16245hKqkFVO(zyhKqkFVOX zyhkqkfvox, int i, zzp zzpVar) {
        zyhkqkfvox.m16290ZsNJMlCixm(new C0882lF(zyhkqkfvox, zzpVar), i);
        return "reconnectIfNeeded";
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public static /* synthetic */ Object m16247zyhKq(zyhKqkFVOX zyhkqkfvox, InterfaceC2389Cixm interfaceC2389Cixm, C1550yhKqkFVOXoB c1550yhKqkFVOXoB) {
        zyhkqkfvox.m16289SAaYbLdH(interfaceC2389Cixm, c1550yhKqkFVOXoB);
        return null;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m16249x6428a58a(zyhKqkFVOX zyhkqkfvox) {
        boolean z;
        synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
            z = true;
            if (zyhkqkfvox.f16282EcrQTnpuWeUzy != 1) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final String m16250OXoBRSAa(int i) {
        if (i == 0) {
            return "DISCONNECTED";
        }
        if (i != 1) {
            return i != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static /* synthetic */ void m16251RSAaYbLdHgwGP(zyhKqkFVOX zyhkqkfvox, InterfaceC2389Cixm interfaceC2389Cixm) {
        zzic zzicVar = zzic.EXECUTE_ASYNC_TIMEOUT;
        ixm ixmVar = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 3, ixmVar);
        interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVar);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* synthetic */ void m16252qkFVOXoB(zyhKqkFVOX zyhkqkfvox, KqkFVOXoBR kqkFVOXoBR, C2543fZsNJMlCixm c2543fZsNJMlCixm) {
        zzic zzicVar = zzic.EXECUTE_ASYNC_TIMEOUT;
        ixm ixmVar = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 4, ixmVar);
        kqkFVOXoBR.mo23262zyhKqkFVOX(ixmVar, c2543fZsNJMlCixm.m25988zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m16254sNJMlCixm(zyhKqkFVOX zyhkqkfvox, int i) {
        if (i != 0) {
            zyhkqkfvox.m16287zyhKqkFVO(0);
            return;
        }
        synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
            try {
                if (zyhkqkfvox.f16282EcrQTnpuWeUzy == 3) {
                    return;
                }
                zyhkqkfvox.m16287zyhKqkFVO(2);
                GH gh = zyhkqkfvox.f16310jtfZsNJMlC != null ? zyhkqkfvox.f16310jtfZsNJMlC : null;
                if (gh != null) {
                    gh.m17562qkFVOXoBRSAaY(zyhkqkfvox.f16317hKqkFVOX);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public static /* synthetic */ Object m16258EcrQTnpuWeUzyhK(zyhKqkFVOX zyhkqkfvox, KqkFVOXoBR kqkFVOXoBR, C2543fZsNJMlCixm c2543fZsNJMlCixm) throws Throwable {
        if (zyhkqkfvox.m16286XoBRSAaYbLdHgw(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) {
            zyhkqkfvox.m16301AaYbLdHgwGPDjtfZ(c2543fZsNJMlCixm, kqkFVOXoBR);
            return null;
        }
        zzic zzicVar = zzic.SERVICE_CONNECTION_NOT_READY;
        ixm ixmVar = puWeUzyhK.f16254fZsNJMl;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 4, ixmVar);
        kqkFVOXoBR.mo23262zyhKqkFVOX(ixmVar, c2543fZsNJMlCixm.m25988zyhKqkFVOX());
        return null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ void m16262zyhKq(zyhKqkFVOX zyhkqkfvox, InterfaceC0443be interfaceC0443be) {
        zzic zzicVar = zzic.EXECUTE_ASYNC_TIMEOUT;
        ixm ixmVar = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 9, ixmVar);
        interfaceC0443be.mo19709zyhKqkFVOX(ixmVar, zzbs.m43973OXoBRSAaYbL());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ void m16268zyhKqkFVOX(zyhKqkFVOX zyhkqkfvox, ixm ixmVar) {
        if (zyhkqkfvox.f16310jtfZsNJMlC.m17560RSAaYb() != null) {
            zyhkqkfvox.f16310jtfZsNJMlC.m17560RSAaYb().mo19753zyhKqkFVOX(ixmVar, null);
        } else {
            zzc.m43995qkFVOXoB("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static /* synthetic */ Object m16272x9b5a29ab(zyhKqkFVOX zyhkqkfvox, InterfaceC1248td interfaceC1248td, jtfZsNJMlC jtfzsnjmlc) {
        if (!zyhkqkfvox.m16286XoBRSAaYbLdHgw(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) {
            zzic zzicVar = zzic.SERVICE_CONNECTION_NOT_READY;
            ixm ixmVar = puWeUzyhK.f16254fZsNJMl;
            zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 7, ixmVar);
            interfaceC1248td.mo21451zyhKqkFVOX(ixmVar, new C0756ie(zzbs.m43973OXoBRSAaYbL(), zzbs.m43973OXoBRSAaYbL()));
            return null;
        }
        if (zyhkqkfvox.f16294lCixm) {
            C1197sF c1197sFM16306oBRSAaYbLdHgwGPD = zyhkqkfvox.m16306oBRSAaYbLdHgwGPD(jtfzsnjmlc);
            interfaceC1248td.mo21451zyhKqkFVOX(puWeUzyhK.m16228zyhKqkFVOX(c1197sFM16306oBRSAaYbLdHgwGPD.m21357zyhKqkFVOX(), c1197sFM16306oBRSAaYbLdHgwGPD.m21354EcrQTnpuWeUzy()), new C0756ie(c1197sFM16306oBRSAaYbLdHgwGPD.m21356ixm(), c1197sFM16306oBRSAaYbLdHgwGPD.m21355RSAaYb()));
            return null;
        }
        zzc.m43995qkFVOXoB("BillingClient", "Querying product details is not supported.");
        zzic zzicVar2 = zzic.PRODUCT_DETAILS_NOT_SUPPORTED;
        ixm ixmVar2 = puWeUzyhK.f16277OXoBRSAaYbL;
        zyhkqkfvox.m16275hKqkFVOXoB(zzicVar2, 7, ixmVar2);
        interfaceC1248td.mo21451zyhKqkFVOX(ixmVar2, new C0756ie(zzbs.m43973OXoBRSAaYbL(), zzbs.m43973OXoBRSAaYbL()));
        return null;
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo16138EcrQTnpuWeUzy(final C2543fZsNJMlCixm c2543fZsNJMlCixm, final KqkFVOXoBR kqkFVOXoBR) {
        if (m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.EE
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                zyhKqkFVOX.m16258EcrQTnpuWeUzyhK(this.f16771zyhKqkFVOX, kqkFVOXoBR, c2543fZsNJMlCixm);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.dev47apps.obsdroidcam.FE
            @Override // java.lang.Runnable
            public final void run() {
                zyhKqkFVOX.m16252qkFVOXoB(this.f16861hKqkFVOX, kqkFVOXoBR, c2543fZsNJMlCixm);
            }
        }, m16296YbLdHgwG(), m16298YbLdHgwGPDjtfZsN()) == null) {
            ixm ixmVarM16292Cixm = m16292Cixm();
            m16275hKqkFVOXoB(zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, ixmVarM16292Cixm);
            kqkFVOXoBR.mo23262zyhKqkFVOX(ixmVarM16292Cixm, c2543fZsNJMlCixm.m25988zyhKqkFVOX());
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final C1197sF m16273vIEcrQTnpuWeU(ixm ixmVar, zzic zzicVar, String str, Exception exc) {
        zzc.m44000zyhKq("BillingClient", str, exc);
        m16279x30d4d93a(zzicVar, 7, ixmVar, PF.m18431zyhKqkFVOX(exc));
        return new C1197sF(ixmVar.m16222ixm(), ixmVar.m16223zyhKqkFVOX(), new ArrayList(), new ArrayList());
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final QF m16274yhKqkFVOX() {
        return this.f16304puWeUzyhK;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void m16275hKqkFVOXoB(zzic zzicVar, int i, ixm ixmVar) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            m16283VOXoBRSAa(PF.m18429EcrQTnpuWeUzy(zzicVar, i, ixmVar, null, zzij.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final synchronized void m16276lCixm() {
        ExecutorService executorService = this.f16289EcrQTnpuWeU;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f16289EcrQTnpuWeU = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fe  */
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final C0705hG m16277EcrQTnpuW(String str, boolean z, int i) {
        zzam zzamVar;
        int i2;
        int i3;
        Bundle bundleMo43920ZsNJMlC;
        ixm ixmVarM16227zyhKqkFVOX;
        zzic zzicVar;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        boolean z2;
        Purchase purchase;
        zyhKqkFVOX zyhkqkfvox = this;
        zzc.m43989DjtfZs("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z3 = zyhkqkfvox.f16287EcrQTnpuWeU;
        boolean z4 = zyhkqkfvox.f16296sNJMlCixm;
        boolean zM16214zyhKqkFVOX = zyhkqkfvox.f16316jtfZsNJMlC.m16214zyhKqkFVOX();
        boolean zM16213EcrQTnpuWeUzy = zyhkqkfvox.f16316jtfZsNJMlC.m16213EcrQTnpuWeUzy();
        long jLongValue = zyhkqkfvox.f16300Cixm.longValue();
        Bundle bundle = new Bundle();
        zzc.m43996ixm(bundle, zyhkqkfvox.f16302ixm, zyhkqkfvox.f16285RSAaYb, jLongValue);
        if (z3 && zM16214zyhKqkFVOX) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z4 && zM16213EcrQTnpuWeUzy) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
                    zzamVar = zyhkqkfvox.f16288lCixm;
                }
                if (zzamVar == null) {
                    return zyhkqkfvox.m16303JMlC(9, puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (z && !zyhkqkfvox.f16307LdHgwGPDjtfZsNJM) {
                    return zyhkqkfvox.m16303JMlC(9, puWeUzyhK.f16261sNJMlCixm, zzic.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, "Include suspended subscriptions is not supported", null);
                }
                if (zyhkqkfvox.f16287EcrQTnpuWeU) {
                    if (zyhkqkfvox.f16307LdHgwGPDjtfZsNJM) {
                        i3 = 26;
                    } else if (zyhkqkfvox.f16291RSAaY) {
                        i3 = 24;
                    } else {
                        if (zyhkqkfvox.f16296sNJMlCixm) {
                            i3 = 19;
                        } else {
                            i2 = 9;
                        }
                        bundleMo43920ZsNJMlC = zzamVar.mo43920ZsNJMlC(i2, zyhkqkfvox.f16312qkFVOXoBRSAaY.getPackageName(), str, string, bundle);
                    }
                    i2 = i3;
                    bundleMo43920ZsNJMlC = zzamVar.mo43920ZsNJMlC(i2, zyhkqkfvox.f16312qkFVOXoBRSAaY.getPackageName(), str, string, bundle);
                } else {
                    bundleMo43920ZsNJMlC = zzamVar.mo43914kFVOXoBRSA(3, zyhkqkfvox.f16312qkFVOXoBRSAaY.getPackageName(), str, string);
                }
                ixm ixmVar = puWeUzyhK.f16268puWeUzyhK;
                if (bundleMo43920ZsNJMlC == null) {
                    zzc.m43995qkFVOXoB("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    zzicVar = zzic.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iM43988EcrQTnpuWeUzy = zzc.m43988EcrQTnpuWeUzy(bundleMo43920ZsNJMlC, "BillingClient");
                    String strM43993lCixm = zzc.m43993lCixm(bundleMo43920ZsNJMlC, "BillingClient");
                    ixm.zyhKqkFVOX zyhkqkfvoxM16217RSAaYb = ixm.m16217RSAaYb();
                    zyhkqkfvoxM16217RSAaYb.m16225RSAaYb(iM43988EcrQTnpuWeUzy);
                    zyhkqkfvoxM16217RSAaYb.m16224EcrQTnpuWeUzy(strM43993lCixm);
                    ixmVarM16227zyhKqkFVOX = zyhkqkfvoxM16217RSAaYb.m16227zyhKqkFVOX();
                    if (iM43988EcrQTnpuWeUzy != 0) {
                        zzc.m43995qkFVOXoB("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iM43988EcrQTnpuWeUzy)));
                        zzicVar = zzic.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleMo43920ZsNJMlC.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleMo43920ZsNJMlC.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleMo43920ZsNJMlC.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            zzc.m43995qkFVOXoB("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            zzicVar = zzic.NULL_SKUS_LIST;
                        } else if (stringArrayList5 == null) {
                            zzc.m43995qkFVOXoB("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            zzicVar = zzic.NULL_PURCHASES_LIST;
                        } else if (stringArrayList6 == null) {
                            zzc.m43995qkFVOXoB("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            zzicVar = zzic.NULL_SIGNATURES_LIST;
                        } else {
                            ixmVarM16227zyhKqkFVOX = puWeUzyhK.f16256lCixm;
                            zzicVar = zzic.REASON_UNSPECIFIED;
                        }
                    } else {
                        zzc.m43995qkFVOXoB("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        zzicVar = zzic.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (ixmVarM16227zyhKqkFVOX != puWeUzyhK.f16256lCixm) {
                        return zyhkqkfvox.m16303JMlC(9, ixmVarM16227zyhKqkFVOX, zzicVar, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z2 = false;
                    for (int i4 = 0; i4 < stringArrayList2.size(); i4++) {
                        String str2 = stringArrayList2.get(i4);
                        String str3 = stringArrayList3.get(i4);
                        zzc.m43989DjtfZs("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i4))));
                        try {
                            purchase = new Purchase(str2, str3);
                            if (TextUtils.isEmpty(purchase.m16167jtfZsNJMlC())) {
                                zzc.m43995qkFVOXoB("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e) {
                            return m16303JMlC(9, puWeUzyhK.f16268puWeUzyhK, zzic.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e);
                        }
                    }
                    zyhkqkfvox = this;
                    if (z2) {
                        zyhkqkfvox.m16275hKqkFVOXoB(zzic.EMPTY_PURCHASE_TOKEN, 9, ixmVar);
                    }
                    string = bundleMo43920ZsNJMlC.getString("INAPP_CONTINUATION_TOKEN");
                    zzc.m43989DjtfZs("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                ixmVarM16227zyhKqkFVOX = ixmVar;
                if (ixmVarM16227zyhKqkFVOX != puWeUzyhK.f16256lCixm) {
                    return zyhkqkfvox.m16303JMlC(9, ixmVarM16227zyhKqkFVOX, zzicVar, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleMo43920ZsNJMlC.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z2 = false;
                while (i4 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i4);
                    String str5 = stringArrayList3.get(i4);
                    zzc.m43989DjtfZs("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i4))));
                    purchase = new Purchase(str4, str5);
                    if (TextUtils.isEmpty(purchase.m16167jtfZsNJMlC())) {
                        zzc.m43995qkFVOXoB("BillingClient", "BUG: empty/null token!");
                        z2 = true;
                    }
                    arrayList.add(purchase);
                }
                zyhkqkfvox = this;
                if (z2) {
                    zyhkqkfvox.m16275hKqkFVOXoB(zzic.EMPTY_PURCHASE_TOKEN, 9, ixmVar);
                }
                string = bundleMo43920ZsNJMlC.getString("INAPP_CONTINUATION_TOKEN");
                zzc.m43989DjtfZs("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e2) {
                return m16303JMlC(9, puWeUzyhK.f16254fZsNJMl, zzic.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e2);
            } catch (Exception e3) {
                return zyhkqkfvox.m16303JMlC(9, puWeUzyhK.f16268puWeUzyhK, zzic.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e3);
            }
        } while (!TextUtils.isEmpty(string));
        return new C0705hG(puWeUzyhK.f16256lCixm, arrayList);
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo16139RSAaYb() {
        if (this.f16293zyhKqkFVO) {
            return true;
        }
        return m16288eUzyhK();
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final ixm m16278(int i) {
        zzc.m43989DjtfZs("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzhx zzhxVarM44476EcrQTnpuWeU = zzhz.m44476EcrQTnpuWeU();
        zzhxVarM44476EcrQTnpuWeU.m44471lCixm(6);
        zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
        zzjrVarM44565lCixm.m44561lCixm(true);
        zzjrVarM44565lCixm.m44564zyhKqkFVOX(i > 0);
        zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i);
        zzhxVarM44476EcrQTnpuWeU.m44472ixm(zzjrVarM44565lCixm);
        m16299LdHgwGPDjtfZsNJM((zzhz) zzhxVarM44476EcrQTnpuWeU.m44219DjtfZs());
        return puWeUzyhK.f16256lCixm;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m16279x30d4d93a(zzic zzicVar, int i, ixm ixmVar, String str) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            m16283VOXoBRSAa(PF.m18429EcrQTnpuWeUzy(zzicVar, i, ixmVar, str, zzij.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m16280fZsNJMl(Context context, InterfaceC0487ce interfaceC0487ce, RSAaYb rSAaYb, InterfaceC0704hF interfaceC0704hF, String str, QF qf, BillingClient.Builder builder) {
        this.f16312qkFVOXoBRSAaY = context.getApplicationContext();
        zzio zzioVarM44526sNJMlCixm = zziq.m44526sNJMlCixm();
        zzioVarM44526sNJMlCixm.m44500EcrQTnpuWeU(str);
        String str2 = this.f16285RSAaYb;
        if (str2 != null) {
            zzioVarM44526sNJMlCixm.m44505Cixm(str2);
        }
        zzioVarM44526sNJMlCixm.m44508AaYbLdHgwGPDjtfZ(this.f16312qkFVOXoBRSAaY.getPackageName());
        zzioVarM44526sNJMlCixm.m44503lCixm(this.f16300Cixm.longValue());
        zzioVarM44526sNJMlCixm.m44499lCixm(builder.f16197jtfZsNJMlC);
        zzioVarM44526sNJMlCixm.m44511zyhKqkFVOX(Build.VERSION.SDK_INT);
        zzioVarM44526sNJMlCixm.m44504sNJMlCixm(828052417L);
        m16243kFVOXoBRSAaY(zzioVarM44526sNJMlCixm, context);
        try {
            zzioVarM44526sNJMlCixm.m44510OXoBRSAaYbL(this.f16312qkFVOXoBRSAaY.getPackageManager().getPackageInfo(this.f16312qkFVOXoBRSAaY.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Error getting app version code.", th);
        }
        if (qf != null) {
            this.f16304puWeUzyhK = qf;
        } else {
            this.f16304puWeUzyhK = new VF(this.f16312qkFVOXoBRSAaY, (zziq) zzioVarM44526sNJMlCixm.m44219DjtfZs());
        }
        if (interfaceC0487ce == null) {
            zzc.m43995qkFVOXoB("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f16310jtfZsNJMlC = new GH(this.f16312qkFVOXoBRSAaY, interfaceC0487ce, null, interfaceC0704hF, null, this.f16304puWeUzyhK);
        this.f16316jtfZsNJMlC = rSAaYb;
        this.f16284lCixm = interfaceC0704hF != null;
        this.f16312qkFVOXoBRSAaY.getPackageName();
        this.f16293zyhKqkFVO = builder.f16197jtfZsNJMlC;
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo16140lCixm(InterfaceC1920RSAaYbLdHgwGPDjt interfaceC1920RSAaYbLdHgwGPDjt) {
        m16290ZsNJMlCixm(interfaceC1920RSAaYbLdHgwGPDjt, 0);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m16281AaYbLdH(zzic zzicVar, int i, ixm ixmVar, long j, boolean z) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            m16285RSAaY(PF.m18429EcrQTnpuWeUzy(zzicVar, 2, ixmVar, null, zzij.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m16282EcrQTnpuWeU() {
        synchronized (this.f16305zyhKqkFVOX) {
            if (this.f16286fZsNJMl != null) {
                try {
                    this.f16312qkFVOXoBRSAaY.unbindService(this.f16286fZsNJMl);
                    this.f16288lCixm = null;
                    this.f16286fZsNJMl = null;
                } catch (Throwable th) {
                    try {
                        zzc.m44000zyhKq("BillingClient", "There was an exception while unbinding service!", th);
                        this.f16288lCixm = null;
                        this.f16286fZsNJMl = null;
                    } catch (Throwable th2) {
                        this.f16288lCixm = null;
                        this.f16286fZsNJMl = null;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m16283VOXoBRSAa(zzhv zzhvVar) {
        try {
            this.f16304puWeUzyhK.mo18636qkFVOXoBRSAaY(zzhvVar, this.f16299qkFVOXoB);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final /* synthetic */ Bundle m16284LdHgwGPDjtfZ(int i, String str, String str2, EcrQTnpuWeUzy ecrQTnpuWeUzy, Bundle bundle) {
        zzam zzamVar;
        try {
            synchronized (this.f16305zyhKqkFVOX) {
                zzamVar = this.f16288lCixm;
            }
            return zzamVar == null ? zzc.m43990RSAaYb(puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL) : zzamVar.mo43916yhKqkFVO(i, this.f16312qkFVOXoBRSAaY.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e) {
            return zzc.m44003oBRSAaY(puWeUzyhK.f16254fZsNJMl, zzic.LAUNCH_BILLING_FLOW_EXCEPTION, PF.m18431zyhKqkFVOX(e));
        } catch (Exception e2) {
            return zzc.m44003oBRSAaY(puWeUzyhK.f16268puWeUzyhK, zzic.LAUNCH_BILLING_FLOW_EXCEPTION, PF.m18431zyhKqkFVOX(e2));
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m16285RSAaY(zzhv zzhvVar, long j, boolean z) {
        try {
            this.f16304puWeUzyhK.mo18628RSAaYb(zzhvVar, this.f16299qkFVOXoB, j, z);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m16286XoBRSAaYbLdHgw(long j) {
        zzbh zzbhVarM43946EcrQTnpuWeUzy = zzbh.m43946EcrQTnpuWeUzy(this.f16292XoBRSAaYbLdHgw);
        long jM43950zyhKqkFVOX = 30000;
        for (int i = 1; i <= 3; i++) {
            try {
                long jMax = Math.max(0L, jM43950zyhKqkFVOX);
                if (jMax <= 0) {
                    zzc.m43995qkFVOXoB("BillingClient", "No time remaining for reconnection attempt.");
                    return m16288eUzyhK();
                }
                ixm ixmVar = (ixm) m16300MlCixm(i).get(jMax, TimeUnit.MILLISECONDS);
                if (ixmVar.m16222ixm() == 0) {
                    zzc.m43989DjtfZs("BillingClient", "Reconnection succeeded with result: " + ixmVar.m16222ixm());
                    return m16288eUzyhK();
                }
                zzc.m43995qkFVOXoB("BillingClient", "Reconnection failed with result: " + ixmVar.m16222ixm());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jM43950zyhKqkFVOX = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL - zzbhVarM43946EcrQTnpuWeUzy.m43950zyhKqkFVOX(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (jM43950zyhKqkFVOX < jPow) {
                    zzc.m43995qkFVOXoB("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return m16288eUzyhK();
                }
                if (i < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jM43950zyhKqkFVOX = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL - zzbhVarM43946EcrQTnpuWeUzy.m43950zyhKqkFVOX(timeUnit);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        zzc.m44000zyhKq("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                zzc.m44000zyhKq("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        zzc.m43995qkFVOXoB("BillingClient", "Max retries reached.");
        return m16288eUzyhK();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m16287zyhKqkFVO(int i) {
        synchronized (this.f16305zyhKqkFVOX) {
            try {
                if (this.f16282EcrQTnpuWeUzy == 3) {
                    return;
                }
                zzc.m43989DjtfZs("BillingClient", "Setting clientState from " + m16250OXoBRSAa(this.f16282EcrQTnpuWeUzy) + " to " + m16250OXoBRSAa(i));
                this.f16282EcrQTnpuWeUzy = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean m16288eUzyhK() {
        boolean z;
        synchronized (this.f16305zyhKqkFVOX) {
            try {
                z = false;
                if (this.f16282EcrQTnpuWeUzy == 2 && this.f16288lCixm != null && this.f16286fZsNJMl != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final /* synthetic */ Object m16289SAaYbLdH(InterfaceC2389Cixm interfaceC2389Cixm, C1550yhKqkFVOXoB c1550yhKqkFVOXoB) {
        zzam zzamVar;
        try {
            if (!m16286XoBRSAaYbLdHgw(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) {
                zzic zzicVar = zzic.SERVICE_CONNECTION_NOT_READY;
                ixm ixmVar = puWeUzyhK.f16254fZsNJMl;
                m16275hKqkFVOXoB(zzicVar, 3, ixmVar);
                interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVar);
            } else if (TextUtils.isEmpty(c1550yhKqkFVOXoB.m22150zyhKqkFVOX())) {
                zzc.m43995qkFVOXoB("BillingClient", "Please provide a valid purchase token.");
                zzic zzicVar2 = zzic.EMPTY_PURCHASE_TOKEN;
                ixm ixmVar2 = puWeUzyhK.f16276qkFVOXoBRSAaY;
                m16275hKqkFVOXoB(zzicVar2, 3, ixmVar2);
                interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVar2);
            } else if (this.f16287EcrQTnpuWeU) {
                synchronized (this.f16305zyhKqkFVOX) {
                    zzamVar = this.f16288lCixm;
                }
                if (zzamVar != null) {
                    String packageName = this.f16312qkFVOXoBRSAaY.getPackageName();
                    String strM22150zyhKqkFVOX = c1550yhKqkFVOXoB.m22150zyhKqkFVOX();
                    String str = this.f16302ixm;
                    String str2 = this.f16285RSAaYb;
                    long jLongValue = this.f16300Cixm.longValue();
                    int i = zzc.f46978zyhKqkFVOX;
                    Bundle bundle = new Bundle();
                    zzc.m43996ixm(bundle, str, str2, jLongValue);
                    Bundle bundleMo43923 = zzamVar.mo43923(9, packageName, strM22150zyhKqkFVOX, bundle);
                    interfaceC2389Cixm.mo25524zyhKqkFVOX(puWeUzyhK.m16228zyhKqkFVOX(zzc.m43988EcrQTnpuWeUzy(bundleMo43923, "BillingClient"), zzc.m43993lCixm(bundleMo43923, "BillingClient")));
                    return null;
                }
                m16309hKqkFVOX(interfaceC2389Cixm, puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL, null);
            } else {
                zzic zzicVar3 = zzic.API_VERSION_NOT_V9;
                ixm ixmVar3 = puWeUzyhK.f16269zyhKqkFVOX;
                m16275hKqkFVOXoB(zzicVar3, 3, ixmVar3);
                interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVar3);
            }
            return null;
        } catch (DeadObjectException e) {
            m16309hKqkFVOX(interfaceC2389Cixm, puWeUzyhK.f16254fZsNJMl, zzic.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
            return null;
        } catch (Exception e2) {
            m16309hKqkFVOX(interfaceC2389Cixm, puWeUzyhK.f16268puWeUzyhK, zzic.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m16291YbLdHgwGPDjtfZsN(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f16315oBRSAaY.post(runnable);
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final ixm m16292Cixm() {
        int[] iArr = {0, 3};
        synchronized (this.f16305zyhKqkFVOX) {
            for (int i = 0; i < 2; i++) {
                if (this.f16282EcrQTnpuWeUzy == iArr[i]) {
                    return puWeUzyhK.f16254fZsNJMl;
                }
            }
            return puWeUzyhK.f16268puWeUzyhK;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m16293Cixm(long j) {
        try {
            ixm ixmVar = (ixm) m16300MlCixm(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (ixmVar.m16222ixm() == 0) {
                zzc.m43989DjtfZs("BillingClient", "Reconnection succeeded with result: " + ixmVar.m16222ixm());
            } else {
                zzc.m43995qkFVOXoB("BillingClient", "Reconnection failed with result: " + ixmVar.m16222ixm());
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            zzc.m44000zyhKq("BillingClient", "Error during reconnection attempt: ", e);
        }
        return m16288eUzyhK();
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m16294xm(int i) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            m16299LdHgwGPDjtfZsNJM(PF.m18430ixm(i, zzij.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo16141ixm() {
        m16294xm(12);
        synchronized (this.f16305zyhKqkFVOX) {
            try {
                if (this.f16310jtfZsNJMlC != null) {
                    this.f16310jtfZsNJMlC.m17561jtfZsNJMlC();
                    try {
                        zzc.m43989DjtfZs("BillingClient", "Unbinding from service.");
                        m16282EcrQTnpuWeU();
                    } catch (Throwable th) {
                        zzc.m44000zyhKq("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                    }
                    try {
                        m16276lCixm();
                    } catch (Throwable th2) {
                        try {
                            zzc.m44000zyhKq("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                        } catch (Throwable th3) {
                            m16287zyhKqkFVO(3);
                            this.f16295ZsNJMlCixm = null;
                            throw th3;
                        }
                    }
                    m16287zyhKqkFVO(3);
                    this.f16295ZsNJMlCixm = null;
                } else {
                    zzc.m43989DjtfZs("BillingClient", "Unbinding from service.");
                    m16282EcrQTnpuWeU();
                    m16276lCixm();
                    m16287zyhKqkFVO(3);
                    this.f16295ZsNJMlCixm = null;
                }
            } catch (Throwable th4) {
                zzc.m44000zyhKq("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th4);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m16295EcrQTnpuWeUz(KqkFVOXoBR kqkFVOXoBR, String str, ixm ixmVar, zzic zzicVar, String str2, Exception exc) {
        zzc.m44000zyhKq("BillingClient", str2, exc);
        m16279x30d4d93a(zzicVar, 4, ixmVar, PF.m18431zyhKqkFVOX(exc));
        kqkFVOXoBR.mo23262zyhKqkFVOX(ixmVar, str);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final Handler m16296YbLdHgwG() {
        return Looper.myLooper() == null ? this.f16315oBRSAaY : new Handler(Looper.myLooper());
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo16142puWeUzyhK(C0799je c0799je, final InterfaceC0443be interfaceC0443be) {
        if (m16231DjtfZs(new CallableC0391aF(this, interfaceC0443be, c0799je.m20571ixm(), c0799je.m20572zyhKqkFVOX()), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.dev47apps.obsdroidcam.VE
            @Override // java.lang.Runnable
            public final void run() {
                zyhKqkFVOX.m16262zyhKq(this.f18044hKqkFVOX, interfaceC0443be);
            }
        }, m16296YbLdHgwG(), m16298YbLdHgwGPDjtfZsN()) == null) {
            ixm ixmVarM16292Cixm = m16292Cixm();
            m16275hKqkFVOXoB(zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, ixmVarM16292Cixm);
            interfaceC0443be.mo19709zyhKqkFVOX(ixmVarM16292Cixm, zzbs.m43973OXoBRSAaYbL());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo16143zyhKqkFVOX(final C1550yhKqkFVOXoB c1550yhKqkFVOXoB, final InterfaceC2389Cixm interfaceC2389Cixm) {
        if (m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.nE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zyhKqkFVOX.m16247zyhKq(this.f19612zyhKqkFVOX, interfaceC2389Cixm, c1550yhKqkFVOXoB);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.dev47apps.obsdroidcam.pE
            @Override // java.lang.Runnable
            public final void run() {
                zyhKqkFVOX.m16251RSAaYbLdHgwGP(this.f19788hKqkFVOX, interfaceC2389Cixm);
            }
        }, m16296YbLdHgwG(), m16298YbLdHgwGPDjtfZsN()) == null) {
            ixm ixmVarM16292Cixm = m16292Cixm();
            m16275hKqkFVOXoB(zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, ixmVarM16292Cixm);
            interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVarM16292Cixm);
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final String m16297zyhK(jtfZsNJMlC jtfzsnjmlc) {
        if (TextUtils.isEmpty(null)) {
            return this.f16312qkFVOXoBRSAaY.getPackageName();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized ExecutorService m16298YbLdHgwGPDjtfZsN() {
        try {
            if (this.f16289EcrQTnpuWeU == null) {
                this.f16289EcrQTnpuWeU = Executors.newFixedThreadPool(zzc.f46978zyhKqkFVOX, new YE(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f16289EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m16299LdHgwGPDjtfZsNJM(zzhz zzhzVar) {
        try {
            this.f16304puWeUzyhK.mo18632puWeUzyhK(zzhzVar, this.f16299qkFVOXoB);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final zzcy m16300MlCixm(final int i) {
        if (this.f16293zyhKqkFVO && !m16288eUzyhK()) {
            return zzu.m44582zyhKqkFVOX(new zzr() { // from class: com.dev47apps.obsdroidcam.QH
                @Override // com.google.android.gms.internal.play_billing.zzr
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final Object mo18639zyhKqkFVOX(zzp zzpVar) {
                    return zyhKqkFVOX.m16245hKqkFVO(this.f17591zyhKqkFVOX, i, zzpVar);
                }
            });
        }
        zzc.m43989DjtfZs("BillingClient", "Already connected or not opted into auto reconnection.");
        return zzct.m44042zyhKqkFVOX(puWeUzyhK.f16256lCixm);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b1 */
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16301AaYbLdHgwGPDjtfZ(C2543fZsNJMlCixm c2543fZsNJMlCixm, KqkFVOXoBR kqkFVOXoBR) throws Throwable {
        zzam zzamVar;
        int iMo43919Cixm;
        String strM43993lCixm;
        String strM25988zyhKqkFVOX = c2543fZsNJMlCixm.m25988zyhKqkFVOX();
        try {
            zzc.m43989DjtfZs("BillingClient", "Consuming purchase with token: " + strM25988zyhKqkFVOX);
            synchronized (this.f16305zyhKqkFVOX) {
                try {
                    try {
                        zzamVar = this.f16288lCixm;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            throw th;
                        }
                    }
                } catch (DeadObjectException e) {
                    e = e;
                    m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, puWeUzyhK.f16254fZsNJMl, zzic.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, puWeUzyhK.f16268puWeUzyhK, zzic.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (zzamVar == null) {
                try {
                    m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                    return;
                } catch (DeadObjectException e3) {
                    e = e3;
                    m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, puWeUzyhK.f16254fZsNJMl, zzic.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e4) {
                    e = e4;
                    m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, puWeUzyhK.f16268puWeUzyhK, zzic.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (this.f16287EcrQTnpuWeU) {
                String packageName = this.f16312qkFVOXoBRSAaY.getPackageName();
                boolean z = this.f16287EcrQTnpuWeU;
                String str = this.f16302ixm;
                String str2 = this.f16285RSAaYb;
                long jLongValue = this.f16300Cixm.longValue();
                Bundle bundle = new Bundle();
                if (z) {
                    zzc.m43996ixm(bundle, str, str2, jLongValue);
                }
                Bundle bundleMo43915x6321fc81 = zzamVar.mo43915x6321fc81(9, packageName, strM25988zyhKqkFVOX, bundle);
                iMo43919Cixm = bundleMo43915x6321fc81.getInt("RESPONSE_CODE");
                strM43993lCixm = zzc.m43993lCixm(bundleMo43915x6321fc81, "BillingClient");
            } else {
                iMo43919Cixm = zzamVar.mo43919Cixm(3, this.f16312qkFVOXoBRSAaY.getPackageName(), strM25988zyhKqkFVOX);
                strM43993lCixm = "";
            }
            ixm ixmVarM16228zyhKqkFVOX = puWeUzyhK.m16228zyhKqkFVOX(iMo43919Cixm, strM43993lCixm);
            if (iMo43919Cixm == 0) {
                zzc.m43989DjtfZs("BillingClient", "Successfully consumed purchase.");
                kqkFVOXoBR.mo23262zyhKqkFVOX(ixmVarM16228zyhKqkFVOX, strM25988zyhKqkFVOX);
                return;
            }
            m16295EcrQTnpuWeUz(kqkFVOXoBR, strM25988zyhKqkFVOX, ixmVarM16228zyhKqkFVOX, zzic.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + iMo43919Cixm, null);
        } catch (DeadObjectException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final ixm m16302HgwGPDjtfZsNJMl(final ixm ixmVar) {
        if (Thread.interrupted()) {
            return ixmVar;
        }
        this.f16315oBRSAaY.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.vE
            @Override // java.lang.Runnable
            public final void run() {
                zyhKqkFVOX.m16268zyhKqkFVOX(this.f20154hKqkFVOX, ixmVar);
            }
        });
        return ixmVar;
    }

    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo16144qkFVOXoBRSAaY(final jtfZsNJMlC jtfzsnjmlc, final InterfaceC1248td interfaceC1248td) {
        if (m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.ME
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zyhKqkFVOX.m16272x9b5a29ab(this.f17271zyhKqkFVOX, interfaceC1248td, jtfzsnjmlc);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.dev47apps.obsdroidcam.NE
            @Override // java.lang.Runnable
            public final void run() {
                zyhKqkFVOX.m16234EcrQTnpuWeU(this.f17390hKqkFVOX, interfaceC1248td);
            }
        }, m16296YbLdHgwG(), m16298YbLdHgwGPDjtfZsN()) == null) {
            ixm ixmVarM16292Cixm = m16292Cixm();
            m16275hKqkFVOXoB(zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, ixmVarM16292Cixm);
            interfaceC1248td.mo21451zyhKqkFVOX(ixmVarM16292Cixm, new C0756ie(zzbs.m43973OXoBRSAaYbL(), zzbs.m43973OXoBRSAaYbL()));
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final C0705hG m16303JMlC(int i, ixm ixmVar, zzic zzicVar, String str, Exception exc) {
        m16279x30d4d93a(zzicVar, 9, ixmVar, PF.m18431zyhKqkFVOX(exc));
        zzc.m44000zyhKq("BillingClient", str, exc);
        return new C0705hG(ixmVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [long] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    @Override // com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public ixm mo16145oBRSAaY(Activity activity, EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        boolean zM21017RSAaYb;
        long j;
        String string;
        Future futureM16231DjtfZs;
        ?? r5;
        ?? r6;
        ?? r7;
        zzic zzicVarM44488RSAaYb;
        Object obj;
        boolean z;
        int i;
        long jNextLong = new Random().nextLong();
        if (this.f16310jtfZsNJMlC == null || this.f16310jtfZsNJMlC.m17560RSAaYb() == null) {
            zzic zzicVar = zzic.MISSING_LISTENER;
            ixm ixmVar = puWeUzyhK.f16280jtfZsNJMlC;
            m16308jtfZsNJMl(zzicVar, 2, ixmVar, jNextLong);
            return ixmVar;
        }
        if (!m16293Cixm(3000L)) {
            zzic zzicVar2 = zzic.SERVICE_CONNECTION_NOT_READY;
            ixm ixmVar2 = puWeUzyhK.f16254fZsNJMl;
            m16308jtfZsNJMl(zzicVar2, 2, ixmVar2, jNextLong);
            m16302HgwGPDjtfZsNJMl(ixmVar2);
            return ixmVar2;
        }
        synchronized (this.f16305zyhKqkFVOX) {
            try {
                zM21017RSAaYb = this.f16286fZsNJMl != null ? this.f16286fZsNJMl.m21017RSAaYb() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListM16187YbLdHgwGPDjtfZsN = ecrQTnpuWeUzy.m16187YbLdHgwGPDjtfZsN();
        List listM16179DjtfZs = ecrQTnpuWeUzy.m16179DjtfZs();
        AbstractC2092ixm.m24710zyhKqkFVOX(zzbx.m43986zyhKqkFVOX(arrayListM16187YbLdHgwGPDjtfZsN, null));
        EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy c0008EcrQTnpuWeUzy = (EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy) zzbx.m43986zyhKqkFVOX(listM16179DjtfZs, null);
        final String strM16349ixm = c0008EcrQTnpuWeUzy.m16193ixm().m16349ixm();
        final String strM16348RSAaYb = c0008EcrQTnpuWeUzy.m16193ixm().m16348RSAaYb();
        if (strM16348RSAaYb.equals("subs") && !this.f16306YbLdHgwGPDjtfZsN) {
            zzc.m43995qkFVOXoB("BillingClient", "Current client doesn't support subscriptions.");
            zzic zzicVar3 = zzic.SUBSCRIPTIONS_NOT_SUPPORTED;
            ixm ixmVar3 = puWeUzyhK.f16252DjtfZs;
            m16281AaYbLdH(zzicVar3, 2, ixmVar3, jNextLong, zM21017RSAaYb);
            m16302HgwGPDjtfZsNJMl(ixmVar3);
            return ixmVar3;
        }
        if (ecrQTnpuWeUzy.m16183lCixm() && !this.f16308zyhKq) {
            zzc.m43995qkFVOXoB("BillingClient", "Current client doesn't support extra params for buy intent.");
            zzic zzicVar4 = zzic.EXTRA_PARAMS_NOT_SUPPORTED;
            ixm ixmVar4 = puWeUzyhK.f16274jtfZsNJMlC;
            m16281AaYbLdH(zzicVar4, 2, ixmVar4, jNextLong, zM21017RSAaYb);
            m16302HgwGPDjtfZsNJMl(ixmVar4);
            return ixmVar4;
        }
        if (arrayListM16187YbLdHgwGPDjtfZsN.size() > 1 && !this.f16301ixm) {
            zzc.m43995qkFVOXoB("BillingClient", "Current client doesn't support multi-item purchases.");
            zzic zzicVar5 = zzic.MULTI_ITEM_NOT_SUPPORTED;
            ixm ixmVar5 = puWeUzyhK.f16255EcrQTnpuWeU;
            m16281AaYbLdH(zzicVar5, 2, ixmVar5, jNextLong, zM21017RSAaYb);
            m16302HgwGPDjtfZsNJMl(ixmVar5);
            return ixmVar5;
        }
        if (!listM16179DjtfZs.isEmpty() && !this.f16294lCixm) {
            zzc.m43995qkFVOXoB("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            zzic zzicVar6 = zzic.PRODUCT_DETAILS_NOT_SUPPORTED;
            ixm ixmVar6 = puWeUzyhK.f16277OXoBRSAaYbL;
            m16281AaYbLdH(zzicVar6, 2, ixmVar6, jNextLong, zM21017RSAaYb);
            m16302HgwGPDjtfZsNJMl(ixmVar6);
            return ixmVar6;
        }
        ixm ixmVarM16190oBRSAaY = ecrQTnpuWeUzy.m16190oBRSAaY();
        if (ixmVarM16190oBRSAaY != puWeUzyhK.f16256lCixm) {
            m16281AaYbLdH(zzic.INVALID_BILLING_FLOW_PARAMS, 2, ixmVarM16190oBRSAaY, jNextLong, zM21017RSAaYb);
            m16302HgwGPDjtfZsNJMl(ixmVarM16190oBRSAaY);
            return ixmVarM16190oBRSAaY;
        }
        boolean z2 = zM21017RSAaYb;
        if (this.f16308zyhKq) {
            long j2 = jNextLong;
            final Bundle bundleM44001jtfZsNJMlC = zzc.m44001jtfZsNJMlC(ecrQTnpuWeUzy, this.f16287EcrQTnpuWeU, this.f16296sNJMlCixm, this.f16316jtfZsNJMlC.m16214zyhKqkFVOX(), this.f16316jtfZsNJMlC.m16213EcrQTnpuWeUzy(), this.f16284lCixm, this.f16302ixm, this.f16285RSAaYb, this.f16300Cixm.longValue(), this.f16312qkFVOXoBRSAaY.getPackageName(), j2);
            if (arrayListM16187YbLdHgwGPDjtfZsN.isEmpty()) {
                ArrayList<String> arrayList = new ArrayList<>(listM16179DjtfZs.size() - 1);
                ArrayList<String> arrayList2 = new ArrayList<>(listM16179DjtfZs.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>();
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<Integer> arrayList6 = new ArrayList<>();
                for (int i2 = 0; i2 < listM16179DjtfZs.size(); i2++) {
                    EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy c0008EcrQTnpuWeUzy2 = (EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy) listM16179DjtfZs.get(i2);
                    oBRSAaY obrsaayM16193ixm = c0008EcrQTnpuWeUzy2.m16193ixm();
                    if (!obrsaayM16193ixm.m16353qkFVOXoBRSAaY().isEmpty()) {
                        arrayList3.add(obrsaayM16193ixm.m16353qkFVOXoBRSAaY());
                    }
                    String strM16192RSAaYb = c0008EcrQTnpuWeUzy2.m16192RSAaYb();
                    arrayList4.add(strM16192RSAaYb);
                    String strM16350puWeUzyhK = obrsaayM16193ixm.m16350puWeUzyhK(strM16192RSAaYb);
                    if (!TextUtils.isEmpty(strM16350puWeUzyhK)) {
                        arrayList5.add(strM16350puWeUzyhK);
                    }
                    if (i2 > 0) {
                        arrayList.add(((EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy) listM16179DjtfZs.get(i2)).m16193ixm().m16349ixm());
                        arrayList2.add(((EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy) listM16179DjtfZs.get(i2)).m16193ixm().m16348RSAaYb());
                    }
                }
                bundleM44001jtfZsNJMlC.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleM44001jtfZsNJMlC.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleM44001jtfZsNJMlC.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleM44001jtfZsNJMlC.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (!arrayList.isEmpty()) {
                    bundleM44001jtfZsNJMlC.putStringArrayList("additionalSkus", arrayList);
                    bundleM44001jtfZsNJMlC.putStringArrayList("additionalSkuTypes", arrayList2);
                }
            } else {
                ArrayList<String> arrayList7 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it = arrayListM16187YbLdHgwGPDjtfZsN.iterator();
                if (it.hasNext()) {
                    AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
                    throw null;
                }
                if (!arrayList7.isEmpty()) {
                    bundleM44001jtfZsNJMlC.putStringArrayList("skuDetailsTokens", arrayList7);
                }
                if (arrayListM16187YbLdHgwGPDjtfZsN.size() > 1) {
                    ArrayList<String> arrayList8 = new ArrayList<>(arrayListM16187YbLdHgwGPDjtfZsN.size() - 1);
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListM16187YbLdHgwGPDjtfZsN.size() - 1);
                    if (1 < arrayListM16187YbLdHgwGPDjtfZsN.size()) {
                        AbstractC2092ixm.m24710zyhKqkFVOX(arrayListM16187YbLdHgwGPDjtfZsN.get(1));
                        throw null;
                    }
                    bundleM44001jtfZsNJMlC.putStringArrayList("additionalSkus", arrayList8);
                    bundleM44001jtfZsNJMlC.putStringArrayList("additionalSkuTypes", arrayList9);
                }
            }
            if (bundleM44001jtfZsNJMlC.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f16313OXoBRSAaYbL) {
                zzic zzicVar7 = zzic.OFFER_ID_TOKEN_NOT_SUPPORTED;
                ixm ixmVar7 = puWeUzyhK.f16278zyhKqkFVOX;
                m16281AaYbLdH(zzicVar7, 2, ixmVar7, j2, z2);
                m16302HgwGPDjtfZsNJMl(ixmVar7);
                return ixmVar7;
            }
            if (c0008EcrQTnpuWeUzy == null || TextUtils.isEmpty(c0008EcrQTnpuWeUzy.m16193ixm().m16352jtfZsNJMlC())) {
                z = false;
            } else {
                bundleM44001jtfZsNJMlC.putString("skuPackageName", c0008EcrQTnpuWeUzy.m16193ixm().m16352jtfZsNJMlC());
                z = true;
            }
            if (!TextUtils.isEmpty(null)) {
                bundleM44001jtfZsNJMlC.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                zzc.m43995qkFVOXoB("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundleM44001jtfZsNJMlC.putString("proxyPackage", stringExtra);
                try {
                    bundleM44001jtfZsNJMlC.putString("proxyPackageVersion", this.f16312qkFVOXoBRSAaY.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundleM44001jtfZsNJMlC.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.f16294lCixm && !listM16179DjtfZs.isEmpty()) {
                i = 17;
            } else if (this.f16297DjtfZsNJMl && z) {
                i = 15;
            } else {
                i = this.f16287EcrQTnpuWeU ? 9 : 6;
            }
            final int i3 = i;
            string = null;
            final EcrQTnpuWeUzy ecrQTnpuWeUzy2 = ecrQTnpuWeUzy;
            futureM16231DjtfZs = m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.SH
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f17705zyhKqkFVOX.m16284LdHgwGPDjtfZ(i3, strM16349ixm, strM16348RSAaYb, ecrQTnpuWeUzy2, bundleM44001jtfZsNJMlC);
                }
            }, 5000L, null, this.f16315oBRSAaY, m16298YbLdHgwGPDjtfZsN());
            r5 = ecrQTnpuWeUzy2;
            j = j2;
        } else {
            j = jNextLong;
            string = null;
            futureM16231DjtfZs = m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.kE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f19340zyhKqkFVOX.m16305tfZsNJMlCixm(strM16349ixm, strM16348RSAaYb);
                }
            }, 5000L, null, this.f16315oBRSAaY, m16298YbLdHgwGPDjtfZsN());
            r5 = jNextLong;
        }
        try {
            if (futureM16231DjtfZs == null) {
                try {
                    zzic zzicVar8 = zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    ixm ixmVar8 = puWeUzyhK.f16266ixm;
                    m16281AaYbLdH(zzicVar8, 2, ixmVar8, j, z2);
                    m16302HgwGPDjtfZsNJMl(ixmVar8);
                    return ixmVar8;
                } catch (CancellationException e) {
                    e = e;
                    r7 = j;
                    zzc.m44000zyhKq("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar9 = zzic.LAUNCH_BILLING_FLOW_TIMEOUT;
                    ixm ixmVar9 = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
                    m16307oBRSAaYb(zzicVar9, 2, ixmVar9, PF.m18431zyhKqkFVOX(e), r7, z2);
                    m16302HgwGPDjtfZsNJMl(ixmVar9);
                    return ixmVar9;
                } catch (TimeoutException e2) {
                    e = e2;
                    r7 = j;
                    zzc.m44000zyhKq("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar10 = zzic.LAUNCH_BILLING_FLOW_TIMEOUT;
                    ixm ixmVar10 = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
                    m16307oBRSAaYb(zzicVar10, 2, ixmVar10, PF.m18431zyhKqkFVOX(e), r7, z2);
                    m16302HgwGPDjtfZsNJMl(ixmVar10);
                    return ixmVar10;
                } catch (Exception e3) {
                    e = e3;
                    r6 = j;
                    zzc.m44000zyhKq("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    zzic zzicVar11 = zzic.LAUNCH_BILLING_FLOW_EXCEPTION;
                    ixm ixmVar11 = puWeUzyhK.f16254fZsNJMl;
                    m16307oBRSAaYb(zzicVar11, 2, ixmVar11, PF.m18431zyhKqkFVOX(e), r6, z2);
                    m16302HgwGPDjtfZsNJMl(ixmVar11);
                    return ixmVar11;
                }
            }
            r5 = j;
            Bundle bundle = (Bundle) futureM16231DjtfZs.get(5000L, TimeUnit.MILLISECONDS);
            int iM43988EcrQTnpuWeUzy = zzc.m43988EcrQTnpuWeUzy(bundle, "BillingClient");
            String strM43993lCixm = zzc.m43993lCixm(bundle, "BillingClient");
            if (iM43988EcrQTnpuWeUzy == 0) {
                ?? intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", r5);
                intent2.putExtra("wasServiceAutoReconnected", z2);
                activity.startActivity(intent2);
                return puWeUzyhK.f16256lCixm;
            }
            zzc.m43995qkFVOXoB("BillingClient", "Unable to buy item, Error response code: " + iM43988EcrQTnpuWeUzy);
            ixm ixmVarM16228zyhKqkFVOX = puWeUzyhK.m16228zyhKqkFVOX(iM43988EcrQTnpuWeUzy, strM43993lCixm);
            try {
                if (bundle == null || (obj = bundle.get("LOG_REASON")) == null) {
                    zzicVarM44488RSAaYb = zzic.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    zzicVarM44488RSAaYb = zzic.m44488RSAaYb(((Integer) obj).intValue());
                } else {
                    zzc.m43995qkFVOXoB("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    zzicVarM44488RSAaYb = zzic.REASON_UNSPECIFIED;
                }
            } catch (Throwable th2) {
                zzc.m43995qkFVOXoB("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                zzicVarM44488RSAaYb = zzic.REASON_UNSPECIFIED;
            }
            if (zzicVarM44488RSAaYb == zzic.REASON_UNSPECIFIED) {
                zzicVarM44488RSAaYb = zzic.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            zzic zzicVar12 = zzicVarM44488RSAaYb;
            if (bundle != null) {
                try {
                    string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th3) {
                    zzc.m43995qkFVOXoB("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                }
            }
            try {
                m16307oBRSAaYb(zzicVar12, 2, ixmVarM16228zyhKqkFVOX, string, r5, z2);
                m16302HgwGPDjtfZsNJMl(ixmVarM16228zyhKqkFVOX);
                return ixmVarM16228zyhKqkFVOX;
            } catch (CancellationException e4) {
                e = e4;
                r7 = r5;
                z2 = z2;
                zzc.m44000zyhKq("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                zzic zzicVar13 = zzic.LAUNCH_BILLING_FLOW_TIMEOUT;
                ixm ixmVar12 = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
                m16307oBRSAaYb(zzicVar13, 2, ixmVar12, PF.m18431zyhKqkFVOX(e), r7, z2);
                m16302HgwGPDjtfZsNJMl(ixmVar12);
                return ixmVar12;
            } catch (TimeoutException e5) {
                e = e5;
                r7 = r5;
                z2 = z2;
                zzc.m44000zyhKq("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                zzic zzicVar14 = zzic.LAUNCH_BILLING_FLOW_TIMEOUT;
                ixm ixmVar13 = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
                m16307oBRSAaYb(zzicVar14, 2, ixmVar13, PF.m18431zyhKqkFVOX(e), r7, z2);
                m16302HgwGPDjtfZsNJMl(ixmVar13);
                return ixmVar13;
            } catch (Exception e6) {
                e = e6;
                r6 = r5;
                z2 = z2;
                zzc.m44000zyhKq("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                zzic zzicVar15 = zzic.LAUNCH_BILLING_FLOW_EXCEPTION;
                ixm ixmVar14 = puWeUzyhK.f16254fZsNJMl;
                m16307oBRSAaYb(zzicVar15, 2, ixmVar14, PF.m18431zyhKqkFVOX(e), r6, z2);
                m16302HgwGPDjtfZsNJMl(ixmVar14);
                return ixmVar14;
            }
        } catch (CancellationException e7) {
            e = e7;
            r7 = r5;
        } catch (TimeoutException e8) {
            e = e8;
            r7 = r5;
        } catch (Exception e9) {
            e = e9;
            r6 = r5;
            zzc.m44000zyhKq("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
            zzic zzicVar16 = zzic.LAUNCH_BILLING_FLOW_EXCEPTION;
            ixm ixmVar15 = puWeUzyhK.f16254fZsNJMl;
            m16307oBRSAaYb(zzicVar16, 2, ixmVar15, PF.m18431zyhKqkFVOX(e), r6, z2);
            m16302HgwGPDjtfZsNJMl(ixmVar15);
            return ixmVar15;
        }
        zzc.m44000zyhKq("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
        zzic zzicVar17 = zzic.LAUNCH_BILLING_FLOW_TIMEOUT;
        ixm ixmVar16 = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        m16307oBRSAaYb(zzicVar17, 2, ixmVar16, PF.m18431zyhKqkFVOX(e), r7, z2);
        m16302HgwGPDjtfZsNJMl(ixmVar16);
        return ixmVar16;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m16304jtfZsNJMlC(zzic zzicVar, ixm ixmVar, int i) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            zzht zzhtVar = (zzht) PF.m18429EcrQTnpuWeUzy(zzicVar, 6, ixmVar, null, zzij.BROADCAST_ACTION_UNSPECIFIED).m44242ixm();
            zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
            zzjrVarM44565lCixm.m44564zyhKqkFVOX(i > 0);
            zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i);
            zzhtVar.m44457lCixm(zzjrVarM44565lCixm);
            m16283VOXoBRSAa((zzhv) zzhtVar.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final /* synthetic */ Bundle m16305tfZsNJMlCixm(String str, String str2) {
        zzam zzamVar;
        try {
            synchronized (this.f16305zyhKqkFVOX) {
                zzamVar = this.f16288lCixm;
            }
            return zzamVar == null ? zzc.m43990RSAaYb(puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL) : zzamVar.mo43917qkFVOXoB(3, this.f16312qkFVOXoBRSAaY.getPackageName(), str, str2, null);
        } catch (DeadObjectException e) {
            return zzc.m44003oBRSAaY(puWeUzyhK.f16254fZsNJMl, zzic.LAUNCH_BILLING_FLOW_EXCEPTION, PF.m18431zyhKqkFVOX(e));
        } catch (Exception e2) {
            return zzc.m44003oBRSAaY(puWeUzyhK.f16268puWeUzyhK, zzic.LAUNCH_BILLING_FLOW_EXCEPTION, PF.m18431zyhKqkFVOX(e2));
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m16307oBRSAaYb(zzic zzicVar, int i, ixm ixmVar, String str, long j, boolean z) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            m16285RSAaY(PF.m18429EcrQTnpuWeUzy(zzicVar, 2, ixmVar, str, zzij.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m16308jtfZsNJMl(zzic zzicVar, int i, ixm ixmVar, long j) {
        try {
            int i2 = PF.f17491zyhKqkFVOX;
            try {
                this.f16304puWeUzyhK.mo18631ixm(PF.m18429EcrQTnpuWeUzy(zzicVar, 2, ixmVar, null, zzij.BROADCAST_ACTION_UNSPECIFIED), this.f16299qkFVOXoB, j);
            } catch (Throwable th) {
                zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m16309hKqkFVOX(InterfaceC2389Cixm interfaceC2389Cixm, ixm ixmVar, zzic zzicVar, Exception exc) {
        zzc.m44000zyhKq("BillingClient", "Error in acknowledge purchase!", exc);
        m16279x30d4d93a(zzicVar, 3, ixmVar, PF.m18431zyhKqkFVOX(exc));
        interfaceC2389Cixm.mo25524zyhKqkFVOX(ixmVar);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m16290ZsNJMlCixm(InterfaceC1920RSAaYbLdHgwGPDjt interfaceC1920RSAaYbLdHgwGPDjt, int i) {
        zzic zzicVar;
        ixm ixmVarM16278;
        ixm ixmVar;
        synchronized (this.f16305zyhKqkFVOX) {
            try {
                if (m16288eUzyhK()) {
                    ixmVarM16278 = m16278(i);
                } else {
                    if (this.f16282EcrQTnpuWeUzy == 1) {
                        zzc.m43995qkFVOXoB("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzic zzicVar2 = zzic.BILLING_CLIENT_CONNECTING;
                        ixmVar = puWeUzyhK.f16253RSAaYb;
                        m16304jtfZsNJMlC(zzicVar2, ixmVar, i);
                    } else if (this.f16282EcrQTnpuWeUzy == 3) {
                        zzc.m43995qkFVOXoB("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzic zzicVar3 = zzic.BILLING_CLIENT_CLOSED;
                        ixmVar = puWeUzyhK.f16254fZsNJMl;
                        m16304jtfZsNJMlC(zzicVar3, ixmVar, i);
                    } else {
                        m16287zyhKqkFVO(1);
                        if (i == 0) {
                            this.f16295ZsNJMlCixm = interfaceC1920RSAaYbLdHgwGPDjt;
                            i = 0;
                        }
                        m16282EcrQTnpuWeU();
                        zzc.m43989DjtfZs(WjRk.pBid, "Starting in-app billing setup.");
                        this.f16286fZsNJMl = new ServiceConnectionC1017oF(this, interfaceC1920RSAaYbLdHgwGPDjt, i, null);
                        this.f16286fZsNJMl.m21018ixm();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f16312qkFVOXoBRSAaY.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzicVar = zzic.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzicVar = zzic.INVALID_PHONESKY_PACKAGE;
                                    zzc.m43995qkFVOXoB("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f16302ixm);
                                    synchronized (this.f16305zyhKqkFVOX) {
                                        try {
                                            if (this.f16282EcrQTnpuWeUzy == 2) {
                                                ixmVarM16278 = m16278(i);
                                            } else if (this.f16282EcrQTnpuWeUzy != 1) {
                                                zzc.m43995qkFVOXoB("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzic zzicVar4 = zzic.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                ixmVar = puWeUzyhK.f16254fZsNJMl;
                                                m16304jtfZsNJMlC(zzicVar4, ixmVar, i);
                                            } else {
                                                ServiceConnectionC1017oF serviceConnectionC1017oF = this.f16286fZsNJMl;
                                                if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.f16312qkFVOXoBRSAaY.bindService(intent2, serviceConnectionC1017oF, 1) : this.f16312qkFVOXoBRSAaY.bindService(intent2, 1, m16298YbLdHgwGPDjtfZsN(), serviceConnectionC1017oF)) {
                                                    zzc.m43989DjtfZs("BillingClient", "Service was bonded successfully.");
                                                    ixmVarM16278 = null;
                                                } else {
                                                    zzicVar = zzic.BILLING_SERVICE_BLOCKED;
                                                    zzc.m43995qkFVOXoB("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                zzicVar = zzic.INVALID_PHONESKY_PACKAGE;
                                zzc.m43995qkFVOXoB("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        m16287zyhKqkFVO(0);
                        zzc.m43989DjtfZs("BillingClient", "Billing service unavailable on device.");
                        ixm ixmVar2 = puWeUzyhK.f16251EcrQTnpuWeUzy;
                        m16304jtfZsNJMlC(zzicVar, ixmVar2, i);
                        ixmVarM16278 = ixmVar2;
                    }
                    ixmVarM16278 = ixmVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (ixmVarM16278 != null) {
            interfaceC1920RSAaYbLdHgwGPDjt.onBillingSetupFinished(ixmVarM16278);
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final C1197sF m16306oBRSAaYbLdHgwGPD(jtfZsNJMlC jtfzsnjmlc) {
        zzam zzamVar;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM16312ixm = jtfzsnjmlc.m16312ixm();
        zzbs zzbsVarM16311EcrQTnpuWeUzy = jtfzsnjmlc.m16311EcrQTnpuWeUzy();
        int size = zzbsVarM16311EcrQTnpuWeUzy.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 20;
            ArrayList arrayList3 = new ArrayList(zzbsVarM16311EcrQTnpuWeUzy.subList(i3, i4 > size ? size : i4));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                arrayList4.add(((jtfZsNJMlC.EcrQTnpuWeUzy) arrayList3.get(i5)).m16314EcrQTnpuWeUzy());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f16302ixm;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f16305zyhKqkFVOX) {
                    zzamVar = this.f16288lCixm;
                }
                if (zzamVar == null) {
                    return m16273vIEcrQTnpuWeU(puWeUzyhK.f16254fZsNJMl, zzic.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z = this.f16296sNJMlCixm && this.f16316jtfZsNJMlC.m16213EcrQTnpuWeUzy();
                m16297zyhK(jtfzsnjmlc);
                m16297zyhK(jtfzsnjmlc);
                m16297zyhK(jtfzsnjmlc);
                m16297zyhK(jtfzsnjmlc);
                Bundle bundleMo43918oBRSAa = zzamVar.mo43918oBRSAa(true != this.f16309AaYbLdHgwGPDjtfZ ? 17 : 20, this.f16312qkFVOXoBRSAaY.getPackageName(), strM16312ixm, bundle, zzc.m44002qkFVOXoBRSAaY(str, this.f16285RSAaYb, arrayList3, null, null, zza.m43907zyhKqkFVOX(z, true, true, true, false, true), this.f16300Cixm.longValue()));
                if (bundleMo43918oBRSAa == null) {
                    return m16273vIEcrQTnpuWeU(puWeUzyhK.f16257VOXoBRSAa, zzic.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleMo43918oBRSAa.containsKey(heJnkK.PppJcMCM)) {
                    int iM43988EcrQTnpuWeUzy = zzc.m43988EcrQTnpuWeUzy(bundleMo43918oBRSAa, "BillingClient");
                    String strM43993lCixm = zzc.m43993lCixm(bundleMo43918oBRSAa, "BillingClient");
                    if (iM43988EcrQTnpuWeUzy == 0) {
                        return m16273vIEcrQTnpuWeU(puWeUzyhK.m16228zyhKqkFVOX(6, strM43993lCixm), zzic.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return m16273vIEcrQTnpuWeU(puWeUzyhK.m16228zyhKqkFVOX(iM43988EcrQTnpuWeUzy, strM43993lCixm), zzic.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iM43988EcrQTnpuWeUzy, null);
                }
                ArrayList<String> stringArrayList = bundleMo43918oBRSAa.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return m16273vIEcrQTnpuWeU(puWeUzyhK.f16257VOXoBRSAa, zzic.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    try {
                        oBRSAaY obrsaay = new oBRSAaY(stringArrayList.get(i6));
                        zzc.m43989DjtfZs("BillingClient", "Got product details: ".concat(obrsaay.toString()));
                        arrayList5.add(obrsaay);
                    } catch (JSONException e) {
                        return m16273vIEcrQTnpuWeU(puWeUzyhK.m16228zyhKqkFVOX(6, "Error trying to decode SkuDetails."), zzic.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleMo43918oBRSAa.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 != null) {
                        int size4 = stringArrayList2.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            String str2 = stringArrayList2.get(i7);
                            i7++;
                            Do r13 = new Do(str2);
                            zzc.m43989DjtfZs("BillingClient", "Got unfetchedProduct: ".concat(r13.toString()));
                            arrayList6.add(r13);
                        }
                    } else {
                        int size5 = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj = arrayList3.get(i8);
                            int i9 = i8 + 1;
                            jtfZsNJMlC.EcrQTnpuWeUzy ecrQTnpuWeUzy = (jtfZsNJMlC.EcrQTnpuWeUzy) obj;
                            int size6 = arrayList5.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size6) {
                                    i = size5;
                                    i2 = i9;
                                    arrayList6.add(new Do(new JSONObject().put("productId", ecrQTnpuWeUzy.m16314EcrQTnpuWeUzy()).put("type", ecrQTnpuWeUzy.m16315ixm()).put("statusCode", 0).toString()));
                                    break;
                                }
                                Object obj2 = arrayList5.get(i10);
                                i10++;
                                oBRSAaY obrsaay2 = (oBRSAaY) obj2;
                                i = size5;
                                i2 = i9;
                                if (ecrQTnpuWeUzy.m16314EcrQTnpuWeUzy().equals(obrsaay2.m16349ixm()) && ecrQTnpuWeUzy.m16315ixm().equals(obrsaay2.m16348RSAaYb())) {
                                    break;
                                }
                                size5 = i;
                                i9 = i2;
                            }
                            size5 = i;
                            i8 = i2;
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i3 = i4;
                } catch (JSONException e2) {
                    return m16273vIEcrQTnpuWeU(puWeUzyhK.m16228zyhKqkFVOX(6, "Error trying to decode SkuDetails."), zzic.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                }
            } catch (DeadObjectException e3) {
                return m16273vIEcrQTnpuWeU(puWeUzyhK.f16254fZsNJMl, zzic.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, NucPvexsjct.vCBN, e3);
            } catch (Exception e4) {
                return m16273vIEcrQTnpuWeU(puWeUzyhK.f16268puWeUzyhK, zzic.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e4);
            }
        }
        return new C1197sF(0, "", arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Future m16231DjtfZs(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.CE
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    zzc.m43995qkFVOXoB("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            zzc.m44000zyhKq(TmKfQlOa.cffbmXOz, "Async task throws exception!", e);
            return null;
        }
    }

    public zyhKqkFVOX(String str, RSAaYb rSAaYb, Context context, YF yf, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        this.f16305zyhKqkFVOX = new Object();
        this.f16282EcrQTnpuWeUzy = 0;
        this.f16315oBRSAaY = new Handler(Looper.getMainLooper());
        this.f16299qkFVOXoB = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f16300Cixm = lValueOf;
        this.f16292XoBRSAaYbLdHgw = zzaz.m43935zyhKqkFVOX();
        this.f16302ixm = "8.1.0";
        String strM16236Cixm = m16236Cixm();
        this.f16285RSAaYb = strM16236Cixm;
        this.f16312qkFVOXoBRSAaY = context.getApplicationContext();
        zzio zzioVarM44526sNJMlCixm = zziq.m44526sNJMlCixm();
        zzioVarM44526sNJMlCixm.m44500EcrQTnpuWeU("8.1.0");
        if (strM16236Cixm != null) {
            zzioVarM44526sNJMlCixm.m44505Cixm(strM16236Cixm);
        }
        zzioVarM44526sNJMlCixm.m44508AaYbLdHgwGPDjtfZ(this.f16312qkFVOXoBRSAaY.getPackageName());
        zzioVarM44526sNJMlCixm.m44503lCixm(lValueOf.longValue());
        zzioVarM44526sNJMlCixm.m44499lCixm(builder.f16197jtfZsNJMlC);
        zzioVarM44526sNJMlCixm.m44511zyhKqkFVOX(Build.VERSION.SDK_INT);
        zzioVarM44526sNJMlCixm.m44504sNJMlCixm(828052417L);
        m16243kFVOXoBRSAaY(zzioVarM44526sNJMlCixm, context);
        try {
            zzioVarM44526sNJMlCixm.m44510OXoBRSAaYbL(this.f16312qkFVOXoBRSAaY.getPackageManager().getPackageInfo(this.f16312qkFVOXoBRSAaY.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Error getting app version code.", th);
        }
        this.f16304puWeUzyhK = new VF(this.f16312qkFVOXoBRSAaY, (zziq) zzioVarM44526sNJMlCixm.m44219DjtfZs());
        zzc.m43995qkFVOXoB("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f16310jtfZsNJMlC = new GH(this.f16312qkFVOXoBRSAaY, null, null, null, null, this.f16304puWeUzyhK);
        this.f16316jtfZsNJMlC = rSAaYb;
        this.f16312qkFVOXoBRSAaY.getPackageName();
        this.f16293zyhKqkFVO = builder.f16197jtfZsNJMlC;
    }

    public zyhKqkFVOX(String str, RSAaYb rSAaYb, Context context, InterfaceC0487ce interfaceC0487ce, InterfaceC0704hF interfaceC0704hF, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        this.f16305zyhKqkFVOX = new Object();
        this.f16282EcrQTnpuWeUzy = 0;
        this.f16315oBRSAaY = new Handler(Looper.getMainLooper());
        this.f16299qkFVOXoB = 0;
        this.f16300Cixm = Long.valueOf(new Random().nextLong());
        this.f16292XoBRSAaYbLdHgw = zzaz.m43935zyhKqkFVOX();
        this.f16302ixm = "8.1.0";
        this.f16285RSAaYb = m16236Cixm();
        m16280fZsNJMl(context, interfaceC0487ce, rSAaYb, null, "8.1.0", null, builder);
    }
}
