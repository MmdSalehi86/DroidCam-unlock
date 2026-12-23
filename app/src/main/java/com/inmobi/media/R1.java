package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class R1 extends C2714e2 {
    public final X1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(Context context, C3178w0 c3178w0, C2611a2 c2611a2) {
        super(context, c3178w0, c2611a2);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "placement");
        this.K = new X1();
    }

    @Override // com.inmobi.media.C2714e2
    public final boolean W() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.c("m1", "canProceedToLoad");
        }
        F();
        if (1 == this.b || 2 == this.b) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            Xb.a((byte) 1, "m1", "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.b("m1", "ad load in progress. ignore load");
            }
            b((short) 53);
            return false;
        }
        if (7 == this.b) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 15);
            Xb.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.l.a);
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y11.b("m1", "Ad is active. ignore load");
            }
            return false;
        }
        if (this.b == 4) {
            if (!A()) {
                C3239y9 c3239y12 = this.i;
                if (c3239y12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y12.c("m1", "signalCanShowForStateReady");
                }
                C3239y9 c3239y13 = this.i;
                if (c3239y13 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y13.a("m1", "An ad is ready with the ad unit. Signaling ad load success ...");
                }
                AbstractC2791h1 abstractC2791h1N = n();
                if (abstractC2791h1N == null) {
                    Xb.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    C3239y9 c3239y14 = this.i;
                    if (c3239y14 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                        c3239y14.b("m1", "listener is null. load show callback missed");
                    }
                } else {
                    C3239y9 c3239y15 = this.i;
                    if (c3239y15 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                        c3239y15.a("m1", "callback - onLoadSuccess");
                    }
                    d(abstractC2791h1N);
                }
                return false;
            }
            C3239y9 c3239y16 = this.i;
            if (c3239y16 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y16.b("m1", "ad is expired, clearing");
            }
            d();
        }
        E();
        return true;
    }

    @Override // com.inmobi.media.C2714e2, com.inmobi.media.AbstractC3274zi
    public final void a(Z1 z1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(z1);
        }
        X1 x1 = this.K;
        x1.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        if (!x1.a && z1 == Z1.e) {
            x1.a = true;
            C2696d9 c2696d9 = C2696d9.c;
            c2696d9.a = System.currentTimeMillis();
            c2696d9.b++;
        }
    }

    public final void d0() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.d("m1", "AdUnit " + this + " state - CREATED");
        }
        c((byte) 0);
        f((short) 2153);
    }

    public final void f(short s) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.c("m1", "onShowFailure");
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N == null) {
            Xb.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.b("m1", "listener is null. show fail callback missed. ");
            }
        } else {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y11.b("m1", "callback - onAdShowFailed");
            }
            abstractC2791h1N.b();
        }
        if (s != 0) {
            C3239y9 c3239y12 = this.i;
            if (c3239y12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y12.b("m1", "show failed - " + ((int) s));
            }
            d(s);
        }
    }

    @Override // com.inmobi.media.C2714e2, com.inmobi.media.AbstractC2920m1, com.inmobi.media.AbstractC3274zi
    public final void i(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        AbstractC2791h1 abstractC2791h1N;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.c("m1", "onRenderViewVisible");
        }
        if (this.b == 4 && (abstractC2791h1N = n()) != null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.a("m1", "callback - onAdDisplayed");
            }
            a(abstractC2791h1N);
        }
        super.i(gestureDetectorOnGestureListenerC3222xi);
    }

    @Override // com.inmobi.media.C2714e2, com.inmobi.media.AbstractC2920m1
    public final String m() {
        return "audio";
    }

    @Override // com.inmobi.media.C2714e2, com.inmobi.media.AbstractC3274zi
    public final void a(boolean z) {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "audio_pref_file");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_mute_count", "key");
        int i = qaA.a.getInt("user_mute_count", 0);
        qaA.a("user_mute_count", z ? Math.max(0, i - 1) : i + 1, false);
    }
}
