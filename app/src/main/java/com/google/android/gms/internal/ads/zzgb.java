package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.DE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgb implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f40331EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f40332ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f40333zyhKqkFVOX;

    public zzgb(long j, long j2, long j3) {
        this.f40333zyhKqkFVOX = j;
        this.f40331EcrQTnpuWeUzy = j2;
        this.f40332ixm = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgb)) {
            return false;
        }
        zzgb zzgbVar = (zzgb) obj;
        return this.f40333zyhKqkFVOX == zzgbVar.f40333zyhKqkFVOX && this.f40331EcrQTnpuWeUzy == zzgbVar.f40331EcrQTnpuWeUzy && this.f40332ixm == zzgbVar.f40332ixm;
    }

    public final int hashCode() {
        return ((((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f40333zyhKqkFVOX) + 527) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f40331EcrQTnpuWeUzy)) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f40332ixm);
    }

    public final String toString() {
        long j = this.f40333zyhKqkFVOX;
        int length = String.valueOf(j).length();
        long j2 = this.f40331EcrQTnpuWeUzy;
        int length2 = String.valueOf(j2).length();
        long j3 = this.f40332ixm;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 12 + String.valueOf(j3).length());
        sb.append("Mp4Timestamp: creation time=");
        sb.append(j);
        sb.append(", modification time=");
        sb.append(j2);
        sb.append(", timescale=");
        sb.append(j3);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
