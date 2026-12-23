package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbxi implements MediationAdLoadCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbvi f31021EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbxo f31022ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbws f31023zyhKqkFVOX;

    public zzbxi(zzbxo zzbxoVar, zzbws zzbwsVar, zzbvi zzbviVar) {
        this.f31023zyhKqkFVOX = zzbwsVar;
        this.f31021EcrQTnpuWeUzy = zzbviVar;
        Objects.requireNonNull(zzbxoVar);
        this.f31022ixm = zzbxoVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        MediationInterstitialAd mediationInterstitialAd = (MediationInterstitialAd) obj;
        if (mediationInterstitialAd != null) {
            try {
                this.f31022ixm.m31962gwGPDjtfZsNJMl(mediationInterstitialAd);
                this.f31023zyhKqkFVOX.mo31927ixm();
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            }
            return new zzbxp(this.f31021EcrQTnpuWeUzy);
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Adapter incorrectly returned a null ad. The onFailure() callback should be called if an adapter fails to load an ad.");
        try {
            this.f31023zyhKqkFVOX.mo31926ixm("Adapter returned null.");
            return null;
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27438zyhKqkFVOX(AdError adError) {
        try {
            this.f31023zyhKqkFVOX.mo31928AaYbLdHgwGPDjtfZ(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
    }
}
