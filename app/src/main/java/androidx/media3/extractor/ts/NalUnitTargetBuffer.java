package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class NalUnitTargetBuffer {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f13319EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public byte[] f13320RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f13321ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f13322zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f13323oBRSAaY;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f13322zyhKqkFVOX = i;
        byte[] bArr = new byte[i2 + 3];
        this.f13320RSAaYb = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m13255EcrQTnpuWeUzy(int i) {
        if (!this.f13319EcrQTnpuWeUzy) {
            return false;
        }
        this.f13323oBRSAaY -= i;
        this.f13319EcrQTnpuWeUzy = false;
        this.f13321ixm = true;
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m13256RSAaYb() {
        this.f13319EcrQTnpuWeUzy = false;
        this.f13321ixm = false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m13257ixm() {
        return this.f13321ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13258zyhKqkFVOX(byte[] bArr, int i, int i2) {
        if (this.f13319EcrQTnpuWeUzy) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f13320RSAaYb;
            int length = bArr2.length;
            int i4 = this.f13323oBRSAaY;
            if (length < i4 + i3) {
                this.f13320RSAaYb = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f13320RSAaYb, this.f13323oBRSAaY, i3);
            this.f13323oBRSAaY += i3;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m13259oBRSAaY(int i) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f13319EcrQTnpuWeUzy);
        boolean z = i == this.f13322zyhKqkFVOX;
        this.f13319EcrQTnpuWeUzy = z;
        if (z) {
            this.f13323oBRSAaY = 3;
            this.f13321ixm = false;
        }
    }
}
