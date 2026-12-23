package com.inmobi.media;

import android.os.SystemClock;
import androidx.browser.customtabs.CustomTabsClient;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.squareup.picasso.Picasso;

/* JADX INFO: renamed from: com.inmobi.media.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2769g5 extends AbstractC2712e0 implements Bj {
    public final C2998p1 h;
    public final Uc i;
    public final Nc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2769g5(C2998p1 c2998p1, Uc uc, Nc nc) {
        super(c2998p1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.h = c2998p1;
        this.i = uc;
        this.j = nc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
    }

    public final boolean b() {
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(Picasso.class).mo17399RSAaYb();
            try {
                AbstractC0399af.m19654EcrQTnpuWeUzy(CustomTabsClient.class).mo17399RSAaYb();
                return false;
            } catch (NoClassDefFoundError unused) {
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
                return true;
            }
        } catch (Exception unused2) {
            return false;
        }
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    public final void a(byte[] bArr) {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-CreatedState", "load called: " + (bArr != null ? new String(bArr, EcrQTnpu.f22756EcrQTnpuWeUzy) : null));
        }
        C2661c0 c2661c0 = this.f;
        c2661c0.getClass();
        c2661c0.a = SystemClock.elapsedRealtime();
        C2919m0 c2919m0 = this.g;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2738f0(c2919m0, null), 3, null);
        if (b()) {
            C3239y9 c3239y10 = this.e;
            if (c3239y10 != null) {
                c3239y10.b("AUM-CreatedState", "Missing Dependencies");
                return;
            }
            return;
        }
        C2998p1 c2998p1 = this.h;
        Nc nc = this.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        C2982ob c2982ob = new C2982ob(c2998p1, nc);
        C2777gd c2777gd = (C2777gd) this;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2982ob, "adUnitTimeout");
        C3239y9 c3239y11 = c2777gd.e;
        if (c3239y11 != null) {
            c3239y11.a("AUM-NativeCreatedState", "transitionToLoadResponseState");
        }
        c2777gd.m.a(new Ad(bArr, c2777gd.k, c2982ob, c2777gd.l, c2777gd.m), c2777gd);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.b("AUM-CreatedState", "transitionToLoadDroppedState 2007");
        }
        this.j.a(new C3034qb((short) 2007, inMobiAdRequestStatus, this.h, this.i, this.j), this);
    }
}
