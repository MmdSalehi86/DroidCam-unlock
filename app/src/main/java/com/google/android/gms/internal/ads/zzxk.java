package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f45070EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f45071RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f45072ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f45073zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f45074oBRSAaY;

    public zzxk(Object obj, int i, int i2, long j, int i3) {
        this.f45073zyhKqkFVOX = obj;
        this.f45070EcrQTnpuWeUzy = i;
        this.f45072ixm = i2;
        this.f45071RSAaYb = j;
        this.f45074oBRSAaY = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxk)) {
            return false;
        }
        zzxk zzxkVar = (zzxk) obj;
        return this.f45073zyhKqkFVOX.equals(zzxkVar.f45073zyhKqkFVOX) && this.f45070EcrQTnpuWeUzy == zzxkVar.f45070EcrQTnpuWeUzy && this.f45072ixm == zzxkVar.f45072ixm && this.f45071RSAaYb == zzxkVar.f45071RSAaYb && this.f45074oBRSAaY == zzxkVar.f45074oBRSAaY;
    }

    public final int hashCode() {
        return ((((((((this.f45073zyhKqkFVOX.hashCode() + 527) * 31) + this.f45070EcrQTnpuWeUzy) * 31) + this.f45072ixm) * 31) + ((int) this.f45071RSAaYb)) * 31) + this.f45074oBRSAaY;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m41252EcrQTnpuWeUzy() {
        return this.f45070EcrQTnpuWeUzy != -1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzxk m41253zyhKqkFVOX(Object obj) {
        return this.f45073zyhKqkFVOX.equals(obj) ? this : new zzxk(obj, this.f45070EcrQTnpuWeUzy, this.f45072ixm, this.f45071RSAaYb, this.f45074oBRSAaY);
    }

    public zzxk(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    public zzxk(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public zzxk(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }
}
