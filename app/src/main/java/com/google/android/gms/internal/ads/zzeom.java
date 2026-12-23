package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzeom implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzeon f37825EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfkf f37826zyhKqkFVOX;

    public zzeom(zzeon zzeonVar, zzfkf zzfkfVar) {
        this.f37826zyhKqkFVOX = zzfkfVar;
        Objects.requireNonNull(zzeonVar);
        this.f37825EcrQTnpuWeUzy = zzeonVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzeon zzeonVar = this.f37825EcrQTnpuWeUzy;
        zzepe zzepeVar = (zzepe) obj;
        synchronized (zzeonVar) {
            try {
                zzeonVar.m34993ixm().m34996EcrQTnpuWeUzy(zzepeVar, this.f37826zyhKqkFVOX);
                zzfkf zzfkfVarM35001zyhKqkFVOX = zzeonVar.m34993ixm().m35001zyhKqkFVOX();
                if (zzfkfVarM35001zyhKqkFVOX != null) {
                    zzeonVar.m34991EcrQTnpuWeUzy(zzfkfVarM35001zyhKqkFVOX);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        zzeon zzeonVar = this.f37825EcrQTnpuWeUzy;
        synchronized (zzeonVar) {
            try {
                zzeoo zzeooVarM34993ixm = zzeonVar.m34993ixm();
                zzfkf zzfkfVar = this.f37826zyhKqkFVOX;
                zzeooVarM34993ixm.m34999ixm(th, zzfkfVar);
                zzfkf zzfkfVarM35001zyhKqkFVOX = zzeonVar.m34993ixm().m35001zyhKqkFVOX();
                if (zzfkfVar.f39366oBRSAaYbLdHgwGPD) {
                    while (zzfkfVarM35001zyhKqkFVOX != null) {
                        zzeonVar.m34991EcrQTnpuWeUzy(zzfkfVarM35001zyhKqkFVOX);
                        zzfkfVarM35001zyhKqkFVOX = zzeonVar.m34993ixm().m35001zyhKqkFVOX();
                    }
                } else if (zzfkfVarM35001zyhKqkFVOX != null) {
                    zzeonVar.m34991EcrQTnpuWeUzy(zzfkfVarM35001zyhKqkFVOX);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
