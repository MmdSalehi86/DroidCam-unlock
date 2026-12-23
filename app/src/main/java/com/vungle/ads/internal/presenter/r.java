package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Lk;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.U1;
import com.dev47apps.obsdroidcam.V4;
import com.dev47apps.obsdroidcam.Vh;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.vungle.ads.AdConfig;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.InvalidCTAUrl;
import com.vungle.ads.MraidTemplateError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.c1;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.model.p1;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.p0;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.u1;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.vungle.ads.internal.ui.view.o, com.vungle.ads.internal.ui.view.p {
    public static final Map z = V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("checkpoint.0", Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), AbstractC1393wn.m21734zyhKqkFVOX("clickUrl", Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT));
    public final com.vungle.ads.internal.ui.view.k a;
    public final h0 b;
    public final i3 c;
    public final com.vungle.ads.internal.ui.z d;
    public Executor e;
    public final com.vungle.ads.internal.omsdk.e f;
    public final com.vungle.ads.internal.platform.f g;
    public long h;
    public a i;
    public boolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public Long m;
    public String n;
    public final InterfaceC1049p2 o;
    public final InterfaceC1049p2 p;
    public final InterfaceC1049p2 q;
    public final InterfaceC1049p2 r;
    public z s;
    public y t;
    public final InterfaceC1049p2 u;
    public final InterfaceC1049p2 v;
    public boolean w;
    public final InterfaceC1049p2 x;
    public long y;

    public r(com.vungle.ads.internal.ui.view.k kVar, h0 h0Var, i3 i3Var, com.vungle.ads.internal.ui.z zVar, com.vungle.ads.internal.executor.j jVar, com.vungle.ads.internal.omsdk.e eVar, com.vungle.ads.internal.platform.f fVar) {
        N.m18278jtfZsNJMlC(kVar, "adWidget");
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        N.m18278jtfZsNJMlC(i3Var, "placement");
        N.m18278jtfZsNJMlC(zVar, "vungleWebClient");
        N.m18278jtfZsNJMlC(jVar, "executor");
        N.m18278jtfZsNJMlC(eVar, "omTracker");
        N.m18278jtfZsNJMlC(fVar, "platform");
        this.a = kVar;
        this.b = h0Var;
        this.c = i3Var;
        this.d = zVar;
        this.e = jVar;
        this.f = eVar;
        this.g = fVar;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        Context context = kVar.getContext();
        N.m18281oBRSAaY(context, "adWidget.context");
        A2 a2 = A2.SYNCHRONIZED;
        this.o = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new n(context));
        Context context2 = kVar.getContext();
        N.m18281oBRSAaY(context2, "adWidget.context");
        this.p = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new o(context2));
        Context context3 = kVar.getContext();
        N.m18281oBRSAaY(context3, "adWidget.context");
        this.q = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new p(context3));
        Context context4 = kVar.getContext();
        N.m18281oBRSAaY(context4, "adWidget.context");
        this.r = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new q(context4));
        this.u = AbstractC1274u2.m21561zyhKqkFVOX(m.a);
        this.v = AbstractC1274u2.m21561zyhKqkFVOX(new g(this));
        this.x = AbstractC1274u2.m21561zyhKqkFVOX(new d(this));
    }

    public static final void e(r rVar) {
        N.m18278jtfZsNJMlC(rVar, "this$0");
        String strB = rVar.c.b();
        List list = null;
        com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) rVar.o.getValue()).a(new p1(list, rVar.m, rVar.b.e(), strB, rVar.n, (c1) null, 67));
        if (mVarA != null) {
            mVarA.a(new j(rVar));
            return;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", "Invalid ri call.");
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error RI API for placement: ");
        sbA.append(rVar.c.b());
        new NetworkUnreachable(sbA.toString()).setLogEntry$vungle_ads_release(rVar.b()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final com.vungle.ads.internal.network.r c() {
        return (com.vungle.ads.internal.network.r) this.r.getValue();
    }

    public final void d() {
        if (this.w) {
            this.a.a("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    public final void f() {
        this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    public final void g() {
        int i;
        String strQ;
        String strN;
        String strP;
        String strO;
        boolean z2;
        IndexHtmlError indexHtmlError;
        int b;
        this.k.set(false);
        AdConfig adConfigJ = this.b.j();
        if (adConfigJ != null && (b = adConfigJ.getB()) > 0) {
            this.w = (b & 2) == 2;
        }
        AdConfig adConfigJ2 = this.b.j();
        Integer numValueOf = adConfigJ2 != null ? Integer.valueOf(adConfigJ2.getAdOrientation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            i = 7;
        } else {
            i = (numValueOf != null && numValueOf.intValue() == 1) ? 6 : 4;
        }
        this.a.setOrientation(i);
        this.f.a();
        this.d.a((com.vungle.ads.internal.ui.view.o) this);
        this.d.a((com.vungle.ads.internal.ui.view.p) this);
        this.d.b(false);
        if (!this.b.G()) {
            String str = this.b.i;
            File file = str != null ? new File(str) : null;
            if (file == null || !file.exists()) {
                Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Fail to load html ");
                sbA.append(file != null ? file.getPath() : null);
                indexHtmlError = new IndexHtmlError(reason, sbA.toString());
            } else {
                this.a.a(this.d, this.b.v());
                com.vungle.ads.internal.ui.view.k kVar = this.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("file://");
                sbA2.append(file.getPath());
                kVar.a(sbA2.toString());
                indexHtmlError = null;
            }
            if (indexHtmlError != null) {
                indexHtmlError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                a aVar = this.i;
                if (aVar != null) {
                    aVar.a(indexHtmlError, this.c.a);
                }
                a();
                return;
            }
        }
        this.m = Long.valueOf(System.currentTimeMillis());
        z zVar = this.s;
        this.n = zVar != null ? ((u1) zVar).r() : null;
        z zVar2 = this.s;
        if (zVar2 == null || (strQ = ((u1) zVar2).q()) == null) {
            strQ = "";
        }
        z zVar3 = this.s;
        if (zVar3 == null || (strN = ((u1) zVar3).n()) == null) {
            strN = "";
        }
        z zVar4 = this.s;
        if (zVar4 == null || (strP = ((u1) zVar4).p()) == null) {
            strP = "";
        }
        z zVar5 = this.s;
        if (zVar5 == null || (strO = ((u1) zVar5).o()) == null) {
            strO = "";
        }
        this.b.a(strQ, strN, strP, strO);
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.k()) {
            PrivacyManager.INSTANCE.getClass();
            if (N.m18265EcrQTnpuWeUzy(AppLovinMediationProvider.UNKNOWN, PrivacyManager.b())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.d.a(z2, ConfigManager.j(), ConfigManager.i(), ConfigManager.g(), ConfigManager.h());
        if (z2) {
            PrivacyManager.INSTANCE.getClass();
            PrivacyManager.a("opted_out_by_timeout", "vungle_modal", "");
        }
        int iA = this.b.a(Boolean.valueOf(this.c.j()));
        if (iA > 0) {
            ((com.vungle.ads.internal.util.o) this.u.getValue()).a(new Runnable() { // from class: com.dev47apps.obsdroidcam.qB
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.presenter.r.d(this.f19862hKqkFVOX);
                }
            }, iA);
        } else {
            this.w = true;
        }
        a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a("start", null, this.c.b());
        }
    }

    public final void h() {
        Long l = this.m;
        if (l != null) {
            List listB = this.b.b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((com.vungle.ads.internal.platform.c) this.g).k()));
            if (listB != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    com.vungle.ads.internal.network.p pVar = new com.vungle.ads.internal.network.p((String) it.next());
                    pVar.i = "ad.close";
                    pVar.j = b();
                    c().a(pVar.a(), false);
                }
            }
        }
    }

    public static final void c(r rVar) {
        N.m18278jtfZsNJMlC(rVar, "this$0");
        rVar.h();
    }

    public final void a(a aVar) {
        this.i = aVar;
    }

    public final com.vungle.ads.internal.util.s b() {
        return (com.vungle.ads.internal.util.s) this.v.getValue();
    }

    public static final void d(r rVar) {
        N.m18278jtfZsNJMlC(rVar, "this$0");
        rVar.w = true;
    }

    public final void a(z zVar) {
        this.s = zVar;
    }

    public final void a(com.vungle.ads.internal.ui.k kVar) {
        this.t = kVar;
    }

    public final void a(int i) {
        long j;
        AdSession adSession;
        a aVar;
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", "detach()");
        boolean z3 = (i & 1) != 0;
        boolean z4 = (i & 2) != 0;
        com.vungle.ads.internal.ui.z zVar = this.d;
        zVar.q = null;
        zVar.o = null;
        if (!z3 && z4 && !this.k.getAndSet(true) && (aVar = this.i) != null) {
            aVar.a(RUOsaeAVubb.nDVyzUQ, null, this.c.a);
        }
        com.vungle.ads.internal.omsdk.e eVar = this.f;
        if (!eVar.b || (adSession = eVar.c) == null) {
            j = 0;
        } else {
            adSession.finish();
            j = com.vungle.ads.internal.omsdk.e.d;
        }
        eVar.b = false;
        eVar.c = null;
        this.a.a(j);
    }

    public final void e() {
        a(new WebViewRenderProcessUnresponsive("fatal=true"), true, null);
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "user interaction");
            this.h = System.currentTimeMillis();
            ((p0) this.x.getValue()).a(motionEvent);
        }
    }

    public final void a() {
        if (com.vungle.ads.internal.util.y.a()) {
            this.e.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.sB
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.presenter.r.c(this.f19987hKqkFVOX);
                }
            });
        } else {
            h();
        }
        com.vungle.ads.internal.util.y.a(new e(this));
    }

    public final void a(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new h(this));
        m2 m2Var = new m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
        m2Var.c = 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        analyticsClient.a(m2Var, b(), str);
        analyticsClient.c(Sdk.SDKError.Reason.INLINE_INSTALL_ERROR, String.valueOf(str), b());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:309:0x0733  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x024f, code lost:
    
        r0 = r19.b.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0255, code lost:
    
        if (r0 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0257, code lost:
    
        r13 = r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x025b, code lost:
    
        r0 = com.vungle.ads.internal.util.r.a("url", r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0263, code lost:
    
        if (com.vungle.ads.internal.util.n.a(r0) != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0265, code lost:
    
        new com.vungle.ads.InvalidCTAUrl("Invalid CTA Url (" + r0 + ')').setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x028b, code lost:
    
        com.vungle.ads.internal.ConfigManager.INSTANCE.getClass();
        r2 = com.vungle.ads.internal.ConfigManager.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0292, code lost:
    
        if (r2 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0294, code lost:
    
        r2 = r2.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0296, code lost:
    
        if (r2 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0298, code lost:
    
        r2 = r2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x029a, code lost:
    
        if (r2 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x029c, code lost:
    
        r2 = r2.booleanValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02a1, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02a2, code lost:
    
        if (r2 == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02a9, code lost:
    
        if (r19.h != 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02ac, code lost:
    
        r2 = java.lang.System.currentTimeMillis() - r19.h;
        r4 = com.vungle.ads.internal.ConfigManager.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02b5, code lost:
    
        if (r4 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02b7, code lost:
    
        r4 = r4.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02b9, code lost:
    
        if (r4 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02bb, code lost:
    
        r4 = r4.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02bd, code lost:
    
        if (r4 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02bf, code lost:
    
        r7 = r4.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02c4, code lost:
    
        r7 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02cb, code lost:
    
        if (r2 <= r7) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02cd, code lost:
    
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02d0, code lost:
    
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02d2, code lost:
    
        if (r18 == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02d4, code lost:
    
        r19.h = 0;
        com.vungle.ads.internal.AnalyticsClient.a(com.vungle.ads.internal.AnalyticsClient.INSTANCE, new com.vungle.ads.internal.m2(com.vungle.ads.internal.protos.Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT), b(), 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e9, code lost:
    
        r19.h = 0;
        r2 = r19.a.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(r2, "adWidget.context");
        r0 = com.vungle.ads.internal.util.l.a(r13, r0, r2, b(), new com.vungle.ads.internal.presenter.f(r13, r19));
        r2 = r19.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0305, code lost:
    
        if (r2 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0307, code lost:
    
        r2.a("open", "adClick", r19.c.b());
        r2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0312, code lost:
    
        if (r0 == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0314, code lost:
    
        r0 = r19.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0316, code lost:
    
        if (r0 == null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0318, code lost:
    
        r0.a("open", "adLeftApplication", r19.c.b());
        r0 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0236, code lost:
    
        if (r20.equals("open") == false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x024b, code lost:
    
        if (r20.equals("openNonMraid") == false) goto L295;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str, C0645g1 c0645g1) throws Throwable {
        int iIntValue;
        Integer numM18046zyhKqkFVOX;
        Object objM17575EcrQTnpuWeUzy;
        boolean z2;
        String upperCase;
        List listA;
        Sdk.SDKError.Reason reason;
        N.m18278jtfZsNJMlC(str, "command");
        N.m18278jtfZsNJMlC(c0645g1, "arguments");
        String strA = null;
        Map map = null;
        switch (str.hashCode()) {
            case -1988620632:
                if (str.equals("detectBlackScreen")) {
                    String strA2 = com.vungle.ads.internal.util.r.a("samplingFactor", c0645g1);
                    if (strA2 == null || (numM18046zyhKqkFVOX = Lk.m18046zyhKqkFVOX(strA2)) == null) {
                        iIntValue = 100;
                    } else {
                        Integer num = numM18046zyhKqkFVOX.intValue() > 0 ? numM18046zyhKqkFVOX : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 100;
                        }
                    }
                    this.d.a(iIntValue);
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -1912374177:
                if (str.equals("successfulView")) {
                    a aVar = this.i;
                    if (aVar != null) {
                        aVar.a("successfulView", null, this.c.b());
                        Ho ho = Ho.f16996zyhKqkFVOX;
                    }
                    if (this.c.j()) {
                        ConfigManager.INSTANCE.getClass();
                        if (ConfigManager.o() && !this.l.getAndSet(true)) {
                            this.e.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.uB
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.vungle.ads.internal.presenter.r.e(this.f20104hKqkFVOX);
                                }
                            });
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z4 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -1422950858:
                if (str.equals("action")) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z5 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -735200587:
                if (str.equals("actionWithValue")) {
                    String strA3 = com.vungle.ads.internal.util.r.a("event", c0645g1);
                    String strA4 = com.vungle.ads.internal.util.r.a("value", c0645g1);
                    if (Mk.m18205EcrQTnpuWeUz("videoLength", strA3, true)) {
                        try {
                            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(strA4 != null ? Long.valueOf(Long.parseLong(strA4)) : null);
                        } catch (Throwable th) {
                            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                        }
                        Long l = (Long) (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy) ? null : objM17575EcrQTnpuWeUzy);
                        this.y = l != null ? l.longValue() : 0L;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z6 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -660787472:
                if (str.equals("consentAction")) {
                    String strA5 = com.vungle.ads.internal.util.r.a("event", c0645g1);
                    PrivacyConsent privacyConsent = PrivacyConsent.OPT_OUT;
                    String value = N.m18265EcrQTnpuWeUzy(strA5, privacyConsent.getValue()) ? privacyConsent.getValue() : PrivacyConsent.OPT_IN.getValue();
                    PrivacyManager.INSTANCE.getClass();
                    PrivacyManager.a(value, "vungle_modal", null);
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z7 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -649897046:
                if (str.equals("openAppStore")) {
                    com.vungle.ads.internal.model.i iVarC = this.b.c();
                    String strA6 = iVarC != null ? iVarC.a() : null;
                    String strA7 = com.vungle.ads.internal.util.r.a("url", c0645g1);
                    if (!com.vungle.ads.internal.util.n.a(strA7)) {
                        new InvalidCTAUrl("Invalid InlineInstall Url (" + strA7 + ')').setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                    }
                    this.h = System.currentTimeMillis();
                    Context context = this.a.getContext();
                    N.m18281oBRSAaY(context, "adWidget.context");
                    boolean zA = com.vungle.ads.internal.util.l.a(strA6, null, context, b(), new f(strA6, this));
                    if (zA) {
                        z2 = zA;
                    } else {
                        if (strA7 == null || strA7.length() == 0) {
                            a("url: " + strA7 + ", message: url is null/empty");
                        } else {
                            Uri uri = Uri.parse(strA7);
                            N.m18281oBRSAaY(uri, "parse(this)");
                            Intent intent = new Intent("android.intent.action.VIEW", uri);
                            intent.setPackage("com.android.vending");
                            if (!(this.a.getContext() instanceof Activity)) {
                                intent.addFlags(268435456);
                            }
                            if (intent.resolveActivity(this.a.getContext().getPackageManager()) == null) {
                                a("url: " + strA7 + ", message: play store not installed");
                            } else {
                                y yVar = this.t;
                                C0239Ib c0239IbA = yVar != null ? ((com.vungle.ads.internal.ui.k) yVar).a(intent) : new C0239Ib(Boolean.FALSE, null);
                                boolean zBooleanValue = ((Boolean) c0239IbA.m17687zyhKqkFVOX()).booleanValue();
                                String str2 = (String) c0239IbA.m17684EcrQTnpuWeUzy();
                                if (zBooleanValue) {
                                    String strA8 = com.iab.omid.library.vungle.d.a("url: ", strA7);
                                    m2 m2Var = new m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                                    m2Var.c = 1L;
                                    AnalyticsClient.INSTANCE.a(m2Var, b(), strA8);
                                    z2 = true;
                                } else {
                                    a("url: " + strA7 + ", message: " + str2);
                                }
                            }
                        }
                        z2 = false;
                    }
                    if (z2) {
                        a aVar2 = this.i;
                        if (aVar2 != null) {
                            aVar2.a("open", "adClick", this.c.b());
                            Ho ho2 = Ho.f16996zyhKqkFVOX;
                        }
                        a aVar3 = this.i;
                        if (aVar3 != null) {
                            aVar3.a("open", "adLeftApplication", this.c.b());
                            Ho ho3 = Ho.f16996zyhKqkFVOX;
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z8 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -568000867:
                if (str.equals("pingUrl")) {
                    String strA9 = com.vungle.ads.internal.util.r.a("requestType", c0645g1);
                    if (strA9 != null) {
                        upperCase = strA9.toUpperCase(Locale.ROOT);
                        N.m18281oBRSAaY(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    } else {
                        upperCase = null;
                    }
                    if (!AbstractC2183aYbLdHgw.m25144lCixm(AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB("GET", "POST"), upperCase)) {
                        new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, "Invalid request type: " + upperCase + ". Only 'GET' and 'POST' are supported").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                    } else {
                        String strA10 = com.vungle.ads.internal.util.r.a("url", c0645g1);
                        String strA11 = com.vungle.ads.internal.util.r.a("requestData", c0645g1);
                        boolean z9 = Boolean.parseBoolean(com.vungle.ads.internal.util.r.a("retry", c0645g1));
                        String strA12 = com.vungle.ads.internal.util.r.a("headers", c0645g1);
                        if (strA12 != null) {
                            try {
                                A0.zyhKqkFVOX zyhkqkfvox3 = A0.f16460RSAaYb;
                                Vh vhMo16915zyhKqkFVOX = zyhkqkfvox3.mo16915zyhKqkFVOX();
                                U1.zyhKqkFVOX zyhkqkfvox4 = U1.f17840ixm;
                                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(vhMo16915zyhKqkFVOX, AbstractC0399af.m19655DjtfZs(Map.class, zyhkqkfvox4.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(String.class)), zyhkqkfvox4.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(String.class))));
                                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                                map = (Map) zyhkqkfvox3.mo16914ixm(s1M18910EcrQTnpuWeUzy, strA12);
                            } catch (Exception unused) {
                                new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, com.iab.omid.library.vungle.d.a("Failed to decode header: ", strA12)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                                return true;
                            }
                        }
                        if (!com.vungle.ads.internal.util.z.a(strA10)) {
                            new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "URL is missing in params from a template for generic tpat").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                        } else if (strA10 != null) {
                            com.vungle.ads.internal.network.p pVarA = new com.vungle.ads.internal.network.p(strA10).a(map).a(strA11).a(z9).b("pingUrl").a(b());
                            if (N.m18265EcrQTnpuWeUzy(upperCase, "GET")) {
                                pVarA.b();
                            } else {
                                pVarA.c();
                            }
                            Ho ho4 = Ho.f16996zyhKqkFVOX;
                            c().a(pVarA.a(), false);
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z10 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -511324706:
                if (str.equals("openPrivacy")) {
                    AnalyticsClient.a(AnalyticsClient.INSTANCE, new m2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), b(), 4);
                    String strA13 = com.vungle.ads.internal.util.r.a("url", c0645g1);
                    if (!(strA13 == null || strA13.length() == 0) && com.vungle.ads.internal.util.n.a(strA13)) {
                        Context context2 = this.a.getContext();
                        N.m18281oBRSAaY(context2, "adWidget.context");
                        if (com.vungle.ads.internal.util.l.a(null, strA13, context2, b(), null)) {
                            a aVar4 = this.i;
                            if (aVar4 != null) {
                                aVar4.a("open", "adLeftApplication", this.c.b());
                                Ho ho5 = Ho.f16996zyhKqkFVOX;
                            }
                        } else {
                            new PrivacyUrlError(strA13).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                        }
                    } else {
                        if (strA13 == null) {
                            strA13 = "nonePrivacyUrl";
                        }
                        new PrivacyUrlError(strA13).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z11 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case -418575596:
                break;
            case -348095344:
                if (str.equals("useCustomPrivacy")) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z12 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 3417674:
                break;
            case 3566511:
                if (str.equals("tpat")) {
                    String strA14 = com.vungle.ads.internal.util.r.a("event", c0645g1);
                    if (strA14 != null && strA14.length() != 0) {
                        Sdk.SDKMetric.SDKMetricType sDKMetricType = (Sdk.SDKMetric.SDKMetricType) z.get(strA14);
                        if (sDKMetricType != null) {
                            AnalyticsClient.a(AnalyticsClient.INSTANCE, new m2(sDKMetricType), b(), 4);
                        }
                        if (N.m18265EcrQTnpuWeUzy(strA14, "checkpoint.0")) {
                            listA = this.b.b(strA14, ((com.vungle.ads.internal.platform.c) this.g).e(), String.valueOf(((com.vungle.ads.internal.platform.c) this.g).k()));
                        } else if (N.m18265EcrQTnpuWeUzy(strA14, "video.length")) {
                            listA = h0.a(this.b, strA14, String.valueOf(this.y), 4);
                        } else {
                            listA = h0.a(this.b, strA14, (String) null, 6);
                        }
                        if (listA != null) {
                            Iterator it = listA.iterator();
                            while (it.hasNext()) {
                                c().a(new com.vungle.ads.internal.network.p((String) it.next()).b(strA14).a(b()).a(), false);
                            }
                            Ho ho6 = Ho.f16996zyhKqkFVOX;
                        }
                        if (N.m18265EcrQTnpuWeUzy(strA14, "checkpoint.0") && !this.j) {
                            this.j = true;
                            a aVar5 = this.i;
                            if (aVar5 != null) {
                                aVar5.a("adViewed", null, this.c.b());
                                Ho ho7 = Ho.f16996zyhKqkFVOX;
                            }
                            Handler handler = com.vungle.ads.internal.util.y.a;
                            com.vungle.ads.internal.util.y.a(new i(this));
                        }
                    } else {
                        new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z13 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 94756344:
                if (str.equals("close")) {
                    a();
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z14 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 96784904:
                if (str.equals("error")) {
                    String strA15 = com.vungle.ads.internal.util.r.a("code", c0645g1);
                    boolean z15 = Boolean.parseBoolean(com.vungle.ads.internal.util.r.a("fatal", c0645g1));
                    String strA16 = com.vungle.ads.internal.util.r.a("errorMessage", c0645g1);
                    if (z15) {
                        reason = Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR;
                    } else {
                        reason = Sdk.SDKError.Reason.MRAID_ERROR;
                    }
                    String str3 = strA15 + " : " + strA16;
                    MraidTemplateError mraidTemplateError = new MraidTemplateError(reason, str3);
                    Handler handler2 = com.vungle.ads.internal.util.y.a;
                    com.vungle.ads.internal.util.y.a(new k(this, mraidTemplateError, z15, str3));
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z16 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 133423073:
                if (str.equals("setOrientationProperties")) {
                    String strA17 = com.vungle.ads.internal.util.r.a("forceOrientation", c0645g1);
                    if (strA17 != null && strA17.length() != 0) {
                        Locale locale = Locale.ENGLISH;
                        N.m18281oBRSAaY(locale, "ENGLISH");
                        String lowerCase = strA17.toLowerCase(locale);
                        N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        if (N.m18265EcrQTnpuWeUzy(lowerCase, "landscape")) {
                            this.a.setOrientation(6);
                        } else if (N.m18265EcrQTnpuWeUzy(lowerCase, "portrait")) {
                            this.a.setOrientation(7);
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z17 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 592314818:
                if (str.equals("updateSignals")) {
                    String strA18 = com.vungle.ads.internal.util.r.a("signals", c0645g1);
                    if (strA18 != null && strA18.length() != 0) {
                        ((com.vungle.ads.internal.signals.j) this.q.getValue()).b(strA18);
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z18 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 1496446614:
                if (str.equals("getAvailableDiskSpace")) {
                    try {
                        Context context3 = this.a.getContext();
                        File noBackupFilesDir = context3.getNoBackupFilesDir();
                        PathProvider pathProvider = (PathProvider) this.p.getValue();
                        String path = noBackupFilesDir.getPath();
                        N.m18281oBRSAaY(path, "dir.path");
                        pathProvider.getClass();
                        long jA = PathProvider.a(path);
                        N.m18281oBRSAaY(context3, "context");
                        long jA2 = com.vungle.ads.internal.util.z.a(context3);
                        Handler handler3 = com.vungle.ads.internal.util.y.a;
                        com.vungle.ads.internal.util.y.a(new l(this, jA, jA2));
                    } catch (Exception e) {
                        boolean z19 = com.vungle.ads.internal.util.u.a;
                        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to get available disk space: ");
                        sbA.append(e.getMessage());
                        com.vungle.ads.internal.util.t.b("MRAIDPresenter", sbA.toString());
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z110 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            case 1614272768:
                if (str.equals("useCustomClose")) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z111 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
            default:
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z112 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + str);
                break;
        }
        return true;
        return true;
    }

    public final void a(boolean z2, String str) {
        N.m18278jtfZsNJMlC(str, "errorDesc");
        if (z2) {
            WebViewError webViewError = new WebViewError(str);
            webViewError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(webViewError, this.c.a);
            }
            a();
        }
    }

    public final void a(VungleError vungleError, boolean z2, String str) {
        boolean z3 = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("handleWebViewException: ");
        sbA.append(vungleError.getLocalizedMessage());
        sbA.append(", fatal: ");
        sbA.append(z2);
        sbA.append(", errorMsg: ");
        sbA.append(str);
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", sbA.toString());
        vungleError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
        if (z2) {
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(vungleError, this.c.a);
            }
            a();
        }
    }
}
