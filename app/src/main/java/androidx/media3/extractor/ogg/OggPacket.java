package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class OggPacket {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f12597RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f12600oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final OggPageHeader f12599zyhKqkFVOX = new OggPageHeader();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f12596EcrQTnpuWeUzy = new ParsableByteArray(new byte[65025], 0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f12598ixm = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public OggPageHeader m12734EcrQTnpuWeUzy() {
        return this.f12599zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m12735RSAaYb(ExtractorInput extractorInput) {
        int i;
        Assertions.m8065qkFVOXoBRSAaY(extractorInput != null);
        if (this.f12600oBRSAaY) {
            this.f12600oBRSAaY = false;
            this.f12596EcrQTnpuWeUzy.m8251sNJMlCixm(0);
        }
        while (!this.f12600oBRSAaY) {
            if (this.f12598ixm < 0) {
                if (!this.f12599zyhKqkFVOX.m12742ixm(extractorInput) || !this.f12599zyhKqkFVOX.m12743zyhKqkFVOX(extractorInput, true)) {
                    return false;
                }
                OggPageHeader oggPageHeader = this.f12599zyhKqkFVOX;
                int iM12737zyhKqkFVOX = oggPageHeader.f12606puWeUzyhK;
                if ((oggPageHeader.f12601EcrQTnpuWeUzy & 1) == 1 && this.f12596EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY() == 0) {
                    iM12737zyhKqkFVOX += m12737zyhKqkFVOX(0);
                    i = this.f12597RSAaYb;
                } else {
                    i = 0;
                }
                if (!ExtractorUtil.m12131oBRSAaY(extractorInput, iM12737zyhKqkFVOX)) {
                    return false;
                }
                this.f12598ixm = i;
            }
            int iM12737zyhKqkFVOX2 = m12737zyhKqkFVOX(this.f12598ixm);
            int i2 = this.f12598ixm + this.f12597RSAaYb;
            if (iM12737zyhKqkFVOX2 > 0) {
                ParsableByteArray parsableByteArray = this.f12596EcrQTnpuWeUzy;
                parsableByteArray.m8254ixm(parsableByteArray.m8266qkFVOXoBRSAaY() + iM12737zyhKqkFVOX2);
                if (!ExtractorUtil.m12128RSAaYb(extractorInput, this.f12596EcrQTnpuWeUzy.m8269oBRSAaY(), this.f12596EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY(), iM12737zyhKqkFVOX2)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.f12596EcrQTnpuWeUzy;
                parsableByteArray2.m8271Cixm(parsableByteArray2.m8266qkFVOXoBRSAaY() + iM12737zyhKqkFVOX2);
                this.f12600oBRSAaY = this.f12599zyhKqkFVOX.f12603fZsNJMl[i2 + (-1)] != 255;
            }
            if (i2 == this.f12599zyhKqkFVOX.f12610qkFVOXoBRSAaY) {
                i2 = -1;
            }
            this.f12598ixm = i2;
        }
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ParsableByteArray m12736ixm() {
        return this.f12596EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m12737zyhKqkFVOX(int i) {
        int i2;
        int i3 = 0;
        this.f12597RSAaYb = 0;
        do {
            int i4 = this.f12597RSAaYb;
            int i5 = i + i4;
            OggPageHeader oggPageHeader = this.f12599zyhKqkFVOX;
            if (i5 >= oggPageHeader.f12610qkFVOXoBRSAaY) {
                break;
            }
            int[] iArr = oggPageHeader.f12603fZsNJMl;
            this.f12597RSAaYb = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m12738jtfZsNJMlC() {
        if (this.f12596EcrQTnpuWeUzy.m8269oBRSAaY().length == 65025) {
            return;
        }
        ParsableByteArray parsableByteArray = this.f12596EcrQTnpuWeUzy;
        parsableByteArray.m8248YbLdHgwGPDjtfZsN(Arrays.copyOf(parsableByteArray.m8269oBRSAaY(), Math.max(65025, this.f12596EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY())), this.f12596EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m12739oBRSAaY() {
        this.f12599zyhKqkFVOX.m12740EcrQTnpuWeUzy();
        this.f12596EcrQTnpuWeUzy.m8251sNJMlCixm(0);
        this.f12598ixm = -1;
        this.f12600oBRSAaY = false;
    }
}
