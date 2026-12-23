package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhnu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zziaz f42635EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Class f42636zyhKqkFVOX;

    public /* synthetic */ zzhnu(Class cls, zziaz zziazVar, byte[] bArr) {
        this.f42636zyhKqkFVOX = cls;
        this.f42635EcrQTnpuWeUzy = zziazVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhnu)) {
            return false;
        }
        zzhnu zzhnuVar = (zzhnu) obj;
        return zzhnuVar.f42636zyhKqkFVOX.equals(this.f42636zyhKqkFVOX) && zzhnuVar.f42635EcrQTnpuWeUzy.equals(this.f42635EcrQTnpuWeUzy);
    }

    public final int hashCode() {
        return Objects.hash(this.f42636zyhKqkFVOX, this.f42635EcrQTnpuWeUzy);
    }

    public final String toString() {
        zziaz zziazVar = this.f42635EcrQTnpuWeUzy;
        String simpleName = this.f42636zyhKqkFVOX.getSimpleName();
        String strValueOf = String.valueOf(zziazVar);
        StringBuilder sb = new StringBuilder(simpleName.length() + 21 + strValueOf.length());
        sb.append(simpleName);
        sb.append(", object identifier: ");
        sb.append(strValueOf);
        return sb.toString();
    }
}
