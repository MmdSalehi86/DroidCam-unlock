package com.google.android.gms.internal.ads;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.DE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaix implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f26974EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f26975RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f26976ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f26977zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f26978oBRSAaY;

    public zzaix(long j, long j2, long j3, long j4, long j5) {
        this.f26977zyhKqkFVOX = j;
        this.f26974EcrQTnpuWeUzy = j2;
        this.f26976ixm = j3;
        this.f26975RSAaYb = j4;
        this.f26978oBRSAaY = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaix.class == obj.getClass()) {
            zzaix zzaixVar = (zzaix) obj;
            if (this.f26977zyhKqkFVOX == zzaixVar.f26977zyhKqkFVOX && this.f26974EcrQTnpuWeUzy == zzaixVar.f26974EcrQTnpuWeUzy && this.f26976ixm == zzaixVar.f26976ixm && this.f26975RSAaYb == zzaixVar.f26975RSAaYb && this.f26978oBRSAaY == zzaixVar.f26978oBRSAaY) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26977zyhKqkFVOX) + 527) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26974EcrQTnpuWeUzy)) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26976ixm)) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26975RSAaYb)) * 31) + AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.f26978oBRSAaY);
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }

    public final String toString() {
        long j = this.f26977zyhKqkFVOX;
        int length = String.valueOf(j).length();
        long j2 = this.f26974EcrQTnpuWeUzy;
        int length2 = String.valueOf(j2).length();
        long j3 = this.f26976ixm;
        int length3 = String.valueOf(j3).length();
        long j4 = this.f26975RSAaYb;
        int length4 = String.valueOf(j4).length();
        long j5 = this.f26978oBRSAaY;
        StringBuilder sb = new StringBuilder(length + 54 + length2 + 31 + length3 + 21 + length4 + 12 + String.valueOf(j5).length());
        sb.append(JmghxPSwNM.KPflMPa);
        sb.append(j);
        sb.append(", photoSize=");
        sb.append(j2);
        sb.append(", photoPresentationTimestampUs=");
        sb.append(j3);
        sb.append(", videoStartPosition=");
        sb.append(j4);
        sb.append(", videoSize=");
        sb.append(j5);
        return sb.toString();
    }
}
