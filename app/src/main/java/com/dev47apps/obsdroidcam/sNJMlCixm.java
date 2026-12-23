package com.dev47apps.obsdroidcam;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.core.os.UserManagerCompat;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ኍsồNㇻJ㗺ÀᵸðᦇMⲷéᵫúᏮl㸧þ㭎ùㆩòΉÿ㛑Cყµᢄñᵡå㦕iᑑx㓨mᑂËᯏë㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class sNJMlCixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f20688EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final C2171QTnpuWeUz f20689RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C1990LdHgwGPDjt f20692ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final InterfaceC0364Yd f20693puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f20694zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final C1094q2 f20696qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Object f20687YbLdHgwGPDjtfZsN = new Object();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Map f20686DjtfZs = new ArrayMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AtomicBoolean f20697oBRSAaY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicBoolean f20695jtfZsNJMlC = new AtomicBoolean();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final List f20691lCixm = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final List f20690fZsNJMl = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ኍsồNㇻJ㗺ÀᵸðᦇMⲷéᵫúᏮl㸧þ㭎ùㆩòΉÿ㛑Cყµᢄñᵡå㦕iᑑx㓨mᑂËᯏë㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy implements BackgroundDetector.BackgroundStateChangeListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AtomicReference f20698zyhKqkFVOX = new AtomicReference();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m22362ixm(Context context) {
            if (PlatformVersion.m28773zyhKqkFVOX() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f20698zyhKqkFVOX.get() == null) {
                    EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
                    if (AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(f20698zyhKqkFVOX, null, ecrQTnpuWeUzy)) {
                        BackgroundDetector.m27996ixm(application);
                        BackgroundDetector.m27995EcrQTnpuWeUzy().m27998zyhKqkFVOX(ecrQTnpuWeUzy);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo22363zyhKqkFVOX(boolean z) {
            synchronized (sNJMlCixm.f20687YbLdHgwGPDjtfZsN) {
                try {
                    ArrayList arrayList = new ArrayList(sNJMlCixm.f20686DjtfZs.values());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        sNJMlCixm snjmlcixm = (sNJMlCixm) obj;
                        if (snjmlcixm.f20697oBRSAaY.get()) {
                            snjmlcixm.m22359xm(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ኍsồNㇻJ㗺ÀᵸðᦇMⲷéᵫúᏮl㸧þ㭎ùㆩòΉÿ㛑Cყµᢄñᵡå㦕iᑑx㓨mᑂËᯏë㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends BroadcastReceiver {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static AtomicReference f20699EcrQTnpuWeUzy = new AtomicReference();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f20700zyhKqkFVOX;

        public ixm(Context context) {
            this.f20700zyhKqkFVOX = context;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m22364EcrQTnpuWeUzy(Context context) {
            if (f20699EcrQTnpuWeUzy.get() == null) {
                ixm ixmVar = new ixm(context);
                if (AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(f20699EcrQTnpuWeUzy, null, ixmVar)) {
                    context.registerReceiver(ixmVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (sNJMlCixm.f20687YbLdHgwGPDjtfZsN) {
                try {
                    Iterator it = sNJMlCixm.f20686DjtfZs.values().iterator();
                    while (it.hasNext()) {
                        ((sNJMlCixm) it.next()).m22354RSAaYbLdHgwGP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m22366ixm();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m22366ixm() {
            this.f20700zyhKqkFVOX.unregisterReceiver(this);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ኍsồNㇻJ㗺ÀᵸðᦇMⲷéᵫúᏮl㸧þ㭎ùㆩòΉÿ㛑Cყµᢄñᵡå㦕iᑑx㓨mᑂËᯏë㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public interface zyhKqkFVOX {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo22367zyhKqkFVOX(boolean z);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ oBRSAa m22339EcrQTnpuWeUzy(sNJMlCixm snjmlcixm, Context context) {
        return new oBRSAa(context, snjmlcixm.m22358zyhKq(), (InterfaceC0398ae) snjmlcixm.f20689RSAaYb.mo17245zyhKqkFVOX(InterfaceC0398ae.class));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static sNJMlCixm m22341EcrQTnpuWeU(Context context) {
        synchronized (f20687YbLdHgwGPDjtfZsN) {
            try {
                if (f20686DjtfZs.containsKey("[DEFAULT]")) {
                    return m22345YbLdHgwGPDjtfZsN();
                }
                C1990LdHgwGPDjt c1990LdHgwGPDjtM24402zyhKqkFVOX = C1990LdHgwGPDjt.m24402zyhKqkFVOX(context);
                if (c1990LdHgwGPDjtM24402zyhKqkFVOX == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m22348zyhKqkFVOX(context, c1990LdHgwGPDjtM24402zyhKqkFVOX);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static String m22342lCixm(String str) {
        return str.trim();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m22344zyhKqkFVOX(sNJMlCixm snjmlcixm, boolean z) {
        if (z) {
            snjmlcixm.getClass();
        } else {
            ((C2292YbLdHgwGPDjt) snjmlcixm.f20693puWeUzyhK.get()).m25467qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static sNJMlCixm m22345YbLdHgwGPDjtfZsN() {
        sNJMlCixm snjmlcixm;
        synchronized (f20687YbLdHgwGPDjtfZsN) {
            try {
                snjmlcixm = (sNJMlCixm) f20686DjtfZs.get("[DEFAULT]");
                if (snjmlcixm == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.m28778zyhKqkFVOX() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C2292YbLdHgwGPDjt) snjmlcixm.f20693puWeUzyhK.get()).m25467qkFVOXoBRSAaY();
            } catch (Throwable th) {
                throw th;
            }
        }
        return snjmlcixm;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static sNJMlCixm m22348zyhKqkFVOX(Context context, C1990LdHgwGPDjt c1990LdHgwGPDjt) {
        return m22347OXoBRSAaYbL(context, c1990LdHgwGPDjt, "[DEFAULT]");
    }

    public boolean equals(Object obj) {
        if (obj instanceof sNJMlCixm) {
            return this.f20688EcrQTnpuWeUzy.equals(((sNJMlCixm) obj).m22350DjtfZs());
        }
        return false;
    }

    public int hashCode() {
        return this.f20688EcrQTnpuWeUzy.hashCode();
    }

    public String toString() {
        return Objects.m28472ixm(this).m28474zyhKqkFVOX("name", this.f20688EcrQTnpuWeUzy).m28474zyhKqkFVOX("options", this.f20692ixm).toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String m22350DjtfZs() {
        m22357puWeUzyhK();
        return this.f20688EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Context m22351fZsNJMl() {
        m22357puWeUzyhK();
        return this.f20694zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Object m22352lCixm(Class cls) {
        m22357puWeUzyhK();
        return this.f20689RSAaYb.mo17245zyhKqkFVOX(cls);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m22353DjtfZsNJMl() {
        m22357puWeUzyhK();
        return ((oBRSAa) this.f20696qkFVOXoBRSAaY.get()).m22663EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m22354RSAaYbLdHgwGP() {
        if (!UserManagerCompat.m4595zyhKqkFVOX(this.f20694zyhKqkFVOX)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m22350DjtfZs());
            ixm.m22364EcrQTnpuWeUzy(this.f20694zyhKqkFVOX);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m22350DjtfZs());
        this.f20689RSAaYb.m25098zyhKq(m22356ixm());
        ((C2292YbLdHgwGPDjt) this.f20693puWeUzyhK.get()).m25467qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public C1990LdHgwGPDjt m22355qkFVOXoB() {
        m22357puWeUzyhK();
        return this.f20692ixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m22356ixm() {
        return "[DEFAULT]".equals(m22350DjtfZs());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m22357puWeUzyhK() {
        Preconditions.m28492OXoBRSAaYbL(!this.f20695jtfZsNJMlC.get(), "FirebaseApp was deleted");
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public String m22358zyhKq() {
        return Base64Utils.m28732ixm(m22350DjtfZs().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.m28732ixm(m22355qkFVOXoB().m24405ixm().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m22360qkFVOXoBRSAaY(zyhKqkFVOX zyhkqkfvox) {
        m22357puWeUzyhK();
        if (this.f20697oBRSAaY.get() && BackgroundDetector.m27995EcrQTnpuWeUzy().m27997RSAaYb()) {
            zyhkqkfvox.mo22367zyhKqkFVOX(true);
        }
        this.f20691lCixm.add(zyhkqkfvox);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m22359xm(boolean z) {
        Log.d(xcsxTCsNzokgj.dTEiLrSRa, "Notifying background state change listeners.");
        Iterator it = this.f20691lCixm.iterator();
        while (it.hasNext()) {
            ((zyhKqkFVOX) it.next()).mo22367zyhKqkFVOX(z);
        }
    }

    public sNJMlCixm(final Context context, String str, C1990LdHgwGPDjt c1990LdHgwGPDjt) {
        this.f20694zyhKqkFVOX = (Context) Preconditions.m28484qkFVOXoB(context);
        this.f20688EcrQTnpuWeUzy = Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f20692ixm = (C1990LdHgwGPDjt) Preconditions.m28484qkFVOXoB(c1990LdHgwGPDjt);
        AbstractC0493ck abstractC0493ckM46628EcrQTnpuWeUzy = FirebaseInitProvider.m46628EcrQTnpuWeUzy();
        AbstractC1767RSAaYbLd.m23405EcrQTnpuWeUzy("Firebase");
        AbstractC1767RSAaYbLd.m23405EcrQTnpuWeUzy("ComponentDiscovery");
        List listM23342EcrQTnpuWeUzy = OXoBRSAaYbLdH.m23340ixm(context, ComponentDiscoveryService.class).m23342EcrQTnpuWeUzy();
        AbstractC1767RSAaYbLd.m23406zyhKqkFVOX();
        AbstractC1767RSAaYbLd.m23405EcrQTnpuWeUzy(xcsxTCsNzokgj.FCH);
        C2171QTnpuWeUz.EcrQTnpuWeUzy ecrQTnpuWeUzyM25105jtfZsNJMlC = C2171QTnpuWeUz.m25093YbLdHgwGPDjtfZsN(EnumC1304uo.INSTANCE).m25103RSAaYb(listM23342EcrQTnpuWeUzy).m25104ixm(new FirebaseCommonRegistrar()).m25104ixm(new ExecutorsRegistrar()).m25102EcrQTnpuWeUzy(C2379GPDjtfZsNJMlC.m25680zyhKqkFVOX(context, Context.class, new Class[0])).m25102EcrQTnpuWeUzy(C2379GPDjtfZsNJMlC.m25680zyhKqkFVOX(this, sNJMlCixm.class, new Class[0])).m25102EcrQTnpuWeUzy(C2379GPDjtfZsNJMlC.m25680zyhKqkFVOX(c1990LdHgwGPDjt, C1990LdHgwGPDjt.class, new Class[0])).m25105jtfZsNJMlC(new C2000ZsNJMlC());
        if (UserManagerCompat.m4595zyhKqkFVOX(context) && FirebaseInitProvider.m46629ixm()) {
            ecrQTnpuWeUzyM25105jtfZsNJMlC.m25102EcrQTnpuWeUzy(C2379GPDjtfZsNJMlC.m25680zyhKqkFVOX(abstractC0493ckM46628EcrQTnpuWeUzy, AbstractC0493ck.class, new Class[0]));
        }
        C2171QTnpuWeUz c2171QTnpuWeUzM25106oBRSAaY = ecrQTnpuWeUzyM25105jtfZsNJMlC.m25106oBRSAaY();
        this.f20689RSAaYb = c2171QTnpuWeUzM25106oBRSAaY;
        AbstractC1767RSAaYbLd.m23406zyhKqkFVOX();
        this.f20696qkFVOXoBRSAaY = new C1094q2(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ᖗo㲾Bㅪíᱡü㪙ÎⰏÔညýᴾRⱒS㜌AあÑ㥓a㼜ê
            @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
            public final Object get() {
                return sNJMlCixm.m22339EcrQTnpuWeUzy(this.f20917zyhKqkFVOX, context);
            }
        });
        this.f20693puWeUzyhK = c2171QTnpuWeUzM25106oBRSAaY.mo17243RSAaYb(C2292YbLdHgwGPDjt.class);
        m22360qkFVOXoBRSAaY(new zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ᗈi㗨xᔠmⴊËផë㖎ᠫᅂᅪ㩦ᑼ㝗ᤌ㲠ᭉ㡛ℜ㪹ᣧᓎ㐹
            @Override // com.dev47apps.obsdroidcam.sNJMlCixm.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo22367zyhKqkFVOX(boolean z) {
                sNJMlCixm.m22344zyhKqkFVOX(this.f20943zyhKqkFVOX, z);
            }
        });
        AbstractC1767RSAaYbLd.m23406zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static sNJMlCixm m22347OXoBRSAaYbL(Context context, C1990LdHgwGPDjt c1990LdHgwGPDjt, String str) {
        sNJMlCixm snjmlcixm;
        EcrQTnpuWeUzy.m22362ixm(context);
        String strM22342lCixm = m22342lCixm(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f20687YbLdHgwGPDjtfZsN) {
            Map map = f20686DjtfZs;
            Preconditions.m28492OXoBRSAaYbL(!map.containsKey(strM22342lCixm), tyUi.wEVbdFEXZlwFpcF + strM22342lCixm + " already exists!");
            Preconditions.m28489zyhKq(context, "Application context cannot be null.");
            snjmlcixm = new sNJMlCixm(context, strM22342lCixm, c1990LdHgwGPDjt);
            map.put(strM22342lCixm, snjmlcixm);
        }
        snjmlcixm.m22354RSAaYbLdHgwGP();
        return snjmlcixm;
    }
}
