package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpo extends zzje {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicLong f48850RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SecureRandom f48851ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Integer f48852puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public MeasurementManagerFutures f48853jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Boolean f48854qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f48855oBRSAaY;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String[] f48849lCixm = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String[] f48848fZsNJMl = {"_err"};

    public zzpo(zzib zzibVar) {
        super(zzibVar);
        this.f48852puWeUzyhK = null;
        this.f48850RSAaYb = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static ArrayList m45589RSAaYbLdHg(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzah zzahVar = (zzah) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzahVar.f47669hKqkFVOX);
            bundle.putString("origin", zzahVar.f47666EcrQTnpuWeUz);
            bundle.putLong("creation_timestamp", zzahVar.f47662RSAaY);
            bundle.putString("name", zzahVar.f47661VOXoBRSAa.f48839EcrQTnpuWeUz);
            zzjg.m45181zyhKqkFVOX(bundle, Preconditions.m28484qkFVOXoB(zzahVar.f47661VOXoBRSAa.m45587zyhKqkFVOX()));
            bundle.putBoolean("active", zzahVar.f47667LdHgwGPDjtfZsNJM);
            String str = zzahVar.f47668jtfZsNJMlC;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbg zzbgVar = zzahVar.f47663zyhKqkFVO;
            if (zzbgVar != null) {
                bundle.putString("timed_out_event_name", zzbgVar.f47760hKqkFVOX);
                zzbe zzbeVar = zzbgVar.f47759EcrQTnpuWeUz;
                if (zzbeVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbeVar.m44820sNJMlC());
                }
            }
            bundle.putLong("trigger_timeout", zzahVar.f47659lCixm);
            zzbg zzbgVar2 = zzahVar.f47664ZsNJMlCixm;
            if (zzbgVar2 != null) {
                bundle.putString("triggered_event_name", zzbgVar2.f47760hKqkFVOX);
                zzbe zzbeVar2 = zzbgVar2.f47759EcrQTnpuWeUz;
                if (zzbeVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbeVar2.m44820sNJMlC());
                }
            }
            bundle.putLong("triggered_timestamp", zzahVar.f47661VOXoBRSAa.f48836VOXoBRSAa);
            bundle.putLong("time_to_live", zzahVar.f47660EcrQTnpuWeU);
            zzbg zzbgVar3 = zzahVar.f47665Cixm;
            if (zzbgVar3 != null) {
                bundle.putString("expired_event_name", zzbgVar3.f47760hKqkFVOX);
                zzbe zzbeVar3 = zzbgVar3.f47759EcrQTnpuWeUz;
                if (zzbeVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbeVar3.m44820sNJMlC());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m45590lCixm(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static void m45591EcrQTnpuW(zzlt zzltVar, Bundle bundle, boolean z) {
        if (bundle != null && zzltVar != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = zzltVar.f48534zyhKqkFVOX;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = zzltVar.f48531EcrQTnpuWeUzy;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", zzltVar.f48533ixm);
                return;
            }
            z = false;
        }
        if (bundle != null && zzltVar == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static boolean m45592xb13f1487(String str, String[] strArr) {
        Preconditions.m28484qkFVOXoB(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static boolean m45593OXoBRS(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static boolean m45594zyhKqkFVO(Context context, boolean z) {
        Preconditions.m28484qkFVOXoB(context);
        return Build.VERSION.SDK_INT >= 24 ? m45590lCixm(context, "com.google.android.gms.measurement.AppMeasurementJobService") : m45590lCixm(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static boolean m45595x6428a58a(String str) {
        return !f48848fZsNJMl[0].equals(str);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static boolean m45596qkFVOXoB(String str) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static MessageDigest m45597LdHgwGPDjtfZsNJM() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static boolean m45598JMlC(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.m28484qkFVOXoB(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static long m45599jtfZsNJMlC(byte[] bArr) {
        Preconditions.m28484qkFVOXoB(bArr);
        int length = bArr.length;
        int i = 0;
        Preconditions.m28493zyhKqkFVOX(length > 0);
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final boolean m45600jtfZsNJMl(Bundle bundle, int i) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m45601vIEcrQTnpuWeU(com.google.android.gms.internal.measurement.zzcu zzcuVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning string value to wrapper", e);
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final int m45602yhKqkFVOX(String str) {
        if (!m45630HgwGPDjtf("user property", str)) {
            return 6;
        }
        if (!m45654oBRSAaYbLdHgwGPD("user property", zzjn.f48375zyhKqkFVOX, null, str)) {
            return 15;
        }
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return !m45603yhKqkFVOXoB("user property", 24, str) ? 6 : 0;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m45603yhKqkFVOXoB(String str, int i, String str2) {
        if (str2 == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44909RSAaYb("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final String m45604hKqkFVOXoB() {
        byte[] bArr = new byte[16];
        m45633xm().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final Bundle m45605fZsNJMlCixm(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString(AppLovinEventTypes.USER_VIEWED_CONTENT, queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            for (String str : uri.getQueryParameterNames()) {
                if (str.startsWith("gad_")) {
                    String queryParameter19 = uri.getQueryParameter(str);
                    if (!TextUtils.isEmpty(queryParameter19)) {
                        bundle.putString(str, queryParameter19);
                    }
                }
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final Object m45607x30d4d93a(int i, Object obj, boolean z, boolean z2, String str) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m45649zyhKqkFVOX(obj.toString(), i, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleM45631sNJMlCixm = m45631sNJMlCixm((Bundle) parcelable, null);
                if (!bundleM45631sNJMlCixm.isEmpty()) {
                    arrayList.add(bundleM45631sNJMlCixm);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    @Override // com.google.android.gms.measurement.internal.zzje
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo45043fZsNJMl() {
        mo44836puWeUzyhK();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Utils falling back to Random for random id");
            }
        }
        this.f48850RSAaYb.set(jNextLong);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m45608EcrQTnpuWeU(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            Preconditions.m28484qkFVOXoB(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final int m45609LdHgwGPDj(String str) {
        if (!m45630HgwGPDjtf("event param", str)) {
            return 3;
        }
        if (!m45654oBRSAaYbLdHgwGPD("event param", null, null, str)) {
            return 14;
        }
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return !m45603yhKqkFVOXoB("event param", 40, str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m45610Cixm(com.google.android.gms.internal.measurement.zzcu zzcuVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning bundle list to wrapper", e);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzje
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo44808lCixm() {
        return true;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final int m45611AaYbLdH(String str) {
        if ("_ldl".equals(str)) {
            this.f48345zyhKqkFVOX.m45141sNJMlCixm();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f48345zyhKqkFVOX.m45141sNJMlCixm();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f48345zyhKqkFVOX.m45141sNJMlCixm();
            return 100;
        }
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return 36;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final zzbg m45612zyhKq(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m45647Cixm(str2) != 0) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Invalid conditional property event name", zzibVar.m45160jtfZsNJMlC().m44901ixm(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleM45634ixm = m45634ixm(str, str2, bundle2, CollectionUtils.m28741zyhKqkFVOX("_o"), true);
        if (z) {
            bundleM45634ixm = m45631sNJMlCixm(bundleM45634ixm, str);
        }
        Preconditions.m28484qkFVOXoB(bundleM45634ixm);
        return new zzbg(str2, new zzbe(bundleM45634ixm), str3, j);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final MeasurementManagerFutures m45613EcrQTnpuWeU() {
        if (this.f48853jtfZsNJMlC == null) {
            this.f48853jtfZsNJMlC = MeasurementManagerFutures.m13520zyhKqkFVOX(this.f48345zyhKqkFVOX.mo45158oBRSAaY());
        }
        return this.f48853jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m45614VOXoBRSAa(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44910ixm("Not putting event parameter. Invalid value type. name, type", zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(str), simpleName);
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final int m45615LdHgwGPDjtfZ(int i) {
        return GoogleApiAvailabilityLight.m27849puWeUzyhK().mo27832fZsNJMl(this.f48345zyhKqkFVOX.mo45158oBRSAaY(), 12451000);
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m45616puWeUzyh(String str, String str2, String str3, Bundle bundle, List list, boolean z) {
        int iM45648bLdHgwGPDjtfZs;
        String str4;
        int iM45646OXoBRSAaYbL;
        list = list;
        if (bundle == null) {
            return;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        int i = true != zzibVar.m45141sNJMlCixm().f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45641ixm(231100000, true) ? 0 : 35;
        int i2 = 0;
        boolean z2 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                iM45648bLdHgwGPDjtfZs = !z ? m45648bLdHgwGPDjtfZs(str5) : 0;
                if (iM45648bLdHgwGPDjtfZs == 0) {
                    iM45648bLdHgwGPDjtfZs = m45609LdHgwGPDj(str5);
                }
            } else {
                iM45648bLdHgwGPDjtfZs = 0;
            }
            if (iM45648bLdHgwGPDjtfZs != 0) {
                m45643AaYbLdHgwGPDjtfZ(bundle, iM45648bLdHgwGPDjtfZs, str5, iM45648bLdHgwGPDjtfZs == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (m45644HgwGPDjtfZsNJMl(bundle.get(str5))) {
                    zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44909RSAaYb("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    iM45646OXoBRSAaYbL = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    iM45646OXoBRSAaYbL = m45646OXoBRSAaYbL(str, str2, str5, bundle.get(str5), bundle, list, z, false);
                }
                if (iM45646OXoBRSAaYbL != 0 && !"_ev".equals(str5)) {
                    m45643AaYbLdHgwGPDjtfZ(bundle, iM45646OXoBRSAaYbL, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (m45596qkFVOXoB(str5) && !m45592xb13f1487(str5, zzjm.f48371RSAaYb)) {
                    i2++;
                    if (!m45641ixm(231100000, true)) {
                        zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Item array not supported on client's version of Google Play Services (Android Only)", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2), zzibVar.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                        m45600jtfZsNJMl(bundle, 23);
                        bundle.remove(str5);
                    } else if (i2 > i) {
                        if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(str4, zzfx.f47931vIEcrQTnpuWeUz) || !z2) {
                            zzgr zzgrVarM44929zyhKqkFVOX = zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX();
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i);
                            sb.append(" item-scoped custom params");
                            zzgrVarM44929zyhKqkFVOX.m44910ixm(sb.toString(), zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2), zzibVar.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                        }
                        m45600jtfZsNJMl(bundle, 28);
                        bundle.remove(str5);
                        z2 = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m45617RSAaY(zzpn zzpnVar, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m45600jtfZsNJMl(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        zzpnVar.mo45210zyhKqkFVOX(str, "_err", bundle);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final long m45618XoBRSAaYbLdHgw() {
        long j;
        mo44836puWeUzyhK();
        if (!m45626OXoBRSAa(this.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j = 8;
        } else {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            int iM45632Cixm = m45632Cixm();
            zzibVar.m45141sNJMlCixm();
            j = iM45632Cixm < ((Integer) zzfx.f48003jtfZsNJMl.m44837EcrQTnpuWeUzy(null)).intValue() ? 16L : 0L;
        }
        if (!m45637YbLdHgw("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j |= 2;
        }
        if (j == 0 && !m45621eUzyhK()) {
            j = 64;
        }
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final URL m45619kFVOXoBRSAaY(long j, String str, String str2, long j2, String str3) {
        try {
            Preconditions.m28491qkFVOXoBRSAaY(str2);
            Preconditions.m28491qkFVOXoBRSAaY(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 130000L, Integer.valueOf(m45652Cixm())), str2, str, Long.valueOf(j2));
            if (str.equals(this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44668fZsNJMl())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e) {
            e = e;
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e2) {
            e = e2;
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m45620lCixm(zzgu zzguVar, int i) {
        Bundle bundle = zzguVar.f48063RSAaYb;
        int i2 = 0;
        boolean z = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (m45596qkFVOXoB(str) && (i2 = i2 + 1) > i) {
                zzib zzibVar = this.f48345zyhKqkFVOX;
                if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47931vIEcrQTnpuWeUz) || !z) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm(sb.toString(), zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(zzguVar.f48065zyhKqkFVOX), zzibVar.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                    m45600jtfZsNJMl(bundle, 5);
                }
                bundle.remove(str);
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean m45621eUzyhK() {
        Object e;
        Integer num;
        if (this.f48854qkFVOXoBRSAaY == null) {
            MeasurementManagerFutures measurementManagerFuturesM45613EcrQTnpuWeU = m45613EcrQTnpuWeU();
            boolean z = false;
            if (measurementManagerFuturesM45613EcrQTnpuWeU == null) {
                return false;
            }
            try {
                num = (Integer) measurementManagerFuturesM45613EcrQTnpuWeU.mo13521EcrQTnpuWeUzy().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z = true;
                        }
                    } catch (InterruptedException e2) {
                        e = e2;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Measurement manager api exception", e);
                        this.f48854qkFVOXoBRSAaY = Boolean.FALSE;
                    } catch (CancellationException e3) {
                        e = e3;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Measurement manager api exception", e);
                        this.f48854qkFVOXoBRSAaY = Boolean.FALSE;
                    } catch (ExecutionException e4) {
                        e = e4;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Measurement manager api exception", e);
                        this.f48854qkFVOXoBRSAaY = Boolean.FALSE;
                    } catch (TimeoutException e5) {
                        e = e5;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Measurement manager api exception", e);
                        this.f48854qkFVOXoBRSAaY = Boolean.FALSE;
                    }
                }
                this.f48854qkFVOXoBRSAaY = Boolean.valueOf(z);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e6) {
                e = e6;
                num = null;
            }
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Measurement manager api status result", num);
        }
        return this.f48854qkFVOXoBRSAaY.booleanValue();
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m45622SAaYbLdH(com.google.android.gms.internal.measurement.zzcu zzcuVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning boolean value to wrapper", e);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m45623ZsNJMlCixm() {
        mo44836puWeUzyhK();
        return m45618XoBRSAaYbLdHgw() == 1;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45624sNJMlCixm(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45614VOXoBRSAa(bundle, str, bundle2.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Object m45625DjtfZsNJMl(String str, Object obj) {
        if ("_ev".equals(str)) {
            return m45607x30d4d93a(this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44696hKqkFVOX(null, false), obj, true, true, null);
        }
        return m45607x30d4d93a(m45593OXoBRS(str) ? this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44696hKqkFVOX(null, false) : this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false), obj, false, true, null);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m45626OXoBRSAa(String str) {
        String str2 = (String) zzfx.f47901fZsNJMlCixm.m44837EcrQTnpuWeUzy(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m45627YbLdHgwGPDjtfZsN(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(str, 64);
            if (packageInfoM28794jtfZsNJMlC == null || (signatureArr = packageInfoM28794jtfZsNJMlC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error obtaining certificate", e2);
            return true;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m45628RSAaYbLdHgwGP(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44911zyhKqkFVOX("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        Preconditions.m28484qkFVOXoB(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
        return false;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m45629Cixm(com.google.android.gms.internal.measurement.zzcu zzcuVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning int value to wrapper", e);
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final boolean m45630HgwGPDjtf(String str, String str2) {
        if (str2 == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final Bundle m45631sNJMlCixm(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objM45625DjtfZsNJMl = m45625DjtfZsNJMl(str2, bundle.get(str2));
                if (objM45625DjtfZsNJMl == null) {
                    zzib zzibVar = this.f48345zyhKqkFVOX;
                    zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Param value can't be null", zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(str2));
                } else {
                    m45614VOXoBRSAa(bundle2, str2, objM45625DjtfZsNJMl);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int m45632Cixm() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final SecureRandom m45633xm() {
        mo44836puWeUzyhK();
        if (this.f48851ixm == null) {
            this.f48851ixm = new SecureRandom();
        }
        return this.f48851ixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Bundle m45634ixm(String str, String str2, Bundle bundle, List list, boolean z) {
        int iM45648bLdHgwGPDjtfZs;
        boolean zM45592xb13f1487 = m45592xb13f1487(str2, zzjl.f48367RSAaYb);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        zzib zzibVar = this.f48345zyhKqkFVOX;
        int iM44693xm = zzibVar.m45141sNJMlCixm().m44693xm();
        int i = 0;
        boolean z2 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                iM45648bLdHgwGPDjtfZs = !z ? m45648bLdHgwGPDjtfZs(str3) : 0;
                if (iM45648bLdHgwGPDjtfZs == 0) {
                    iM45648bLdHgwGPDjtfZs = m45609LdHgwGPDj(str3);
                }
            } else {
                iM45648bLdHgwGPDjtfZs = 0;
            }
            if (iM45648bLdHgwGPDjtfZs != 0) {
                m45643AaYbLdHgwGPDjtfZ(bundle2, iM45648bLdHgwGPDjtfZs, str3, iM45648bLdHgwGPDjtfZs == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iM45646OXoBRSAaYbL = m45646OXoBRSAaYbL(str, str2, str3, bundle.get(str3), bundle2, list, z, zM45592xb13f1487);
                if (iM45646OXoBRSAaYbL == 17) {
                    m45643AaYbLdHgwGPDjtfZ(bundle2, 17, str3, Boolean.FALSE);
                } else if (iM45646OXoBRSAaYbL != 0 && !"_ev".equals(str3)) {
                    m45643AaYbLdHgwGPDjtfZ(bundle2, iM45646OXoBRSAaYbL, iM45646OXoBRSAaYbL == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (m45596qkFVOXoB(str3) && (i = i + 1) > iM44693xm) {
                    if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47931vIEcrQTnpuWeUz) || !z2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iM44693xm).length() + 37);
                        sb.append("Event can't contain more than ");
                        sb.append(iM44693xm);
                        sb.append(" params");
                        zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm(sb.toString(), zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2), zzibVar.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                    }
                    m45600jtfZsNJMl(bundle2, 5);
                    bundle2.remove(str3);
                    z2 = true;
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object m45635EcrQTnpuWeUz(String str, Object obj) {
        return "_ldl".equals(str) ? m45607x30d4d93a(m45611AaYbLdH(str), obj, true, false, null) : m45607x30d4d93a(m45611AaYbLdH(str), obj, false, false, null);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m45636YbLdHgwG(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Params already contained engagement", Long.valueOf(j2));
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean m45637YbLdHgw(String str) {
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (Wrappers.m28797zyhKqkFVOX(zzibVar.mo45158oBRSAaY()).m28793zyhKqkFVOX(str) == 0) {
            return true;
        }
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Permission not granted", str);
        return false;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m45638zyhK(com.google.android.gms.internal.measurement.zzcu zzcuVar, Bundle bundle) {
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning bundle value to wrapper", e);
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final boolean m45639sNJMlC(String str, String str2) {
        if (str2 == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m45640MlCixm(com.google.android.gms.internal.measurement.zzcu zzcuVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning byte array to wrapper", e);
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean m45641ixm(int i, boolean z) {
        Boolean boolM45350AaYbLdHgwGPDjtfZ = this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45350AaYbLdHgwGPDjtfZ();
        if (m45652Cixm() < i / 1000) {
            return (boolM45350AaYbLdHgwGPDjtfZ == null || boolM45350AaYbLdHgwGPDjtfZ.booleanValue()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final boolean m45642Cixm(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44909RSAaYb("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m45643AaYbLdHgwGPDjtfZ(Bundle bundle, int i, String str, Object obj) {
        if (m45600jtfZsNJMl(bundle, i)) {
            this.f48345zyhKqkFVOX.m45141sNJMlCixm();
            bundle.putString("_ev", m45649zyhKqkFVOX(str, 40, true));
            if (obj != null) {
                Preconditions.m28484qkFVOXoB(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final boolean m45644HgwGPDjtfZsNJMl(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45645xm(Parcelable[] parcelableArr, int i) {
        Preconditions.m28484qkFVOXoB(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            boolean z = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m45596qkFVOXoB(str) && !m45592xb13f1487(str, zzjm.f48371RSAaYb) && (i2 = i2 + 1) > i) {
                    zzib zzibVar = this.f48345zyhKqkFVOX;
                    if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47931vIEcrQTnpuWeUz) || !z) {
                        zzgr zzgrVarM44929zyhKqkFVOX = zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX();
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        zzgrVarM44929zyhKqkFVOX.m44910ixm(sb.toString(), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(str), zzibVar.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                    }
                    m45600jtfZsNJMl(bundle, 28);
                    bundle.remove(str);
                    z = true;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m45646OXoBRSAaYbL(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int size;
        mo44836puWeUzyhK();
        if (!m45644HgwGPDjtfZsNJMl(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!m45592xb13f1487(str3, zzjm.f48372ixm)) {
                return 20;
            }
            zznk zznkVarM45137XoBRSAaYbLdHgw = this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw();
            zznkVarM45137XoBRSAaYbLdHgw.mo44836puWeUzyhK();
            zznkVarM45137XoBRSAaYbLdHgw.m44865fZsNJMl();
            if (zznkVarM45137XoBRSAaYbLdHgw.m45361hKqkFVOX() && zznkVarM45137XoBRSAaYbLdHgw.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45652Cixm() < 200900) {
                return 25;
            }
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.m45141sNJMlCixm();
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44909RSAaYb("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                zzibVar.m45141sNJMlCixm();
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        if (!m45642Cixm("param", str3, (m45593OXoBRS(str2) || m45593OXoBRS(str3)) ? this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44696hKqkFVOX(null, false) : this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false), obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                m45616puWeUzyh(str, str2, str3, (Bundle) obj, list, z);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44910ixm("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                        return 4;
                    }
                    m45616puWeUzyh(str, str2, str3, (Bundle) parcelable, list, z);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Object obj2 = arrayList2.get(i2);
                    if (!(obj2 instanceof Bundle)) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44910ixm("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                        return 4;
                    }
                    m45616puWeUzyh(str, str2, str3, (Bundle) obj2, list, z);
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final int m45647Cixm(String str) {
        if (!m45630HgwGPDjtf("event", str)) {
            return 2;
        }
        if (!m45654oBRSAaYbLdHgwGPD("event", zzjl.f48369zyhKqkFVOX, zzjl.f48366EcrQTnpuWeUzy, str)) {
            return 13;
        }
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return !m45603yhKqkFVOXoB("event", 40, str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final int m45648bLdHgwGPDjtfZs(String str) {
        if (!m45639sNJMlC("event param", str)) {
            return 3;
        }
        if (!m45654oBRSAaYbLdHgwGPD("event param", null, null, str)) {
            return 14;
        }
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return !m45603yhKqkFVOXoB("event param", 40, str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final String m45649zyhKqkFVOX(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m45650VOXoBRSAaYb(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        String strM44671lCixm = zzibVar.m45141sNJMlCixm().m44671lCixm();
        zzibVar.mo45146ixm();
        return strM44671lCixm.equals(str);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final byte[] m45651Cixm(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final int m45652Cixm() {
        if (this.f48852puWeUzyhK == null) {
            this.f48852puWeUzyhK = Integer.valueOf(GoogleApiAvailabilityLight.m27849puWeUzyhK().m27850EcrQTnpuWeUzy(this.f48345zyhKqkFVOX.mo45158oBRSAaY()) / 1000);
        }
        return this.f48852puWeUzyhK.intValue();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final long m45653tfZsNJMlCixm(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final boolean m45654oBRSAaYbLdHgwGPD(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Name is required and can't be null. Type", str);
            return false;
        }
        Preconditions.m28484qkFVOXoB(str2);
        String[] strArr3 = f48849lCixm;
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(strArr3[i])) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m45592xb13f1487(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m45592xb13f1487(str2, strArr2)) {
            return true;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44910ixm("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final long m45655oBRSAaYb() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.f48850RSAaYb;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f48850RSAaYb;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX()).nextLong();
            int i = this.f48855oBRSAaY + 1;
            this.f48855oBRSAaY = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m45656hKqkFVOX(String str, Object obj) {
        return "_ldl".equals(str) ? m45642Cixm("user property referrer", str, m45611AaYbLdH(str), obj) : m45642Cixm("user property", str, m45611AaYbLdH(str), obj) ? 0 : 7;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m45606(com.google.android.gms.internal.measurement.zzcu zzcuVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy(xcsxTCsNzokgj.cyvKlvFUlqgLOSa, e);
        }
    }
}
