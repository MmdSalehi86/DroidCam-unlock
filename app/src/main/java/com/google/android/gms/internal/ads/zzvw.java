package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class zzvw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f44985EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f44986ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f44987zyhKqkFVOX;

    public zzvw(String str, boolean z, boolean z2) {
        this.f44987zyhKqkFVOX = str;
        this.f44985EcrQTnpuWeUzy = z;
        this.f44986ixm = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zzvw.class) {
            zzvw zzvwVar = (zzvw) obj;
            if (TextUtils.equals(this.f44987zyhKqkFVOX, zzvwVar.f44987zyhKqkFVOX) && this.f44985EcrQTnpuWeUzy == zzvwVar.f44985EcrQTnpuWeUzy && this.f44986ixm == zzvwVar.f44986ixm) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f44987zyhKqkFVOX.hashCode() + 31) * 31) + (true != this.f44985EcrQTnpuWeUzy ? 1237 : 1231)) * 31) + (true != this.f44986ixm ? 1237 : 1231);
    }
}
