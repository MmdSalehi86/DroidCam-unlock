package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zznb implements zznj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zznj[] f46649zyhKqkFVOX;

    public zznb(zznj... zznjVarArr) {
        this.f46649zyhKqkFVOX = zznjVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zznj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzni mo43387EcrQTnpuWeUzy(Class cls) {
        for (int i = 0; i < 2; i++) {
            zznj zznjVar = this.f46649zyhKqkFVOX[i];
            if (zznjVar.mo43388zyhKqkFVOX(cls)) {
                return zznjVar.mo43387EcrQTnpuWeUzy(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.zznj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo43388zyhKqkFVOX(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.f46649zyhKqkFVOX[i].mo43388zyhKqkFVOX(cls)) {
                return true;
            }
        }
        return false;
    }
}
