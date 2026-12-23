package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f26801EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f26802RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f26803ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f26804zyhKqkFVOX;

    public zzahj(int i, byte[] bArr, int i2, int i3) {
        this.f26804zyhKqkFVOX = i;
        this.f26801EcrQTnpuWeUzy = bArr;
        this.f26803ixm = i2;
        this.f26802RSAaYb = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahj.class == obj.getClass()) {
            zzahj zzahjVar = (zzahj) obj;
            if (this.f26804zyhKqkFVOX == zzahjVar.f26804zyhKqkFVOX && this.f26803ixm == zzahjVar.f26803ixm && this.f26802RSAaYb == zzahjVar.f26802RSAaYb && Arrays.equals(this.f26801EcrQTnpuWeUzy, zzahjVar.f26801EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f26804zyhKqkFVOX * 31) + Arrays.hashCode(this.f26801EcrQTnpuWeUzy)) * 31) + this.f26803ixm) * 31) + this.f26802RSAaYb;
    }
}
