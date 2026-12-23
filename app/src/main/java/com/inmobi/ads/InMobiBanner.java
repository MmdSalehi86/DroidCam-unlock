package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.V4;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.AbstractC2663c2;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2783gj;
import com.inmobi.media.AbstractC2920m1;
import com.inmobi.media.AbstractC2965nk;
import com.inmobi.media.AbstractC3179w1;
import com.inmobi.media.C2626ah;
import com.inmobi.media.C2689d2;
import com.inmobi.media.C2714e2;
import com.inmobi.media.C2721e9;
import com.inmobi.media.C2766g2;
import com.inmobi.media.C2818i2;
import com.inmobi.media.C3127u1;
import com.inmobi.media.C3153v1;
import com.inmobi.media.C3172vk;
import com.inmobi.media.C3239y9;
import com.inmobi.media.E1;
import com.inmobi.media.EnumC3276zk;
import com.inmobi.media.HandlerC2792h2;
import com.inmobi.media.N3;
import com.inmobi.media.Pf;
import com.inmobi.media.Qa;
import com.inmobi.media.Qf;
import com.inmobi.media.R5;
import com.inmobi.media.T5;
import com.inmobi.media.ViewTreeObserverOnGlobalLayoutListenerC2747f9;
import com.inmobi.media.Xb;
import com.inmobi.media.Z1;
import com.inmobi.media.ads.network.common.model.Ad;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0089\u00012\u00020\u0001:\u0005\u008a\u0001\u008b\u0001\\B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0014J#\u0010\u0018\u001a\u00020\u000b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u000b¢\u0006\u0004\b/\u0010\rJ\u000f\u00100\u001a\u00020\u000bH\u0014¢\u0006\u0004\b0\u0010\rJ\u000f\u00101\u001a\u00020\u000bH\u0014¢\u0006\u0004\b1\u0010\rJ\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J#\u00108\u001a\u00020\u000b2\b\b\u0001\u00106\u001a\u00020'2\b\b\u0001\u00107\u001a\u00020'H\u0007¢\u0006\u0004\b8\u00109J#\u0010;\u001a\u00020\u000b2\b\b\u0001\u00106\u001a\u00020'2\b\b\u0001\u00107\u001a\u00020'H\u0000¢\u0006\u0004\b:\u00109J\u000f\u0010<\u001a\u00020\u000bH\u0007¢\u0006\u0004\b<\u0010\rJ\u001f\u0010@\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020'H\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020#H\u0016¢\u0006\u0004\bC\u0010&J\u000f\u0010E\u001a\u00020\u000bH\u0000¢\u0006\u0004\bD\u0010\rJ\u000f\u0010G\u001a\u00020\u000bH\u0001¢\u0006\u0004\bF\u0010\rJ\r\u0010H\u001a\u00020\u000b¢\u0006\u0004\bH\u0010\rJ\r\u0010I\u001a\u00020\u000b¢\u0006\u0004\bI\u0010\rJ\r\u0010J\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ\u0015\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020'2\u0006\u0010U\u001a\u00020P¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020#¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000bH\u0007¢\u0006\u0004\bZ\u0010\rR$\u0010b\u001a\u0004\u0018\u00010[8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010h\u001a\u0004\u0018\u00010L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010OR\"\u0010p\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010x\u001a\u0004\u0018\u00010q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001a\u0010~\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R&\u0010\u0085\u0001\u001a\u00020\u007f8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u0012\u0005\b\u0084\u0001\u0010\r\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0088\u0001\u001a\u00020\u00168BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/inmobi/ads/InMobiBanner;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "placementId", "(Landroid/content/Context;J)V", "Lcom/dev47apps/obsdroidcam/Ho;", "getSignals", "()V", "", "response", "load", "([B)V", "refreshBanner$media_release", "refreshBanner", "(Landroid/content/Context;)V", "", "", "extras", "setExtras", "(Ljava/util/Map;)V", "keywords", "setKeywords", "(Ljava/lang/String;)V", "contentUrl", "setContentUrl", "Lcom/inmobi/ads/listeners/BannerAdEventListener;", "listener", "setListener", "(Lcom/inmobi/ads/listeners/BannerAdEventListener;)V", "", "enabled", "setEnableAutoRefresh", "(Z)V", "", "refreshInterval", "setRefreshInterval", "(I)V", "Lcom/inmobi/ads/InMobiBanner$AnimationType;", "animationType", "setAnimationType", "(Lcom/inmobi/ads/InMobiBanner$AnimationType;)V", "disableHardwareAcceleration", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/inmobi/ads/WatermarkData;", "watermarkData", "setWatermarkData", "(Lcom/inmobi/ads/WatermarkData;)V", "widthInDp", "heightInDp", "setBannerSize", "(II)V", "updateLayoutParamsForResolvedSize$media_release", "updateLayoutParamsForResolvedSize", "setupBannerSizeObserver", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "hasWindowFocus", "onWindowFocusChanged", "scheduleRefresh$media_release", "scheduleRefresh", "swapAdUnitsAndDisplayAd$media_release", "swapAdUnitsAndDisplayAd", "resume", "pause", "getPlacementId", "()J", "Lcom/inmobi/ads/banner/AudioListener;", "audioListener", "setAudioListener", "(Lcom/inmobi/ads/banner/AudioListener;)V", "", "minBidToWin", "notifyWin", "(D)V", "lossReason", "auctionPrice", "notifyLoss", "(ID)V", "isAudioAd", "()Z", "destroy", "Lcom/inmobi/media/c2;", "a", "Lcom/inmobi/media/c2;", "getMPubListener$media_release", "()Lcom/inmobi/media/c2;", "setMPubListener$media_release", "(Lcom/inmobi/media/c2;)V", "mPubListener", "b", "Lcom/inmobi/ads/banner/AudioListener;", "getMAudioListener$media_release", "()Lcom/inmobi/ads/banner/AudioListener;", "setMAudioListener$media_release", "mAudioListener", "Lcom/inmobi/media/Z1;", "c", "Lcom/inmobi/media/Z1;", "getAudioStatusInternal$media_release", "()Lcom/inmobi/media/Z1;", "setAudioStatusInternal$media_release", "(Lcom/inmobi/media/Z1;)V", "audioStatusInternal", "Lcom/inmobi/media/i2;", "d", "Lcom/inmobi/media/i2;", "getMAdManager$media_release", "()Lcom/inmobi/media/i2;", "setMAdManager$media_release", "(Lcom/inmobi/media/i2;)V", "mAdManager", "Lcom/inmobi/media/ah;", "n", "Lcom/inmobi/media/ah;", "getMPubSettings$media_release", "()Lcom/inmobi/media/ah;", "mPubSettings", "Lcom/inmobi/ads/PreloadManager;", "o", "Lcom/inmobi/ads/PreloadManager;", "getPreloadManager", "()Lcom/inmobi/ads/PreloadManager;", "getPreloadManager$annotations", "preloadManager", "getFrameSizeString", "()Ljava/lang/String;", "frameSizeString", "Companion", "AnimationType", "com/inmobi/media/e9", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiBanner extends RelativeLayout {
    public static final C2721e9 Companion = new C2721e9();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AbstractC2663c2 mPubListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AudioListener mAudioListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Z1 audioStatusInternal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C2818i2 mAdManager;
    public final a e;
    public int f;
    public boolean g;
    public final HandlerC2792h2 h;
    public int i;
    public int j;
    public AnimationType k;
    public long l;
    public WeakReference m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final C2626ah mPubSettings;
    public final d o;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/inmobi/ads/InMobiBanner$AnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "ANIMATION_OFF", "ROTATE_HORIZONTAL_AXIS", "ANIMATION_ALPHA", "ROTATE_VERTICAL_AXIS", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AnimationType {
        ANIMATION_OFF,
        ROTATE_HORIZONTAL_AXIS,
        ANIMATION_ALPHA,
        ROTATE_VERTICAL_AXIS;

        private static final /* synthetic */ RSAaYbLdHgwGPDjtf $ENTRIES = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(values());

        public static RSAaYbLdHgwGPDjtf getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/inmobi/ads/InMobiBanner$a;", "Lcom/inmobi/media/g2;", "Lcom/inmobi/ads/InMobiBanner;", "banner", "<init>", "(Lcom/inmobi/ads/InMobiBanner;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "Lcom/dev47apps/obsdroidcam/Ho;", "onAdFetchSuccessful", "(Lcom/inmobi/ads/AdMetaInfo;)V", "Lcom/inmobi/ads/InMobiAdRequestStatus;", "status", "onAdFetchFailed", "(Lcom/inmobi/ads/InMobiAdRequestStatus;)V", "", "getType", "()B", "type", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends C2766g2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiBanner inMobiBanner) {
            super(inMobiBanner);
            N.m18278jtfZsNJMlC(inMobiBanner, "banner");
        }

        @Override // com.inmobi.media.C2766g2, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        @Override // com.inmobi.media.C2766g2, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            N.m18278jtfZsNJMlC(status, "status");
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner == null) {
                return;
            }
            AbstractC2663c2 mPubListener = inMobiBanner.getMPubListener();
            if (mPubListener != null) {
                mPubListener.a(inMobiBanner, status);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }

        @Override // com.inmobi.media.C2766g2, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) {
            N.m18278jtfZsNJMlC(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner != null) {
                try {
                    C2818i2 mAdManager = inMobiBanner.getMAdManager();
                    if (mAdManager != null) {
                        mAdManager.a(inMobiBanner);
                    }
                    C2818i2 mAdManager2 = inMobiBanner.getMAdManager();
                    if (mAdManager2 != null) {
                        mAdManager2.o();
                    }
                } catch (IllegalStateException e) {
                    String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
                    N.m18281oBRSAaY(strAccess$getTAG$cp, "access$getTAG$cp(...)");
                    Xb.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
                    AbstractC2663c2 mPubListener = inMobiBanner.getMPubListener();
                    if (mPubListener != null) {
                        mPubListener.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(attributeSet, "attributeSet");
        this.audioStatusInternal = Z1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        C2626ah c2626ah = new C2626ah();
        this.mPubSettings = c2626ah;
        this.o = new d(this);
        if (!AbstractC2757fj.d()) {
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            throw new SdkNotInitializedException("InMobiBanner");
        }
        if (context instanceof Activity) {
            this.m = new WeakReference(context);
        }
        this.mAdManager = new C2818i2();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
        String attributeValue2 = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "refreshInterval");
        if (attributeValue != null) {
            long jA = a(attributeValue);
            if (jA == Long.MIN_VALUE) {
                throw new InvalidPlacementIdException();
            }
            c2626ah.a = jA;
        }
        Context context2 = getContext();
        N.m18281oBRSAaY(context2, "getContext(...)");
        a(this, context2);
        C2818i2 c2818i2 = this.mAdManager;
        this.f = c2818i2 != null ? c2818i2.k() : 0;
        this.h = new HandlerC2792h2(this);
        if (attributeValue2 != null) {
            try {
                int length = attributeValue2.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = N.m18279qkFVOXoBRSAaY(attributeValue2.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                setRefreshInterval(Integer.parseInt(attributeValue2.subSequence(i, length + 1).toString()));
            } catch (NumberFormatException unused) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                Xb.a((byte) 1, "InMobiBanner", "Refresh interval value supplied in XML layout is not valid. Falling back to default value.");
            }
        }
    }

    public static final Ho a(InMobiBanner inMobiBanner, byte[] bArr) {
        C3239y9 c3239y9;
        C2818i2 c2818i2 = inMobiBanner.mAdManager;
        if (c2818i2 != null && (c3239y9 = c2818i2.f) != null) {
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.c("InMobiBanner", "load with response");
        }
        C2818i2 c2818i3 = inMobiBanner.mAdManager;
        if (c2818i3 != null) {
            c2818i3.a(bArr, inMobiBanner.e);
        }
        return Ho.f16996zyhKqkFVOX;
    }

    public static final void access$captureStandardBannerSize(InMobiBanner inMobiBanner, int i, int i2) {
        inMobiBanner.getClass();
        if (i <= 0 || i2 <= 0) {
            return;
        }
        inMobiBanner.i = i;
        inMobiBanner.j = i2;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    private final String getFrameSizeString() {
        return this.i + "x" + this.j;
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final boolean b() {
        C3239y9 c3239y9;
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 == null || (c3239y9 = c2818i2.f) == null) {
            return true;
        }
        N.m18281oBRSAaY("InMobiBanner", "TAG");
        c3239y9.c("InMobiBanner", "checkStateAndLogError");
        return true;
    }

    public final boolean c() {
        return this.i > 0 && this.j > 0;
    }

    public final void d() {
        String str;
        C2626ah c2626ah = this.mPubSettings;
        C3127u1 c3127u1A = AbstractC3179w1.a(c2626ah.h, c2626ah.d);
        C2626ah c2626ah2 = this.mPubSettings;
        c2626ah2.d = c3127u1A.a;
        C3153v1 c3153v1 = c3127u1A.b;
        if (c3153v1 != null) {
            str = c3153v1.a + "x" + c3153v1.b;
        } else {
            str = null;
        }
        c2626ah2.b = str;
        C3153v1 c3153v2 = c3127u1A.b;
        if (c3153v2 != null) {
            updateLayoutParamsForResolvedSize$media_release(c3153v2.a, c3153v2.b);
        }
    }

    public final void destroy() {
        a();
        removeAllViews();
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null) {
            c2818i2.j();
        }
        this.mPubListener = null;
    }

    public final void disableHardwareAcceleration() {
        this.mPubSettings.e = true;
    }

    public final void f() {
        if (getLayoutParams() == null || c()) {
            return;
        }
        int iB = N3.b(getLayoutParams().width / R5.b());
        int iB2 = N3.b(getLayoutParams().height / R5.b());
        if (iB <= 0 || iB2 <= 0) {
            return;
        }
        this.i = iB;
        this.j = iB2;
    }

    /* JADX INFO: renamed from: getAudioStatusInternal$media_release, reason: from getter */
    public final Z1 getAudioStatusInternal() {
        return this.audioStatusInternal;
    }

    /* JADX INFO: renamed from: getMAdManager$media_release, reason: from getter */
    public final C2818i2 getMAdManager() {
        return this.mAdManager;
    }

    /* JADX INFO: renamed from: getMAudioListener$media_release, reason: from getter */
    public final AudioListener getMAudioListener() {
        return this.mAudioListener;
    }

    /* JADX INFO: renamed from: getMPubListener$media_release, reason: from getter */
    public final AbstractC2663c2 getMPubListener() {
        return this.mPubListener;
    }

    /* JADX INFO: renamed from: getMPubSettings$media_release, reason: from getter */
    public final C2626ah getMPubSettings() {
        return this.mPubSettings;
    }

    public final long getPlacementId() {
        return this.mPubSettings.a;
    }

    public final PreloadManager getPreloadManager() {
        return this.o;
    }

    public final void getSignals() {
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null) {
            c2818i2.a(this.e);
        }
    }

    public final boolean isAudioAd() {
        C2714e2 c2714e2;
        Ad adB;
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 == null || (c2714e2 = c2818i2.m) == null || (adB = c2714e2.b(0)) == null) {
            return false;
        }
        MetaInfo metaInfo = adB.getMetaInfo();
        return N.m18265EcrQTnpuWeUzy(metaInfo != null ? metaInfo.getCreativeType() : null, "audio");
    }

    public final void load(final byte[] response) {
        b();
        C2626ah c2626ah = this.mPubSettings;
        c2626ah.getClass();
        N.m18278jtfZsNJMlC("AB", "<set-?>");
        c2626ah.h = "AB";
        f();
        d();
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 == null || c2818i2.k == null || c2818i2.l == null || c2818i2.a == 0) {
            Context context = getContext();
            N.m18281oBRSAaY(context, "getContext(...)");
            a(this, context);
        }
        C2818i2 c2818i3 = this.mAdManager;
        if (c2818i3 != null) {
            c2818i3.g();
        }
        a("load(byte[])", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᎰQⳖøⱐTኵn㝦Ìᕋp㛦uプWᙔõᩌe㻑U㹂È
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return InMobiBanner.a(this.f20795hKqkFVOX, response);
            }
        });
    }

    public final void notifyWin(double minBidToWin) {
        String strA = "win notification failed to trigger";
        if (this.mAdManager == null) {
            Xb.a((byte) 1, "InMobi", "win notification failed to trigger");
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null) {
            if (c2818i2.f() != null) {
                AbstractC2920m1 abstractC2920m1F = c2818i2.f();
                strA = abstractC2920m1F != null ? abstractC2920m1F.a(minBidToWin) : null;
            }
            if (strA == null || strA.length() <= 0) {
                return;
            }
            Xb.a((byte) 1, "InMobi", strA);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        C3239y9 c3239y9;
        N.m18278jtfZsNJMlC(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, visibility);
            if (visibility == 0) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 == null || (c3239y9 = c2818i2.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        C3239y9 c3239y9;
        try {
            super.onWindowFocusChanged(hasWindowFocus);
            if (hasWindowFocus) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 == null || (c3239y9 = c2818i2.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e);
        }
    }

    public final void pause() {
        C3239y9 c3239y9;
        C2818i2 c2818i2;
        try {
            if (this.m != null || (c2818i2 = this.mAdManager) == null) {
                return;
            }
            c2818i2.m();
        } catch (Exception e) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 == null || (c3239y9 = c2818i3.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e);
        }
    }

    public final void refreshBanner$media_release() {
        a((PublisherCallbacks) this.e, "NonAB", true);
    }

    public final void resume() {
        C3239y9 c3239y9;
        C2818i2 c2818i2;
        try {
            if (this.m != null || (c2818i2 = this.mAdManager) == null) {
                return;
            }
            c2818i2.p();
        } catch (Exception e) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 == null || (c3239y9 = c2818i3.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e);
        }
    }

    public final void scheduleRefresh$media_release() {
        HandlerC2792h2 handlerC2792h2;
        if (isShown() && hasWindowFocus()) {
            HandlerC2792h2 handlerC2792h3 = this.h;
            if (handlerC2792h3 != null) {
                handlerC2792h3.removeMessages(1);
            }
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 == null || !c2818i2.i() || !this.g || (handlerC2792h2 = this.h) == null) {
                return;
            }
            handlerC2792h2.sendEmptyMessageDelayed(1, this.f * 1000);
        }
    }

    public final void setAnimationType(AnimationType animationType) {
        N.m18278jtfZsNJMlC(animationType, "animationType");
        this.k = animationType;
    }

    public final void setAudioListener(AudioListener audioListener) {
        AudioStatus audioStatus;
        N.m18278jtfZsNJMlC(audioListener, "audioListener");
        this.mAudioListener = audioListener;
        Z1 z1 = this.audioStatusInternal;
        if (z1 == Z1.d || audioListener == null) {
            return;
        }
        Z1.b.getClass();
        N.m18278jtfZsNJMlC(z1, "item");
        int iOrdinal = z1.ordinal();
        if (iOrdinal != 1) {
            audioStatus = iOrdinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED;
        } else {
            audioStatus = AudioStatus.PLAYING;
        }
        audioListener.onAudioStatusChanged(this, audioStatus);
    }

    public final void setAudioStatusInternal$media_release(Z1 z1) {
        N.m18278jtfZsNJMlC(z1, "<set-?>");
        this.audioStatusInternal = z1;
    }

    public final void setBannerSize(int widthInDp, int heightInDp) {
        if (widthInDp > 0 && heightInDp > 0) {
            this.i = widthInDp;
            this.j = heightInDp;
        }
        gwGPDjtfZ gwgpdjtfz = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ḻU㡯È㚍ÉᯋÚㄙz㯘û㩈y㠾ÅἏÃⴡÄㇷïᄞÝᏔhᔲôᡒK㢭ÏⱫÂᴒqᅵÍⵄk㫚F㲣V㑳ç㓲OᒵÕჸØᓃXᖎÞᓗö㬉Òヸä㮏o㼒B
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return InMobiBanner.e();
            }
        };
        String str = E1.c;
        N.m18278jtfZsNJMlC("BannerSetBannerSizeUsed", "eventKey");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "action");
        Pf pfA = Qf.a;
        if (pfA == null) {
            pfA = Qf.a(str);
        }
        if (pfA.b.contains("BannerSetBannerSizeUsed")) {
            return;
        }
        gwgpdjtfz.invoke();
        pfA.b.add("BannerSetBannerSizeUsed");
        Qf.a = pfA;
        Qa qaA = Qf.a();
        if (qaA != null) {
            String str2 = pfA.a;
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qaA.a("app_version", str2, false);
        }
        Qa qaA2 = Qf.a();
        if (qaA2 != null) {
            qaA2.b(pfA.b);
        }
    }

    public final void setContentUrl(String contentUrl) {
        N.m18278jtfZsNJMlC(contentUrl, "contentUrl");
        this.mPubSettings.f = contentUrl;
    }

    public final void setEnableAutoRefresh(boolean enabled) {
        C3239y9 c3239y9;
        try {
            if (this.g == enabled) {
                return;
            }
            this.g = enabled;
            if (enabled) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 == null || (c3239y9 = c2818i2.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e);
        }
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
        this.mPubSettings.d = extras;
    }

    public final void setKeywords(String keywords) {
        this.mPubSettings.c = keywords;
    }

    public final void setListener(BannerAdEventListener listener) {
        N.m18278jtfZsNJMlC(listener, "listener");
        this.mPubListener = new C2689d2(listener);
    }

    public final void setMAdManager$media_release(C2818i2 c2818i2) {
        this.mAdManager = c2818i2;
    }

    public final void setMAudioListener$media_release(AudioListener audioListener) {
        this.mAudioListener = audioListener;
    }

    public final void setMPubListener$media_release(AbstractC2663c2 abstractC2663c2) {
        this.mPubListener = abstractC2663c2;
    }

    public final void setRefreshInterval(int refreshInterval) {
        C3239y9 c3239y9;
        try {
            C2626ah c2626ah = this.mPubSettings;
            c2626ah.getClass();
            N.m18278jtfZsNJMlC("NonAB", "<set-?>");
            c2626ah.h = "NonAB";
            Context context = getContext();
            N.m18281oBRSAaY(context, "getContext(...)");
            a(this, context);
            C2818i2 c2818i2 = this.mAdManager;
            this.f = c2818i2 != null ? c2818i2.a(refreshInterval, this.f) : 0;
        } catch (Exception e) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 == null || (c3239y9 = c2818i3.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e);
        }
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null) {
            c2818i2.a(watermarkData);
        }
    }

    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2747f9(this));
    }

    public final void swapAdUnitsAndDisplayAd$media_release() {
        C3239y9 c3239y9;
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null) {
            c2818i2.s();
        }
        try {
            Animation animationA = b.a(this.k, getWidth(), getHeight());
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 != null) {
                c2818i3.b(this);
            }
            if (animationA != null) {
                startAnimation(animationA);
            }
        } catch (Exception e) {
            C2818i2 c2818i4 = this.mAdManager;
            if (c2818i4 == null || (c3239y9 = c2818i4.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e);
        }
    }

    public final void updateLayoutParamsForResolvedSize$media_release(int widthInDp, int heightInDp) {
        int iB = (int) (R5.b() * widthInDp);
        int iB2 = (int) (R5.b() * heightInDp);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iB;
            layoutParams.height = iB2;
        } else {
            layoutParams = new RelativeLayout.LayoutParams(iB, iB2);
        }
        setLayoutParams(layoutParams);
        requestLayout();
    }

    public static final Ho e() {
        String str = E1.c;
        if (str == null) {
            str = "";
        }
        Map mapM19178lCixm = V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", str));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b(TmKfQlOa.GjiabVy, mapM19178lCixm, EnumC3276zk.SDK);
        return Ho.f16996zyhKqkFVOX;
    }

    public final void notifyLoss(int lossReason, double auctionPrice) {
        C2818i2 c2818i2 = this.mAdManager;
        String strA = "loss notification failed to trigger";
        String str = NSeizlmZ.MZD;
        if (c2818i2 == null) {
            Xb.a((byte) 1, str, "loss notification failed to trigger");
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        C2818i2 c2818i3 = this.mAdManager;
        if (c2818i3 != null) {
            if (c2818i3.f() != null) {
                AbstractC2920m1 abstractC2920m1F = c2818i3.f();
                strA = abstractC2920m1F != null ? abstractC2920m1F.a(lossReason, auctionPrice) : null;
            }
            if (strA == null || strA.length() <= 0) {
                return;
            }
            Xb.a((byte) 1, str, strA);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C3239y9 c3239y9;
        try {
            super.onAttachedToWindow();
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 != null) {
                c2818i2.n();
            }
            f();
            if (!c()) {
                setupBannerSizeObserver();
            }
            scheduleRefresh$media_release();
            if (Build.VERSION.SDK_INT >= 29) {
                T5 t5 = R5.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                N.m18281oBRSAaY(rootWindowInsets, "getRootWindowInsets(...)");
                R5.a(rootWindowInsets, context);
            }
        } catch (Exception e) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 != null && (c3239y9 = c2818i3.f) != null) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                c3239y9.a("InMobiBanner", RUOsaeAVubb.uuJd, e);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C3239y9 c3239y9;
        try {
            super.onDetachedFromWindow();
            a();
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 != null) {
                c2818i2.t();
            }
        } catch (Exception e) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 != null && (c3239y9 = c2818i3.f) != null) {
                String str = DkmxfR.SpnTdmfKuvvVPm;
                N.m18281oBRSAaY(str, "TAG");
                c3239y9.a(str, "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e);
            }
        }
    }

    public final boolean b(String str) {
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        if (c()) {
            return true;
        }
        if (getLayoutParams() == null) {
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 != null && (c3239y10 = c2818i2.f) != null) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                c3239y10.b("InMobiBanner", "The layout params of the banner must be set before calling " + str + " or call setBannerSize(int widthInDp, int heightInDp) before " + str);
            }
            return false;
        }
        if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
            f();
            return true;
        }
        C2818i2 c2818i3 = this.mAdManager;
        if (c2818i3 != null && (c3239y9 = c2818i3.f) != null) {
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.b("InMobiBanner", "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before " + str);
        }
        return false;
    }

    public final void a(final PublisherCallbacks publisherCallbacks, String str, final boolean z) {
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        C3239y9 c3239y11;
        C3239y9 c3239y12;
        C3239y9 c3239y13;
        try {
            C2626ah c2626ah = this.mPubSettings;
            c2626ah.getClass();
            N.m18278jtfZsNJMlC(str, "<set-?>");
            c2626ah.h = str;
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 != null && c2818i2.l()) {
                C2818i2 c2818i3 = this.mAdManager;
                if (c2818i3 != null) {
                    c2818i3.g();
                }
                C2818i2 c2818i4 = this.mAdManager;
                if (c2818i4 != null && (c3239y13 = c2818i4.f) != null) {
                    N.m18281oBRSAaY("InMobiBanner", "TAG");
                    c3239y13.a("InMobiBanner", "load called - placementType - " + str + " " + this);
                }
                C2818i2 c2818i5 = this.mAdManager;
                if (c2818i5 != null && (c3239y12 = c2818i5.f) != null) {
                    N.m18281oBRSAaY("InMobiBanner", "TAG");
                    c3239y12.b("InMobiBanner", "load already in progress");
                }
                C2818i2 c2818i6 = this.mAdManager;
                if (c2818i6 != null) {
                    c2818i6.b((short) 2169);
                }
                AbstractC2663c2 abstractC2663c2 = this.mPubListener;
                if (abstractC2663c2 != null) {
                    abstractC2663c2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                }
                C2818i2 c2818i7 = this.mAdManager;
                if (c2818i7 != null && (c3239y11 = c2818i7.f) != null) {
                    N.m18281oBRSAaY("InMobiBanner", "TAG");
                    c3239y11.b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                }
                Xb.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                return;
            }
            f();
            d();
            Context context = getContext();
            N.m18281oBRSAaY(context, "getContext(...)");
            a(this, context);
            C2818i2 c2818i8 = this.mAdManager;
            if (c2818i8 != null) {
                c2818i8.g();
            }
            C2818i2 c2818i9 = this.mAdManager;
            if (c2818i9 != null && (c3239y10 = c2818i9.f) != null) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                c3239y10.a("InMobiBanner", "load called - placementType - " + str + " " + this);
            }
            a("load", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᾉâ㢀Ûⵉf㮄Á㖕àᝁZⰈè㱼Ùᙸs㹔NᣐJᡀÀⱵð㕊Mヹé㪦úᾲlᄠþᤎùṹòⴲÿ㢟Cㆈµⰰñ㥧å
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return InMobiBanner.a(this.f21851hKqkFVOX, publisherCallbacks, z);
                }
            });
        } catch (Exception e) {
            C2818i2 c2818i10 = this.mAdManager;
            if (c2818i10 != null) {
                c2818i10.a((short) 2172);
            }
            AbstractC2663c2 abstractC2663c3 = this.mPubListener;
            if (abstractC2663c3 != null) {
                abstractC2663c3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            C2818i2 c2818i11 = this.mAdManager;
            if (c2818i11 == null || (c3239y9 = c2818i11.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", "Load failed with unexpected error: ", e);
        }
    }

    public final void load() {
        b();
        a((PublisherCallbacks) this.e, "NonAB", false);
    }

    public final void load(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        b();
        this.m = context instanceof Activity ? new WeakReference(context) : null;
        a((PublisherCallbacks) this.e, "NonAB", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(Context context, long j) {
        super(context);
        N.m18278jtfZsNJMlC(context, "context");
        this.audioStatusInternal = Z1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        C2626ah c2626ah = new C2626ah();
        this.mPubSettings = c2626ah;
        this.o = new d(this);
        if (AbstractC2757fj.d()) {
            if (context instanceof Activity) {
                this.m = new WeakReference(context);
            }
            this.mAdManager = new C2818i2();
            c2626ah.a = j;
            a(this, context);
            C2818i2 c2818i2 = this.mAdManager;
            this.f = c2818i2 != null ? c2818i2.k() : 0;
            this.h = new HandlerC2792h2(this);
            return;
        }
        N.m18281oBRSAaY("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    }

    public static final Ho a(InMobiBanner inMobiBanner, PublisherCallbacks publisherCallbacks, boolean z) {
        C2818i2 c2818i2;
        inMobiBanner.a();
        long j = inMobiBanner.l;
        if (j == 0 || (c2818i2 = inMobiBanner.mAdManager) == null || c2818i2.a(j)) {
            inMobiBanner.l = SystemClock.elapsedRealtime();
            C2818i2 c2818i3 = inMobiBanner.mAdManager;
            if (c2818i3 != null) {
                c2818i3.a(publisherCallbacks, inMobiBanner.getFrameSizeString(), z);
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }

    public final void a(String str, final gwGPDjtfZ gwgpdjtfz) {
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        C2818i2 c2818i2 = this.mAdManager;
        if (c2818i2 != null && (c3239y10 = c2818i2.f) != null) {
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y10.c("InMobiBanner", "validateSizeAndLoad");
        }
        if (!b(str)) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 != null && (c3239y9 = c2818i3.f) != null) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                c3239y9.b("InMobiBanner", "invalid banner size. fail.");
            }
            C2818i2 c2818i4 = this.mAdManager;
            if (c2818i4 != null) {
                c2818i4.a((short) 2170);
            }
            AbstractC2663c2 abstractC2663c2 = this.mPubListener;
            if (abstractC2663c2 != null) {
                abstractC2663c2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
                return;
            }
            return;
        }
        if (!c()) {
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ṂúẼlぱþ㶹ùᚫòṆÿ㵅C㟣µ㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆Ⴀ
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiBanner.a(this.f21694hKqkFVOX, gwgpdjtfz);
                }
            };
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2965nk.a;
            N.m18278jtfZsNJMlC(runnable, "runnable");
            ((Handler) AbstractC2965nk.a.getValue()).postDelayed(runnable, 200L);
            return;
        }
        gwgpdjtfz.invoke();
    }

    public static final void a(InMobiBanner inMobiBanner, gwGPDjtfZ gwgpdjtfz) {
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        try {
            if (inMobiBanner.c()) {
                gwgpdjtfz.invoke();
                return;
            }
            C2818i2 c2818i2 = inMobiBanner.mAdManager;
            if (c2818i2 != null && (c3239y10 = c2818i2.f) != null) {
                N.m18281oBRSAaY("InMobiBanner", "TAG");
                c3239y10.b("InMobiBanner", "The height or width of the banner can not be determined");
            }
            C2818i2 c2818i3 = inMobiBanner.mAdManager;
            if (c2818i3 != null) {
                c2818i3.a((short) 2171);
            }
            AbstractC2663c2 abstractC2663c2 = inMobiBanner.mPubListener;
            if (abstractC2663c2 != null) {
                abstractC2663c2.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } catch (Exception e) {
            C2818i2 c2818i4 = inMobiBanner.mAdManager;
            if (c2818i4 != null) {
                c2818i4.a((short) 2172);
            }
            AbstractC2663c2 abstractC2663c3 = inMobiBanner.mPubListener;
            if (abstractC2663c3 != null) {
                abstractC2663c3.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            C2818i2 c2818i5 = inMobiBanner.mAdManager;
            if (c2818i5 == null || (c3239y9 = c2818i5.f) == null) {
                return;
            }
            N.m18281oBRSAaY("InMobiBanner", "TAG");
            c3239y9.a("InMobiBanner", tyUi.grnGbNzVJdCYu, e);
        }
    }

    public static void a(InMobiBanner inMobiBanner, Context context) {
        int iA;
        C2818i2 c2818i2 = inMobiBanner.mAdManager;
        if (c2818i2 != null) {
            c2818i2.a(context, inMobiBanner.mPubSettings, inMobiBanner.getFrameSizeString());
        }
        C2818i2 c2818i3 = inMobiBanner.mAdManager;
        if (c2818i3 != null) {
            int i = inMobiBanner.f;
            iA = c2818i3.a(i, i);
        } else {
            iA = 0;
        }
        inMobiBanner.f = iA;
    }

    public final void a() {
        HandlerC2792h2 handlerC2792h2 = this.h;
        if (handlerC2792h2 != null) {
            handlerC2792h2.removeMessages(1);
        }
    }

    public final long a(String str) {
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        C3239y9 c3239y11;
        String str2 = DkmxfR.fWaVJElG;
        try {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = N.m18279qkFVOXoBRSAaY(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            StringBuilder sb = new StringBuilder(str.subSequence(i, length + 1).toString());
            if (Mk.m18205EcrQTnpuWeUz("plid-", sb.substring(0, 5), true)) {
                String strSubstring = sb.substring(5, sb.length());
                N.m18273ixm(strSubstring);
                int length2 = strSubstring.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length2) {
                    boolean z4 = N.m18279qkFVOXoBRSAaY(strSubstring.charAt(!z3 ? i2 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i2++;
                    } else {
                        z3 = true;
                    }
                }
                return Long.parseLong(strSubstring.subSequence(i2, length2 + 1).toString());
            }
            C2818i2 c2818i2 = this.mAdManager;
            if (c2818i2 != null && (c3239y11 = c2818i2.f) != null) {
                N.m18281oBRSAaY(str2, "TAG");
                c3239y11.b(str2, "Invalid Placement id: " + str);
                return Long.MIN_VALUE;
            }
            return Long.MIN_VALUE;
        } catch (NumberFormatException unused) {
            C2818i2 c2818i3 = this.mAdManager;
            if (c2818i3 != null && (c3239y10 = c2818i3.f) != null) {
                N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "Invalid Placement id: " + str);
            }
        } catch (StringIndexOutOfBoundsException unused2) {
            C2818i2 c2818i4 = this.mAdManager;
            if (c2818i4 != null && (c3239y9 = c2818i4.f) != null) {
                N.m18281oBRSAaY(str2, "TAG");
                c3239y9.b(str2, "Invalid Placement id: " + str);
            }
        }
    }
}
