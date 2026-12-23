package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;

/* JADX INFO: renamed from: com.inmobi.media.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3191wd {
    public final C3217xd a;
    public long b;
    public String c;
    public String d;
    public final C2801hb e;

    public C3191wd(C3217xd c3217xd) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3217xd, "landingPageModel");
        this.a = c3217xd;
        C3139ud c3139ud = new C3139ud(this);
        C3165vd c3165vd = new C3165vd(this);
        this.e = new C2801hb(c3217xd.a, new C2827ib(false, c3217xd.d.i, c3217xd.b.a.b.getCctEnabled(), 16), c3139ud, c3165vd, c3217xd.d, c3217xd.g, 128);
    }

    public final void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.b = jElapsedRealtime;
        InterfaceC3213x9 interfaceC3213x9 = this.a.g;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "handleLandingPageUrl: viewTouchTimestamp=" + jElapsedRealtime + ", lastClickedAssetUrl=" + this.c);
        }
        String str = this.c;
        if (str != null) {
            a(str, this.d);
        }
    }

    public final void b(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.a.g;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "handleNativeAssetClickUrl: url=" + str + ", fallbackUrl=" + str2);
        }
        this.c = str;
        this.d = str2;
        C3217xd c3217xd = this.a;
        if (c3217xd.b.a.a.g) {
            InterfaceC3213x9 interfaceC3213x10 = c3217xd.g;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("PublisherViewClickHandler", "Lock screen ad clicked, firing callback only");
            }
            ((AbstractC2789h) this.a.f).a(com.dev47apps.obsdroidcam.V4.m19188oBRSAaY());
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = c3217xd.g;
        if (interfaceC3213x11 != null) {
            ((C3239y9) interfaceC3213x11).a("PublisherViewClickHandler", "Firing onAdClicked callback and handling landing page URL");
        }
        ((AbstractC2789h) this.a.f).a(com.dev47apps.obsdroidcam.V4.m19188oBRSAaY());
        a();
    }

    public final void a(String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.a.g;
        String str3 = NIUmUeJA.IVF;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a(str3, "handleLandingPageUrl: processing url=" + str + ", isNetworkUrl=" + URLUtil.isNetworkUrl(str));
        }
        C2775gb c2775gbA = C2801hb.a(this.e, "nativeOpen", (String) null, str, (C2904lb) null, 24);
        InterfaceC3213x9 interfaceC3213x10 = this.a.g;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a(str3, "processOpenRequest result: " + c2775gbA.a);
        }
        if (c2775gbA.a == 1) {
            InterfaceC3213x9 interfaceC3213x11 = this.a.g;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a(str3, "Redirection resolved successfully");
                return;
            }
            return;
        }
        if (str2 != null) {
            InterfaceC3213x9 interfaceC3213x12 = this.a.g;
            if (interfaceC3213x12 != null) {
                ((C3239y9) interfaceC3213x12).a(str3, "Primary URL failed, trying fallback URL: " + str2);
            }
            a(str2, null);
            return;
        }
        InterfaceC3213x9 interfaceC3213x13 = this.a.g;
        if (interfaceC3213x13 != null) {
            ((C3239y9) interfaceC3213x13).b(str3, "Landing Page Handling Failed - no fallback URL available");
        }
    }

    public final void b() {
        C3217xd c3217xd = this.a;
        InterfaceC3213x9 interfaceC3213x9 = c3217xd.g;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "takeAction called, isLockScreen=" + c3217xd.b.a.a.g);
        }
        if (this.a.b.a.a.g) {
            a();
        }
    }

    public final void a(Intent intent) {
        C3217xd c3217xd = this.a;
        InterfaceC3213x9 interfaceC3213x9 = c3217xd.g;
        if (interfaceC3213x9 != null) {
            G g = c3217xd.b;
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "openEmbeddedBrowser: creativeId=" + g.e + ", placementId=" + g.a.a.a);
        }
        intent.putExtra("creativeId", this.a.b.e);
        intent.putExtra("impressionId", this.a.b.m.b);
        intent.putExtra("placementId", this.a.b.a.a.a);
        intent.putExtra("supportLockScreen", this.a.c);
        Context context = AbstractC2757fj.a;
        Context context2 = this.a.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context2, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        if (!(context2 instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context2.startActivity(intent);
        InterfaceC3213x9 interfaceC3213x10 = this.a.g;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("PublisherViewClickHandler", "Embedded browser activity started");
        }
    }
}
