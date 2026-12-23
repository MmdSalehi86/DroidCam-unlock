package com.inmobi.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.AbstractC2619aa;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2783gj;
import com.inmobi.media.AbstractC3061rd;
import com.inmobi.media.AbstractC3109t9;
import com.inmobi.media.Bj;
import com.inmobi.media.C2626ah;
import com.inmobi.media.C2832ih;
import com.inmobi.media.C3011pe;
import com.inmobi.media.C3036qd;
import com.inmobi.media.C3239y9;
import com.inmobi.media.Cd;
import com.inmobi.media.Ge;
import com.inmobi.media.InterfaceC3213x9;
import com.inmobi.media.Nc;
import com.inmobi.media.Xb;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\f\u0018\u0000 K2\u00020\u0001:\u0002LKB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b&\u0010!J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b*\u0010!J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u001d\u0010;\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000204¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u000201¢\u0006\u0004\b@\u00103J#\u0010C\u001a\u00020\n2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010A¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bI\u0010GJ\r\u0010J\u001a\u00020\n¢\u0006\u0004\bJ\u0010\u0018¨\u0006M"}, d2 = {"Lcom/inmobi/ads/InMobiNative;", "", "Landroid/content/Context;", "context", "", "placementId", "Lcom/inmobi/ads/listeners/NativeAdEventListener;", "listener", "<init>", "(Landroid/content/Context;JLcom/inmobi/ads/listeners/NativeAdEventListener;)V", "Lcom/dev47apps/obsdroidcam/Ho;", "setListener", "(Lcom/inmobi/ads/listeners/NativeAdEventListener;)V", "Lcom/inmobi/ads/listeners/VideoEventListener;", "setVideoEventListener", "(Lcom/inmobi/ads/listeners/VideoEventListener;)V", "Lcom/inmobi/ads/InMobiNative$LockScreenListener;", "lockScreenListener", "showOnLockScreen", "(Lcom/inmobi/ads/InMobiNative$LockScreenListener;)V", "", "response", "load", "([B)V", "()V", "Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData;", "inMobiNativeViewData", "registerViewForTracking", "(Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData;)V", "unTrackViews", "takeAction", "", "getAdTitle", "()Ljava/lang/String;", "getAdDescription", "Lcom/inmobi/media/ads/nativeAd/InMobiNativeImage;", "getAdIcon", "()Lcom/inmobi/media/ads/nativeAd/InMobiNativeImage;", "getCtaText", "", "getAdRating", "()F", "getAdvertiserName", "Lcom/inmobi/media/ads/nativeAd/MediaView;", "getMediaView", "()Lcom/inmobi/media/ads/nativeAd/MediaView;", "Landroid/view/View;", "getAdChoiceIcon", "()Landroid/view/View;", "", "isVideo", "()Z", "", "minBidToWin", "notifyWin", "(D)V", "", "lossReason", "auctionPrice", "notifyLoss", "(ID)V", "Lorg/json/JSONObject;", "getAdContent", "()Lorg/json/JSONObject;", "isReady", "", "extras", "setExtras", "(Ljava/util/Map;)V", "keywords", "setKeywords", "(Ljava/lang/String;)V", "contentUrl", "setContentUrl", "destroy", "Companion", "LockScreenListener", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiNative {
    public static final String APP_INSTALLS = "AppInstalls";
    public static final String LIKES = "Likes";
    public final C3036qd a;
    public static final String b = "InMobiNative";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobi/ads/InMobiNative$LockScreenListener;", "", "Lcom/inmobi/ads/InMobiNative;", "nativeAd", "Lcom/dev47apps/obsdroidcam/Ho;", "onActionRequired", "(Lcom/inmobi/ads/InMobiNative;)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface LockScreenListener {
        void onActionRequired(InMobiNative nativeAd);
    }

    public InMobiNative(Context context, long j, NativeAdEventListener nativeAdEventListener) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(nativeAdEventListener, "listener");
        C3036qd c3036qd = new C3036qd(this, context, j);
        this.a = c3036qd;
        if (AbstractC2757fj.d()) {
            N.m18278jtfZsNJMlC(nativeAdEventListener, "adEventListener");
            c3036qd.b.a = nativeAdEventListener;
        } else {
            String str = b;
            N.m18281oBRSAaY(str, "TAG");
            throw new SdkNotInitializedException(str);
        }
    }

    public final void destroy() {
        C3036qd c3036qd = this.a;
        c3036qd.getClass();
        try {
            c3036qd.e = null;
            C2832ih c2832ih = c3036qd.b;
            c2832ih.a = null;
            c2832ih.b = null;
            c2832ih.c = null;
            c3036qd.c.c.clear();
            c3036qd.d.b.j();
        } catch (Exception e) {
            String str = AbstractC3061rd.a;
            N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            Xb.a((byte) 1, str, "Failed to destroy ad; SDK encountered an unexpected error");
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final View getAdChoiceIcon() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.j;
        }
        return null;
    }

    public final JSONObject getAdContent() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.e;
        }
        return null;
    }

    public final String getAdDescription() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.b;
        }
        return null;
    }

    public final InMobiNativeImage getAdIcon() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.c;
        }
        return null;
    }

    public final float getAdRating() {
        Float f;
        C3011pe c3011pe = this.a.e;
        if (c3011pe == null || (f = c3011pe.g) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public final String getAdTitle() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.a;
        }
        return null;
    }

    public final String getAdvertiserName() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.f;
        }
        return null;
    }

    public final String getCtaText() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.d;
        }
        return null;
    }

    public final MediaView getMediaView() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.i;
        }
        return null;
    }

    public final boolean isReady() {
        return this.a.e != null;
    }

    public final boolean isVideo() {
        C3011pe c3011pe = this.a.e;
        if (c3011pe != null) {
            return c3011pe.h;
        }
        return false;
    }

    public final void load(byte[] response) {
        C3036qd c3036qd = this.a;
        C2626ah c2626ah = c3036qd.a;
        N.m18278jtfZsNJMlC("AB", "<set-?>");
        c2626ah.h = "AB";
        c3036qd.d.b.a(response);
    }

    public final void notifyLoss(int lossReason, double auctionPrice) {
        String strA = this.a.d.b.a(lossReason, auctionPrice);
        if (strA.length() > 0) {
            Xb.a((byte) 1, "InMobiNative", strA);
        }
    }

    public final void notifyWin(double minBidToWin) {
        String strA = this.a.d.b.a(minBidToWin);
        if (strA.length() > 0) {
            Xb.a((byte) 1, "InMobiNative", strA);
        }
    }

    public final void registerViewForTracking(InMobiNativeViewData inMobiNativeViewData) {
        N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        C3036qd c3036qd = this.a;
        c3036qd.getClass();
        N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        c3036qd.d.a(inMobiNativeViewData);
    }

    public final void setContentUrl(String contentUrl) {
        this.a.a.f = contentUrl;
    }

    public final void setExtras(Map<String, String> extras) {
        C3036qd c3036qd = this.a;
        if (extras != null) {
            c3036qd.getClass();
            String str = extras.get("tp");
            if (!TextUtils.isEmpty(str)) {
                AbstractC2783gj.b = str;
            }
            String str2 = extras.get("tp-v");
            if (!TextUtils.isEmpty(str2)) {
                AbstractC2783gj.a = str2;
            }
        }
        c3036qd.a.d = extras;
    }

    public final void setKeywords(String keywords) {
        this.a.a.c = keywords;
    }

    public final void setListener(NativeAdEventListener listener) {
        N.m18278jtfZsNJMlC(listener, "listener");
        C3036qd c3036qd = this.a;
        c3036qd.getClass();
        N.m18278jtfZsNJMlC(listener, "adEventListener");
        c3036qd.b.a = listener;
    }

    public final void setVideoEventListener(VideoEventListener listener) {
        N.m18278jtfZsNJMlC(listener, "listener");
        C3036qd c3036qd = this.a;
        c3036qd.getClass();
        N.m18278jtfZsNJMlC(listener, "videoEventListener");
        c3036qd.b.b = listener;
    }

    public final void showOnLockScreen(LockScreenListener lockScreenListener) {
        N.m18278jtfZsNJMlC(lockScreenListener, "lockScreenListener");
        C3036qd c3036qd = this.a;
        c3036qd.getClass();
        N.m18278jtfZsNJMlC(lockScreenListener, "lockScreenListener");
        c3036qd.a.g = true;
        c3036qd.b.c = lockScreenListener;
    }

    public final void takeAction() {
        Nc nc = this.a.d.b;
        Bj bj = nc.c;
        Cd cd = bj instanceof Cd ? (Cd) bj : null;
        if (cd != null) {
            InterfaceC3213x9 interfaceC3213x9L = cd.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("AUM-NativeLoadedState", "takeAction - delegating to ad unit");
            }
            cd.h.a();
        }
        Bj bj2 = nc.c;
        Ge ge = bj2 instanceof Ge ? (Ge) bj2 : null;
        if (ge != null) {
            InterfaceC3213x9 interfaceC3213x9L2 = ge.l();
            if (interfaceC3213x9L2 != null) {
                ((C3239y9) interfaceC3213x9L2).a("AUM-NativeRenderedState", "takeAction - delegating to ad unit");
            }
            ge.f.a();
        }
    }

    public final void unTrackViews() {
        this.a.d.b.d();
    }

    public final void load() {
        C3036qd c3036qd = this.a;
        C2626ah c2626ah = c3036qd.a;
        N.m18278jtfZsNJMlC("NonAB", "<set-?>");
        c2626ah.h = "NonAB";
        c3036qd.d.b.c();
    }
}
