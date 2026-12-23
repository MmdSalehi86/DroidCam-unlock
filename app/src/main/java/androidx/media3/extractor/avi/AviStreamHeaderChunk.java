package androidx.media3.extractor.avi;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;

/* JADX INFO: loaded from: classes.dex */
final class AviStreamHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11966EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f11967RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11968ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11969zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f11970jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f11971oBRSAaY;

    public AviStreamHeaderChunk(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f11969zyhKqkFVOX = i;
        this.f11966EcrQTnpuWeUzy = i2;
        this.f11968ixm = i3;
        this.f11967RSAaYb = i4;
        this.f11971oBRSAaY = i5;
        this.f11970jtfZsNJMlC = i6;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static AviStreamHeaderChunk m12248ixm(ParsableByteArray parsableByteArray) {
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(12);
        int iM8241lCixm2 = parsableByteArray.m8241lCixm();
        int iM8241lCixm3 = parsableByteArray.m8241lCixm();
        int iM8241lCixm4 = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(4);
        int iM8241lCixm5 = parsableByteArray.m8241lCixm();
        int iM8241lCixm6 = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(8);
        return new AviStreamHeaderChunk(iM8241lCixm, iM8241lCixm2, iM8241lCixm3, iM8241lCixm4, iM8241lCixm5, iM8241lCixm6);
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1752331379;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m12250zyhKqkFVOX() {
        return Util.m8361XoBRSAaYbLdH(this.f11971oBRSAaY, ((long) this.f11968ixm) * 1000000, this.f11967RSAaYb);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m12249EcrQTnpuWeUzy() {
        int i = this.f11969zyhKqkFVOX;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        Log.m8166puWeUzyhK("AviStreamHeaderChunk", GbCuehJmsKna.GgvoSe + Integer.toHexString(this.f11969zyhKqkFVOX));
        return -1;
    }
}
