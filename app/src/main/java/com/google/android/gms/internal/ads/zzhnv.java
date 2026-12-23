package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhnv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Class f42637EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Class f42638zyhKqkFVOX;

    public /* synthetic */ zzhnv(Class cls, Class cls2, byte[] bArr) {
        this.f42638zyhKqkFVOX = cls;
        this.f42637EcrQTnpuWeUzy = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhnv)) {
            return false;
        }
        zzhnv zzhnvVar = (zzhnv) obj;
        return zzhnvVar.f42638zyhKqkFVOX.equals(this.f42638zyhKqkFVOX) && zzhnvVar.f42637EcrQTnpuWeUzy.equals(this.f42637EcrQTnpuWeUzy);
    }

    public final int hashCode() {
        return Objects.hash(this.f42638zyhKqkFVOX, this.f42637EcrQTnpuWeUzy);
    }

    public final String toString() {
        Class cls = this.f42637EcrQTnpuWeUzy;
        String simpleName = this.f42638zyhKqkFVOX.getSimpleName();
        String simpleName2 = cls.getSimpleName();
        StringBuilder sb = new StringBuilder(simpleName.length() + 26 + simpleName2.length());
        sb.append(simpleName);
        sb.append(" with serialization type: ");
        sb.append(simpleName2);
        return sb.toString();
    }
}
