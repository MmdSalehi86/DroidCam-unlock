package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhnh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Class f42615EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Class f42616zyhKqkFVOX;

    public /* synthetic */ zzhnh(Class cls, Class cls2, byte[] bArr) {
        this.f42616zyhKqkFVOX = cls;
        this.f42615EcrQTnpuWeUzy = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhnh)) {
            return false;
        }
        zzhnh zzhnhVar = (zzhnh) obj;
        return zzhnhVar.f42616zyhKqkFVOX.equals(this.f42616zyhKqkFVOX) && zzhnhVar.f42615EcrQTnpuWeUzy.equals(this.f42615EcrQTnpuWeUzy);
    }

    public final int hashCode() {
        return Objects.hash(this.f42616zyhKqkFVOX, this.f42615EcrQTnpuWeUzy);
    }

    public final String toString() {
        Class cls = this.f42615EcrQTnpuWeUzy;
        String simpleName = this.f42616zyhKqkFVOX.getSimpleName();
        String simpleName2 = cls.getSimpleName();
        StringBuilder sb = new StringBuilder(simpleName.length() + 22 + simpleName2.length());
        sb.append(simpleName);
        sb.append(" with primitive type: ");
        sb.append(simpleName2);
        return sb.toString();
    }
}
