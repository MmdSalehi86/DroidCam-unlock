package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class zzga implements zzgh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgh[] f47173zyhKqkFVOX;

    public zzga(zzgh... zzghVarArr) {
        this.f47173zyhKqkFVOX = zzghVarArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo44216EcrQTnpuWeUzy(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.f47173zyhKqkFVOX[i].mo44216EcrQTnpuWeUzy(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzgg mo44217zyhKqkFVOX(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzgh zzghVar = this.f47173zyhKqkFVOX[i];
            if (zzghVar.mo44216EcrQTnpuWeUzy(cls)) {
                return zzghVar.mo44217zyhKqkFVOX(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
