package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f44498EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhaf f44499ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzv f44500zyhKqkFVOX;

    public /* synthetic */ zzrx(zzv zzvVar, int i, zzhaf zzhafVar, byte[] bArr) {
        this.f44500zyhKqkFVOX = zzvVar;
        this.f44499ixm = zzhafVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzrx)) {
            return false;
        }
        zzrx zzrxVar = (zzrx) obj;
        return this.f44500zyhKqkFVOX.equals(zzrxVar.f44500zyhKqkFVOX) && Objects.equals(this.f44499ixm, zzrxVar.f44499ixm);
    }

    public final int hashCode() {
        int iHashCode = this.f44500zyhKqkFVOX.hashCode() * 961;
        zzhaf zzhafVar = this.f44499ixm;
        return iHashCode + (zzhafVar == null ? 0 : zzhafVar.hashCode());
    }
}
