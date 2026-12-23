package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class VungleRtbNativeAd extends UnifiedNativeAdMapper implements NativeAdListener {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public MediationNativeAdCallback f23810zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public String f23811x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public NativeAd f23812YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final MediationAdLoadCallback f23813sNJMlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final VungleFactory f23814ixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public MediaView f23815Cixm;

    public static class VungleNativeMappedImage extends com.google.android.gms.ads.formats.NativeAd.Image {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Uri f23823zyhKqkFVOX;

        public VungleNativeMappedImage(Uri uri) {
            this.f23823zyhKqkFVOX = uri;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public double mo26212EcrQTnpuWeUzy() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public Uri mo26213ixm() {
            return this.f23823zyhKqkFVOX;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Drawable mo26214zyhKqkFVOX() {
            return null;
        }
    }

    public VungleRtbNativeAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.f23813sNJMlCixm = mediationAdLoadCallback;
        this.f23814ixm = vungleFactory;
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f23810zyhKq;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.mo27429lCixm();
            this.f23810zyhKq.mo27432oBRSAaY();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        this.f23813sNJMlCixm.mo27438zyhKqkFVOX(VungleMediationAdapter.getAdError(vungleError));
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f23810zyhKq;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.mo27430puWeUzyhK();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f23810zyhKq;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.mo27443zyhKqkFVOX();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        m26332Cixm();
        this.f23810zyhKq = (MediationNativeAdCallback) this.f23813sNJMlCixm.onSuccess(this);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m26331LdHgwGPDjtfZ(MediationNativeAdConfiguration mediationNativeAdConfiguration) {
        int i;
        final int i2;
        Bundle bundleM27434RSAaYb = mediationNativeAdConfiguration.m27434RSAaYb();
        NativeAdOptions nativeAdOptionsM27463jtfZsNJMlC = mediationNativeAdConfiguration.m27463jtfZsNJMlC();
        final VideoOptions videoOptionsM27565ixm = nativeAdOptionsM27463jtfZsNJMlC.m27565ixm();
        final Context contextM27433EcrQTnpuWeUzy = mediationNativeAdConfiguration.m27433EcrQTnpuWeUzy();
        String string = bundleM27434RSAaYb.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.f23813sNJMlCixm.mo27438zyhKqkFVOX(adError);
            return;
        }
        final String string2 = bundleM27434RSAaYb.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.f23813sNJMlCixm.mo27438zyhKqkFVOX(adError2);
            return;
        }
        this.f23811x6428a58a = mediationNativeAdConfiguration.m27436zyhKqkFVOX();
        int iM27567zyhKqkFVOX = nativeAdOptionsM27463jtfZsNJMlC.m27567zyhKqkFVOX();
        if (iM27567zyhKqkFVOX != 0) {
            i = 3;
            if (iM27567zyhKqkFVOX != 2) {
                if (iM27567zyhKqkFVOX != 3) {
                    i = 1;
                } else {
                    i2 = 2;
                }
            }
            final String strM27437oBRSAaY = mediationNativeAdConfiguration.m27437oBRSAaY();
            VungleInitializer.m26292zyhKqkFVOX().m26293EcrQTnpuWeUzy(string, contextM27433EcrQTnpuWeUzy, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                    vungleRtbNativeAd.f23812YbLdHgwGPDjtfZsN = vungleRtbNativeAd.f23814ixm.m26288RSAaYb(contextM27433EcrQTnpuWeUzy, string2);
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdOptionsPosition(i2);
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdListener(VungleRtbNativeAd.this);
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdapterAdFormat("VungleRtbNativeAd");
                    if (videoOptionsM27565ixm != null) {
                        VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptionsM27565ixm.m26452ixm()));
                    }
                    VungleRtbNativeAd.this.f23815Cixm = new MediaView(contextM27433EcrQTnpuWeUzy);
                    if (!TextUtils.isEmpty(strM27437oBRSAaY)) {
                        VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.getAdConfig().setWatermark(strM27437oBRSAaY);
                    }
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.load(VungleRtbNativeAd.this.f23811x6428a58a);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26295zyhKqkFVOX(AdError adError3) {
                    Log.d(VungleMediationAdapter.TAG, adError3.toString());
                    VungleRtbNativeAd.this.f23813sNJMlCixm.mo27438zyhKqkFVOX(adError3);
                }
            });
        }
        i = 0;
        i2 = i;
        final String strM27437oBRSAaY2 = mediationNativeAdConfiguration.m27437oBRSAaY();
        VungleInitializer.m26292zyhKqkFVOX().m26293EcrQTnpuWeUzy(string, contextM27433EcrQTnpuWeUzy, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                vungleRtbNativeAd.f23812YbLdHgwGPDjtfZsN = vungleRtbNativeAd.f23814ixm.m26288RSAaYb(contextM27433EcrQTnpuWeUzy, string2);
                VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdOptionsPosition(i2);
                VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdListener(VungleRtbNativeAd.this);
                VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.setAdapterAdFormat("VungleRtbNativeAd");
                if (videoOptionsM27565ixm != null) {
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptionsM27565ixm.m26452ixm()));
                }
                VungleRtbNativeAd.this.f23815Cixm = new MediaView(contextM27433EcrQTnpuWeUzy);
                if (!TextUtils.isEmpty(strM27437oBRSAaY2)) {
                    VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.getAdConfig().setWatermark(strM27437oBRSAaY2);
                }
                VungleRtbNativeAd.this.f23812YbLdHgwGPDjtfZsN.load(VungleRtbNativeAd.this.f23811x6428a58a);
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo26295zyhKqkFVOX(AdError adError3) {
                Log.d(VungleMediationAdapter.TAG, adError3.toString());
                VungleRtbNativeAd.this.f23813sNJMlCixm.mo27438zyhKqkFVOX(adError3);
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public void mo26238XoBRSAaYbLdHgw(View view) throws Throwable {
        super.mo26238XoBRSAaYbLdHgw(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        NativeAd nativeAd = this.f23812YbLdHgwGPDjtfZsN;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public void mo26239Cixm(View view, Map map, Map map2) throws Throwable {
        super.mo26239Cixm(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (this.f23812YbLdHgwGPDjtfZsN == null) {
                return;
            }
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (!(childAt instanceof FrameLayout)) {
                Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = null;
            View view2 = null;
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add((View) entry.getValue());
                if (((String) entry.getKey()).equals("3003")) {
                    view2 = (View) entry.getValue();
                } else if (((String) entry.getKey()).equals("3010")) {
                    arrayList.add(this.f23815Cixm);
                }
            }
            if (view2 instanceof ImageView) {
                imageView = (ImageView) view2;
            } else {
                Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
            }
            this.f23812YbLdHgwGPDjtfZsN.registerViewForInteraction((FrameLayout) childAt, this.f23815Cixm, imageView, arrayList);
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m26332Cixm() {
        m27541hKqkFVOX(this.f23812YbLdHgwGPDjtfZsN.getAdTitle());
        m27535xm(this.f23812YbLdHgwGPDjtfZsN.getAdBodyText());
        m27519sNJMlCixm(this.f23812YbLdHgwGPDjtfZsN.getAdCallToActionText());
        Double adStarRating = this.f23812YbLdHgwGPDjtfZsN.getAdStarRating();
        if (adStarRating != null) {
            m27518ZsNJMlCixm(adStarRating);
        }
        m27516lCixm(this.f23812YbLdHgwGPDjtfZsN.getAdSponsoredText());
        m27533AaYbLdHgwGPDjtfZ(this.f23812YbLdHgwGPDjtfZsN.hasVideoContent());
        m27531LdHgwGPDjtfZsNJM(this.f23815Cixm);
        this.f23815Cixm.setNativeVideoListener(new NativeVideoListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.2
            @Override // com.vungle.ads.nativead.NativeVideoListener
            public void onVideoEnd() {
                VungleRtbNativeAd.this.f23810zyhKq.mo27462ixm();
            }

            @Override // com.vungle.ads.nativead.NativeVideoListener
            public void onVideoMute() {
                VungleRtbNativeAd.this.f23810zyhKq.onVideoMute();
            }

            @Override // com.vungle.ads.nativead.NativeVideoListener
            public void onVideoPause() {
                VungleRtbNativeAd.this.f23810zyhKq.onVideoPause();
            }

            @Override // com.vungle.ads.nativead.NativeVideoListener
            public void onVideoPlay() {
                VungleRtbNativeAd.this.f23810zyhKq.onVideoPlay();
            }

            @Override // com.vungle.ads.nativead.NativeVideoListener
            public void onVideoUnmute() {
                VungleRtbNativeAd.this.f23810zyhKq.onVideoUnmute();
            }
        });
        String appIcon = this.f23812YbLdHgwGPDjtfZsN.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith("file://")) {
            m27526EcrQTnpuWeUz(new VungleNativeMappedImage(Uri.parse(appIcon)));
        }
        m27514RSAaY(this.f23812YbLdHgwGPDjtfZsN.getMediaAspectRatio());
        if (VungleMediationAdapter.runtimeGmaSdkListensToAdapterReportedImpressions()) {
            m27515zyhKqkFVO(true);
        }
        m27540jtfZsNJMlC(true);
    }
}
