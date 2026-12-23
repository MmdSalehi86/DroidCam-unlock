package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.impl.a4;
import com.applovin.impl.a5;
import com.applovin.impl.b3;
import com.applovin.impl.b5;
import com.applovin.impl.c5;
import com.applovin.impl.c7;
import com.applovin.impl.e4;
import com.applovin.impl.e6;
import com.applovin.impl.f1;
import com.applovin.impl.f2;
import com.applovin.impl.f6;
import com.applovin.impl.g1;
import com.applovin.impl.i7;
import com.applovin.impl.j8;
import com.applovin.impl.k1;
import com.applovin.impl.k5;
import com.applovin.impl.l4;
import com.applovin.impl.m2;
import com.applovin.impl.m3;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.n3;
import com.applovin.impl.n8;
import com.applovin.impl.o7;
import com.applovin.impl.p7;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.q2;
import com.applovin.impl.q7;
import com.applovin.impl.r0;
import com.applovin.impl.r3;
import com.applovin.impl.s0;
import com.applovin.impl.s1;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t3;
import com.applovin.impl.u6;
import com.applovin.impl.v0;
import com.applovin.impl.v1;
import com.applovin.impl.v2;
import com.applovin.impl.v5;
import com.applovin.impl.w3;
import com.applovin.impl.x3;
import com.applovin.impl.y3;
import com.applovin.impl.y4;
import com.applovin.impl.z4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static l E0;
    protected static Context F0;
    private static boolean G0;
    private static final boolean I0;
    private static volatile com.applovin.impl.c J0;
    private AppLovinSdk.SdkInitializationListener A0;
    private AppLovinSdk.SdkInitializationListener B0;
    private String a;
    private String b;
    private WeakReference c;
    private final long d;
    private long e;
    private long f;
    private Long g;
    private long h;
    private final AppLovinSdkSettings j;
    private com.applovin.impl.mediation.e j0;
    private MaxSegmentCollection k;
    private String l;
    private List m0;
    private volatile AppLovinSdk q;
    private boolean r0;
    private String w0;
    private AppLovinSdkInitializationConfiguration x0;
    private static final Object K0 = new Object();
    private static final long H0 = System.currentTimeMillis();
    private final AtomicBoolean i = new AtomicBoolean();
    private final AtomicReference m = new AtomicReference();
    private final AtomicReference n = new AtomicReference();
    private final AtomicReference o = new AtomicReference();
    private final AtomicReference p = new AtomicReference();
    private final p r = new p(this);
    private final com.applovin.impl.f s = new com.applovin.impl.f(this);
    private final b3 t = new b3(this);
    private final s1 u = new s1(this);
    private final o7 v = new o7(this);
    private final AtomicReference w = new AtomicReference();
    private final AtomicReference x = new AtomicReference();
    private final AtomicReference y = new AtomicReference();
    private final AtomicReference z = new AtomicReference();
    private final AtomicReference A = new AtomicReference();
    private final AtomicReference B = new AtomicReference();
    private final AtomicReference C = new AtomicReference();
    private final AtomicReference D = new AtomicReference();
    private final AtomicReference E = new AtomicReference();
    private final AtomicReference F = new AtomicReference();
    private final AtomicReference G = new AtomicReference();
    private final AtomicReference H = new AtomicReference();
    private final AtomicReference I = new AtomicReference();
    private final AtomicReference J = new AtomicReference();
    private final AtomicReference K = new AtomicReference();
    private final AtomicReference L = new AtomicReference();
    private final AtomicReference M = new AtomicReference();
    private final AtomicReference N = new AtomicReference();
    private final AtomicReference O = new AtomicReference();
    private final AtomicReference P = new AtomicReference();
    private final AtomicReference Q = new AtomicReference();
    private final AtomicReference R = new AtomicReference();
    private final AtomicReference S = new AtomicReference();
    private final AtomicReference T = new AtomicReference();
    private final AtomicReference U = new AtomicReference();
    private final AtomicReference V = new AtomicReference();
    private final AtomicReference W = new AtomicReference();
    private final AtomicReference X = new AtomicReference();
    private final AtomicReference Y = new AtomicReference();
    private final AtomicReference Z = new AtomicReference();
    private final AtomicReference a0 = new AtomicReference();
    private final AtomicReference b0 = new AtomicReference();
    private final AtomicReference c0 = new AtomicReference();
    private final AtomicReference d0 = new AtomicReference();
    private final AtomicReference e0 = new AtomicReference();
    private final AtomicReference f0 = new AtomicReference();
    private final AtomicReference g0 = new AtomicReference();
    private final AtomicReference h0 = new AtomicReference();
    private final AtomicReference i0 = new AtomicReference();
    private final AtomicReference k0 = new AtomicReference();
    private final AtomicReference l0 = new AtomicReference();
    private final Object n0 = new Object();
    private final AtomicBoolean o0 = new AtomicBoolean(true);
    private final AtomicBoolean p0 = new AtomicBoolean();
    private final AtomicBoolean q0 = new AtomicBoolean();
    private boolean s0 = false;
    private boolean t0 = false;
    private boolean u0 = false;
    private int v0 = 0;
    private final Object y0 = new Object();
    private SdkConfigurationImpl z0 = new SdkConfigurationImpl(this);
    private final k5 C0 = new u6(this, true, "scheduleAdLoadIntegrationError", new Runnable() { // from class: com.dev47apps.obsdroidcam.ly
        @Override // java.lang.Runnable
        public final void run() {
            this.f19507hKqkFVOX.M0();
        }
    });
    private final k5 D0 = new u6(this, true, "sdkInit", new Runnable() { // from class: com.dev47apps.obsdroidcam.my
        @Override // java.lang.Runnable
        public final void run() {
            this.f19575hKqkFVOX.N0();
        }
    });

    public class a implements v5.b {
        public a() {
        }

        @Override // com.applovin.impl.v5.b
        public void a(JSONObject jSONObject) {
            boolean zIsValid = JsonUtils.isValid(jSONObject);
            l.this.c(jSONObject);
            if (((Boolean) l.this.a(t3.p8)).booleanValue()) {
                l lVar = l.this;
                lVar.j0 = new com.applovin.impl.mediation.e(lVar);
            }
            l.this.n().a();
            s0.a(jSONObject, zIsValid, l.this);
            Boolean bool = JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE);
            l.this.W().a(bool.booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            l.this.E().b();
            JSONObject jSONObject2 = new JSONObject();
            JsonUtils.putString(jSONObject2, "default_browser_package_name", StringUtils.emptyIfNull(m.J()));
            JsonUtils.putBoolean(jSONObject2, "init_success", zIsValid);
            JsonUtils.putInt(jSONObject2, "default_preferences_key_count", PreferenceManager.getDefaultSharedPreferences(l.F0).getAll().size());
            l.this.x0().d(f2.f, CollectionUtils.map("details", jSONObject2.toString()));
            l lVar2 = l.this;
            lVar2.m0 = lVar2.a(jSONObject);
            if (zIsValid) {
                l.this.z0.setEnabledAmazonAdUnitIds(CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", "")));
            }
            l.this.u0().a(jSONObject);
            l.this.b(jSONObject);
            v2.b(((Boolean) l.this.a(z4.A6)).booleanValue());
            v2.a(((Boolean) l.this.a(z4.B6)).booleanValue());
            l.this.R0();
            if (!((Boolean) l.this.a(z4.i3)).booleanValue() || zIsValid || !s0.a(l.p())) {
                l.this.P0();
                return;
            }
            l.this.Q();
            if (p.a()) {
                l.this.Q().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            l.this.U0();
        }
    }

    public class b implements v0.c {
        public b() {
        }

        @Override // com.applovin.impl.v0.c
        public void a(v0.b bVar) {
            l.this.Q();
            if (p.a()) {
                l.this.Q().a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + bVar);
            }
            l.this.q0.set(bVar.b());
            if (!bVar.a()) {
                l.this.c("Initializing SDK in MAX environment...");
                return;
            }
            l.this.Q();
            if (p.a()) {
                l.this.Q().a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            }
            l.this.T0();
            l.this.S0();
        }
    }

    public class c implements v5.b {
        public c() {
        }

        @Override // com.applovin.impl.v5.b
        public void a(JSONObject jSONObject) {
            l.this.c(jSONObject);
            l.this.i.set(false);
            l.this.P0();
        }
    }

    public class d implements a4.a {
        final /* synthetic */ a4 a;

        public d(a4 a4Var) {
            this.a = a4Var;
        }

        @Override // com.applovin.impl.a4.a
        public void a() {
            l.this.Q();
            if (p.a()) {
                l.this.Q().d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (l.this.n0) {
                try {
                    if (!l.this.r0) {
                        l.this.T0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.a.b(this);
        }

        @Override // com.applovin.impl.a4.a
        public void b() {
        }
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.dev47apps.obsdroidcam.cy
                @Override // java.lang.Runnable
                public final void run() {
                    com.applovin.impl.q7.c();
                }
            });
            I0 = true;
        } catch (Throwable unused) {
            I0 = false;
        }
    }

    public l(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.r0 = false;
        E0 = this;
        this.j = appLovinSdkSettings;
        this.d = System.currentTimeMillis();
        this.r0 = true;
        if (!H0()) {
            throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://support.axon.ai/en/max/android/overview/integration");
        }
        F0 = context.getApplicationContext();
        if (context instanceof Activity) {
            this.c = new WeakReference((Activity) context);
        }
    }

    private void C0() {
        Context context = F0;
        p pVarQ = Q();
        c5 c5VarR0 = r0();
        v0 v0VarY = y();
        a(context);
        o0();
        k();
        e0();
        U().a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.a(this);
        String str = this.a;
        if (str == null || str.length() != 86) {
            p.h("AppLovinSdk", "SDK key provided is invalid (" + this.a + "). Expected length: 86 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (StringUtils.isValidString(this.b) && this.b.length() != 36) {
            String str2 = "Axon event key length " + this.b + " is invalid - expected 36";
            if (q7.c(this)) {
                throw new IllegalArgumentException(str2);
            }
            p.h("AppLovinSdk", str2);
        }
        if (v0VarY.l()) {
            String str3 = "Terms Flow has been replaced. " + v0VarY.g();
            if (q7.c(this)) {
                throw new IllegalStateException(str3);
            }
            p.h("AppLovinSdk", str3);
        }
        if (q7.j()) {
            p.h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!q7.b(this)) {
            p.h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (q7.m(context)) {
            this.j.setVerboseLogging(true);
        }
        q0().a(z4.k, Boolean.valueOf(this.j.isVerboseLoggingEnabled()));
        y3.e(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        b5 b5Var = b5.c;
        if (TextUtils.isEmpty((String) c5VarR0.a(b5Var, (Object) null, defaultSharedPreferences))) {
            this.t0 = true;
            c5VarR0.b(b5Var, Boolean.toString(true), defaultSharedPreferences);
        } else {
            c5VarR0.b(b5Var, Boolean.toString(false), defaultSharedPreferences);
        }
        b5 b5Var2 = b5.d;
        if (((Boolean) c5VarR0.a(b5Var2, Boolean.FALSE)).booleanValue()) {
            if (p.a()) {
                pVarQ.a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.u0 = true;
        } else {
            if (p.a()) {
                pVarQ.a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            c5VarR0.b(b5Var2, Boolean.TRUE);
            c5VarR0.b(b5.t, Boolean.valueOf(v0VarY.j()));
        }
        b5 b5Var3 = b5.e;
        this.f = ((Long) c5VarR0.a(b5Var3, 0L)).longValue() + 1;
        r0().b(b5Var3, Long.valueOf(this.f));
        b5 b5Var4 = b5.f;
        this.g = (Long) c5VarR0.a(b5Var4, null);
        r0().b(b5Var4, Long.valueOf(H0));
        b5 b5Var5 = b5.g;
        String str4 = (String) c5VarR0.a(b5Var5, null);
        if (StringUtils.isValidString(str4)) {
            if (AppLovinSdk.VERSION_CODE > q7.g(str4)) {
                c5VarR0.b(b5Var5, AppLovinSdk.VERSION);
            }
        } else {
            c5VarR0.b(b5Var5, AppLovinSdk.VERSION);
        }
        x0().d(f2.e, CollectionUtils.map("details", "isInitProviderContextSet=" + G0));
    }

    public static boolean H0() {
        return I0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0() {
        if (s0().f()) {
            return;
        }
        Q();
        if (p.a()) {
            Q().a("AppLovinSdk", "Timing out adapters init...");
        }
        s0().g();
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0() {
        f6 f6VarS0 = s0();
        int i = this.v0 + 1;
        this.v0 = i;
        f6VarS0.a((k5) new v5(i, this, new c()), f6.b.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0() {
        if (I0()) {
            m2.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        Long l = (Long) a(z4.r3);
        if (l.longValue() >= 0 && this.i.compareAndSet(false, true)) {
            j8.a(l.longValue(), false, this, new Runnable() { // from class: com.dev47apps.obsdroidcam.py
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19844hKqkFVOX.L0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0() {
        if (!I0()) {
            c("Initializing SDK in non-MAX environment...");
            return;
        }
        if (!this.p0.compareAndSet(false, true)) {
            c("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else if (!y().j()) {
            c("Consent flow is not enabled. Initializing SDK in MAX environment...");
        } else {
            y().a(w0(), new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        a4 a4VarE0 = e0();
        a4VarE0.a(new d(a4VarE0));
    }

    private Map Y() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) a(z4.o4)));
        } catch (JSONException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    public static long o() {
        return H0;
    }

    public static Context p() {
        return F0;
    }

    public g1 A() {
        Object g1Var = this.U.get();
        if (g1Var == null) {
            synchronized (this.U) {
                try {
                    g1Var = this.U.get();
                    if (g1Var == null) {
                        g1Var = new g1(this);
                        this.U.set(g1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (g1Var == this.U) {
            g1Var = null;
        }
        return (g1) g1Var;
    }

    public AppLovinSdk A0() {
        return this.q;
    }

    public m B() {
        Object mVar = this.A.get();
        if (mVar == null) {
            synchronized (this.A) {
                try {
                    mVar = this.A.get();
                    if (mVar == null) {
                        mVar = new m(this);
                        this.A.set(mVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (mVar == this.A) {
            mVar = null;
        }
        return (m) mVar;
    }

    public boolean B0() {
        return this.u0;
    }

    public k1 C() {
        Object k1Var = this.D.get();
        if (k1Var == null) {
            synchronized (this.D) {
                try {
                    k1Var = this.D.get();
                    if (k1Var == null) {
                        k1Var = new k1(this);
                        this.D.set(k1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (k1Var == this.D) {
            k1Var = null;
        }
        return (k1) k1Var;
    }

    public String D() {
        return this.w0;
    }

    public boolean D0() {
        boolean z;
        synchronized (this.n0) {
            z = this.s0;
        }
        return z;
    }

    public s1 E() {
        return this.u;
    }

    public boolean E0() {
        return this.t0;
    }

    public String F() {
        return y0().d();
    }

    public boolean F0() {
        boolean z;
        synchronized (this.y0) {
            z = this.x0 != null;
        }
        return z;
    }

    public EventServiceImpl G() {
        Object eventServiceImpl = this.o.get();
        if (eventServiceImpl == null) {
            synchronized (this.o) {
                try {
                    eventServiceImpl = this.o.get();
                    if (eventServiceImpl == null) {
                        eventServiceImpl = new EventServiceImpl(this);
                        this.o.set(eventServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (eventServiceImpl == this.o) {
            eventServiceImpl = null;
        }
        return (EventServiceImpl) eventServiceImpl;
    }

    public boolean G0() {
        boolean z;
        synchronized (this.n0) {
            z = this.r0;
        }
        return z;
    }

    public v1 H() {
        Object v1Var = this.k0.get();
        if (v1Var == null) {
            synchronized (this.k0) {
                try {
                    v1Var = this.k0.get();
                    if (v1Var == null) {
                        v1Var = new v1(this);
                        this.k0.set(v1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (v1Var == this.k0) {
            v1Var = null;
        }
        return (v1) v1Var;
    }

    public n I() {
        Object nVar = this.G.get();
        if (nVar == null) {
            synchronized (this.G) {
                try {
                    nVar = this.G.get();
                    if (nVar == null) {
                        nVar = new n(this);
                        this.G.set(nVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (nVar == this.G) {
            nVar = null;
        }
        return (n) nVar;
    }

    public boolean I0() {
        return StringUtils.containsIgnoreCase(X(), AppLovinMediationProvider.MAX);
    }

    public o J() {
        Object oVar = this.I.get();
        if (oVar == null) {
            synchronized (this.I) {
                try {
                    oVar = this.I.get();
                    if (oVar == null) {
                        oVar = new o(this);
                        this.I.set(oVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (oVar == this.I) {
            oVar = null;
        }
        return (o) oVar;
    }

    public boolean J0() {
        return q7.a("com.unity3d.player.UnityPlayerActivity");
    }

    public Activity K() {
        WeakReference weakReference;
        if (!((Boolean) a(z4.D4)).booleanValue() || (weakReference = this.c) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public AppLovinSdkInitializationConfiguration L() {
        return this.x0;
    }

    public long M() {
        return this.d;
    }

    public Long N() {
        return this.g;
    }

    public long O() {
        return this.f;
    }

    public void O0() {
        b(false);
    }

    public q2 P() {
        Object q2Var = this.Y.get();
        if (q2Var == null) {
            synchronized (this.Y) {
                try {
                    q2Var = this.Y.get();
                    if (q2Var == null) {
                        q2Var = new q2(this);
                        this.Y.set(q2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (q2Var == this.Y) {
            q2Var = null;
        }
        return (q2) q2Var;
    }

    public p Q() {
        return this.r;
    }

    public void Q0() {
        if (StringUtils.isValidString(this.l)) {
            return;
        }
        this.l = AppLovinMediationProvider.MAX;
    }

    public b3 R() {
        return this.t;
    }

    public com.applovin.impl.mediation.d S() {
        Object dVar = this.i0.get();
        if (dVar == null) {
            synchronized (this.i0) {
                try {
                    dVar = this.i0.get();
                    if (dVar == null) {
                        dVar = new com.applovin.impl.mediation.d(this);
                        this.i0.set(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (dVar == this.i0) {
            dVar = null;
        }
        return (com.applovin.impl.mediation.d) dVar;
    }

    public void S0() {
        u().a();
    }

    public com.applovin.impl.mediation.e T() {
        return this.j0;
    }

    public void T0() {
        synchronized (this.n0) {
            this.r0 = true;
            s0().h();
            d();
        }
    }

    public com.applovin.impl.mediation.f U() {
        Object fVar = this.d0.get();
        if (fVar == null) {
            synchronized (this.d0) {
                try {
                    fVar = this.d0.get();
                    if (fVar == null) {
                        fVar = new com.applovin.impl.mediation.f(this);
                        this.d0.set(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (fVar == this.d0) {
            fVar = null;
        }
        return (com.applovin.impl.mediation.f) fVar;
    }

    public com.applovin.impl.mediation.g V() {
        Object gVar = this.c0.get();
        if (gVar == null) {
            synchronized (this.c0) {
                try {
                    gVar = this.c0.get();
                    if (gVar == null) {
                        gVar = new com.applovin.impl.mediation.g(this);
                        this.c0.set(gVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (gVar == this.c0) {
            gVar = null;
        }
        return (com.applovin.impl.mediation.g) gVar;
    }

    public void V0() {
        p.h("AppLovinSdk", "Resetting SDK state...");
        q0().a();
        q0().e();
        if (this.o0.compareAndSet(true, false)) {
            T0();
        } else {
            this.o0.set(true);
        }
    }

    public r3 W() {
        Object r3Var = this.g0.get();
        if (r3Var == null) {
            synchronized (this.g0) {
                try {
                    r3Var = this.g0.get();
                    if (r3Var == null) {
                        r3Var = new r3(this);
                        this.g0.set(r3Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (r3Var == this.g0) {
            r3Var = null;
        }
        return (r3) r3Var;
    }

    public void W0() {
        if (StringUtils.isValidString(this.w0)) {
            return;
        }
        this.w0 = AppLovinMediationProvider.MAX;
        Q();
        if (p.a()) {
            Q().a("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    public String X() {
        return this.l;
    }

    public void X0() {
        z().n();
    }

    public void Y0() {
        a((Map) null);
    }

    public MediationServiceImpl Z() {
        Object mediationServiceImpl = this.e0.get();
        if (mediationServiceImpl == null) {
            synchronized (this.e0) {
                try {
                    mediationServiceImpl = this.e0.get();
                    if (mediationServiceImpl == null) {
                        mediationServiceImpl = new MediationServiceImpl(this);
                        this.e0.set(mediationServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (mediationServiceImpl == this.e0) {
            mediationServiceImpl = null;
        }
        return (MediationServiceImpl) mediationServiceImpl;
    }

    public void Z0() {
        if (AppLovinMediationProvider.ADMOB.equalsIgnoreCase(this.l) && ((Boolean) a(z4.S3)).booleanValue()) {
            String str = (String) a(z4.R3);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            String str2 = AppLovinSdk.VERSION;
            sb.append(str2);
            sb.append(".");
            if (str.startsWith(sb.toString())) {
                return;
            }
            final String str3 = "Mismatched AdMob adapter (" + str + ") and AppLovin SDK (" + str2 + ") versions detected, which may cause compatibility issues.";
            p.h("AppLovinSdk", str3);
            AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.dev47apps.obsdroidcam.ey
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18970hKqkFVOX.b(str3);
                }
            });
        }
    }

    public w3 a0() {
        Object w3Var = this.z.get();
        if (w3Var == null) {
            synchronized (this.z) {
                try {
                    w3Var = this.z.get();
                    if (w3Var == null) {
                        w3Var = new w3(this);
                        this.z.set(w3Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (w3Var == this.z) {
            w3Var = null;
        }
        return (w3) w3Var;
    }

    public x3 b0() {
        Object x3Var = this.f0.get();
        if (x3Var == null) {
            synchronized (this.f0) {
                try {
                    x3Var = this.f0.get();
                    if (x3Var == null) {
                        x3Var = new x3();
                        this.f0.set(x3Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (x3Var == this.f0) {
            x3Var = null;
        }
        return (x3) x3Var;
    }

    public q c0() {
        Object qVar = this.h0.get();
        if (qVar == null) {
            synchronized (this.h0) {
                try {
                    qVar = this.h0.get();
                    if (qVar == null) {
                        qVar = new q(this);
                        this.h0.set(qVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (qVar == this.h0) {
            qVar = null;
        }
        return (q) qVar;
    }

    public AppLovinNativeAdService d0() {
        Object appLovinNativeAdService = this.n.get();
        if (appLovinNativeAdService == null) {
            synchronized (this.n) {
                try {
                    appLovinNativeAdService = this.n.get();
                    if (appLovinNativeAdService == null) {
                        appLovinNativeAdService = new AppLovinNativeAdService(this);
                        this.n.set(appLovinNativeAdService);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (appLovinNativeAdService == this.n) {
            appLovinNativeAdService = null;
        }
        return (AppLovinNativeAdService) appLovinNativeAdService;
    }

    public a4 e0() {
        Object a4Var = this.M.get();
        if (a4Var == null) {
            synchronized (this.M) {
                try {
                    a4Var = this.M.get();
                    if (a4Var == null) {
                        a4Var = new a4(p());
                        this.M.set(a4Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (a4Var == this.M) {
            a4Var = null;
        }
        return (a4) a4Var;
    }

    public e4 f0() {
        Object e4Var = this.X.get();
        if (e4Var == null) {
            synchronized (this.X) {
                try {
                    e4Var = this.X.get();
                    if (e4Var == null) {
                        e4Var = new e4(this);
                        this.X.set(e4Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (e4Var == this.X) {
            e4Var = null;
        }
        return (e4) e4Var;
    }

    public l4 g0() {
        Object l4Var = this.T.get();
        if (l4Var == null) {
            synchronized (this.T) {
                try {
                    l4Var = this.T.get();
                    if (l4Var == null) {
                        l4Var = new l4(this);
                        this.T.set(l4Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (l4Var == this.T) {
            l4Var = null;
        }
        return (l4) l4Var;
    }

    public com.applovin.impl.sdk.network.b h0() {
        Object bVar = this.a0.get();
        if (bVar == null) {
            synchronized (this.a0) {
                try {
                    bVar = this.a0.get();
                    if (bVar == null) {
                        bVar = new com.applovin.impl.sdk.network.b(this);
                        this.a0.set(bVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (bVar == this.a0) {
            bVar = null;
        }
        return (com.applovin.impl.sdk.network.b) bVar;
    }

    public e i() {
        Object eVar = this.V.get();
        if (eVar == null) {
            synchronized (this.V) {
                try {
                    eVar = this.V.get();
                    if (eVar == null) {
                        eVar = new e(this);
                        this.V.set(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (eVar == this.V) {
            eVar = null;
        }
        return (e) eVar;
    }

    public PostbackServiceImpl i0() {
        Object postbackServiceImpl = this.Z.get();
        if (postbackServiceImpl == null) {
            synchronized (this.Z) {
                try {
                    postbackServiceImpl = this.Z.get();
                    if (postbackServiceImpl == null) {
                        postbackServiceImpl = new PostbackServiceImpl(this);
                        this.Z.set(postbackServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (postbackServiceImpl == this.Z) {
            postbackServiceImpl = null;
        }
        return (PostbackServiceImpl) postbackServiceImpl;
    }

    public f j() {
        Object fVar = this.E.get();
        if (fVar == null) {
            synchronized (this.E) {
                try {
                    fVar = this.E.get();
                    if (fVar == null) {
                        fVar = new f(this);
                        this.E.set(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (fVar == this.E) {
            fVar = null;
        }
        return (f) fVar;
    }

    public String j0() {
        return y0().a();
    }

    public com.applovin.impl.j k() {
        Object jVar = this.b0.get();
        if (jVar == null) {
            synchronized (this.b0) {
                try {
                    jVar = this.b0.get();
                    if (jVar == null) {
                        jVar = new com.applovin.impl.j(this);
                        this.b0.set(jVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (jVar == this.b0) {
            jVar = null;
        }
        return (com.applovin.impl.j) jVar;
    }

    public String k0() {
        return this.a;
    }

    public AppLovinAdServiceImpl l() {
        Object appLovinAdServiceImpl = this.m.get();
        if (appLovinAdServiceImpl == null) {
            synchronized (this.m) {
                try {
                    appLovinAdServiceImpl = this.m.get();
                    if (appLovinAdServiceImpl == null) {
                        appLovinAdServiceImpl = new AppLovinAdServiceImpl(this);
                        this.m.set(appLovinAdServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (appLovinAdServiceImpl == this.m) {
            appLovinAdServiceImpl = null;
        }
        return (AppLovinAdServiceImpl) appLovinAdServiceImpl;
    }

    public MaxSegmentCollectionImpl l0() {
        return (MaxSegmentCollectionImpl) this.k;
    }

    public h m() {
        Object hVar = this.J.get();
        if (hVar == null) {
            synchronized (this.J) {
                try {
                    hVar = this.J.get();
                    if (hVar == null) {
                        hVar = new h();
                        this.J.set(hVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (hVar == this.J) {
            hVar = null;
        }
        return (h) hVar;
    }

    public Map m0() {
        MaxSegmentCollectionImpl maxSegmentCollectionImplL0 = l0();
        if (maxSegmentCollectionImplL0 == null) {
            return null;
        }
        return maxSegmentCollectionImplL0.getJsonData();
    }

    public i n() {
        Object iVar = this.W.get();
        if (iVar == null) {
            synchronized (this.W) {
                try {
                    iVar = this.W.get();
                    if (iVar == null) {
                        iVar = new i(this);
                        this.W.set(iVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (iVar == this.W) {
            iVar = null;
        }
        return (i) iVar;
    }

    public y4 n0() {
        Object y4Var = this.O.get();
        if (y4Var == null) {
            synchronized (this.O) {
                try {
                    y4Var = this.O.get();
                    if (y4Var == null) {
                        y4Var = new y4(this);
                        this.O.set(y4Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (y4Var == this.O) {
            y4Var = null;
        }
        return (y4) y4Var;
    }

    public SessionTracker o0() {
        Object sessionTracker = this.H.get();
        if (sessionTracker == null) {
            synchronized (this.H) {
                try {
                    sessionTracker = this.H.get();
                    if (sessionTracker == null) {
                        sessionTracker = new SessionTracker(this);
                        this.H.set(sessionTracker);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (sessionTracker == this.H) {
            sessionTracker = null;
        }
        return (SessionTracker) sessionTracker;
    }

    public AppLovinSdkSettings p0() {
        return this.j;
    }

    public j q() {
        Object jVar = this.P.get();
        if (jVar == null) {
            synchronized (this.P) {
                try {
                    jVar = this.P.get();
                    if (jVar == null) {
                        jVar = new j(this);
                        this.P.set(jVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (jVar == this.P) {
            jVar = null;
        }
        return (j) jVar;
    }

    public a5 q0() {
        Object a5Var = this.x.get();
        if (a5Var == null) {
            synchronized (this.x) {
                try {
                    a5Var = this.x.get();
                    if (a5Var == null) {
                        a5Var = new a5(this);
                        this.x.set(a5Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (a5Var == this.x) {
            a5Var = null;
        }
        return (a5) a5Var;
    }

    public String r() {
        return this.b;
    }

    public c5 r0() {
        Object c5Var = this.B.get();
        if (c5Var == null) {
            synchronized (this.B) {
                try {
                    c5Var = this.B.get();
                    if (c5Var == null) {
                        c5Var = new c5(this);
                        this.B.set(c5Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5Var == this.B) {
            c5Var = null;
        }
        return (c5) c5Var;
    }

    public String s() {
        return y0().b();
    }

    public f6 s0() {
        Object f6Var = this.w.get();
        if (f6Var == null) {
            synchronized (this.w) {
                try {
                    f6Var = this.w.get();
                    if (f6Var == null) {
                        f6Var = new f6(this);
                        this.w.set(f6Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f6Var == this.w) {
            f6Var = null;
        }
        return (f6) f6Var;
    }

    public CmpServiceImpl t() {
        Object cmpServiceImpl = this.p.get();
        if (cmpServiceImpl == null) {
            synchronized (this.p) {
                try {
                    cmpServiceImpl = this.p.get();
                    if (cmpServiceImpl == null) {
                        cmpServiceImpl = new CmpServiceImpl(this);
                        this.p.set(cmpServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (cmpServiceImpl == this.p) {
            cmpServiceImpl = null;
        }
        return (CmpServiceImpl) cmpServiceImpl;
    }

    public c7 t0() {
        Object c7Var = this.R.get();
        if (c7Var == null) {
            synchronized (this.R) {
                try {
                    c7Var = this.R.get();
                    if (c7Var == null) {
                        c7Var = new c7(this);
                        this.R.set(c7Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c7Var == this.R) {
            c7Var = null;
        }
        return (c7) c7Var;
    }

    public String toString() {
        return "CoreSdk{sdkKey='" + this.a + "', enabled=" + this.s0 + ", isFirstSession=" + this.t0 + '}';
    }

    public k u() {
        Object kVar = this.N.get();
        if (kVar == null) {
            synchronized (this.N) {
                try {
                    kVar = this.N.get();
                    if (kVar == null) {
                        kVar = new k(this);
                        this.N.set(kVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (kVar == this.N) {
            kVar = null;
        }
        return (k) kVar;
    }

    public i7 u0() {
        Object i7Var = this.l0.get();
        if (i7Var == null) {
            synchronized (this.l0) {
                try {
                    i7Var = this.l0.get();
                    if (i7Var == null) {
                        i7Var = new i7(this);
                        this.l0.set(i7Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i7Var == this.l0) {
            i7Var = null;
        }
        return (i7) i7Var;
    }

    public String v() {
        return y0().c();
    }

    public long v0() {
        if (this.h == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.h;
    }

    public SdkConfigurationImpl w() {
        return this.z0;
    }

    public Activity w0() {
        Activity activityB = a(p()).b();
        return activityB != null ? activityB : K();
    }

    public r0 x() {
        Object r0Var = this.y.get();
        if (r0Var == null) {
            synchronized (this.y) {
                try {
                    r0Var = this.y.get();
                    if (r0Var == null) {
                        r0Var = new r0(this);
                        this.y.set(r0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (r0Var == this.y) {
            r0Var = null;
        }
        return (r0) r0Var;
    }

    public o7 x0() {
        return this.v;
    }

    public v0 y() {
        Object v0Var = this.Q.get();
        if (v0Var == null) {
            synchronized (this.Q) {
                try {
                    v0Var = this.Q.get();
                    if (v0Var == null) {
                        v0Var = new v0(this);
                        this.Q.set(v0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (v0Var == this.Q) {
            v0Var = null;
        }
        return (v0) v0Var;
    }

    public p7 y0() {
        Object p7Var = this.C.get();
        if (p7Var == null) {
            synchronized (this.C) {
                try {
                    p7Var = this.C.get();
                    if (p7Var == null) {
                        p7Var = new p7(this);
                        this.C.set(p7Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (p7Var == this.C) {
            p7Var = null;
        }
        return (p7) p7Var;
    }

    public f1 z() {
        Object f1Var = this.S.get();
        if (f1Var == null) {
            synchronized (this.S) {
                try {
                    f1Var = this.S.get();
                    if (f1Var == null) {
                        f1Var = new f1(this);
                        this.S.set(f1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f1Var == this.S) {
            f1Var = null;
        }
        return (f1) f1Var;
    }

    public n8 z0() {
        Object n8Var = this.L.get();
        if (n8Var == null) {
            synchronized (this.L) {
                try {
                    n8Var = this.L.get();
                    if (n8Var == null) {
                        n8Var = new n8(this);
                        this.L.set(n8Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (n8Var == this.L) {
            n8Var = null;
        }
        return (n8) n8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0() {
        synchronized (this.n0) {
            try {
                boolean zA = s0.a(p());
                if (!I0()) {
                    Q();
                    if (p.a()) {
                        Q().a("AppLovinSdk", RUOsaeAVubb.sFnDWZxUBd + X());
                    }
                }
                if (!((Boolean) a(z4.j3)).booleanValue() || zA) {
                    T0();
                }
                if (((Boolean) a(z4.i3)).booleanValue() && !zA) {
                    Q();
                    if (p.a()) {
                        Q().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    U0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        f6 f6VarS0 = s0();
        int i = this.v0 + 1;
        this.v0 = i;
        f6VarS0.a((k5) new v5(i, this, new a()), f6.b.a);
    }

    public com.applovin.impl.c e() {
        return a(F0);
    }

    public com.applovin.impl.sdk.a f() {
        Object aVar = this.F.get();
        if (aVar == null) {
            synchronized (this.F) {
                try {
                    aVar = this.F.get();
                    if (aVar == null) {
                        aVar = new com.applovin.impl.sdk.a(this);
                        this.F.set(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (aVar == this.F) {
            aVar = null;
        }
        return (com.applovin.impl.sdk.a) aVar;
    }

    public com.applovin.impl.f g() {
        return this.s;
    }

    public com.applovin.impl.sdk.c h() {
        Object cVar = this.K.get();
        if (cVar == null) {
            synchronized (this.K) {
                try {
                    cVar = this.K.get();
                    if (cVar == null) {
                        cVar = new com.applovin.impl.sdk.c(this);
                        this.K.set(cVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (cVar == this.K) {
            cVar = null;
        }
        return (com.applovin.impl.sdk.c) cVar;
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        F0 = context.getApplicationContext();
        G0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        if (JsonUtils.isValid(jSONObject)) {
            this.h = System.currentTimeMillis();
            s0.c(jSONObject, this);
            s0.b(jSONObject, this);
            s0.a(jSONObject, this);
            n3.f(jSONObject, this);
            n3.d(jSONObject, this);
            n3.e(jSONObject, this);
            n3.g(jSONObject, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        C0();
        this.j.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            p.g(MQgzfL.djPwxaQyIxQj, "Setting plugin version: " + pluginVersion);
            q0().a(z4.R3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) a(z4.s)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        f6 f6VarS0 = s0();
        k5 k5Var = this.C0;
        f6.b bVar = f6.b.a;
        f6VarS0.a(k5Var, bVar);
        s0().a(this.D0, bVar);
    }

    public void a(AppLovinSdk appLovinSdk) {
        this.q = appLovinSdk;
    }

    public static String a(String str) {
        return a(str, (List) null);
    }

    public static String a(int i) {
        return a(i, (List) null);
    }

    public static String a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context contextP = p();
        return a(contextP.getResources().getIdentifier(str, "string", contextP.getPackageName()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        Q();
        if (p.a()) {
            Q().a("AppLovinSdk", str);
        }
        s0().a(new e6(this));
    }

    public static String a(int i, List list) {
        String string = p().getResources().getString(i);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.EMPTY_LIST).iterator();
        while (it.hasNext()) {
            p.h("AppLovinSdk", (String) it.next());
        }
    }

    public void c() {
        synchronized (this.n0) {
            try {
                if (!this.r0 && !this.s0) {
                    T0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.applovin.impl.c a(Context context) {
        if (J0 == null) {
            synchronized (K0) {
                try {
                    if (J0 == null) {
                        J0 = new com.applovin.impl.c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return J0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        if (!q7.c(this)) {
            HashMap map = new HashMap();
            map.put("details", AppLovinMediationProvider.ADMOB);
            map.put("error_message", str);
            E().a(f2.b1, "adapterVersionMismatch", map);
            return;
        }
        throw new IllegalStateException(str);
    }

    public List c(z4 z4Var) {
        return q0().c(z4Var);
    }

    public void c(b5 b5Var) {
        r0().b(b5Var);
    }

    public void a(final AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, final AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        synchronized (this.y0) {
            try {
                if (this.x0 != null) {
                    p.h("AppLovinSdk", "AppLovin SDK already initialized with configuration: " + this.x0 + ". Ignoring the provided initialization configuration.");
                    if (!D0() || sdkInitializationListener == null) {
                        return;
                    }
                    AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.dev47apps.obsdroidcam.hy
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f19159hKqkFVOX.a(sdkInitializationListener);
                        }
                    });
                    return;
                }
                this.e = System.currentTimeMillis();
                this.x0 = appLovinSdkInitializationConfiguration;
                this.A0 = sdkInitializationListener;
                if (p.a()) {
                    p pVar = this.r;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Initializing with configuration: ");
                    sb.append(this.x0);
                    sb.append(", listener: ");
                    sb.append(this.A0 != null ? "configured" : "none");
                    pVar.a("AppLovinSdk", sb.toString());
                }
                this.a = appLovinSdkInitializationConfiguration.getSdkKey();
                this.b = appLovinSdkInitializationConfiguration.getAxonEventKey();
                this.l = appLovinSdkInitializationConfiguration.getMediationProvider();
                this.k = appLovinSdkInitializationConfiguration.getSegmentCollection();
                q7.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ky
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19381hKqkFVOX.a(appLovinSdkInitializationConfiguration);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(boolean z) {
        final AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (y().i() || (sdkInitializationListener = this.A0) == null) {
            return;
        }
        if (D0()) {
            this.A0 = null;
            this.B0 = null;
            U().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.B0 == sdkInitializationListener) {
                return;
            }
            U().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) a(z4.p)).booleanValue()) {
                this.A0 = null;
            } else {
                this.B0 = sdkInitializationListener;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putBoolean(jSONObject, "enabled", D0());
        JsonUtils.putBoolean(jSONObject, "timeout", z);
        JsonUtils.putBoolean(jSONObject, "consent_flow_shown", this.q0.get());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        HashMap map = new HashMap();
        map.put("duration_ms", String.valueOf(jCurrentTimeMillis));
        map.put("details", jSONObject.toString());
        this.v.d(f2.j, map);
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.oy
            @Override // java.lang.Runnable
            public final void run() {
                this.f19772hKqkFVOX.b(sdkInitializationListener);
            }
        }, Math.max(0L, ((Long) a(z4.q)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.z0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a(JSONObject jSONObject) {
        List listAsList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(listAsList.size());
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            MaxAdFormat fromString = MaxAdFormat.formatFromString((String) it.next());
            if (fromString != null) {
                arrayList.add(fromString);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        Q();
        if (p.a()) {
            Q().a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.z0);
    }

    public void a(boolean z) {
        synchronized (this.n0) {
            this.r0 = false;
            this.s0 = z;
        }
        if (z) {
            List listA = y3.a(this);
            if (listA.isEmpty()) {
                s0().g();
                O0();
                return;
            }
            Long l = (Long) a(t3.z7);
            u6 u6Var = new u6(this, true, "timeoutInitAdapters", new Runnable() { // from class: com.dev47apps.obsdroidcam.ny
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19641hKqkFVOX.K0();
                }
            });
            Q();
            if (p.a()) {
                Q().a("AppLovinSdk", "Waiting for required adapters to init: " + listA + " - timing out in " + l + "ms...");
            }
            s0().a(u6Var, f6.b.TIMEOUT, l.longValue(), true);
        }
    }

    public List b(z4 z4Var) {
        return q0().b(z4Var);
    }

    public void b(b5 b5Var, Object obj) {
        r0().b(b5Var, obj);
    }

    public Object b(b5 b5Var) {
        return r0().a(b5Var);
    }

    public String b() {
        if (StringUtils.isValidString(this.w0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map mapY = Y();
        List listC = c(z4.q4);
        Boolean bool = (Boolean) a(z4.r4);
        if (mapY.isEmpty() && !bool.booleanValue()) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Integer numValueOf = (Integer) a(z4.p4);
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (numValueOf.intValue() <= 0) {
                    break;
                }
                String className = stackTraceElement.getClassName();
                Iterator it = listC.iterator();
                do {
                    if (!it.hasNext()) {
                        for (Map.Entry entry : mapY.entrySet()) {
                            if (className.startsWith((String) entry.getKey())) {
                                this.w0 = (String) entry.getValue();
                                Q();
                                if (p.a()) {
                                    Q().a("AppLovinSdk", "Detected mediation provider: " + this.w0);
                                }
                                return null;
                            }
                        }
                        if (bool.booleanValue()) {
                            arrayList.add(className);
                        }
                        numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                        break;
                    }
                } while (!className.startsWith((String) it.next()));
            }
        } catch (Throwable th) {
            E().a("AppLovinSdk", "detectMediationProvider", th);
        }
        this.w0 = AppLovinMediationProvider.UNKNOWN;
        Q();
        if (p.a()) {
            Q().k("AppLovinSdk", "Unable to detect mediation provider");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String strJoin = StringUtils.join(",", arrayList);
        if (!((Boolean) a(z4.s4)).booleanValue()) {
            return strJoin;
        }
        E().a(f2.d, "detectMediationProvider", CollectionUtils.hashMap("details", strJoin));
        return null;
    }

    public void a(m3 m3Var) {
        if (s0().f()) {
            return;
        }
        List listA = y3.a(this);
        if (listA.size() <= 0 || !U().a().containsAll(listA)) {
            return;
        }
        Q();
        if (p.a()) {
            Q().a("AppLovinSdk", "All required adapters initialized");
        }
        s0().g();
        O0();
    }

    public boolean a(MaxAdFormat maxAdFormat) {
        List list = this.m0;
        return (list == null || list.size() <= 0 || this.m0.contains(maxAdFormat)) ? false : true;
    }

    public void a() {
        String str = (String) r0().a(b5.g, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < q7.g(str)) {
                p.h("AppLovinSdk", "Current version (" + AppLovinSdk.VERSION + ") is older than earlier installed version (" + str + IlwauBJaofeFM.XVQZGfhHhaCIr);
            }
        }
    }

    public Object a(z4 z4Var) {
        return q0().a(z4Var);
    }

    public boolean a(z4 z4Var, MaxAdFormat maxAdFormat) {
        return b(z4Var).contains(maxAdFormat);
    }

    public void a(Map map) {
        W().a(map);
    }

    public void a(Uri uri) {
        C().a(uri);
    }

    public void a(String str, Object obj, SharedPreferences.Editor editor) {
        r0().a(str, obj, editor);
    }

    public Object a(b5 b5Var) {
        return a(b5Var, (Object) null);
    }

    public Object a(b5 b5Var, Object obj) {
        return r0().a(b5Var, obj);
    }

    public Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return c5.a(str, obj, cls, sharedPreferences);
    }

    public void a(SharedPreferences sharedPreferences) {
        r0().a(sharedPreferences);
    }
}
