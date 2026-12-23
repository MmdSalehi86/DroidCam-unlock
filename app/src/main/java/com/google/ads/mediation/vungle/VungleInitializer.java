package com.google.ads.mediation.vungle;

import android.content.Context;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class VungleInitializer implements InitializationListener {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final VungleInitializer f23771ixm = new VungleInitializer();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicBoolean f23773zyhKqkFVOX = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f23772EcrQTnpuWeUzy = new ArrayList();

    public interface VungleInitializationListener {
        void onInitializeSuccess();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo26295zyhKqkFVOX(AdError adError);
    }

    private VungleInitializer() {
        VungleAds.setIntegrationName(AppLovinMediationProvider.ADMOB, "7.7.4.0".replace('.', '_'));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static VungleInitializer m26292zyhKqkFVOX() {
        return f23771ixm;
    }

    @Override // com.vungle.ads.InitializationListener
    public void onError(VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        ArrayList arrayList = this.f23772EcrQTnpuWeUzy;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((VungleInitializationListener) obj).mo26295zyhKqkFVOX(adError);
        }
        this.f23772EcrQTnpuWeUzy.clear();
        this.f23773zyhKqkFVOX.set(false);
    }

    @Override // com.vungle.ads.InitializationListener
    public void onSuccess() {
        ArrayList arrayList = this.f23772EcrQTnpuWeUzy;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((VungleInitializationListener) obj).onInitializeSuccess();
        }
        this.f23772EcrQTnpuWeUzy.clear();
        this.f23773zyhKqkFVOX.set(false);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m26293EcrQTnpuWeUzy(String str, Context context, VungleInitializationListener vungleInitializationListener) {
        if (VungleSdkWrapper.delegate.isInitialized()) {
            vungleInitializationListener.onInitializeSuccess();
        } else {
            if (this.f23773zyhKqkFVOX.getAndSet(true)) {
                this.f23772EcrQTnpuWeUzy.add(vungleInitializationListener);
                return;
            }
            m26294ixm(MobileAds.m26422zyhKqkFVOX());
            VungleSdkWrapper.delegate.mo26285EcrQTnpuWeUzy(context, str, this);
            this.f23772EcrQTnpuWeUzy.add(vungleInitializationListener);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m26294ixm(RequestConfiguration requestConfiguration) {
        if (requestConfiguration.m26428ixm() == 1 || requestConfiguration.m26427RSAaYb() == 1) {
            VunglePrivacySettings.setCOPPAStatus(true);
        } else if (requestConfiguration.m26428ixm() == 0 || requestConfiguration.m26427RSAaYb() == 0) {
            VunglePrivacySettings.setCOPPAStatus(false);
        }
    }
}
