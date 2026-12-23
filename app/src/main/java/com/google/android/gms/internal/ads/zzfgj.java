package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfgj implements zzetr {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfgm f39042zyhKqkFVOX;

    public zzfgj(zzfgm zzfgmVar) {
        Objects.requireNonNull(zzfgmVar);
        this.f39042zyhKqkFVOX = zzfgmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo35127EcrQTnpuWeUzy(Object obj) {
        zzcvf zzcvfVar = (zzcvf) obj;
        zzfgm zzfgmVar = this.f39042zyhKqkFVOX;
        synchronized (zzfgmVar) {
            try {
                zzcvf zzcvfVar2 = zzfgmVar.f39051Cixm;
                if (zzcvfVar2 != null) {
                    zzcvfVar2.mo33285zyhKqkFVOX();
                }
                zzfgmVar.f39051Cixm = zzcvfVar;
                zzcvfVar.m33286YbLdHgwGPDjtfZsN(zzfgmVar);
                zzfgmVar.m35488QTnpuWeUzyhK().m35477EcrQTnpuWeU(new zzcvg(zzcvfVar, zzfgmVar, zzfgmVar.m35488QTnpuWeUzyhK(), zzfgmVar.m35485EcrQTnpuWeUzy()));
                zzcvfVar.mo33303EcrQTnpuWeUzy();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo35128zyhKqkFVOX() {
        zzfgm zzfgmVar = this.f39042zyhKqkFVOX;
        synchronized (zzfgmVar) {
            zzfgmVar.f39051Cixm = null;
        }
    }
}
