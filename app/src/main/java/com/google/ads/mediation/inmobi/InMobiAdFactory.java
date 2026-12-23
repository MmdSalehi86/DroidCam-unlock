package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.widget.FrameLayout;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;

/* JADX INFO: loaded from: classes.dex */
public class InMobiAdFactory {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InMobiBannerWrapper m26162EcrQTnpuWeUzy(Context context, Long l) {
        return new InMobiBannerWrapper(new InMobiBanner(context, l.longValue()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InMobiNativeWrapper m26163RSAaYb(Context context, Long l, NativeAdEventListener nativeAdEventListener) {
        return new InMobiNativeWrapper(new InMobiNative(context, l.longValue(), nativeAdEventListener));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public InMobiInterstitialWrapper m26164ixm(Context context, Long l, InterstitialAdEventListener interstitialAdEventListener) {
        return new InMobiInterstitialWrapper(new InMobiInterstitial(context, l.longValue(), interstitialAdEventListener));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InMobiAdViewHolder m26165zyhKqkFVOX(Context context) {
        return new InMobiAdViewHolder(new FrameLayout(context));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InMobiNativeWrapper m26166oBRSAaY(InMobiNative inMobiNative) {
        return new InMobiNativeWrapper(inMobiNative);
    }
}
