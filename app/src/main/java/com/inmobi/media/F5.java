package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2076hKqkFV;
import com.dev47apps.obsdroidcam.C0217Fd;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.GPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class F5 {
    public static String d;
    public static final M1 f;
    public static final M1 g;
    public static final String i;
    public static final C0239Ib j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static volatile boolean n;
    public static volatile long o;
    public static final InterfaceC1049p2 p;
    public static final InterfaceC1049p2 q;
    public static final InterfaceC1049p2 r;
    public static final JSONArray s;
    public static final /* synthetic */ com.dev47apps.obsdroidcam.R1[] b = {AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(F5.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(F5.class, "curDeviceVolume", "getCurDeviceVolume()I", 0)), AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(F5.class, "asyncNetworkInfo", "getAsyncNetworkInfo()Ljava/lang/String;", 0))};
    public static final F5 a = new F5();
    public static long c = -1;
    public static final String e = F5.class.getSimpleName();
    public static final M1 h = new M1("", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㿀Ëᵚë㝥㟙ᨯ㛫ᵭᑰ㹷㝠㨅ᮠⴒ㱐㤱ᴔớᦐᄟឯ㽭ᮾℙ㕧㘿
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.F5.a();
        }
    }, true, true);

    static {
        int i2 = 15;
        f = new M1(i2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㺈EᲴcልr㤁îỾQᅫøᕅT㚸n㱛Ì㙏pᦄu㲟Wᙩõ㳶eṊUㆰÈᴷÉ
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Integer.valueOf(com.inmobi.media.F5.C());
            }
        }, 12);
        g = new M1(i2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᇪçṕOῡÕ㖧Ø㲸XⴘÞ㩹ö㫹Ò㡓äᒋoếBᦾí
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Integer.valueOf(com.inmobi.media.F5.c());
            }
        }, 8);
        String str = Build.VERSION.RELEASE;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "RELEASE");
        i = str;
        int i3 = Build.VERSION.SDK_INT;
        StringBuilder sb = new StringBuilder();
        sb.append(i3);
        j = new C0239Ib("d-api-lev", sb.toString());
        String str2 = Build.MANUFACTURER;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "MANUFACTURER");
        k = str2;
        String str3 = Build.MODEL;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "MODEL");
        l = str3;
        String str4 = Build.HARDWARE;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "HARDWARE");
        m = str4;
        com.dev47apps.obsdroidcam.A2 a2 = com.dev47apps.obsdroidcam.A2.PUBLICATION;
        p = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㡽à㫌Z㹭èᔜÙ㐍sኮN〻JᕐÀボðⵠMᒫéⶸú㫶lまþጯùᅟòጱÿᐑCᏐµ㩤ñ㢔åႪi㟗xÅm㭜Ë
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.F5.D();
            }
        });
        q = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㯞nᘎÌᗛpἢuヤW㛌õ㩴e㠫UṫÈ㟓É㛡Úᚡzίûᎁy
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(com.inmobi.media.F5.d());
            }
        });
        InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㴲Òⲏäㅙo㝉Bᒄí㼊üᮕÎᐇÔᴯý㻛RᨣSᔨA㻍Ñ㟶aᖆê
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.F5.b();
            }
        });
        r = interfaceC1049p2M21560EcrQTnpuWeUzy;
        s = (JSONArray) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue();
    }

    public static boolean A() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean B() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static final int C() {
        Context context = AbstractC2757fj.a;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 15;
    }

    public static final D5 D() {
        boolean z;
        String str;
        a.getClass();
        try {
            Context context = AbstractC2757fj.a;
            if (context == null) {
                return new D5(null, false);
            }
            PackageManager packageManager = context.getPackageManager();
            try {
                z = packageManager.getApplicationEnabledSetting("com.android.vending") >= 2;
            } catch (Exception unused) {
            }
            try {
                str = packageManager.getPackageInfo("com.android.vending", 0).versionName;
                if (str == null) {
                    str = "";
                }
            } catch (Exception unused2) {
                str = null;
            }
            return new D5(str, z);
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e2));
            return new D5(null, false);
        }
    }

    public static void E() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㯰FᔪV㝓ç㪑O㯊Õ㖾Ø㮻XᗼÞ㬍öኅÒᱳä㐘oᓓBὠíᖇüℸÎ㜷Ô
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.F();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void F() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            c = availableBytes / ((long) 1048576);
        } catch (Exception e2) {
            AbstractC3109t9.a(e2);
        }
    }

    public static void G() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᏤZⱭè㽯ÙᬔsⅡN㖡JᙯÀ㾃ðᇎMᦣéᳲú㮓lგþ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.H();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void H() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerM22059zyhKqkFVOX = GPDjtfZsNJMl.m22059zyhKqkFVOX(systemService);
        Object systemService2 = context.getSystemService("storage");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long freeBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeM24693zyhKqkFVOX = AbstractC2076hKqkFV.m24693zyhKqkFVOX(it.next());
            try {
                UUID uuidFromString = UUID.fromString(String.valueOf(storageVolumeM24693zyhKqkFVOX.getUuid()));
                com.dev47apps.obsdroidcam.N.m18273ixm(uuidFromString);
                if (storageVolumeM24693zyhKqkFVOX.getState().equals("mounted")) {
                    try {
                        freeBytes += storageStatsManagerM22059zyhKqkFVOX.getFreeBytes(uuidFromString);
                    } catch (Exception e2) {
                        Q2 q2 = new Q2(e2);
                        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                        AbstractC2619aa.a(q2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static void I() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ⵈb㰖Ó㚒LⶴdᇙHᮌìἁgⰅw㫯á㘳GⴕPᚘDᓘj㙆Ç㨪t㖫â㳳Ûᣚf
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.J();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static void K() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㣵ÿᑏCㅱµᨍñ㶢åἮiẠxᶸmခË㽊ë㽺㲑㼡
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.L();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            float blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(blockCountLong / 1048576);
            d = sb.toString();
        } catch (Exception e2) {
            AbstractC3109t9.a(e2);
        }
    }

    public static void M() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᯊDᵗjᇪÇṕtῡâ㖧Û㲸fⴘÁ㩹à㫹Z㡓èᒋÙếs
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.N();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void N() {
        UUID uuidFromString;
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerM22059zyhKqkFVOX = GPDjtfZsNJMl.m22059zyhKqkFVOX(systemService);
        Object systemService2 = context.getSystemService("storage");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long totalBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeM24693zyhKqkFVOX = AbstractC2076hKqkFV.m24693zyhKqkFVOX(it.next());
            String uuid = storageVolumeM24693zyhKqkFVOX.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                com.dev47apps.obsdroidcam.N.m18273ixm(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    com.dev47apps.obsdroidcam.N.m18273ixm(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolumeM24693zyhKqkFVOX.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManagerM22059zyhKqkFVOX.getTotalBytes(uuidFromString);
                } catch (Exception e2) {
                    Q2 q2 = new Q2(e2);
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(q2);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(totalBytes / ((long) 1048576));
        d = sb.toString();
    }

    public static void O() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ἒËၓë㩶㓋ᨼ㪛ṋ㔛㧎ᨭᏭ㛊ᓫቂ㤕ፃᄬᛠっⰵ㺔ዻឃወᵠᜇ㽐ⸯፈ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.F5.P();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void P() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerM22059zyhKqkFVOX = GPDjtfZsNJMl.m22059zyhKqkFVOX(systemService);
        Object systemService2 = context.getSystemService("storage");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long totalBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeM24693zyhKqkFVOX = AbstractC2076hKqkFV.m24693zyhKqkFVOX(it.next());
            UUID storageUuid = storageVolumeM24693zyhKqkFVOX.getStorageUuid();
            if (storageUuid != null && storageVolumeM24693zyhKqkFVOX.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManagerM22059zyhKqkFVOX.getTotalBytes(storageUuid);
                } catch (Exception e2) {
                    Q2 q2 = new Q2(e2);
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(q2);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(totalBytes / ((long) 1048576));
        d = sb.toString();
    }

    public static final int c() {
        Context context = AbstractC2757fj.a;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 15;
    }

    public static String e() {
        Context context = AbstractC2757fj.a;
        if (context == null || !AbstractC2625ag.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return "";
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(F5.class.getSimpleName(), "getSimpleName(...)");
            e2.toString();
        }
        if (activeNetworkInfo == null) {
            return "";
        }
        return Build.VERSION.SDK_INT < 28 ? a(activeNetworkInfo) : a(connectivityManager, activeNetworkInfo);
    }

    public static C0239Ib f() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? new C0239Ib("d-airplane-m", "1") : new C0239Ib("d-airplane-m", "0");
    }

    public static final String g() {
        F5 f5 = a;
        f5.getClass();
        String str = (String) h.getValue(f5, b[2]);
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "0", false, 2, null)) {
            return "carrier";
        }
        return com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "1", false, 2, null) ? "wifi" : "NIL";
    }

    public static C0239Ib h() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            I();
        } else if (i2 >= 26) {
            G();
        } else {
            E();
        }
        long j2 = c;
        if (j2 != -1) {
            return new C0239Ib("d-av-disk", String.valueOf(j2));
        }
        return null;
    }

    public static C0239Ib i() {
        Context context = AbstractC2757fj.a;
        Integer numValueOf = null;
        if (context == null) {
            return null;
        }
        Intent intentA = N3.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentA != null) {
            numValueOf = Integer.valueOf((int) ((intentA.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intentA.getIntExtra("scale", -1)));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(numValueOf);
        return new C0239Ib("d-bat-lev", sb.toString());
    }

    public static C0239Ib j() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("power");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode() ? new C0239Ib("d-bat-sav", "1") : new C0239Ib("d-bat-sav", "0");
    }

    public static C0239Ib k() {
        String str;
        int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i2 == 16) {
            str = "0";
        } else {
            if (i2 != 32) {
                return null;
            }
            str = "1";
        }
        return new C0239Ib("d-drk-m", str);
    }

    public static C0239Ib l() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("notification");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            return new C0239Ib("d-dnd", (currentInterruptionFilter == 2 || currentInterruptionFilter == 3 || currentInterruptionFilter == 4) ? "1" : "0");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    public static C0239Ib m() {
        String language;
        ArrayList arrayList = new ArrayList();
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("input_method");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(enabledInputMethodList, "getEnabledInputMethodList(...)");
        Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
        while (it.hasNext()) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
            for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(inputMethodSubtype.getMode(), "keyboard")) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        String languageTag = inputMethodSubtype.getLanguageTag();
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(languageTag, "getLanguageTag(...)");
                        if (languageTag.length() > 0) {
                            language = Locale.forLanguageTag(inputMethodSubtype.getLanguageTag()).getLanguage();
                        } else {
                            language = new Locale(inputMethodSubtype.getLocale()).getLanguage();
                        }
                    } else {
                        language = new Locale(inputMethodSubtype.getLocale()).getLanguage();
                    }
                    com.dev47apps.obsdroidcam.N.m18273ixm(language);
                    if (language.length() > 0) {
                        arrayList.add(language);
                    }
                }
            }
        }
        return new C0239Ib("d-key-lang", new JSONArray((Collection) arrayList).toString());
    }

    public static int n() {
        String strE = e();
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(strE, "0", false, 2, null)) {
            return 0;
        }
        return com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(strE, "1", false, 2, null) ? 1 : 2;
    }

    public static final String o() {
        a.getClass();
        int iN = n();
        if (iN != 0) {
            return iN != 1 ? "NIL" : "wifi";
        }
        return "carrier";
    }

    public static HashMap p() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        boolean enabled = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getBts().getEnabled();
        HashMap map = new HashMap();
        try {
            if (enabled) {
                map.put("d-t1", s.toString());
                return map;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            return map;
        } catch (Exception unused) {
        }
    }

    public static C0239Ib q() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            O();
        } else if (i2 >= 26) {
            M();
        } else {
            K();
        }
        String str = d;
        if (str != null) {
            return new C0239Ib("d-tot-disk", str);
        }
        return null;
    }

    public static boolean r() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static boolean s() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean u() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean v() {
        return Build.VERSION.SDK_INT >= 36;
    }

    public static boolean w() {
        return true;
    }

    public static boolean x() {
        return true;
    }

    public static boolean y() {
        return true;
    }

    public static boolean z() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public final int a(Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        M1 m1 = g;
        com.dev47apps.obsdroidcam.R1[] r1Arr = b;
        int iIntValue = ((Number) m1.getValue(this, r1Arr[1])).intValue();
        int iIntValue2 = ((Number) f.getValue(this, r1Arr[0])).intValue();
        if (iIntValue2 > 0) {
            return (iIntValue * 100) / iIntValue2;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(F5.class.getSimpleName(), "getSimpleName(...)");
        return 0;
    }

    public final HashMap b(boolean z) {
        int iAvailableProcessors;
        HashMap map = new HashMap();
        map.put("os-v", i);
        map.put("d-brand-name", Build.BRAND);
        map.put("d-manufacturer-name", k);
        map.put("d-model-name", l);
        map.put("d-nettype-raw", e());
        String string = Locale.getDefault().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        map.put("d-localization", string);
        String language = Locale.getDefault().getLanguage();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(language, "getLanguage(...)");
        map.put("d-language", language);
        map.put("d-devicemachinehw", m);
        if (System.currentTimeMillis() >= o) {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
            SignalsConfig signalsConfig = (SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class);
            o = (((long) signalsConfig.getLowMemoryFreq()) * 1000) + System.currentTimeMillis();
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new E5(null), 3, null);
        }
        map.put("d-lowmem", String.valueOf(n));
        try {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e2);
            iAvailableProcessors = 0;
        }
        map.put("d-pcount", String.valueOf(iAvailableProcessors));
        map.put("d-emu", String.valueOf(((Boolean) q.getValue()).booleanValue()));
        InterfaceC1049p2 interfaceC1049p3 = p;
        map.put("d-ps-disabled", String.valueOf(((D5) interfaceC1049p3.getValue()).a));
        String str = ((D5) interfaceC1049p3.getValue()).b;
        if (str == null) {
            str = "N/A";
        }
        map.put("d-ps-v", str);
        map.put("d-media-volume", String.valueOf(a(AbstractC2757fj.a, z)));
        return map;
    }

    public static final void J() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerM22059zyhKqkFVOX = GPDjtfZsNJMl.m22059zyhKqkFVOX(systemService);
        Object systemService2 = context.getSystemService("storage");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long freeBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeM24693zyhKqkFVOX = AbstractC2076hKqkFV.m24693zyhKqkFVOX(it.next());
            UUID storageUuid = storageVolumeM24693zyhKqkFVOX.getStorageUuid();
            if (storageUuid != null && storageVolumeM24693zyhKqkFVOX.getState().equals(wOsbJFEvz.OPpfVlIeJDJtP)) {
                try {
                    freeBytes += storageStatsManagerM22059zyhKqkFVOX.getFreeBytes(storageUuid);
                } catch (Exception e2) {
                    Q2 q2 = new Q2(e2);
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(q2);
                }
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static final boolean d() {
        String str = KLiisXuGtUW.WgsqcuZsgxk;
        a.getClass();
        try {
            String str2 = Build.FINGERPRINT;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "FINGERPRINT");
            Locale locale = Locale.ROOT;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase = str2.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase, str);
            String str3 = Build.MODEL;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "MODEL");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase2 = str3.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase2, str);
            String str4 = Build.MANUFACTURER;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "MANUFACTURER");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase3 = str4.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase3, str);
            String str5 = Build.BRAND;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "BRAND");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase4 = str5.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase4, str);
            String str6 = Build.DEVICE;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "DEVICE");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase5 = str6.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase5, str);
            String str7 = Build.HARDWARE;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str7, "HARDWARE");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase6 = str7.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase6, str);
            String str8 = Build.PRODUCT;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str8, "PRODUCT");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ROOT");
            String lowerCase7 = str8.toLowerCase(locale);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase7, str);
            if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(lowerCase, "generic", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(lowerCase, AppLovinMediationProvider.UNKNOWN, false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase2, "google_sdk", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase2, "emu", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase2, "Android SDK built for x86", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase3, "Genymotion", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase7, "sdk", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase7, "vbox86p", false, 2, null) || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase7, "emu", false, 2, null) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(lowerCase6, "goldfish") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(lowerCase6, "ranchu") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(lowerCase6, "vbox86p") || com.dev47apps.obsdroidcam.Pk.m18505zyhKq(lowerCase6, "nox", false, 2, null)) {
                return true;
            }
            return com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(lowerCase4, "generic", false, 2, null) && com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(lowerCase5, "generic", false, 2, null);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String a() {
        a.getClass();
        return e();
    }

    public static String a(NetworkInfo networkInfo) {
        int type = networkInfo.getType();
        int subtype = networkInfo.getSubtype();
        if (type != 0) {
            if (type != 1) {
                return String.valueOf(type);
            }
            return "1";
        }
        return type + "|" + subtype;
    }

    public static String a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "0|" + networkInfo.getSubtype();
        }
        if (networkCapabilities.hasTransport(1)) {
            return "1";
        }
        if (networkCapabilities.hasTransport(2)) {
            return "7";
        }
        if (networkCapabilities.hasTransport(3)) {
            return "9";
        }
        if (networkCapabilities.hasTransport(4)) {
            return "17";
        }
        if (networkCapabilities.hasTransport(5)) {
            return "10";
        }
        return networkCapabilities.hasTransport(6) ? "11" : "8";
    }

    public final HashMap a(boolean z) {
        HashMap map = new HashMap();
        try {
            map.putAll(b(z));
            map.putAll(p());
            return map;
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(F5.class.getSimpleName(), "getSimpleName(...)");
            e2.getMessage();
            return map;
        }
    }

    public static final JSONArray b() {
        a.getClass();
        Context context = AbstractC2757fj.a;
        if (context != null) {
            try {
                C3027q4 c3027q4 = AbstractC2768g4.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
                SignalsConfig signalsConfig = (SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class);
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "boot_time");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("bt", "key");
                JSONArray jSONArray = new JSONArray(qaA.a.getString("bt", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                Long lValueOf = jSONArray.length() > 0 ? Long.valueOf(jSONArray.optLong(jSONArray.length() - 1, 0L)) : null;
                if (lValueOf != null) {
                    if (Math.abs(lValueOf.longValue() - jCurrentTimeMillis) <= ((long) signalsConfig.getBts().getThreshold()) * 1000) {
                        return jSONArray;
                    }
                }
                jSONArray.put(jCurrentTimeMillis);
                while (jSONArray.length() > 0 && jSONArray.length() > signalsConfig.getBts().getMaxEntries()) {
                    jSONArray.remove(0);
                }
                qaA.a("bt", jSONArray.toString(), true);
                return jSONArray;
            } catch (Exception e2) {
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC3109t9.a(e2);
            }
        }
        return new JSONArray();
    }
}
