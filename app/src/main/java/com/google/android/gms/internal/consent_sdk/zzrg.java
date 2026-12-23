package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
final class zzrg implements zzro {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzro[] f45872zyhKqkFVOX;

    public zzrg(zzro... zzroVarArr) {
        this.f45872zyhKqkFVOX = zzroVarArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo41925EcrQTnpuWeUzy(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.f45872zyhKqkFVOX[i].mo41925EcrQTnpuWeUzy(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzrn mo41926zyhKqkFVOX(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzro zzroVar = this.f45872zyhKqkFVOX[i];
            if (zzroVar.mo41925EcrQTnpuWeUzy(cls)) {
                return zzroVar.mo41926zyhKqkFVOX(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
