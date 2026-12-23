package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbb extends zzhaz {
    private zzhbb() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo37778EcrQTnpuWeUzy(zzhbc zzhbcVar) {
        int i;
        synchronized (zzhbcVar) {
            i = zzhbcVar.f42063ZsNJMlCixm - 1;
            zzhbcVar.f42063ZsNJMlCixm = i;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37779zyhKqkFVOX(zzhbc zzhbcVar, Set set, Set set2) {
        synchronized (zzhbcVar) {
            try {
                if (zzhbcVar.f42062lCixm == null) {
                    zzhbcVar.f42062lCixm = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ zzhbb(byte[] bArr) {
        super(null);
    }
}
