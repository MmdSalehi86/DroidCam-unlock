package com.vungle.ads.internal.ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0418ay;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1725x1ca0eae6;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.inmobi.ads.core.JI.hMPwF;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.model.r3;
import com.vungle.ads.internal.presenter.e0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.y0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends Activity {
    public static volatile y0 h;
    public static volatile com.vungle.ads.internal.presenter.a i;
    public com.vungle.ads.internal.presenter.r a;
    public r3 b;
    public Object c;
    public com.vungle.ads.internal.util.s e;
    public final com.vungle.ads.internal.util.w d = new com.vungle.ads.internal.util.w();
    public final b f = new b(this);
    public final AtomicBoolean g = new AtomicBoolean(false);

    static {
        new a();
    }

    public static final void b(l lVar) {
        N.m18278jtfZsNJMlC(lVar, "this$0");
        com.vungle.ads.internal.presenter.r rVar = lVar.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) throws Throwable {
        super.onActivityResult(i2, i3, intent);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdActivity", new c(i2, i3, intent));
        if (i2 == 10001) {
            this.g.set(false);
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                m2 m2Var = new m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                m2Var.c = 1L;
                AnalyticsClient.INSTANCE.a(m2Var, rVar.b(), "onActivityResultCode=" + i3);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        N.m18278jtfZsNJMlC(configuration, "newConfig");
        try {
            super.onConfigurationChanged(configuration);
            int i2 = configuration.orientation;
            if (i2 == 2) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", "landscape");
            } else if (i2 == 1) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", "portrait");
            }
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                rVar.f();
            }
        } catch (Exception e) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConfigurationChanged: ");
            sbA.append(e.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("AdActivity", sbA.toString());
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String watermark$vungle_ads_release;
        View decorView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        y0 y0Var = h;
        com.vungle.ads.internal.presenter.a aVar = i;
        if (y0Var == null) {
            Intent intent = getIntent();
            N.m18281oBRSAaY(intent, "intent");
            String strB = a.b(intent);
            if (strB == null) {
                strB = "";
            }
            if (aVar != null) {
                aVar.a(new AdNotLoadedCantPlay("Can not play fullscreen ad. placement=" + strB + " pendingData is null").setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), strB);
            }
            finish();
            return;
        }
        h0 h0VarA = y0Var.a();
        i3 i3VarB = y0Var.b();
        com.vungle.ads.internal.presenter.z zVarC = y0Var.c();
        this.e = h0VarA.q();
        try {
            com.vungle.ads.internal.ui.view.k kVar = new com.vungle.ads.internal.ui.view.k(this, h0VarA.h());
            WindowCompat.m5179EcrQTnpuWeUzy(getWindow(), false);
            long j = getIntent().getBooleanExtra("ad_invisible_logged", false) ? 3L : 2L;
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            m2 m2Var = new m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
            m2Var.a(Long.valueOf(j));
            AnalyticsClient.a(analyticsClient, m2Var, this.e, 4);
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdActivity", "Log metric AD_VISIBILITY: " + j);
            A2 a2 = A2.SYNCHRONIZED;
            InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new d(this));
            Intent intent2 = getIntent();
            N.m18281oBRSAaY(intent2, "intent");
            String strA = a.a(intent2);
            FrameLayout frameLayout = null;
            r3 r3Var = strA != null ? new r3(strA) : null;
            this.b = r3Var;
            if (r3Var != null) {
                ((com.vungle.ads.internal.signals.j) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a(r3Var);
            }
            kVar.setCloseDelegate(new h(this, interfaceC1049p2M21560EcrQTnpuWeUzy));
            kVar.setOnViewTouchListener(new i(this));
            kVar.setOrientationDelegate(new j(this));
            InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy2 = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new e(this));
            InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy3 = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new f(this));
            com.vungle.ads.internal.executor.j jVarF = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) interfaceC1049p2M21560EcrQTnpuWeUzy2.getValue())).f();
            ReentrantLock reentrantLock = e0.a;
            z zVarA = e0.a(h0VarA, i3VarB, jVarF, (com.vungle.ads.internal.platform.f) interfaceC1049p2M21560EcrQTnpuWeUzy3.getValue());
            com.vungle.ads.internal.omsdk.d dVar = (com.vungle.ads.internal.omsdk.d) AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new g(this)).getValue();
            boolean zC = h0VarA.C();
            dVar.getClass();
            com.vungle.ads.internal.omsdk.e eVarA = com.vungle.ads.internal.omsdk.d.a(zC);
            com.vungle.ads.internal.executor.j jVarD = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) interfaceC1049p2M21560EcrQTnpuWeUzy2.getValue())).d();
            zVarA.a(eVarA);
            this.d.a(zVarA);
            com.vungle.ads.internal.presenter.r rVar = new com.vungle.ads.internal.presenter.r(kVar, h0VarA, i3VarB, zVarA, jVarD, eVarA, (com.vungle.ads.internal.platform.f) interfaceC1049p2M21560EcrQTnpuWeUzy3.getValue());
            rVar.a(aVar);
            rVar.a(zVarC);
            rVar.a(new k(this));
            rVar.g();
            setContentView(kVar, kVar.getLayoutParams());
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                getWindow().getDecorView().setBackgroundColor(-16777216);
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            ViewCompat.m4976qkFVOXoB(kVar, new OnApplyWindowInsetsListener() { // from class: com.dev47apps.obsdroidcam.iy
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final WindowInsetsCompat mo424zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat) {
                    return com.vungle.ads.internal.ui.l.a(this.f19259zyhKqkFVOX, view, windowInsetsCompat);
                }
            });
            WindowInsetsControllerCompat windowInsetsControllerCompatM5180zyhKqkFVOX = WindowCompat.m5180zyhKqkFVOX(getWindow(), getWindow().getDecorView());
            N.m18281oBRSAaY(windowInsetsControllerCompatM5180zyhKqkFVOX, "getInsetsController(window, window.decorView)");
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5294RSAaYb(2);
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
            AdConfig adConfigJ = h0VarA.j();
            if (adConfigJ != null && (watermark$vungle_ads_release = adConfigJ.getWatermark$vungle_ads_release()) != null) {
                Window window = getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
                }
                if (frameLayout != null) {
                    a0 a0Var = new a0(this, watermark$vungle_ads_release);
                    frameLayout.addView(a0Var);
                    a0Var.bringToFront();
                }
            }
            this.a = rVar;
            if (Build.VERSION.SDK_INT >= 33) {
                a();
            }
            com.vungle.ads.internal.util.d dVar2 = com.vungle.ads.internal.util.d.f;
            com.vungle.ads.internal.util.a.a(this.f);
            try {
                C0227Gf.m17575EcrQTnpuWeUzy(registerReceiver(this.d, new IntentFilter("android.media.RINGER_MODE_CHANGED")));
            } catch (Throwable th2) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
            }
        } catch (InstantiationException e) {
            if (aVar != null) {
                aVar.a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), i3VarB.b());
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object obj = this.c;
            OnBackInvokedCallback onBackInvokedCallbackM23251zyhKqkFVOX = AbstractC0418ay.m19676zyhKqkFVOX(obj) ? AbstractC1725x1ca0eae6.m23251zyhKqkFVOX(obj) : null;
            if (onBackInvokedCallbackM23251zyhKqkFVOX != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(onBackInvokedCallbackM23251zyhKqkFVOX);
            }
            this.c = null;
        }
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.a((isChangingConfigurations() ? 1 : 0) | 2);
        }
        com.vungle.ads.internal.presenter.r rVar2 = this.a;
        if (rVar2 != null) {
            rVar2.a((k) null);
        }
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.b(this.f);
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            unregisterReceiver(this.d);
            C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        this.a = null;
        i = null;
        h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "start()");
            rVar.a.d();
            rVar.d.b(true);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            WindowInsetsControllerCompat windowInsetsControllerCompatM5180zyhKqkFVOX = WindowCompat.m5180zyhKqkFVOX(getWindow(), getWindow().getDecorView());
            N.m18281oBRSAaY(windowInsetsControllerCompatM5180zyhKqkFVOX, "getInsetsController(window, window.decorView)");
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5294RSAaYb(2);
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i2) {
        super.setRequestedOrientation(i2);
    }

    public static final com.vungle.ads.internal.signals.j a(InterfaceC1049p2 interfaceC1049p2) {
        return (com.vungle.ads.internal.signals.j) interfaceC1049p2.getValue();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        N.m18278jtfZsNJMlC(intent, "intent");
        super.onNewIntent(intent);
        Intent intent2 = getIntent();
        N.m18281oBRSAaY(intent2, "getIntent()");
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(a.b(intent2), a.b(intent));
        String str = (String) c0239IbM21734zyhKqkFVOX.m17687zyhKqkFVOX();
        String str2 = (String) c0239IbM21734zyhKqkFVOX.m17684EcrQTnpuWeUzy();
        Intent intent3 = getIntent();
        N.m18281oBRSAaY(intent3, "getIntent()");
        C0239Ib c0239IbM21734zyhKqkFVOX2 = AbstractC1393wn.m21734zyhKqkFVOX(a.a(intent3), a.a(intent));
        String str3 = (String) c0239IbM21734zyhKqkFVOX2.m17687zyhKqkFVOX();
        String str4 = (String) c0239IbM21734zyhKqkFVOX2.m17684EcrQTnpuWeUzy();
        if ((str == null || str2 == null || N.m18265EcrQTnpuWeUzy(str, str2)) && (str3 == null || str4 == null || N.m18265EcrQTnpuWeUzy(str3, str4))) {
            return;
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        String str5 = MQgzfL.JlPymNqZ + str2 + " while playing " + str;
        String str6 = hMPwF.wmrLi;
        com.vungle.ads.internal.util.t.a(str6, str5);
        VungleError vungleErrorLogError$vungle_ads_release = new ConcurrentPlaybackUnsupported("Trying to show " + str2 + " but " + str + " is already showing").setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release();
        com.vungle.ads.internal.presenter.a aVar = i;
        if (aVar != null) {
            aVar.a(vungleErrorLogError$vungle_ads_release, str2);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConcurrentPlaybackError: ");
        sbA.append(vungleErrorLogError$vungle_ads_release.getLocalizedMessage());
        com.vungle.ads.internal.util.t.b(str6, sbA.toString());
    }

    public static final WindowInsetsCompat a(l lVar, View view, WindowInsetsCompat windowInsetsCompat) {
        N.m18278jtfZsNJMlC(lVar, "this$0");
        N.m18278jtfZsNJMlC(view, "v");
        N.m18278jtfZsNJMlC(windowInsetsCompat, "insets");
        if (!lVar.g.get()) {
            Insets insetsM5241jtfZsNJMlC = windowInsetsCompat.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5288jtfZsNJMlC() | WindowInsetsCompat.Type.m5287zyhKqkFVOX());
            N.m18281oBRSAaY(insetsM5241jtfZsNJMlC, "insets.getInsets(\n      …t()\n                    )");
            view.setPadding(insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX, insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy, insetsM5241jtfZsNJMlC.f4909ixm, insetsM5241jtfZsNJMlC.f4908RSAaYb);
        }
        return windowInsetsCompat;
    }

    public final void a() {
        OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: com.dev47apps.obsdroidcam.fy
            public final void onBackInvoked() {
                com.vungle.ads.internal.ui.l.b(this.f19028zyhKqkFVOX);
            }
        };
        this.c = onBackInvokedCallback;
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, onBackInvokedCallback);
    }
}
