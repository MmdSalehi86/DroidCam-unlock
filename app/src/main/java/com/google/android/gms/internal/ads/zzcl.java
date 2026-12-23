package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcl {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzcl f31996oBRSAaY = new zzcl(-1, -1, -1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f31997EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f31998RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f31999ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f32000zyhKqkFVOX;

    public zzcl(int i, int i2, int i3) {
        this.f32000zyhKqkFVOX = i;
        this.f31997EcrQTnpuWeUzy = i2;
        this.f31999ixm = i3;
        this.f31998RSAaYb = zzfl.m35673RSAaYb(i3) ? zzfl.m35711qkFVOXoBRSAaY(i3) * i2 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcl)) {
            return false;
        }
        zzcl zzclVar = (zzcl) obj;
        return this.f32000zyhKqkFVOX == zzclVar.f32000zyhKqkFVOX && this.f31997EcrQTnpuWeUzy == zzclVar.f31997EcrQTnpuWeUzy && this.f31999ixm == zzclVar.f31999ixm;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f32000zyhKqkFVOX), Integer.valueOf(this.f31997EcrQTnpuWeUzy), Integer.valueOf(this.f31999ixm));
    }

    public final String toString() {
        int i = this.f32000zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f31997EcrQTnpuWeUzy;
        int length2 = String.valueOf(i2).length();
        int i3 = this.f31999ixm;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 11 + String.valueOf(i3).length() + 1);
        sb.append("AudioFormat[sampleRate=");
        sb.append(i);
        sb.append(", channelCount=");
        sb.append(i2);
        sb.append(", encoding=");
        sb.append(i3);
        sb.append("]");
        return sb.toString();
    }
}
