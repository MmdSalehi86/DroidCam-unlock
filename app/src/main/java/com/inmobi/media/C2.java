package com.inmobi.media;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;

/* JADX INFO: loaded from: classes3.dex */
public abstract class C2 extends AbstractC2739f1 {
    public static final /* synthetic */ int h = 0;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC3213x9 interfaceC3213x9) {
        super(interfaceC2206gwGPDjtfZsNJM, interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.g = C2.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC2739f1
    public final void a(boolean z) {
        if (this.e == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
            return;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            ((C3239y9) interfaceC3213x9).a(str, "nonSkippableVideoAdLoaded - isAutoPlay: " + z);
        }
        try {
            X4.a(this.a, new C3258z2(this, VastProperties.createVastPropertiesForNonSkippableMedia(z, Position.STANDALONE), null));
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
            e.getStackTrace();
        }
    }

    public final void b(AbstractC3045qm abstractC3045qm) {
        MediaEvents mediaEvents;
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            ((C3239y9) interfaceC3213x9).a(str, "fireAdVideoEvent - received video event: " + abstractC3045qm);
        }
        if (abstractC3045qm instanceof C3019pm) {
            AdSession adSession = this.c;
            if (adSession != null) {
                adSession.error(ErrorType.VIDEO, NucPvexsjct.lGuoACCCKd);
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof C2968nn) {
            MediaEvents mediaEvents2 = this.d;
            if (mediaEvents2 != null) {
                mediaEvents2.pause();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof Gn) {
            MediaEvents mediaEvents3 = this.d;
            if (mediaEvents3 != null) {
                mediaEvents3.resume();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof Wm) {
            MediaEvents mediaEvents4 = this.d;
            if (mediaEvents4 != null) {
                mediaEvents4.firstQuartile();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof Hn) {
            MediaEvents mediaEvents5 = this.d;
            if (mediaEvents5 != null) {
                mediaEvents5.midpoint();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof Qn) {
            MediaEvents mediaEvents6 = this.d;
            if (mediaEvents6 != null) {
                mediaEvents6.thirdQuartile();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof C2993om) {
            MediaEvents mediaEvents7 = this.d;
            if (mediaEvents7 != null) {
                mediaEvents7.complete();
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof Jn) {
            MediaEvents mediaEvents8 = this.d;
            if (mediaEvents8 != null) {
                mediaEvents8.start(((Jn) abstractC3045qm).a, 0.0f);
                return;
            }
            return;
        }
        if (abstractC3045qm instanceof W1) {
            MediaEvents mediaEvents9 = this.d;
            if (mediaEvents9 != null) {
                mediaEvents9.volumeChange(((W1) abstractC3045qm).b);
                return;
            }
            return;
        }
        if (!(abstractC3045qm instanceof In) || (mediaEvents = this.d) == null) {
            return;
        }
        mediaEvents.skipped();
    }

    public final void a(float f, boolean z) {
        if (this.e == null) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                String str = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
                ((C3239y9) interfaceC3213x9).a(str, "Failed to register videoAdLoaded. adEvent is null");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            String str2 = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "tag");
            ((C3239y9) interfaceC3213x10).a(str2, "skippableVideoAdLoaded - skipOffset: " + f + ", isAutoPlay: " + z);
        }
        try {
            X4.a(this.a, new A2(this, VastProperties.createVastPropertiesForSkippableMedia(f, z, Position.STANDALONE), null));
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
            e.getStackTrace();
        }
    }

    @Override // com.inmobi.media.AbstractC2739f1, com.inmobi.media.InterfaceC2863jm
    public final void a(AbstractC3045qm abstractC3045qm) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "videoEvent");
        if (abstractC3045qm instanceof C3201wn) {
            return;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            ((C3239y9) interfaceC3213x9).a(str, QoFXof.oIvBgk + abstractC3045qm);
        }
        if (this.d == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
        } else {
            X4.a(this.a, new B2(this, abstractC3045qm, null));
        }
    }
}
