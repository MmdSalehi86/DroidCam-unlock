package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzv f43784EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f43785RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzv f43786ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f43787zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f43788oBRSAaY;

    public zzjc(String str, zzv zzvVar, zzv zzvVar2, int i, int i2) {
        boolean z;
        if (i != 0) {
            z = false;
            if (i2 == 0) {
                i2 = 0;
                z = true;
            }
        } else {
            z = true;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        zzgtj.m37387zyhKqkFVOX(true ^ TextUtils.isEmpty(str));
        this.f43787zyhKqkFVOX = str;
        this.f43784EcrQTnpuWeUzy = zzvVar;
        zzvVar2.getClass();
        this.f43786ixm = zzvVar2;
        this.f43785RSAaYb = i;
        this.f43788oBRSAaY = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzjc.class == obj.getClass()) {
            zzjc zzjcVar = (zzjc) obj;
            if (this.f43785RSAaYb == zzjcVar.f43785RSAaYb && this.f43788oBRSAaY == zzjcVar.f43788oBRSAaY && this.f43787zyhKqkFVOX.equals(zzjcVar.f43787zyhKqkFVOX) && this.f43784EcrQTnpuWeUzy.equals(zzjcVar.f43784EcrQTnpuWeUzy) && this.f43786ixm.equals(zzjcVar.f43786ixm)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f43785RSAaYb + 527) * 31) + this.f43788oBRSAaY) * 31) + this.f43787zyhKqkFVOX.hashCode()) * 31) + this.f43784EcrQTnpuWeUzy.hashCode()) * 31) + this.f43786ixm.hashCode();
    }
}
