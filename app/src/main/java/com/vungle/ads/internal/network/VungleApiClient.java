package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.URLUtil;
import androidx.core.content.ContextCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.C0690h1;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EnumC0350Wd;
import com.dev47apps.obsdroidcam.I;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P0;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.X7;
import com.dev47apps.obsdroidcam.Z0;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.a3;
import com.vungle.ads.internal.model.b3;
import com.vungle.ads.internal.model.c1;
import com.vungle.ads.internal.model.c3;
import com.vungle.ads.internal.model.g1;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.model.j1;
import com.vungle.ads.internal.model.l0;
import com.vungle.ads.internal.model.m1;
import com.vungle.ads.internal.model.p1;
import com.vungle.ads.internal.model.s1;
import com.vungle.ads.internal.model.t0;
import com.vungle.ads.internal.model.t1;
import com.vungle.ads.internal.model.w0;
import com.vungle.ads.internal.model.z0;
import com.vungle.ads.internal.n2;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/vungle/ads/internal/network/VungleApiClient;", "", "com/vungle/ads/internal/network/u", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class VungleApiClient {
    private static final String BASE_URL = "https://config.ads.vungle.com/";
    private static final boolean interceptorEnabled = false;
    public final Context a;
    public final com.vungle.ads.internal.platform.f b;
    public final FilePreferences c;
    public c0 d;
    public c0 e;
    public b3 f;
    public i0 g;
    public l0 h;
    public String i;
    public Boolean j;
    public final InterfaceC1049p2 k;
    public ConcurrentHashMap l;
    public I m;
    private static final Set<I> networkInterceptors = new HashSet();
    private static final Set<I> logInterceptors = new HashSet();
    public static final A0 n = Z0.m19447EcrQTnpuWeUzy(null, s.a, 1, null);

    public VungleApiClient(Context context, com.vungle.ads.internal.platform.f fVar, FilePreferences filePreferences) {
        N.m18278jtfZsNJMlC(context, "applicationContext");
        N.m18278jtfZsNJMlC(fVar, "platform");
        N.m18278jtfZsNJMlC(filePreferences, "filePreferences");
        this.a = context;
        this.b = fVar;
        this.c = filePreferences;
        this.i = System.getProperty("http.agent");
        this.k = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new a0(context));
        this.l = new ConcurrentHashMap();
        this.m = new I() { // from class: com.dev47apps.obsdroidcam.Jq
            @Override // com.dev47apps.obsdroidcam.I
            public final C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) {
                return VungleApiClient.a(this.f17134zyhKqkFVOX, zyhkqkfvox);
            }
        };
        C0333Ua.zyhKqkFVOX zyhkqkfvox = new C0333Ua.zyhKqkFVOX();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C0333Ua.zyhKqkFVOX zyhkqkfvoxM18995OXoBRS = zyhkqkfvox.m18993xb13f1487(60L, timeUnit).m19033oBRSAaY(60L, timeUnit).m19022zyhKqkFVOX(this.m).m18995OXoBRS(new v());
        if (interceptorEnabled) {
            Iterator<I> it = logInterceptors.iterator();
            while (it.hasNext()) {
                zyhkqkfvoxM18995OXoBRS.m19022zyhKqkFVOX(it.next());
            }
            Iterator<I> it2 = networkInterceptors.iterator();
            while (it2.hasNext()) {
                zyhkqkfvoxM18995OXoBRS.m18988EcrQTnpuWeUzy(it2.next());
            }
        }
        C0333Ua c0333UaM19017ixm = zyhkqkfvoxM18995OXoBRS.m19017ixm();
        C0333Ua c0333UaM19017ixm2 = zyhkqkfvoxM18995OXoBRS.m19022zyhKqkFVOX(new u()).m19017ixm();
        this.e = new c0(c0333UaM19017ixm);
        this.d = new c0(c0333UaM19017ixm2);
    }

    public static final C0187Bf a(VungleApiClient vungleApiClient, I.zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(vungleApiClient, "this$0");
        N.m18278jtfZsNJMlC(zyhkqkfvox, Rmgpdv.LDYHRZLWOrtRMz);
        C1250tf c1250tfRequest = zyhkqkfvox.request();
        try {
            try {
                C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfRequest);
                String strM25479ixm = c0187BfMo17650zyhKqkFVOX.m17018ZsNJMlCixm().m25479ixm("Retry-After");
                if (strM25479ixm == null || strM25479ixm.length() == 0) {
                    return c0187BfMo17650zyhKqkFVOX;
                }
                try {
                    long j = Long.parseLong(strM25479ixm);
                    if (j <= 0) {
                        return c0187BfMo17650zyhKqkFVOX;
                    }
                    String strM24730RSAaYb = c1250tfRequest.m21453DjtfZs().m24730RSAaYb();
                    long jCurrentTimeMillis = (j * ((long) 1000)) + System.currentTimeMillis();
                    if (!Mk.m18210hKqkFVOX(strM24730RSAaYb, "ads", false, 2, null)) {
                        return c0187BfMo17650zyhKqkFVOX;
                    }
                    AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tfRequest.m21459zyhKqkFVOX();
                    vungleApiClient.getClass();
                    String strA = a(abstractC1295ufM21459zyhKqkFVOX);
                    if (strA.length() <= 0) {
                        return c0187BfMo17650zyhKqkFVOX;
                    }
                    vungleApiClient.l.put(strA, Long.valueOf(jCurrentTimeMillis));
                    return c0187BfMo17650zyhKqkFVOX;
                } catch (Exception unused) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("VungleApiClient", "Retry-After value is not an valid value");
                    return c0187BfMo17650zyhKqkFVOX;
                }
            } catch (OutOfMemoryError unused2) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("OOM for ");
                sbA.append(c1250tfRequest.m21453DjtfZs());
                com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
                vungleApiClient.getClass();
                return new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(c1250tfRequest).m17056qkFVOXoBRSAaY(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE).m17058zyhKqkFVOX(EnumC0350Wd.HTTP_1_1).m17052zyhKq("OOM").m17030EcrQTnpuWeUzy(AbstractC0195Cf.Companion.m17185puWeUzyhK(new byte[0], null)).m17046ixm();
            }
        } catch (Exception e) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Exception: ");
            sbA2.append(e.getMessage());
            sbA2.append(" for ");
            sbA2.append(c1250tfRequest.m21453DjtfZs());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA2.toString());
            vungleApiClient.getClass();
            return new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(c1250tfRequest).m17056qkFVOXoBRSAaY(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE).m17058zyhKqkFVOX(EnumC0350Wd.HTTP_1_1).m17052zyhKq("Server is busy").m17030EcrQTnpuWeUzy(AbstractC0195Cf.Companion.m17188qkFVOXoBRSAaY("{\"Error\":\"Server is busy\"}", X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy("application/json"))).m17046ixm();
        }
    }

    public final long b(String str) {
        N.m18278jtfZsNJMlC(str, "placementID");
        Long l = (Long) this.l.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final synchronized void c(String str) {
        PackageInfo packageInfo;
        try {
            N.m18278jtfZsNJMlC(str, "appId");
            d0.a(str);
            String str2 = "1.0";
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                    N.m18281oBRSAaY(packageInfo, "{\n                    ap…      )\n                }");
                } else {
                    packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                    N.m18281oBRSAaY(packageInfo, "{\n                    ap…      )\n                }");
                }
                String str3 = packageInfo.versionName;
                N.m18281oBRSAaY(str3, "packageInfo.versionName");
                str2 = str3;
            } catch (Exception unused) {
            }
            d0.b(str2);
            this.f = a(this.a);
            String packageName = this.a.getPackageName();
            N.m18281oBRSAaY(packageName, "applicationContext.packageName");
            this.h = new l0(packageName, str2, str);
            this.j = d();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(String str) {
        N.m18278jtfZsNJMlC(str, "adMarkup");
        N.m18278jtfZsNJMlC("https://events.ads.vungle.com/rtadebugging", "endpoint");
        this.e.a(AbstractC1295uf.Companion.m21595lCixm(str, X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy("application/json"))).a(new z());
    }

    public final m1 b(boolean z) {
        String strA;
        String configExtension = ConfigManager.INSTANCE.getConfigExtension();
        if (configExtension != null && configExtension.length() == 0) {
            configExtension = this.c.getString("config_extension");
        }
        if (z) {
            try {
                strA = ((com.vungle.ads.internal.signals.j) this.k.getValue()).a();
            } catch (Exception e) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Couldn't convert signals for sending. Error: ");
                sbA.append(e.getMessage());
                com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
                strA = null;
            }
        } else {
            strA = null;
        }
        if ((configExtension == null || configExtension.length() == 0) && (strA == null || strA.length() == 0)) {
            return null;
        }
        ConfigManager.INSTANCE.getClass();
        return new m1(configExtension, strA, Long.valueOf(ConfigManager.a()));
    }

    public final Boolean d() {
        Boolean boolValueOf;
        try {
            try {
                GoogleApiAvailabilityLight googleApiAvailabilityLightM27849puWeUzyhK = GoogleApiAvailabilityLight.m27849puWeUzyhK();
                N.m18281oBRSAaY(googleApiAvailabilityLightM27849puWeUzyhK, "getInstance()");
                boolean z = googleApiAvailabilityLightM27849puWeUzyhK.mo27834lCixm(this.a) == 0;
                boolValueOf = Boolean.valueOf(z);
                try {
                    this.c.a(z, "isPlaySvcAvailable").b();
                    return boolValueOf;
                } catch (Exception unused) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("VungleApiClient", "Unexpected exception from Play services lib.");
                    return boolValueOf;
                }
            } catch (NoClassDefFoundError unused2) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("VungleApiClient", "Play services Not available");
                boolValueOf = Boolean.FALSE;
                try {
                    this.c.a(false, "isPlaySvcAvailable").b();
                } catch (Exception unused3) {
                    boolean z4 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("VungleApiClient", "Failure to write GPS availability to DB");
                }
                return boolValueOf;
            }
        } catch (Exception unused4) {
            boolValueOf = null;
        }
    }

    public final String b() {
        if (ContextCompat.m4031zyhKqkFVOX(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                return "MOBILE";
            }
            if (type == 1 || type == 6) {
                return SnuEYR.CMfzpPFzmnWzyqM;
            }
            if (type == 7) {
                return "BLUETOOTH";
            }
            if (type != 9) {
                return "UNKNOWN";
            }
            return "ETHERNET";
        }
        return "NONE";
    }

    public static s1 c(boolean z) {
        String value;
        s1 s1Var = new s1(null, null, null, null, null);
        PrivacyManager.INSTANCE.getClass();
        String strB = PrivacyManager.b();
        String str = PrivacyManager.e;
        if (str == null) {
            str = "no_interaction";
        }
        String str2 = str;
        String str3 = PrivacyManager.f;
        String str4 = str3 == null ? "" : str3;
        Long l = PrivacyManager.g;
        s1Var.a = new g1(l != null ? l.longValue() : 0L, strB, str2, str4);
        PrivacyConsent privacyConsent = PrivacyManager.h;
        if (privacyConsent == null || (value = privacyConsent.getValue()) == null) {
            value = PrivacyConsent.UNKNOWN.getValue();
        }
        s1Var.b = new w0(value);
        if (PrivacyManager.c() != COPPA.COPPA_NOTSET) {
            s1Var.c = new z0(PrivacyManager.c().getValue());
        }
        if (PrivacyManager.f()) {
            SharedPreferences sharedPreferences = PrivacyManager.j;
            String string = sharedPreferences != null ? sharedPreferences.getString("IABTCF_TCString", "") : null;
            s1Var.e = new j1(string != null ? string : "");
        }
        if (z) {
            s1Var.d = VungleAds.firstPartyData;
        }
        return s1Var;
    }

    public static String a(AbstractC1295uf abstractC1295uf) {
        String utf8;
        List listA;
        String str;
        try {
            A0 a0 = n;
            try {
                oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
                if (abstractC1295uf != null) {
                    abstractC1295uf.writeTo(obrsaaybldh);
                    utf8 = obrsaaybldh.readUtf8();
                } else {
                    utf8 = "";
                }
            } catch (Exception unused) {
            }
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(t1.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            p1 p1VarC = ((t1) a0.mo16914ixm(s1M18910EcrQTnpuWeUzy, utf8)).c();
            return (p1VarC == null || (listA = p1VarC.a()) == null || (str = (String) listA.get(0)) == null) ? "" : str;
        } catch (Exception unused2) {
            return "";
        }
    }

    public final String c() {
        if (ContextCompat.m4031zyhKqkFVOX(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return AppLovinMediationProvider.UNKNOWN;
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 1) {
            return "gprs";
        }
        if (subtype == 2) {
            return "edge";
        }
        if (subtype != 20) {
            switch (subtype) {
                case 4:
                    return "wcdma";
                case 5:
                    return "cdma_evdo_0";
                case 6:
                    return "cdma_evdo_a";
                case 7:
                    return "cdma_1xrtt";
                case 8:
                    return "hsdpa";
                case 9:
                    return "hsupa";
                default:
                    switch (subtype) {
                        case 12:
                            return "cdma_evdo_b";
                        case 13:
                            return "lte";
                        case 14:
                            return "hrpd";
                        default:
                            return AppLovinMediationProvider.UNKNOWN;
                    }
            }
        }
        return "5g";
    }

    public final boolean a(String str) {
        N.m18278jtfZsNJMlC(str, "placementID");
        Long l = (Long) this.l.get(str);
        if ((l != null ? l.longValue() : 0L) > System.currentTimeMillis()) {
            return true;
        }
        this.l.remove(str);
        return false;
    }

    public final m a() {
        l0 l0Var = this.h;
        if (l0Var == null) {
            return null;
        }
        t1 t1Var = new t1(a(true), l0Var, c(false));
        m1 m1VarB = b(false);
        if (m1VarB != null) {
            t1Var.a(m1VarB);
        }
        com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
        String str = BASE_URL;
        if (!com.vungle.ads.internal.util.n.a(str)) {
            str = "https://config.ads.vungle.com/";
        }
        if (!Mk.m18210hKqkFVOX(str, "/", false, 2, null)) {
            str = str + '/';
        }
        return this.e.b(d0.d(), str + "config", t1Var);
    }

    public final m a(String str, VungleAdSize vungleAdSize) {
        N.m18278jtfZsNJMlC(str, "placement");
        String adsEndpoint = ConfigManager.INSTANCE.getAdsEndpoint();
        t1 t1VarA = a(!ConfigManager.r(), ConfigManager.b());
        p1 p1Var = new p1(AbstractC1959MlCi.m24248RSAaYb(str), (Long) null, (String) null, (String) null, (String) null, (c1) null, 126);
        if (vungleAdSize != null) {
            p1Var.a(new t0(vungleAdSize.getWidth(), vungleAdSize.getHeight()));
        }
        t1VarA.a(p1Var);
        return this.d.a(d0.d(), adsEndpoint, t1VarA);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    public final m a(String str, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData) {
        c1 c1Var;
        C0645g1 c0645g1M20403zyhKqkFVOX;
        N.m18278jtfZsNJMlC(str, "placement");
        ConfigManager.INSTANCE.getClass();
        String strC = ConfigManager.c();
        t1 t1VarA = a(!ConfigManager.r(), ConfigManager.b());
        if (vungleCSBData != null) {
            Map<String, String> extras = vungleCSBData.getExtras();
            if (extras == null) {
                c0645g1M20403zyhKqkFVOX = null;
            } else {
                if (extras.isEmpty()) {
                    extras = null;
                }
                if (extras != null) {
                    C0690h1 c0690h1 = new C0690h1();
                    for (Map.Entry<String, String> entry : extras.entrySet()) {
                        c0690h1.m20402EcrQTnpuWeUzy(entry.getKey(), P0.m18397ixm(entry.getValue()));
                    }
                    c0645g1M20403zyhKqkFVOX = c0690h1.m20403zyhKqkFVOX();
                } else {
                    c0645g1M20403zyhKqkFVOX = null;
                }
            }
            c1Var = new c1(vungleCSBData.getBidFloor(), vungleCSBData.getPhase(), vungleCSBData.getIsVXWinner(), vungleCSBData.getAuctionId(), vungleCSBData.getCreativeId(), vungleCSBData.getAdUnitId(), c0645g1M20403zyhKqkFVOX != null ? c0645g1M20403zyhKqkFVOX.toString() : null);
        } else {
            c1Var = null;
        }
        p1 p1Var = new p1(AbstractC1959MlCi.m24248RSAaYb(str), (Long) null, (String) null, (String) null, (String) null, c1Var, 62);
        if (vungleAdSize != null) {
            p1Var.a(new t0(vungleAdSize.getWidth(), vungleAdSize.getHeight()));
        }
        t1VarA.a(p1Var);
        return this.d.a(d0.d(), strC, t1VarA);
    }

    public final m a(p1 p1Var) {
        l0 l0Var;
        N.m18278jtfZsNJMlC(p1Var, "request");
        ConfigManager.INSTANCE.getClass();
        String strM = ConfigManager.m();
        if (strM == null || strM.length() == 0 || (l0Var = this.h) == null) {
            return null;
        }
        t1 t1Var = new t1(a(false), l0Var, c(false));
        t1Var.a(p1Var);
        m1 m1VarB = b(false);
        if (m1VarB != null) {
            t1Var.a(m1VarB);
        }
        return this.e.c(d0.d(), strM, t1Var);
    }

    public final c3 a(String str, Map map, String str2, g gVar, com.vungle.ads.internal.util.s sVar) {
        boolean zIsCleartextTrafficPermitted;
        C0187Bf c0187BfE;
        N.m18278jtfZsNJMlC(str, "url");
        N.m18278jtfZsNJMlC(gVar, "requestType");
        if (!com.vungle.ads.internal.util.n.a(str)) {
            return new c3("Invalid URL", true, false, 4);
        }
        try {
            String host = new URL(str).getHost();
            if (Build.VERSION.SDK_INT >= 24) {
                zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(host);
            } else {
                zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            }
            if (!zIsCleartextTrafficPermitted && URLUtil.isHttpUrl(str)) {
                return new c3("Clear Text Traffic is blocked", false, false, 6);
            }
            try {
                String str3 = this.i;
                if (str3 == null) {
                    str3 = "";
                }
                o oVarA = this.e.a(str3, str, gVar, map, str2 != null ? AbstractC1295uf.Companion.m21595lCixm(str2, X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy("application/json")) : null).a();
                if (oVarA != null && oVarA.c()) {
                    return null;
                }
                Integer numValueOf = (oVarA == null || (c0187BfE = oVarA.e()) == null) ? null : Integer.valueOf(c0187BfE.m17015lCixm());
                if (AbstractC2183aYbLdHgw.m25144lCixm(AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(Sdk.SDKError.Reason.MRAID_ERROR_VALUE), Integer.valueOf(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE), 307, 308), numValueOf)) {
                    AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.NOTIFICATION_REDIRECT, 0L, sVar, str, 2);
                    return null;
                }
                boolean z = numValueOf != null && new C1451y(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE, 599).m21920zyhKq(numValueOf.intValue());
                StringBuilder sb = new StringBuilder();
                sb.append(NIUmUeJA.fmvqvreVevFX);
                sb.append(numValueOf);
                sb.append(", message: ");
                sb.append(oVarA != null ? oVarA.d() : null);
                return new c3(sb.toString(), false, z, 2);
            } catch (Throwable th) {
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "IOException";
                }
                return new c3(localizedMessage, false, true, 2);
            }
        } catch (MalformedURLException e) {
            String localizedMessage2 = e.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "MalformedURLException";
            }
            return new c3(localizedMessage2, true, false, 4);
        }
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.y yVar) {
        N.m18278jtfZsNJMlC(linkedBlockingQueue, "metrics");
        N.m18278jtfZsNJMlC(yVar, "requestListener");
        ConfigManager.INSTANCE.getClass();
        String strL = ConfigManager.l();
        if (strL.length() == 0) {
            yVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKMetric.Builder builder = (Sdk.SDKMetric.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            i3 i3VarA = ConfigManager.a(placementReferenceId);
            if (i3VarA != null) {
                String strC = i3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKMetric sDKMetric = (Sdk.SDKMetric) builder.build();
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Metric: ");
            sbA.append(sDKMetric.getType());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKMetric);
        }
        Sdk.MetricBatch metricBatch = (Sdk.MetricBatch) Sdk.MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue2).build();
        AbstractC1295uf.zyhKqkFVOX zyhkqkfvox = AbstractC1295uf.Companion;
        X7 x7M19335EcrQTnpuWeUzy = X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy("application/x-protobuf");
        byte[] byteArray = metricBatch.toByteArray();
        N.m18281oBRSAaY(byteArray, "batch.toByteArray()");
        this.e.b(d0.d(), strL, AbstractC1295uf.zyhKqkFVOX.m21590zyhKq(zyhkqkfvox, x7M19335EcrQTnpuWeUzy, byteArray, 0, 0, 12, null)).a(new y(yVar));
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.x xVar) {
        N.m18278jtfZsNJMlC(linkedBlockingQueue, "errors");
        N.m18278jtfZsNJMlC(xVar, "requestListener");
        ConfigManager.INSTANCE.getClass();
        String strF = ConfigManager.f();
        if (strF.length() == 0) {
            xVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKError.Builder builder = (Sdk.SDKError.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            i3 i3VarA = ConfigManager.a(placementReferenceId);
            if (i3VarA != null) {
                String strC = i3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKError sDKError = (Sdk.SDKError) builder.build();
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Error: ");
            sbA.append(sDKError.getReason());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKError);
        }
        Sdk.SDKErrorBatch sDKErrorBatch = (Sdk.SDKErrorBatch) Sdk.SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue2).build();
        AbstractC1295uf.zyhKqkFVOX zyhkqkfvox = AbstractC1295uf.Companion;
        byte[] byteArray = sDKErrorBatch.toByteArray();
        N.m18281oBRSAaY(byteArray, "batch.toByteArray()");
        this.e.a(d0.d(), strF, zyhkqkfvox.m21596qkFVOXoB(byteArray, X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy("application/x-protobuf"), 0, sDKErrorBatch.toByteArray().length)).a(new x(xVar));
    }

    public final b3 a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String str = Build.MANUFACTURER;
        N.m18281oBRSAaY(str, "MANUFACTURER");
        String str2 = Build.MODEL;
        N.m18281oBRSAaY(str2, "MODEL");
        String str3 = Build.VERSION.RELEASE;
        N.m18281oBRSAaY(str3, "RELEASE");
        b3 b3Var = new b3(str, str2, str3, com.vungle.ads.internal.platform.a.a(context), N.m18265EcrQTnpuWeUzy("Amazon", str) ? "amazon" : "android", displayMetrics.widthPixels, displayMetrics.heightPixels, this.i);
        try {
            String strJ = ((com.vungle.ads.internal.platform.c) this.b).j();
            this.i = strJ;
            b3Var.b(strJ);
            n2 n2Var = new n2(Sdk.SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
            n2Var.e();
            ((com.vungle.ads.internal.platform.c) this.b).a(new w(this, n2Var));
            i0 i0VarA = this.g;
            if (i0VarA == null) {
                i0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = i0VarA;
            return b3Var;
        } catch (Exception e) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Cannot Get UserAgent. Setting Default Device UserAgent.");
            sbA.append(e.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            return b3Var;
        }
    }

    public final t1 a(boolean z, boolean z2) {
        t1 t1Var = new t1(a(false), this.h, c(z2), null, null);
        m1 m1VarB = b(z);
        if (m1VarB != null) {
            t1Var.d = m1VarB;
        }
        return t1Var;
    }

    public final synchronized b3 a(boolean z) {
        b3 b3VarA;
        String str;
        try {
            b3 b3VarA2 = this.f;
            if (b3VarA2 == null) {
                b3VarA2 = a(this.a);
                this.f = b3VarA2;
            }
            b3VarA = b3.a(b3VarA2);
            a3 a3Var = new a3();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.a.getSystemService("window");
            N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            b3VarA.a(displayMetrics.heightPixels);
            b3VarA.b(displayMetrics.widthPixels);
            i0 i0VarA = this.g;
            if (i0VarA == null) {
                i0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = i0VarA;
            String strA = i0VarA.a();
            i0 i0Var = this.g;
            Boolean boolValueOf = i0Var != null ? Boolean.valueOf(i0Var.b()) : null;
            PrivacyManager.INSTANCE.getClass();
            if (PrivacyManager.e()) {
                if (strA != null) {
                    if (N.m18265EcrQTnpuWeUzy("Amazon", Build.MANUFACTURER)) {
                        a3Var.a(strA);
                    } else {
                        a3Var.f(strA);
                    }
                    b3VarA.a(strA);
                } else {
                    b3VarA.a("");
                }
            }
            if (z || !PrivacyManager.e()) {
                b3VarA.a((String) null);
                a3Var.f(null);
                a3Var.a((String) null);
            }
            Boolean bool = Boolean.TRUE;
            boolean zM18265EcrQTnpuWeUzy = N.m18265EcrQTnpuWeUzy(boolValueOf, bool);
            boolean zHasSystemFeature = false;
            b3VarA.a(zM18265EcrQTnpuWeUzy ? 1 : 0);
            if (this.j == null) {
                this.j = this.c.a("isPlaySvcAvailable");
            }
            if (this.j == null) {
                this.j = d();
            }
            a3Var.a(N.m18265EcrQTnpuWeUzy(bool, this.j));
            if (PrivacyManager.a() != 2) {
                String strB = ((com.vungle.ads.internal.platform.c) this.b).b();
                if (strB != null) {
                    a3Var.b(strB);
                }
                Integer numC = ((com.vungle.ads.internal.platform.c) this.b).c();
                if (numC != null) {
                    a3Var.a(Integer.valueOf(numC.intValue()));
                }
            }
            Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra > 0 && intExtra2 > 0) {
                    a3Var.a(intExtra / intExtra2);
                }
                int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
                if (intExtra3 == -1) {
                    str = SnuEYR.xRTEAypQfyovZxr;
                } else if (intExtra3 != 2 && intExtra3 != 5) {
                    str = "NOT_CHARGING";
                } else {
                    int intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                    if (intExtra4 == 1) {
                        str = "BATTERY_PLUGGED_AC";
                    } else if (intExtra4 == 2) {
                        str = "BATTERY_PLUGGED_USB";
                    } else if (intExtra4 != 4) {
                        str = "BATTERY_PLUGGED_OTHERS";
                    } else {
                        str = "BATTERY_PLUGGED_WIRELESS";
                    }
                }
            } else {
                str = "UNKNOWN";
            }
            a3Var.c(str);
            a3Var.a(((com.vungle.ads.internal.platform.c) this.b).l() ? 1 : 0);
            String strB2 = b();
            if (strB2 != null) {
                a3Var.d(strB2);
            }
            String strC = c();
            if (strC != null) {
                a3Var.e(strC);
            }
            a3Var.i(Locale.getDefault().toString());
            a3Var.h(Locale.getDefault().getLanguage());
            a3Var.j(TimeZone.getDefault().getID());
            a3Var.b(((com.vungle.ads.internal.platform.c) this.b).k());
            a3Var.c(((com.vungle.ads.internal.platform.c) this.b).p() ? 1 : 0);
            if (N.m18265EcrQTnpuWeUzy("Amazon", Build.MANUFACTURER)) {
                zHasSystemFeature = this.a.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
            } else {
                Object systemService2 = this.a.getSystemService("uimode");
                N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                    zHasSystemFeature = true;
                }
            }
            a3Var.b(zHasSystemFeature);
            this.b.getClass();
            a3Var.a();
            a3Var.b(((com.vungle.ads.internal.platform.c) this.b).n() ? 1 : 0);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.p()) {
                a3Var.d(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).i()));
                a3Var.b(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).h()));
                a3Var.c(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).g()));
                a3Var.a(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).d()));
            }
            a3Var.g(((com.vungle.ads.internal.platform.c) this.b).f());
            b3VarA.b(this.i);
            b3VarA.a(a3Var);
        } catch (Throwable th) {
            throw th;
        }
        return b3VarA;
    }
}
