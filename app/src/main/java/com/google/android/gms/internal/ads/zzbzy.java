package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.wrappers.Wrappers;
import com.inmobi.ads.core.JI.hMPwF;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzy implements zzcaa {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Object f31145DjtfZs = new Object();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Boolean f31146EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static zzcaa f31147RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static zzcaa f31148qkFVOXoB;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static zzcaa f31149zyhKq;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f31150EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ExecutorService f31151RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f31152fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AtomicBoolean f31153lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WeakHashMap f31154ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f31155puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f31156zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Set f31157YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final PackageInfo f31158jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f31159qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final VersionInfoParcel f31160oBRSAaY;

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    public zzbzy(Context context, VersionInfoParcel versionInfoParcel) {
        PackageInfo packageInfoM28794jtfZsNJMlC;
        String country;
        this.f31156zyhKqkFVOX = new Object();
        this.f31154ixm = new WeakHashMap();
        zzgal.m36650zyhKqkFVOX();
        this.f31151RSAaYb = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.f31153lCixm = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f31150EcrQTnpuWeUzy = context;
        this.f31160oBRSAaY = versionInfoParcel;
        String string = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29673EcrQTnpuWeU)).booleanValue()) {
            Handler handler = com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy;
            if (context == null || context.getApplicationInfo() == null) {
                packageInfoM28794jtfZsNJMlC = null;
            } else {
                try {
                    packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(context.getApplicationInfo().packageName, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoM28794jtfZsNJMlC = null;
                }
            }
        } else {
            packageInfoM28794jtfZsNJMlC = null;
        }
        this.f31158jtfZsNJMlC = packageInfoM28794jtfZsNJMlC;
        zzbih zzbihVar = zzbiq.f29983npuWeUzyh;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            Handler handler2 = com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy;
            country = Locale.getDefault().getCountry();
        } else {
            country = AppLovinMediationProvider.UNKNOWN;
        }
        this.f31159qkFVOXoBRSAaY = country;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            Context context2 = this.f31150EcrQTnpuWeUzy;
            Handler handler3 = com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy;
            if (context2 != null) {
                try {
                    PackageInfo packageInfoM28794jtfZsNJMlC2 = Wrappers.m28797zyhKqkFVOX(context2).m28794jtfZsNJMlC("com.android.vending", 128);
                    if (packageInfoM28794jtfZsNJMlC2 != null) {
                        string = Integer.toString(packageInfoM28794jtfZsNJMlC2.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            string = AppLovinMediationProvider.UNKNOWN;
        }
        this.f31155puWeUzyhK = string;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30167XoBRS)).intValue() > 0) {
            this.f31157YbLdHgwGPDjtfZsN = new HashSet();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzcaa m32026RSAaYb(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (f31145DjtfZs) {
            try {
                if (f31147RSAaYbLdHgwGP == null) {
                    boolean z = false;
                    if (((Boolean) zzbki.f30494ixm.m31482oBRSAaY()).booleanValue()) {
                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30004xd2622f69)).booleanValue() || ((Boolean) zzbki.f30496zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
                            z = true;
                        }
                    }
                    if (m32027fZsNJMl(context)) {
                        zzbzy zzbzyVar = new zzbzy(context, versionInfoParcel);
                        zzbzyVar.m32034DjtfZs();
                        zzbzyVar.m32037YbLdHgwGPDjtfZsN();
                        f31147RSAaYbLdHgwGP = zzbzyVar;
                    } else if (!z || context == null) {
                        f31147RSAaYbLdHgwGP = new zzbzz();
                    } else {
                        zzbzy zzbzyVar2 = new zzbzy(context, versionInfoParcel, true);
                        zzbzyVar2.m32034DjtfZs();
                        zzbzyVar2.m32037YbLdHgwGPDjtfZsN();
                        f31147RSAaYbLdHgwGP = zzbzyVar2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31147RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m32027fZsNJMl(Context context) {
        if (context == null) {
            return false;
        }
        synchronized (f31145DjtfZs) {
            try {
                if (f31146EcrQTnpuWeU == null) {
                    f31146EcrQTnpuWeU = Boolean.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt(100) < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29940YbLdHgwGPDjtfZ)).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f31146EcrQTnpuWeU.booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30004xd2622f69)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzcaa m32028ixm(Context context) {
        synchronized (f31145DjtfZs) {
            try {
                if (f31148qkFVOXoB == null) {
                    if (m32027fZsNJMl(context)) {
                        f31148qkFVOXoB = new zzbzy(context, VersionInfoParcel.m26990x30d4d93a());
                    } else {
                        f31148qkFVOXoB = new zzbzz();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31148qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m32029puWeUzyhK(Throwable th) {
        return zzgua.m37411zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzf.m27001DjtfZsNJMl(m32031qkFVOXoBRSAaY(th)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:10:0x002b, B:13:0x0035, B:14:0x003c), top: B:19:0x0003 }] */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzcaa m32030jtfZsNJMlC(Context context, VersionInfoParcel versionInfoParcel) {
        synchronized (f31145DjtfZs) {
            try {
                if (f31149zyhKq == null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29951oBR)).booleanValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30004xd2622f69)).booleanValue()) {
                            f31149zyhKq = new zzbzz();
                        } else {
                            f31149zyhKq = new zzbzy(context, versionInfoParcel);
                        }
                    } else {
                        f31149zyhKq = new zzbzz();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31149zyhKq;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m32031qkFVOXoBRSAaY(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:11:0x002d, B:14:0x003b, B:15:0x0042), top: B:20:0x0003 }] */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzcaa m32032oBRSAaY(Context context) {
        synchronized (f31145DjtfZs) {
            try {
                if (f31149zyhKq == null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29951oBR)).booleanValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30004xd2622f69)).booleanValue() || context == null) {
                            f31149zyhKq = new zzbzz();
                        } else {
                            f31149zyhKq = new zzbzy(context, VersionInfoParcel.m26990x30d4d93a());
                        }
                    } else {
                        f31149zyhKq = new zzbzz();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31149zyhKq;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m32034DjtfZs() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.f31156zyhKqkFVOX) {
            this.f31154ixm.put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new zzbzw(this, thread.getUncaughtExceptionHandler()));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m32035lCixm(Thread thread, Throwable th) {
        if (th != null) {
            boolean zM26996VOXoBRSAa = false;
            boolean zEquals = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zM26996VOXoBRSAa |= com.google.android.gms.ads.internal.util.client.zzf.m26996VOXoBRSAa(stackTraceElement.getClassName());
                    zEquals |= zzbzy.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30167XoBRS)).intValue();
            if (iIntValue > 0) {
                if (this.f31157YbLdHgwGPDjtfZsN.size() >= iIntValue) {
                    return;
                }
                String strM32029puWeUzyhK = m32029puWeUzyhK(th);
                if (this.f31157YbLdHgwGPDjtfZsN.contains(strM32029puWeUzyhK)) {
                    return;
                } else {
                    this.f31157YbLdHgwGPDjtfZsN.add(strM32029puWeUzyhK);
                }
            }
            if (!zM26996VOXoBRSAa || zEquals) {
                return;
            }
            if (!this.f31152fZsNJMl) {
                mo32036zyhKqkFVOX(th, "");
            }
            if (this.f31153lCixm.getAndSet(true) || !((Boolean) zzbki.f30494ixm.m31482oBRSAaY()).booleanValue()) {
                return;
            }
            zzbib.m31344EcrQTnpuWeUzy(this.f31150EcrQTnpuWeUzy);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaa
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo32036zyhKqkFVOX(Throwable th, String str) {
        if (this.f31152fZsNJMl) {
            return;
        }
        mo32033EcrQTnpuWeUzy(th, str, 1.0f);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m32037YbLdHgwGPDjtfZsN() {
        Thread.setDefaultUncaughtExceptionHandler(new zzbzv(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    @Override // com.google.android.gms.internal.ads.zzcaa
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo32033EcrQTnpuWeUzy(Throwable th, String str, float f) {
        Throwable th2;
        boolean zM28795qkFVOXoBRSAaY;
        String packageName;
        PackageInfo packageInfoM28794jtfZsNJMlC;
        ActivityManager.MemoryInfo memoryInfoM26995EcrQTnpuWeU;
        if (this.f31152fZsNJMl) {
            return;
        }
        Handler handler = com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy;
        int i = 0;
        if (((Boolean) zzbkz.f30598oBRSAaY.m31482oBRSAaY()).booleanValue()) {
            th2 = th;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th2 = null;
            while (!linkedList.isEmpty()) {
                Throwable th3 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th3.getStackTrace();
                boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29521kFVOXoBRSAa)).booleanValue() && stackTrace != null && stackTrace.length == 0 && com.google.android.gms.ads.internal.util.client.zzf.m26996VOXoBRSAa(th3.getClass().getName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th3.getClass().getName(), "<filtered>", "<filtered>", 1));
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (com.google.android.gms.ads.internal.util.client.zzf.m26996VOXoBRSAa(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z) {
                    th2 = th2 == null ? new Throwable(th3.getMessage()) : new Throwable(th3.getMessage(), th2);
                    th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th2 != null) {
            String name = th.getClass().getName();
            String strM32031qkFVOXoBRSAaY = m32031qkFVOXoBRSAaY(th);
            String strM32029puWeUzyhK = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30259ixm)).booleanValue() ? m32029puWeUzyhK(th) : "";
            double d = f;
            double dRandom = Math.random();
            int i2 = f > 0.0f ? (int) (1.0f / f) : 1;
            if (dRandom < d) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    zM28795qkFVOXoBRSAaY = Wrappers.m28797zyhKqkFVOX(this.f31150EcrQTnpuWeUzy).m28795qkFVOXoBRSAaY();
                } catch (Throwable th4) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error fetching instant app info", th4);
                    zM28795qkFVOXoBRSAaY = false;
                }
                try {
                    packageName = this.f31150EcrQTnpuWeUzy.getPackageName();
                } catch (Throwable unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Cannot obtain package name, proceeding.");
                    packageName = AppLovinMediationProvider.UNKNOWN;
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zM28795qkFVOXoBRSAaY)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE);
                int i3 = Build.VERSION.SDK_INT;
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("api", String.valueOf(i3));
                String str2 = Build.MANUFACTURER;
                String string = Build.MODEL;
                if (!string.startsWith(str2)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + string.length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(string);
                    string = sb.toString();
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("device", string);
                VersionInfoParcel versionInfoParcel = this.f31160oBRSAaY;
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("js", versionInfoParcel.f24340hKqkFVOX).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strM32031qkFVOXoBRSAaY).appendQueryParameter(hMPwF.baLvmdKxjSB, TextUtils.join(",", com.google.android.gms.ads.internal.client.zzba.m26566EcrQTnpuWeUzy().m31369oBRSAaY())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "885195211").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i2)).appendQueryParameter("pb_tm", String.valueOf(zzbkz.f30595ixm.m31482oBRSAaY()));
                Context context = this.f31150EcrQTnpuWeUzy;
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("gmscv", String.valueOf(GoogleApiAvailabilityLight.m27849puWeUzyhK().m27850EcrQTnpuWeUzy(context))).appendQueryParameter("lite", true != versionInfoParcel.f24339LdHgwGPDjtfZsNJM ? "0" : "1");
                if (!TextUtils.isEmpty(strM32029puWeUzyhK)) {
                    builderAppendQueryParameter5.appendQueryParameter("hash", strM32029puWeUzyhK);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30177puWeUzy)).booleanValue() && (memoryInfoM26995EcrQTnpuWeU = com.google.android.gms.ads.internal.util.client.zzf.m26995EcrQTnpuWeU(context)) != null) {
                    builderAppendQueryParameter5.appendQueryParameter("available_memory", Long.toString(memoryInfoM26995EcrQTnpuWeU.availMem));
                    builderAppendQueryParameter5.appendQueryParameter("total_memory", Long.toString(memoryInfoM26995EcrQTnpuWeU.totalMem));
                    builderAppendQueryParameter5.appendQueryParameter("is_low_memory", true != memoryInfoM26995EcrQTnpuWeU.lowMemory ? "0" : "1");
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29983npuWeUzyh)).booleanValue()) {
                    String str3 = this.f31159qkFVOXoBRSAaY;
                    if (!TextUtils.isEmpty(str3)) {
                        builderAppendQueryParameter5.appendQueryParameter("countrycode", str3);
                    }
                    String str4 = this.f31155puWeUzyhK;
                    if (!TextUtils.isEmpty(str4)) {
                        builderAppendQueryParameter5.appendQueryParameter("psv", str4);
                    }
                    if (i3 >= 26) {
                        packageInfoM28794jtfZsNJMlC = WebView.getCurrentWebViewPackage();
                    } else if (context == null) {
                        packageInfoM28794jtfZsNJMlC = null;
                    } else {
                        try {
                            packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC("com.android.webview", 128);
                        } catch (PackageManager.NameNotFoundException unused2) {
                            packageInfoM28794jtfZsNJMlC = null;
                        }
                    }
                    if (packageInfoM28794jtfZsNJMlC != null) {
                        builderAppendQueryParameter5.appendQueryParameter("wvvc", Integer.toString(packageInfoM28794jtfZsNJMlC.versionCode));
                        builderAppendQueryParameter5.appendQueryParameter("wvvn", packageInfoM28794jtfZsNJMlC.versionName);
                        builderAppendQueryParameter5.appendQueryParameter("wvpn", packageInfoM28794jtfZsNJMlC.packageName);
                    }
                }
                PackageInfo packageInfo = this.f31158jtfZsNJMlC;
                if (packageInfo != null) {
                    builderAppendQueryParameter5.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    builderAppendQueryParameter5.appendQueryParameter(RUOsaeAVubb.oTpYJwxxKF, packageInfo.versionName);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30349zyhK)).booleanValue()) {
                    builderAppendQueryParameter5.appendQueryParameter("uev", zzgua.m37411zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzf.m27011zyhKqkFVOX(this.f31150EcrQTnpuWeUzy)));
                }
                arrayList2.add(builderAppendQueryParameter5.toString());
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    final String str5 = (String) obj;
                    final com.google.android.gms.ads.internal.util.client.zzu zzuVar = new com.google.android.gms.ads.internal.util.client.zzu(this.f31150EcrQTnpuWeUzy, null);
                    this.f31151RSAaYb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbzx
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzuVar.m27066ixm(str5, null);
                        }
                    });
                }
            }
        }
    }

    public zzbzy(Context context, VersionInfoParcel versionInfoParcel, boolean z) {
        this(context, versionInfoParcel);
        this.f31152fZsNJMl = true;
    }
}
