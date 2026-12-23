package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zziff implements zzifn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzifn[] f43504zyhKqkFVOX;

    public zziff(zzifn... zzifnVarArr) {
        this.f43504zyhKqkFVOX = zzifnVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzifn
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzifm mo39577EcrQTnpuWeUzy(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzifn zzifnVar = this.f43504zyhKqkFVOX[i];
            if (zzifnVar.mo39578zyhKqkFVOX(cls)) {
                return zzifnVar.mo39577EcrQTnpuWeUzy(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzifn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo39578zyhKqkFVOX(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.f43504zyhKqkFVOX[i].mo39578zyhKqkFVOX(cls)) {
                return true;
            }
        }
        return false;
    }
}
