package androidx.media3.extractor.mp3;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes.dex */
final class XingFrame {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f12365EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f12366RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f12367ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MpegAudioUtil.Header f12368zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long[] f12369jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f12370oBRSAaY;

    public XingFrame(MpegAudioUtil.Header header, long j, long j2, long[] jArr, int i, int i2) {
        this.f12368zyhKqkFVOX = new MpegAudioUtil.Header(header);
        this.f12365EcrQTnpuWeUzy = j;
        this.f12367ixm = j2;
        this.f12369jtfZsNJMlC = jArr;
        this.f12366RSAaYb = i;
        this.f12370oBRSAaY = i2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static XingFrame m12540EcrQTnpuWeUzy(MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        long[] jArr;
        int i;
        int i2;
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        int iM8247OXoBRSAa = (iM8268zyhKqkFVOX & 1) != 0 ? parsableByteArray.m8247OXoBRSAa() : -1;
        long jM8239XoBRSAaYbLdHgw = (iM8268zyhKqkFVOX & 2) != 0 ? parsableByteArray.m8239XoBRSAaYbLdHgw() : -1L;
        if ((iM8268zyhKqkFVOX & 4) == 4) {
            jArr = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr[i3] = parsableByteArray.m8236EcrQTnpuWeU();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iM8268zyhKqkFVOX & 8) != 0) {
            parsableByteArray.m8261ixm(4);
        }
        if (parsableByteArray.m8258zyhKqkFVOX() >= 24) {
            parsableByteArray.m8261ixm(21);
            int iM8242eUzyhK = parsableByteArray.m8242eUzyhK();
            i2 = iM8242eUzyhK & 4095;
            i = (16773120 & iM8242eUzyhK) >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new XingFrame(header, iM8247OXoBRSAa, jM8239XoBRSAaYbLdHgw, jArr2, i, i2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m12541zyhKqkFVOX() {
        long j = this.f12365EcrQTnpuWeUzy;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        MpegAudioUtil.Header header = this.f12368zyhKqkFVOX;
        return Util.m8392npuWeUzy((j * ((long) header.f11869qkFVOXoBRSAaY)) - 1, header.f11865RSAaYb);
    }
}
