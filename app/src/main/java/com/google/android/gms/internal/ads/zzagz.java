package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzahc f26782EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzahc f26783zyhKqkFVOX;

    public zzagz(zzahc zzahcVar, zzahc zzahcVar2) {
        this.f26783zyhKqkFVOX = zzahcVar;
        this.f26782EcrQTnpuWeUzy = zzahcVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagz.class == obj.getClass()) {
            zzagz zzagzVar = (zzagz) obj;
            if (this.f26783zyhKqkFVOX.equals(zzagzVar.f26783zyhKqkFVOX) && this.f26782EcrQTnpuWeUzy.equals(zzagzVar.f26782EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f26783zyhKqkFVOX.hashCode() * 31) + this.f26782EcrQTnpuWeUzy.hashCode();
    }

    public final String toString() {
        zzahc zzahcVar = this.f26783zyhKqkFVOX;
        zzahc zzahcVar2 = this.f26782EcrQTnpuWeUzy;
        String string = zzahcVar.toString();
        String strConcat = zzahcVar.equals(zzahcVar2) ? "" : ", ".concat(zzahcVar2.toString());
        StringBuilder sb = new StringBuilder(string.length() + 1 + strConcat.length() + 1);
        sb.append("[");
        sb.append(string);
        sb.append(strConcat);
        sb.append("]");
        return sb.toString();
    }
}
