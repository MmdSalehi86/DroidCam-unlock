package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfka implements zzetr {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfkc f39268zyhKqkFVOX;

    public zzfka(zzfkc zzfkcVar) {
        Objects.requireNonNull(zzfkcVar);
        this.f39268zyhKqkFVOX = zzfkcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo35127EcrQTnpuWeUzy(Object obj) {
        zzfkc zzfkcVar = this.f39268zyhKqkFVOX;
        zzdvm zzdvmVar = (zzdvm) obj;
        synchronized (zzfkcVar) {
            try {
                zzfkcVar.m35590RSAaY(zzdvmVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30090)).booleanValue()) {
                    zzdvmVar.m34294OXoBRSAaYbL().f39412zyhKqkFVOX = zzfkcVar.m35591hKqkFVOXoBRS();
                }
                zzfkcVar.m35593gwGPDjtfZsNJMl().mo33303EcrQTnpuWeUzy();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo35128zyhKqkFVOX() {
        zzfkc zzfkcVar = this.f39268zyhKqkFVOX;
        synchronized (zzfkcVar) {
            zzfkcVar.m35590RSAaY(null);
        }
    }
}
