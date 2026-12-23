package com.vungle.ads.internal;

import android.content.Context;
import android.os.Handler;
import androidx.core.content.ContextCompat;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class w2 {
    public AtomicBoolean a = new AtomicBoolean(false);
    public AtomicBoolean b = new AtomicBoolean(false);
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final n2 d = new n2(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);

    public final void a(final Context context, final String str, InitializationListener initializationListener) throws Throwable {
        N.m18278jtfZsNJMlC(str, "appId");
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(initializationListener, "initializationCallback");
        AnalyticsClient.a(AnalyticsClient.INSTANCE, new m2(Sdk.SDKMetric.SDKMetricType.SDK_INIT_API), (com.vungle.ads.internal.util.s) null, 6);
        this.d.e();
        this.c.add(initializationListener);
        if (!Pk.m18528zyhK(str)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '.') {
                }
            }
            if (com.vungle.ads.internal.util.z.a()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.b("VungleInitializer", "Init: SDK is supported only for API versions 25 and above.");
                a(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
                return;
            }
            ConfigManager.INSTANCE.getClass();
            ConfigManager.b(str);
            if (this.a.get()) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "init already complete");
                b();
                return;
            } else if (this.b.getAndSet(true)) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "init already in progress");
                return;
            } else {
                A2 a2 = A2.SYNCHRONIZED;
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new r2(context));
                final InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy2 = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new s2(context));
                ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue())).b().a(new Runnable() { // from class: com.dev47apps.obsdroidcam.cD
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.vungle.ads.internal.w2.a(this.f18526hKqkFVOX, context, str, interfaceC1049p2M21560EcrQTnpuWeUzy2);
                    }
                }, new Runnable() { // from class: com.dev47apps.obsdroidcam.dD
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.vungle.ads.internal.w2.a(this.f18812hKqkFVOX);
                    }
                });
                return;
            }
        }
        a(new InvalidAppId("App id invalid: " + str + ", package name: " + context.getPackageName()).logError$vungle_ads_release());
    }

    public final void b() throws Throwable {
        this.b.set(false);
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.d, (com.vungle.ads.internal.util.s) null, 6);
        boolean z = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSuccess ");
        sbA.append(Thread.currentThread().getId());
        com.vungle.ads.internal.util.t.a("VungleInitializer", sbA.toString());
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new v2(this));
    }

    public static final void a(w2 w2Var, Context context, String str, InterfaceC1049p2 interfaceC1049p2) {
        N.m18278jtfZsNJMlC(w2Var, "this$0");
        N.m18278jtfZsNJMlC(context, "$context");
        N.m18278jtfZsNJMlC(str, "$appId");
        N.m18278jtfZsNJMlC(interfaceC1049p2, "$vungleApiClient$delegate");
        w2Var.getClass();
        boolean z = false;
        boolean z2 = ContextCompat.m4031zyhKqkFVOX(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        boolean z3 = ContextCompat.m4031zyhKqkFVOX(context, "android.permission.INTERNET") == 0;
        if (z2 && z3) {
            PrivacyManager.INSTANCE.a(context);
            ((VungleApiClient) interfaceC1049p2.getValue()).c(str);
            try {
                A2 a2 = A2.SYNCHRONIZED;
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new o2(context));
                ConfigManager configManager = ConfigManager.INSTANCE;
                FilePreferences filePreferences = (FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue();
                configManager.getClass();
                com.vungle.ads.internal.model.v2 v2VarA = ConfigManager.a(filePreferences, str);
                if (v2VarA != null) {
                    configManager.a(context, v2VarA, true, null);
                    z = true;
                }
                w2Var.a.set(true);
                w2Var.b();
                boolean z4 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "Running cleanup jobs. " + Thread.currentThread().getId());
                ((com.vungle.ads.internal.task.s) ((com.vungle.ads.internal.task.h) AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new p2(context)).getValue())).a(com.vungle.ads.internal.task.a.a(null));
                if (z) {
                    return;
                }
                ConfigManager.a(context, q2.a);
                return;
            } catch (Throwable th) {
                boolean z5 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "Cannot get config", th);
                return;
            }
        }
        boolean z6 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleInitializer", "Network permissions not granted");
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new t2(w2Var));
    }

    public static final void a(w2 w2Var) {
        N.m18278jtfZsNJMlC(w2Var, "this$0");
        w2Var.a(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    public final void a(VungleError vungleError) {
        this.b.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception code is ");
            sbA.append(vungleError.getCode());
            localizedMessage = sbA.toString();
        }
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.INSTANCE.a(this.d, (com.vungle.ads.internal.util.s) null, localizedMessage);
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new u2(this, vungleError));
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleInitializer", localizedMessage);
    }

    public final void a() {
        synchronized (ServiceLocator.d) {
            ServiceLocator.INSTANCE = null;
        }
        A0 a0 = VungleApiClient.n;
        com.vungle.ads.internal.network.d0.a = com.vungle.ads.internal.network.d0.a();
        this.a.set(false);
        this.b.set(false);
        this.c.clear();
    }

    public final void a(String str, String str2) {
        String str3;
        N.m18278jtfZsNJMlC(str, "integrationName");
        N.m18278jtfZsNJMlC(str2, "version");
        if (Pk.m18528zyhK(str)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleInitializer", "integrationName is empty");
            return;
        }
        String strD = com.vungle.ads.internal.network.d0.d();
        if (Pk.m18528zyhK(str2)) {
            str3 = "";
        } else {
            str3 = '/' + str2;
        }
        String strA = com.iab.omid.library.vungle.d.a(str, str3);
        if (Pk.m18505zyhKq(strD, strA, false, 2, null)) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "Wrapper info already set");
            return;
        }
        com.vungle.ads.internal.network.d0.c(strD + ';' + strA);
        if (this.a.get()) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }
}
