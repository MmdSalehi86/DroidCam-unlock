package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.AbstractC2619aa;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2783gj;
import com.inmobi.media.AbstractC2920m1;
import com.inmobi.media.AbstractC3109t9;
import com.inmobi.media.AbstractC3110ta;
import com.inmobi.media.C2626ah;
import com.inmobi.media.C2991ok;
import com.inmobi.media.C3135u9;
import com.inmobi.media.C3136ua;
import com.inmobi.media.C3162va;
import com.inmobi.media.C3188wa;
import com.inmobi.media.C3214xa;
import com.inmobi.media.R5;
import com.inmobi.media.Xb;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 F2\u00020\u0001:\u0002GHB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\n2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0010J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\u0012J\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\n2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020(¢\u0006\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R \u0010E\u001a\u00020?8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bD\u0010\u0012\u001a\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/inmobi/ads/InMobiInterstitial;", "", "Landroid/content/Context;", "context", "", "placementId", "Lcom/inmobi/ads/listeners/InterstitialAdEventListener;", "listener", "<init>", "(Landroid/content/Context;JLcom/inmobi/ads/listeners/InterstitialAdEventListener;)V", "Lcom/dev47apps/obsdroidcam/Ho;", "setListener", "(Lcom/inmobi/ads/listeners/InterstitialAdEventListener;)V", "", "keywords", "setKeywords", "(Ljava/lang/String;)V", "getSignals", "()V", "", "response", "load", "([B)V", "loadAdUnit", "show", "(Landroid/content/Context;)V", "", "isReady", "()Z", "", "extras", "setExtras", "(Ljava/util/Map;)V", "contentUrl", "setContentUrl", "Lcom/inmobi/ads/WatermarkData;", "watermarkData", "setWatermarkData", "(Lcom/inmobi/ads/WatermarkData;)V", "disableHardwareAcceleration", "", "minBidToWin", "notifyWin", "(D)V", "", "lossReason", "auctionPrice", "notifyLoss", "(ID)V", "Lcom/inmobi/media/ta;", "mPubListener", "Lcom/inmobi/media/ta;", "getMPubListener$media_release", "()Lcom/inmobi/media/ta;", "setMPubListener$media_release", "(Lcom/inmobi/media/ta;)V", "Lcom/inmobi/media/xa;", "mAdManager", "Lcom/inmobi/media/xa;", "getMAdManager$media_release", "()Lcom/inmobi/media/xa;", "setMAdManager$media_release", "(Lcom/inmobi/media/xa;)V", "Lcom/inmobi/ads/PreloadManager;", "f", "Lcom/inmobi/ads/PreloadManager;", "getPreloadManager", "()Lcom/inmobi/ads/PreloadManager;", "getPreloadManager$annotations", "preloadManager", "Companion", "a", "com/inmobi/media/u9", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiInterstitial {
    public static final C3135u9 Companion = new C3135u9();
    public final Context a;
    public boolean b;
    public final WeakReference c;
    public final C2626ah d;
    public final a e;
    public final e f;
    public C3214xa mAdManager;
    public AbstractC3110ta mPubListener;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/inmobi/ads/InMobiInterstitial$a;", "Lcom/inmobi/media/wa;", "Lcom/inmobi/ads/InMobiInterstitial;", "interstitial", "<init>", "(Lcom/inmobi/ads/InMobiInterstitial;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "Lcom/dev47apps/obsdroidcam/Ho;", "onAdFetchSuccessful", "(Lcom/inmobi/ads/AdMetaInfo;)V", "Lcom/inmobi/ads/InMobiAdRequestStatus;", "status", "onAdFetchFailed", "(Lcom/inmobi/ads/InMobiAdRequestStatus;)V", "", "getType", "()B", "type", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends C3188wa {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiInterstitial inMobiInterstitial) {
            super(inMobiInterstitial);
            N.m18278jtfZsNJMlC(inMobiInterstitial, "interstitial");
        }

        @Override // com.inmobi.media.C3188wa, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        @Override // com.inmobi.media.C3188wa, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            AbstractC3110ta mPubListener$media_release;
            N.m18278jtfZsNJMlC(status, "status");
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial == null || (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) == null) {
                return;
            }
            mPubListener$media_release.a(inMobiInterstitial, status);
        }

        @Override // com.inmobi.media.C3188wa, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) throws JSONException {
            N.m18278jtfZsNJMlC(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial != null) {
                try {
                    inMobiInterstitial.getMAdManager$media_release().i();
                } catch (IllegalStateException e) {
                    String strAccess$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
                    N.m18281oBRSAaY(strAccess$getTAG$cp, "access$getTAG$cp(...)");
                    Xb.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
                    inMobiInterstitial.getMPubListener$media_release().a(inMobiInterstitial, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    public InMobiInterstitial(Context context, long j, InterstitialAdEventListener interstitialAdEventListener) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(interstitialAdEventListener, "listener");
        C2626ah c2626ah = new C2626ah();
        this.d = c2626ah;
        this.e = new a(this);
        this.f = new e(this);
        if (!AbstractC2757fj.d()) {
            N.m18281oBRSAaY("InMobiInterstitial", "TAG");
            throw new SdkNotInitializedException("InMobiInterstitial");
        }
        this.a = context.getApplicationContext();
        c2626ah.a = j;
        this.c = new WeakReference(context);
        setMPubListener$media_release(new C3136ua(interstitialAdEventListener));
        setMAdManager$media_release(new C3214xa());
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiInterstitial";
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final void a(Activity activity) {
        try {
            if (this.b) {
                getMAdManager$media_release().a(activity);
            } else {
                N.m18281oBRSAaY("InMobiInterstitial", "TAG");
                Xb.a((byte) 1, "InMobiInterstitial", "load() must be called before trying to show the ad");
            }
        } catch (Exception e) {
            N.m18281oBRSAaY("InMobiInterstitial", "TAG");
            Xb.a((byte) 1, "InMobiInterstitial", "Unable to show ad; SDK encountered an unexpected error");
            N.m18281oBRSAaY("InMobiInterstitial", "TAG");
            e.getMessage();
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final void disableHardwareAcceleration() {
        this.d.e = true;
    }

    public final C3214xa getMAdManager$media_release() {
        C3214xa c3214xa = this.mAdManager;
        if (c3214xa != null) {
            return c3214xa;
        }
        N.m18280zyhKqkFVOX("mAdManager");
        return null;
    }

    public final AbstractC3110ta getMPubListener$media_release() {
        AbstractC3110ta abstractC3110ta = this.mPubListener;
        if (abstractC3110ta != null) {
            return abstractC3110ta;
        }
        N.m18280zyhKqkFVOX("mPubListener");
        return null;
    }

    public final PreloadManager getPreloadManager() {
        return this.f;
    }

    public final void getSignals() {
        C2626ah c2626ah = this.d;
        c2626ah.getClass();
        N.m18278jtfZsNJMlC("AB", "<set-?>");
        c2626ah.h = "AB";
        C3214xa mAdManager$media_release = getMAdManager$media_release();
        C2626ah c2626ah2 = this.d;
        Context context = this.a;
        if (context == null) {
            N.m18280zyhKqkFVOX("mContext");
            context = null;
        }
        mAdManager$media_release.a(c2626ah2, context, false, "getToken");
        getMAdManager$media_release().a(this.e);
    }

    public final boolean isReady() {
        C3162va c3162va;
        C2991ok c2991ok;
        C3214xa mAdManager$media_release = getMAdManager$media_release();
        C3162va c3162va2 = mAdManager$media_release.h;
        boolean z = c3162va2 != null && 2 == mAdManager$media_release.a && c3162va2.b == 4;
        if (!z && (((c3162va = getMAdManager$media_release().h) == null || (c2991ok = c3162va.H) == null || !c2991ok.b) && c3162va != null)) {
            c3162va.b0();
        }
        return z;
    }

    public final void load(byte[] response) {
        this.b = true;
        C2626ah c2626ah = this.d;
        N.m18278jtfZsNJMlC("AB", "<set-?>");
        c2626ah.h = "AB";
        C3214xa mAdManager$media_release = getMAdManager$media_release();
        C2626ah c2626ah2 = this.d;
        Context context = this.a;
        if (context == null) {
            N.m18280zyhKqkFVOX("mContext");
            context = null;
        }
        mAdManager$media_release.a(c2626ah2, context, true, "intHtml");
        if (Build.VERSION.SDK_INT >= 29) {
            R5.c((Context) this.c.get());
        }
        getMAdManager$media_release().a(response, this.e);
    }

    public final void loadAdUnit() {
        getMAdManager$media_release().b(this.e);
    }

    public final void notifyWin(double minBidToWin) {
        String strA = "win notification failed to trigger";
        if (this.mAdManager == null) {
            Xb.a((byte) 1, "InMobi", "win notification failed to trigger");
            return;
        }
        C3214xa mAdManager$media_release = getMAdManager$media_release();
        if (mAdManager$media_release.f() != null) {
            AbstractC2920m1 abstractC2920m1F = mAdManager$media_release.f();
            strA = abstractC2920m1F != null ? abstractC2920m1F.a(minBidToWin) : null;
        }
        if (strA != null) {
            Xb.a((byte) 1, "InMobi", strA);
        }
    }

    public final void setContentUrl(String contentUrl) {
        N.m18278jtfZsNJMlC(contentUrl, "contentUrl");
        this.d.f = contentUrl;
    }

    public final void setExtras(Map<String, String> extras) {
        if (extras != null) {
            String str = extras.get("tp");
            if (!TextUtils.isEmpty(str)) {
                AbstractC2783gj.b = str;
            }
            String str2 = extras.get("tp-v");
            if (!TextUtils.isEmpty(str2)) {
                AbstractC2783gj.a = str2;
            }
        }
        this.d.d = extras;
    }

    public final void setKeywords(String keywords) {
        this.d.c = keywords;
    }

    public final void setListener(InterstitialAdEventListener listener) {
        N.m18278jtfZsNJMlC(listener, "listener");
        setMPubListener$media_release(new C3136ua(listener));
    }

    public final void setMAdManager$media_release(C3214xa c3214xa) {
        N.m18278jtfZsNJMlC(c3214xa, "<set-?>");
        this.mAdManager = c3214xa;
    }

    public final void setMPubListener$media_release(AbstractC3110ta abstractC3110ta) {
        N.m18278jtfZsNJMlC(abstractC3110ta, "<set-?>");
        this.mPubListener = abstractC3110ta;
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        getMAdManager$media_release().a(watermarkData);
    }

    public final void show(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        if (context instanceof Activity) {
            a((Activity) context);
            return;
        }
        N.m18281oBRSAaY("InMobiInterstitial", "TAG");
        Xb.a((byte) 1, "InMobiInterstitial", "Activity context is required to show interstitial ad as expected");
        a(null);
    }

    public final void notifyLoss(int lossReason, double auctionPrice) {
        C3214xa c3214xa = this.mAdManager;
        String strA = SqRlGGiSd.dRvif;
        if (c3214xa == null) {
            Xb.a((byte) 1, "InMobi", strA);
            return;
        }
        C3214xa mAdManager$media_release = getMAdManager$media_release();
        if (mAdManager$media_release.f() != null) {
            AbstractC2920m1 abstractC2920m1F = mAdManager$media_release.f();
            strA = abstractC2920m1F != null ? abstractC2920m1F.a(lossReason, auctionPrice) : null;
        }
        if (strA != null) {
            Xb.a((byte) 1, "InMobi", strA);
        }
    }

    public final void show() {
        a(null);
    }

    public final void load() {
        try {
            this.b = true;
            C2626ah c2626ah = this.d;
            N.m18278jtfZsNJMlC("NonAB", "<set-?>");
            c2626ah.h = "NonAB";
            C3214xa mAdManager$media_release = getMAdManager$media_release();
            C2626ah c2626ah2 = this.d;
            Context context = this.a;
            if (context == null) {
                N.m18280zyhKqkFVOX("mContext");
                context = null;
            }
            mAdManager$media_release.a(c2626ah2, context, true, "intHtml");
            if (Build.VERSION.SDK_INT >= 29) {
                R5.c((Context) this.c.get());
            }
            loadAdUnit();
        } catch (Exception e) {
            N.m18281oBRSAaY("InMobiInterstitial", "TAG");
            Xb.a((byte) 1, "InMobiInterstitial", "Unable to load ad; SDK encountered an unexpected error");
            N.m18281oBRSAaY("InMobiInterstitial", "TAG");
            e.getMessage();
            getMAdManager$media_release().a((short) 2000);
            getMAdManager$media_release().a(getMAdManager$media_release().h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }
}
