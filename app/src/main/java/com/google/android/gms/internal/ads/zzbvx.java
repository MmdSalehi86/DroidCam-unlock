package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbvx implements MediationAdLoadCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbwd f30974EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbvi f30975zyhKqkFVOX;

    public zzbvx(zzbwd zzbwdVar, zzbvi zzbviVar) {
        this.f30975zyhKqkFVOX = zzbviVar;
        Objects.requireNonNull(zzbwdVar);
        this.f30974EcrQTnpuWeUzy = zzbwdVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        try {
            this.f30974EcrQTnpuWeUzy.m31908aYbLdHgwGPDjtfZ(((MediationBannerAd) obj).mo26139EcrQTnpuWeUzy());
            this.f30975zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        return new zzbvt(this.f30975zyhKqkFVOX);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27438zyhKqkFVOX(AdError adError) {
        try {
            String canonicalName = this.f30974EcrQTnpuWeUzy.m31910xd324ba0f().getClass().getCanonicalName();
            int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
            String strM26366ixm = adError.m26366ixm();
            String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 43 + String.valueOf(iMo26367zyhKqkFVOX).length() + 17 + String.valueOf(strM26366ixm).length() + 16 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
            sb.append(canonicalName);
            sb.append("failed to loaded mediation ad: ErrorCode = ");
            sb.append(iMo26367zyhKqkFVOX);
            sb.append(". ErrorMessage = ");
            sb.append(strM26366ixm);
            sb.append(". ErrorDomain = ");
            sb.append(strM26364EcrQTnpuWeUzy);
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
            zzbvi zzbviVar = this.f30975zyhKqkFVOX;
            zzbviVar.mo31833ixm(adError.m26365RSAaYb());
            zzbviVar.mo31819GPDjtfZsNJMlC(adError.mo26367zyhKqkFVOX(), adError.m26366ixm());
            zzbviVar.mo31814fZsNJMlCixm(adError.mo26367zyhKqkFVOX());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
    }
}
