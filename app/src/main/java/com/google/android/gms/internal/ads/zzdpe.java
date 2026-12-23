package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdpe implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzdpo f35923EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ String f35924zyhKqkFVOX = "Google";

    public zzdpe(zzdpo zzdpoVar, String str, boolean z) {
        Objects.requireNonNull(zzdpoVar);
        this.f35923EcrQTnpuWeUzy = zzdpoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzdpo zzdpoVar = this.f35923EcrQTnpuWeUzy;
        zzdpoVar.m33961eUzyhK().m34013((zzcku) obj);
        String str = this.f35924zyhKqkFVOX;
        zzcfw zzcfwVarM34061hKqkFVOX = zzdpoVar.m33961eUzyhK().m34061hKqkFVOX();
        zzeln zzelnVarM33964sNJMlCixm = zzdpoVar.m33964sNJMlCixm(str, true);
        if (zzelnVarM33964sNJMlCixm != null && zzcfwVarM34061hKqkFVOX != null) {
            zzcfwVarM34061hKqkFVOX.m32324EcrQTnpuWeUzy(zzelnVarM33964sNJMlCixm);
        } else if (zzcfwVarM34061hKqkFVOX != null) {
            zzcfwVarM34061hKqkFVOX.cancel(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30073zyhKqkFVOXoB)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "omid native display exp");
        }
    }
}
