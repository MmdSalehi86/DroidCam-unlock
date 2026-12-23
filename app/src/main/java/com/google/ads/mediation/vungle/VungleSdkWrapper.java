package com.google.ads.mediation.vungle;

import android.content.Context;
import android.util.Log;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.AdSize;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleMediationLogger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/google/ads/mediation/vungle/VungleSdkWrapper;", "", "<init>", "()V", "Lcom/vungle/ads/VungleBannerView;", "bannerAdView", "", "adapterAdFormat", "placementId", "Lcom/google/android/gms/ads/AdSize;", "adSize", "Lcom/dev47apps/obsdroidcam/Ho;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/vungle/ads/VungleBannerView;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/ads/AdSize;)V", "Lcom/google/ads/mediation/vungle/SdkWrapper;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Lcom/google/ads/mediation/vungle/SdkWrapper;", "delegate", "liftoffmonetize_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VungleSdkWrapper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final VungleSdkWrapper f23782zyhKqkFVOX = new VungleSdkWrapper();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public static SdkWrapper delegate = new SdkWrapper() { // from class: com.google.ads.mediation.vungle.VungleSdkWrapper$delegate$1
        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public String getSdkVersion() {
            return VungleAds.INSTANCE.getSdkVersion();
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        public boolean isInitialized() {
            return VungleAds.INSTANCE.isInitialized();
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo26285EcrQTnpuWeUzy(Context context, String appId, InitializationListener initializationListener) throws Throwable {
            N.m18278jtfZsNJMlC(context, "context");
            N.m18278jtfZsNJMlC(appId, "appId");
            N.m18278jtfZsNJMlC(initializationListener, "initializationListener");
            VungleAds.INSTANCE.init(context, appId, initializationListener);
        }

        @Override // com.google.ads.mediation.vungle.SdkWrapper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo26286zyhKqkFVOX(Context context, BidTokenCallback callback) {
            N.m18278jtfZsNJMlC(context, "context");
            N.m18278jtfZsNJMlC(callback, "callback");
            VungleAds.INSTANCE.getBiddingToken(context, callback);
        }
    };

    private VungleSdkWrapper() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m26304zyhKqkFVOX(VungleBannerView bannerAdView, String adapterAdFormat, String placementId, AdSize adSize) {
        N.m18278jtfZsNJMlC(bannerAdView, "bannerAdView");
        N.m18278jtfZsNJMlC(adapterAdFormat, "adapterAdFormat");
        N.m18278jtfZsNJMlC(placementId, "placementId");
        N.m18278jtfZsNJMlC(adSize, "adSize");
        if (VungleAds.INSTANCE.isInline(placementId)) {
            return;
        }
        int iM26388RSAaYb = adSize.m26388RSAaYb();
        AdSize adSize2 = AdSize.f23863fZsNJMl;
        if (iM26388RSAaYb == adSize2.m26388RSAaYb() && adSize.m26395zyhKqkFVOX() == adSize2.m26395zyhKqkFVOX()) {
            return;
        }
        int iM26388RSAaYb2 = adSize.m26388RSAaYb();
        AdSize adSize3 = AdSize.f23869zyhKq;
        if (iM26388RSAaYb2 == adSize3.m26388RSAaYb() && adSize.m26395zyhKqkFVOX() == adSize3.m26395zyhKqkFVOX()) {
            return;
        }
        int iM26388RSAaYb3 = adSize.m26388RSAaYb();
        AdSize adSize4 = AdSize.f23867qkFVOXoB;
        if (iM26388RSAaYb3 == adSize4.m26388RSAaYb() && adSize.m26395zyhKqkFVOX() == adSize4.m26395zyhKqkFVOX()) {
            return;
        }
        bannerAdView.setAdapterAdFormat(adapterAdFormat);
        VungleMediationLogger.logError(bannerAdView, "CustomBannerSizeMismatch:w-" + adSize.m26388RSAaYb() + "|h-" + adSize.m26395zyhKqkFVOX());
        Log.e(VungleMediationAdapter.TAG, "Please use a Liftoff inline placement ID in order to use custom size banner: placementId=" + placementId + " adSize=" + adSize);
    }
}
