package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterscrollerAd;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbvv implements MediationAdLoadCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Adapter f30970EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbwd f30971ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbvi f30972zyhKqkFVOX;

    public zzbvv(zzbwd zzbwdVar, zzbvi zzbviVar, Adapter adapter) {
        this.f30972zyhKqkFVOX = zzbviVar;
        this.f30970EcrQTnpuWeUzy = adapter;
        Objects.requireNonNull(zzbwdVar);
        this.f30971ixm = zzbwdVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        try {
            this.f30971ixm.m31913XoBRSAaYbLdHgw((MediationInterscrollerAd) obj);
            this.f30972zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        return new zzbvt(this.f30972zyhKqkFVOX);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27438zyhKqkFVOX(AdError adError) {
        try {
            String canonicalName = this.f30970EcrQTnpuWeUzy.getClass().getCanonicalName();
            int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
            String strM26366ixm = adError.m26366ixm();
            String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(iMo26367zyhKqkFVOX).length() + 17 + String.valueOf(strM26366ixm).length() + 16 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
            sb.append(canonicalName);
            sb.append("failed to load mediation ad: ErrorCode = ");
            sb.append(iMo26367zyhKqkFVOX);
            sb.append(". ErrorMessage = ");
            sb.append(strM26366ixm);
            sb.append(". ErrorDomain = ");
            sb.append(strM26364EcrQTnpuWeUzy);
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
            zzbvi zzbviVar = this.f30972zyhKqkFVOX;
            zzbviVar.mo31833ixm(adError.m26365RSAaYb());
            zzbviVar.mo31819GPDjtfZsNJMlC(adError.mo26367zyhKqkFVOX(), adError.m26366ixm());
            zzbviVar.mo31814fZsNJMlCixm(adError.mo26367zyhKqkFVOX());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
    }
}
