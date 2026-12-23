package com.google.android.gms.ads.internal.util;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final double f24453EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final double f24454RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final double f24455ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f24456zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f24457oBRSAaY;

    public zzbd(String str, double d, double d2, double d3, int i) {
        this.f24456zyhKqkFVOX = str;
        this.f24455ixm = d;
        this.f24453EcrQTnpuWeUzy = d2;
        this.f24454RSAaYb = d3;
        this.f24457oBRSAaY = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        return Objects.m28473zyhKqkFVOX(this.f24456zyhKqkFVOX, zzbdVar.f24456zyhKqkFVOX) && this.f24453EcrQTnpuWeUzy == zzbdVar.f24453EcrQTnpuWeUzy && this.f24455ixm == zzbdVar.f24455ixm && this.f24457oBRSAaY == zzbdVar.f24457oBRSAaY && Double.compare(this.f24454RSAaYb, zzbdVar.f24454RSAaYb) == 0;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f24456zyhKqkFVOX, Double.valueOf(this.f24453EcrQTnpuWeUzy), Double.valueOf(this.f24455ixm), Double.valueOf(this.f24454RSAaYb), Integer.valueOf(this.f24457oBRSAaY));
    }

    public final String toString() {
        return Objects.m28472ixm(this).m28474zyhKqkFVOX("name", this.f24456zyhKqkFVOX).m28474zyhKqkFVOX("minBound", Double.valueOf(this.f24455ixm)).m28474zyhKqkFVOX("maxBound", Double.valueOf(this.f24453EcrQTnpuWeUzy)).m28474zyhKqkFVOX("percent", Double.valueOf(this.f24454RSAaYb)).m28474zyhKqkFVOX("count", Integer.valueOf(this.f24457oBRSAaY)).toString();
    }
}
