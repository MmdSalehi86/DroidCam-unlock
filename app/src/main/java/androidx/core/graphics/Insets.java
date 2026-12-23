package androidx.core.graphics;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class Insets {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Insets f4906oBRSAaY = new Insets(0, 0, 0, 0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f4907EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f4908RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f4909ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f4910zyhKqkFVOX;

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static android.graphics.Insets m4244zyhKqkFVOX(int i, int i2, int i3, int i4) {
            return android.graphics.Insets.of(i, i2, i3, i4);
        }
    }

    public Insets(int i, int i2, int i3, int i4) {
        this.f4910zyhKqkFVOX = i;
        this.f4907EcrQTnpuWeUzy = i2;
        this.f4909ixm = i3;
        this.f4908RSAaYb = i4;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Insets m4239EcrQTnpuWeUzy(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f4906oBRSAaY : new Insets(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Insets m4240RSAaYb(android.graphics.Insets insets) {
        return m4239EcrQTnpuWeUzy(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Insets m4241ixm(Rect rect) {
        return m4239EcrQTnpuWeUzy(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Insets m4242zyhKqkFVOX(Insets insets, Insets insets2) {
        return m4239EcrQTnpuWeUzy(Math.max(insets.f4910zyhKqkFVOX, insets2.f4910zyhKqkFVOX), Math.max(insets.f4907EcrQTnpuWeUzy, insets2.f4907EcrQTnpuWeUzy), Math.max(insets.f4909ixm, insets2.f4909ixm), Math.max(insets.f4908RSAaYb, insets2.f4908RSAaYb));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Insets.class != obj.getClass()) {
            return false;
        }
        Insets insets = (Insets) obj;
        return this.f4908RSAaYb == insets.f4908RSAaYb && this.f4910zyhKqkFVOX == insets.f4910zyhKqkFVOX && this.f4909ixm == insets.f4909ixm && this.f4907EcrQTnpuWeUzy == insets.f4907EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return (((((this.f4910zyhKqkFVOX * 31) + this.f4907EcrQTnpuWeUzy) * 31) + this.f4909ixm) * 31) + this.f4908RSAaYb;
    }

    public String toString() {
        return "Insets{left=" + this.f4910zyhKqkFVOX + ", top=" + this.f4907EcrQTnpuWeUzy + ", right=" + this.f4909ixm + ", bottom=" + this.f4908RSAaYb + '}';
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public android.graphics.Insets m4243oBRSAaY() {
        return Api29Impl.m4244zyhKqkFVOX(this.f4910zyhKqkFVOX, this.f4907EcrQTnpuWeUzy, this.f4909ixm, this.f4908RSAaYb);
    }
}
