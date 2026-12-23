package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import androidx.media3.database.KFkI.NSeizlmZ;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class n4 extends h4 {
    static final /* synthetic */ boolean p = true;
    private final r7 h;
    private final AtomicBoolean i;
    private MediaEvents j;
    private final VastProperties k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;

    public n4(r7 r7Var) {
        super(r7Var);
        this.i = new AtomicBoolean();
        this.l = new AtomicBoolean();
        this.m = new AtomicBoolean();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.h = r7Var;
        float fM1 = r7Var.m1();
        if (r7Var.m1() == -1) {
            this.k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.k = VastProperties.createVastPropertiesForSkippableMedia(fM1, true, Position.STANDALONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.j.bufferStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.j.complete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.g.loaded(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.j.midpoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.j.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.j.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.j.skipped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public void A() {
        b("track resumed", new Runnable() { // from class: com.dev47apps.obsdroidcam.dA
            @Override // java.lang.Runnable
            public final void run() {
                this.f18805hKqkFVOX.s();
            }
        });
    }

    public void B() {
        b("track skipped", new Runnable() { // from class: com.dev47apps.obsdroidcam.Yz
            @Override // java.lang.Runnable
            public final void run() {
                this.f18285hKqkFVOX.t();
            }
        });
    }

    public void C() {
        if (this.o.compareAndSet(false, true)) {
            b("track third quartile", new Runnable() { // from class: com.dev47apps.obsdroidcam.Xz
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18184hKqkFVOX.u();
                }
            });
        }
    }

    @Override // com.applovin.impl.h4
    public AdSessionContext a(WebView webView) {
        if (!p && this.h.e1() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (s7 s7Var : this.h.e1().b()) {
            List<y7> listC = s7Var.c();
            if (listC.isEmpty()) {
                d8.a(s7Var.b(), w7.FAILED_TO_LOAD_RESOURCE, this.b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (y7 y7Var : listC) {
                    if ("omid".equalsIgnoreCase(y7Var.b())) {
                        arrayList2.add(y7Var);
                    }
                }
                if (arrayList2.isEmpty()) {
                    d8.a(s7Var.b(), w7.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.b);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        try {
                            arrayList3.add(new URL(((y7) obj).c()));
                        } catch (Throwable th) {
                            if (com.applovin.impl.sdk.p.a()) {
                                this.c.a(this.d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        d8.a(s7Var.b(), w7.FAILED_TO_LOAD_RESOURCE, this.b);
                    } else {
                        String strE = s7Var.e();
                        String strD = s7Var.d();
                        if (!StringUtils.isValidString(strE) || StringUtils.isValidString(strD)) {
                            int size2 = arrayList3.size();
                            while (i < size2) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                URL url = (URL) obj2;
                                arrayList.add(StringUtils.isValidString(strE) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(strD, url, strE) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            d8.a(s7Var.b(), w7.FAILED_TO_LOAD_RESOURCE, this.b);
                        }
                    }
                }
            }
        }
        String strA = this.b.g0().a();
        if (TextUtils.isEmpty(strA)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.b.g0().b(), strA, arrayList, this.h.getOpenMeasurementContentUrl(), this.h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!com.applovin.impl.sdk.p.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session context", th2);
            return null;
        }
    }

    public void b(final float f, final boolean z) {
        if (this.l.compareAndSet(false, true)) {
            b("track started", new Runnable() { // from class: com.dev47apps.obsdroidcam.hA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19109hKqkFVOX.a(f, z);
                }
            });
        }
    }

    @Override // com.applovin.impl.h4
    public void h() {
        b("track loaded", new Runnable() { // from class: com.dev47apps.obsdroidcam.cA
            @Override // java.lang.Runnable
            public final void run() {
                this.f18515hKqkFVOX.p();
            }
        });
    }

    public void i() {
        if (this.i.compareAndSet(true, false)) {
            b("buffer finished", new Runnable() { // from class: com.dev47apps.obsdroidcam.fA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18996hKqkFVOX.k();
                }
            });
        }
    }

    public void j() {
        if (this.i.compareAndSet(false, true)) {
            b("buffer started", new Runnable() { // from class: com.dev47apps.obsdroidcam.bA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18460hKqkFVOX.l();
                }
            });
        }
    }

    public void w() {
        b("track completed", new Runnable() { // from class: com.dev47apps.obsdroidcam.Zz
            @Override // java.lang.Runnable
            public final void run() {
                this.f18343hKqkFVOX.n();
            }
        });
    }

    public void x() {
        if (this.m.compareAndSet(false, true)) {
            b("track first quartile", new Runnable() { // from class: com.dev47apps.obsdroidcam.aA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18411hKqkFVOX.o();
                }
            });
        }
    }

    public void y() {
        if (this.n.compareAndSet(false, true)) {
            b("track midpoint", new Runnable() { // from class: com.dev47apps.obsdroidcam.Wz
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18129hKqkFVOX.q();
                }
            });
        }
    }

    public void z() {
        b("track paused", new Runnable() { // from class: com.dev47apps.obsdroidcam.gA
            @Override // java.lang.Runnable
            public final void run() {
                this.f19042hKqkFVOX.r();
            }
        });
    }

    public void v() {
        b(NSeizlmZ.cEtIjYBYGdiLy, new Runnable() { // from class: com.dev47apps.obsdroidcam.eA
            @Override // java.lang.Runnable
            public final void run() {
                this.f18903hKqkFVOX.m();
            }
        });
    }

    public void b(final boolean z) {
        b("track volume changed", new Runnable() { // from class: com.dev47apps.obsdroidcam.Vz
            @Override // java.lang.Runnable
            public final void run() {
                this.f18072hKqkFVOX.a(z);
            }
        });
    }

    @Override // com.applovin.impl.h4
    public AdSessionConfiguration a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (!com.applovin.impl.sdk.p.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session configuration", th);
            return null;
        }
    }

    @Override // com.applovin.impl.h4
    public void a(AdSession adSession) {
        try {
            this.j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.d, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, boolean z) {
        this.j.start(f, z ? 0.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) {
        this.j.volumeChange(z ? 0.0f : 1.0f);
    }
}
