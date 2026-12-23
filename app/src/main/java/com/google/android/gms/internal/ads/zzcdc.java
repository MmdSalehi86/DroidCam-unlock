package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdc extends RewardedInterstitialAd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcci f31352EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f31354ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f31355zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f31357oBRSAaY = System.currentTimeMillis();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicLong f31356jtfZsNJMlC = new AtomicLong();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcda f31353RSAaYb = new zzcda();

    public zzcdc(Context context, String str) {
        this.f31355zyhKqkFVOX = str;
        this.f31354ixm = context.getApplicationContext();
        this.f31352EcrQTnpuWeUzy = com.google.android.gms.ads.internal.client.zzay.m26556EcrQTnpuWeUzy().m26548jtfZsNJMlC(context, str, new zzbuy());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32158RSAaYb(com.google.android.gms.ads.internal.client.zzeh zzehVar, RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback) {
        try {
            zzcci zzcciVar = this.f31352EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzehVar.m26773RSAaYbLdHgwGP(this.f31357oBRSAaY);
                zzcciVar.mo26868bLdHgwGPDjt(com.google.android.gms.ads.internal.client.zzq.f24189zyhKqkFVOX.m26886zyhKqkFVOX(this.f31354ixm, zzehVar), new zzcdb(rewardedInterstitialAdLoadCallback, this));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27771ixm(Activity activity, OnUserEarnedRewardListener onUserEarnedRewardListener) {
        zzcda zzcdaVar = this.f31353RSAaYb;
        zzcdaVar.m32157gwGPDjtfZsNJMl(onUserEarnedRewardListener);
        try {
            zzcci zzcciVar = this.f31352EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzcciVar.mo26866vIEcr(zzcdaVar);
                zzcciVar.mo26856lCixm(ObjectWrapper.m28858xa7fb02d5(activity));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final ResponseInfo mo27772zyhKqkFVOX() {
        com.google.android.gms.ads.internal.client.zzdx zzdxVarMo26860qkFVOXoB = null;
        try {
            zzcci zzcciVar = this.f31352EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzdxVarMo26860qkFVOXoB = zzcciVar.mo26860qkFVOXoB();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        return ResponseInfo.m26433jtfZsNJMlC(zzdxVarMo26860qkFVOXoB);
    }
}
