package com.google.android.gms.ads.rewardedinterstitial;

import android.app.Activity;
import android.content.Context;
import androidx.coordinatorlayout.vvWU.tyUi;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcdc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RewardedInterstitialAd {
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract void mo27771ixm(Activity activity, OnUserEarnedRewardListener onUserEarnedRewardListener);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract ResponseInfo mo27772zyhKqkFVOX();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m27770EcrQTnpuWeUzy(final Context context, final String str, final AdRequest adRequest, final RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback) {
        Preconditions.m28489zyhKq(context, "Context cannot be null.");
        Preconditions.m28489zyhKq(str, "AdUnitId cannot be null.");
        Preconditions.m28489zyhKq(adRequest, tyUi.yZmeqiTJyBpjx);
        Preconditions.m28489zyhKq(rewardedInterstitialAdLoadCallback, "LoadCallback cannot be null.");
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) zzbko.f30539YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.rewardedinterstitial.zzb
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback2 = rewardedInterstitialAdLoadCallback;
                        AdRequest adRequest2 = adRequest;
                        Context context2 = context;
                        try {
                            new zzcdc(context2, str).m32158RSAaYb(adRequest2.m26382zyhKqkFVOX(), rewardedInterstitialAdLoadCallback2);
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(context2).mo32036zyhKqkFVOX(e, "RewardedInterstitialAd.load");
                        }
                    }
                });
                return;
            }
        }
        new zzcdc(context, str).m32158RSAaYb(adRequest.m26382zyhKqkFVOX(), rewardedInterstitialAdLoadCallback);
    }
}
