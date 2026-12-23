package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfjv implements zzetr {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfjw f39248zyhKqkFVOX;

    public zzfjv(zzfjw zzfjwVar) {
        Objects.requireNonNull(zzfjwVar);
        this.f39248zyhKqkFVOX = zzfjwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo35127EcrQTnpuWeUzy(Object obj) {
        zzfjw zzfjwVar = this.f39248zyhKqkFVOX;
        zzdvm zzdvmVar = (zzdvm) obj;
        synchronized (zzfjwVar) {
            try {
                zzfjwVar.m35587QTnpuWeUzyhK(zzdvmVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30090)).booleanValue()) {
                    zzdvmVar.m34294OXoBRSAaYbL().f39412zyhKqkFVOX = zzfjwVar.m35585RSAaY();
                }
                zzfjwVar.m35586XoBRSAaYbLdHgw().mo33303EcrQTnpuWeUzy();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo35128zyhKqkFVOX() {
        zzfjw zzfjwVar = this.f39248zyhKqkFVOX;
        synchronized (zzfjwVar) {
            zzfjwVar.m35587QTnpuWeUzyhK(null);
        }
    }
}
