package com.applovin.impl;

import android.app.Activity;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class e6 extends k5 {
    private final com.applovin.impl.sdk.l g;

    public e6(com.applovin.impl.sdk.l lVar) {
        super("TaskInitializeSdk", lVar, true);
        this.g = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, r2 r2Var, Exception exc) {
        if (exc != null) {
            this.g.E().a("license_validation", exc);
        }
        this.g.s0().a(new v6(this.g, r2Var, exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.g.U().a(this.g.e().b());
    }

    private void f() {
        if (this.g.U().c()) {
            return;
        }
        Activity activityW0 = this.g.w0();
        if (activityW0 != null) {
            this.g.U().a(activityW0);
            return;
        }
        this.g.E().a(f2.L0, this.b + ":maybeInitializeAdapters()");
        this.g.s0().a(new u6(this.g, true, "initializeAdapters", new Runnable() { // from class: com.dev47apps.obsdroidcam.yv
            @Override // java.lang.Runnable
            public final void run() {
                this.f20377hKqkFVOX.e();
            }
        }), f6.b.a, TimeUnit.SECONDS.toMillis(1L));
    }

    private void g() {
        String str;
        String str2;
        boolean zC = this.g.q0().c();
        Map mapP = this.g.B().p();
        Map mapM = this.g.B().M();
        String strA = zC ? this.g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zC) {
            str = mapP.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        x2 x2Var = new x2();
        x2Var.a().a("=====AppLovin SDK=====");
        x2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.g.a(z4.R3)).a("Ad Review Version", j.b()).a("OM SDK Version", this.g.g0().c());
        x2Var.a("===Device Info===").a("OS", q7.d()).a("GAID", strA).a("App Set ID", str).a("Model", mapP.get("model")).a("Locale", mapP.get("locale")).a("Emulator", mapP.get("sim")).a("Tablet", mapP.get("is_tablet"));
        x2Var.a("===App Info===").a("Application ID", mapM.get("package_name")).a("Target SDK", mapM.get("target_sdk"));
        x2Var.a("===SDK Settings===").a("SDK Key", this.g.k0()).a("Mediation Provider", this.g.X()).a("TG", p7.a(this.g)).a("MD", this.g.a(z4.t)).a("Test Mode On", Boolean.valueOf(this.g.u0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        x2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(q0.a(a()));
        x2Var.a("===MAX Terms and Privcay Policy Flow===");
        v0 v0VarY = this.g.y();
        boolean zJ = v0VarY.j();
        x2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = v0VarY.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str3 = "Other";
            if (consentFlowUserGeography == consentFlowUserGeography2) {
                str2 = "GDPR";
            } else {
                str2 = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown";
            }
            x2Var.a("Consent Flow Geography", str2);
            if (q7.c(this.g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str3 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str3 = "None";
                }
                x2Var.a("Debug User Geography", str3);
            }
        }
        x2Var.a("Privacy Policy URI", v0VarY.f()).a("Terms of Service URI", v0VarY.h());
        x2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.g.t0().i());
        x2Var.a();
        com.applovin.impl.sdk.p.g("AppLovinSdk", x2Var.toString());
    }

    private void h() {
        Long l = (Long) this.g.a(z4.y);
        if (l.longValue() < 0) {
            return;
        }
        Boolean bool = (Boolean) c5.a(b5.i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
        Boolean bool2 = (Boolean) this.g.a(z4.z);
        if (!bool.booleanValue() || bool2.booleanValue()) {
            this.g.P().a(l.longValue()).a(this.g.s0().a("lv_task"), new u4.b() { // from class: com.dev47apps.obsdroidcam.zv
                @Override // com.applovin.impl.u4.b
                public final void a(boolean z, Object obj, Object obj2) {
                    this.f20444zyhKqkFVOX.a(z, (com.applovin.impl.r2) obj, (Exception) obj2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01e7 A[PHI: r8 r9 r10
  0x01e7: PHI (r8v18 com.applovin.impl.sdk.p) = (r8v14 com.applovin.impl.sdk.p), (r8v66 com.applovin.impl.sdk.p) binds: [B:45:0x01e5, B:32:0x0178] A[DONT_GENERATE, DONT_INLINE]
  0x01e7: PHI (r9v9 java.lang.String) = (r9v8 java.lang.String), (r9v18 java.lang.String) binds: [B:45:0x01e5, B:32:0x0178] A[DONT_GENERATE, DONT_INLINE]
  0x01e7: PHI (r10v4 java.lang.StringBuilder) = (r10v3 java.lang.StringBuilder), (r10v8 java.lang.StringBuilder) binds: [B:45:0x01e5, B:32:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.p pVar;
        String str;
        StringBuilder sb;
        String str2 = "failed";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        }
        try {
            this.g.I().b(a());
            this.g.I().e(a());
            this.g.s0().a((k5) new l5(this.g), f6.b.OTHER);
            this.g.B().c0();
            this.g.n0().c();
            this.g.z().l();
            if (q7.c(this.g)) {
                this.g.a();
            }
            this.g.Z0();
            g();
            f();
            this.g.a(true);
            h();
            this.g.h0().b();
            this.g.l().maybeFireAppKilledWhilePlayingAdPostback();
            if (((Boolean) this.g.a(z4.G2)).booleanValue()) {
                this.g.Z().maybeFireAppKilledWhilePlayingMediatedAdPostback();
            }
            this.g.G().maybeTrackAppOpenEvent();
            this.g.A().a();
            if (((Boolean) this.g.a(z4.T2)).booleanValue()) {
                this.g.z0().b();
            }
            if (((Boolean) this.g.a(z4.b1)).booleanValue()) {
                this.g.i().b();
            } else {
                this.g.i().g();
            }
            if (this.g.W().g() || (((Boolean) this.g.a(t3.F7)).booleanValue() && q7.c(this.g) && this.g.I0())) {
                this.g.W().e();
            }
            this.g.g0().i();
            if (com.applovin.impl.sdk.p.a()) {
                pVar = this.c;
                str = this.b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.g.D0()) {
                    str2 = "succeeded";
                }
                sb.append(str2);
                sb.append(" in ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                pVar.a(str, sb.toString());
            }
        } catch (Throwable th) {
            try {
                com.applovin.impl.sdk.p.c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.g.a(false);
                a(th);
                if (((Boolean) this.g.a(z4.i)).booleanValue()) {
                    this.g.h0().a();
                }
                if (((Boolean) this.g.a(z4.h)).booleanValue()) {
                    this.g.V0();
                }
                this.g.g0().i();
                if (!com.applovin.impl.sdk.p.a()) {
                    return;
                }
                pVar = this.c;
                str = this.b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.g.D0()) {
                    str2 = "succeeded";
                }
            } catch (Throwable th2) {
                this.g.g0().i();
                if (com.applovin.impl.sdk.p.a()) {
                    com.applovin.impl.sdk.p pVar2 = this.c;
                    String str3 = this.b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("AppLovin SDK ");
                    sb2.append(AppLovinSdk.VERSION);
                    sb2.append(" initialization ");
                    sb2.append(this.g.D0() ? "succeeded" : "failed");
                    sb2.append(" in ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    pVar2.a(str3, sb2.toString());
                }
                throw th2;
            }
        }
    }
}
