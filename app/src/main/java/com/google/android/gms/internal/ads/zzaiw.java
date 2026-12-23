package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.DE;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaiw implements zzaiv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f26972EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f26973zyhKqkFVOX;

    public zzaiw(long j, long j2, String str) {
        this.f26973zyhKqkFVOX = j;
        this.f26972EcrQTnpuWeUzy = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaiw.class == obj.getClass()) {
            zzaiw zzaiwVar = (zzaiw) obj;
            if (this.f26973zyhKqkFVOX == zzaiwVar.f26973zyhKqkFVOX && Objects.equals(this.f26972EcrQTnpuWeUzy, zzaiwVar.f26972EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26973zyhKqkFVOX) + 527) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(-9223372036854775807L)) * 31) + this.f26972EcrQTnpuWeUzy.hashCode();
    }

    public final String toString() {
        long j = this.f26973zyhKqkFVOX;
        Object objValueOf = j == -9223372036854775807L ? "UNSET" : Long.valueOf(j);
        String str = this.f26972EcrQTnpuWeUzy;
        String string = objValueOf.toString();
        int length = string.length();
        String strConcat = ", title=".concat(str);
        StringBuilder sb = new StringBuilder(length + 21 + strConcat.length());
        sb.append("Chapter: startTimeMs=");
        sb.append(string);
        sb.append("");
        sb.append(strConcat);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
