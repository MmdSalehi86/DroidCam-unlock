package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Uc extends PublisherCallbacks {
    public final C2832ih a;
    public final C3010pd b;
    public final WeakReference c;

    public Uc(InMobiNative inMobiNative, C2832ih c2832ih, C3010pd c3010pd) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2832ih, "publisherListenersModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3010pd, "nativeFlowManagerNotifier");
        this.a = c2832ih;
        this.b = c3010pd;
        this.c = new WeakReference(inMobiNative);
    }

    public static final com.dev47apps.obsdroidcam.Ho b(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFullScreenDismissed(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho c(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFullScreenDisplayed(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho d(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onUserWillLeaveApplication(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho e(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = uc.a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoCompleted(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho f(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = uc.a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoPaused(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho g(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = uc.a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoResumed(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho h(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = uc.a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoStarted(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        InMobiNative inMobiNative = (InMobiNative) this.c.get();
        if (inMobiNative == null) {
            Xb.a((byte) 1, "NativeCallbacks", "Lost reference to InMobiNative! callback cannot be given");
        } else {
            interfaceC1907DjtfZs.invoke(inMobiNative);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final byte getType() {
        return (byte) 0;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdClicked(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.to
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(this.f20084hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdDismissed() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.so
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.b(this.f20016hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdDisplayed(AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.lo
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.c(this.f19490hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        onAdLoadFailed(inMobiAdRequestStatus);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdFetchSuccessful(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ho
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(this.f19144hKqkFVOX, adMetaInfo, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdImpression(final Fk fk) {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.no
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(this.f19632hKqkFVOX, fk, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdLoadFailed(final InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.oo
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(this.f19761hKqkFVOX, inMobiAdRequestStatus, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAudioStateChanged(final boolean z) {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.po
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(z, this, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onUserLeftApplication() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ko
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.d(this.f19359hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoCompleted() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.jo
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.e(this.f19305hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoPaused() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.mo
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.f(this.f19551hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoResumed() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.qo
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.g(this.f19918hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoStarted() {
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ro
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.h(this.f19960hKqkFVOX, (InMobiNative) obj);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Uc uc, AdMetaInfo adMetaInfo, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        Nc nc = uc.b.a.d.b;
        nc.getClass();
        Bj bj = nc.c;
        W6 w6 = bj instanceof W6 ? (W6) bj : null;
        if (w6 != null) {
            InterfaceC3213x9 interfaceC3213x9L = w6.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("AUM-FetchedState", "Inflate Called");
            }
            C2906ld c2906ld = (C2906ld) w6;
            InterfaceC3213x9 interfaceC3213x9L2 = c2906ld.l();
            if (interfaceC3213x9L2 != null) {
                ((C3239y9) interfaceC3213x9L2).a("AUM-NativeFetchedState", "transitionToLoadingState Called - starting ad inflation");
            }
            c2906ld.j.a(new Pd(c2906ld.f, c2906ld.g, c2906ld.h, c2906ld.i, c2906ld.j), c2906ld);
        }
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFetchSuccessful(inMobiNative, adMetaInfo);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(final C3011pe c3011pe, final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3011pe, "pubData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.io
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Uc.a(this.f19246hKqkFVOX, c3011pe, adMetaInfo, (InMobiNative) obj);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Uc uc, C3011pe c3011pe, AdMetaInfo adMetaInfo, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        C3010pd c3010pd = uc.b;
        c3010pd.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3011pe, "pubData");
        c3010pd.a.e = c3011pe;
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdLoadSucceeded(inMobiNative, adMetaInfo);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Uc uc, InMobiAdRequestStatus inMobiAdRequestStatus, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdLoadFailed(inMobiNative, inMobiAdRequestStatus);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdClicked(inMobiNative);
        }
        InMobiNative.LockScreenListener lockScreenListener = uc.a.c;
        if (lockScreenListener != null) {
            lockScreenListener.onActionRequired(inMobiNative);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(boolean z, Uc uc, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = uc.a.b;
        if (videoEventListener != null) {
            videoEventListener.onAudioStateChanged(inMobiNative, z);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Uc uc, Fk fk, InMobiNative inMobiNative) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = uc.a.a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdImpression(inMobiNative);
        }
        if (fk != null) {
            fk.c();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
