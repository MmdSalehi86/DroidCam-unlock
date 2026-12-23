package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class VorbisBitArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11899EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f11900RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f11901ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f11902zyhKqkFVOX;

    public VorbisBitArray(byte[] bArr) {
        this.f11902zyhKqkFVOX = bArr;
        this.f11899EcrQTnpuWeUzy = bArr.length;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m12199EcrQTnpuWeUzy() {
        return (this.f11901ixm * 8) + this.f11900RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m12200RSAaYb(int i) {
        int i2 = this.f11901ixm;
        int iMin = Math.min(i, 8 - this.f11900RSAaYb);
        int i3 = i2 + 1;
        int i4 = ((this.f11902zyhKqkFVOX[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.f11900RSAaYb) & (255 >> (8 - iMin));
        while (iMin < i) {
            i4 |= (this.f11902zyhKqkFVOX[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << iMin;
            iMin += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m12203oBRSAaY(i);
        return i5;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m12201ixm() {
        boolean z = (((this.f11902zyhKqkFVOX[this.f11901ixm] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.f11900RSAaYb) & 1) == 1;
        m12203oBRSAaY(1);
        return z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m12202zyhKqkFVOX() {
        int i;
        int i2 = this.f11901ixm;
        Assertions.m8065qkFVOXoBRSAaY(i2 >= 0 && (i2 < (i = this.f11899EcrQTnpuWeUzy) || (i2 == i && this.f11900RSAaYb == 0)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m12203oBRSAaY(int i) {
        int i2 = i / 8;
        int i3 = this.f11901ixm + i2;
        this.f11901ixm = i3;
        int i4 = this.f11900RSAaYb + (i - (i2 * 8));
        this.f11900RSAaYb = i4;
        if (i4 > 7) {
            this.f11901ixm = i3 + 1;
            this.f11900RSAaYb = i4 - 8;
        }
        m12202zyhKqkFVOX();
    }
}
