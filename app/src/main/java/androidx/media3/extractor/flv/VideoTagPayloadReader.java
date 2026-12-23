package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
final class VideoTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f12034EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f12035RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12036ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f12037jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f12038qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f12039oBRSAaY;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
        this.f12034EcrQTnpuWeUzy = new ParsableByteArray(NalUnitUtil.f8259zyhKqkFVOX);
        this.f12036ixm = new ParsableByteArray(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo12287EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i = (iM8236EcrQTnpuWeU >> 4) & 15;
        int i2 = iM8236EcrQTnpuWeU & 15;
        if (i2 == 7) {
            this.f12038qkFVOXoBRSAaY = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo12288ixm(ParsableByteArray parsableByteArray, long j) throws ParserException {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        long jM8267OXoBRSAaYbL = j + (((long) parsableByteArray.m8267OXoBRSAaYbL()) * 1000);
        if (iM8236EcrQTnpuWeU == 0 && !this.f12039oBRSAaY) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.m8258zyhKqkFVOX()]);
            parsableByteArray.m8227DjtfZs(parsableByteArray2.m8269oBRSAaY(), 0, parsableByteArray.m8258zyhKqkFVOX());
            AvcConfig avcConfigM12032EcrQTnpuWeUzy = AvcConfig.m12032EcrQTnpuWeUzy(parsableByteArray2);
            this.f12035RSAaYb = avcConfigM12032EcrQTnpuWeUzy.f11718EcrQTnpuWeUzy;
            this.f12033zyhKqkFVOX.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH("video/avc").m7447xb13f1487(avcConfigM12032EcrQTnpuWeUzy.f11719DjtfZs).m7475oBRSAaYbLdHgwGPD(avcConfigM12032EcrQTnpuWeUzy.f11723ixm).m7474tfZsNJMlCixm(avcConfigM12032EcrQTnpuWeUzy.f11720RSAaYb).m7444EcrQTnpuW(avcConfigM12032EcrQTnpuWeUzy.f11726YbLdHgwGPDjtfZsN).m7445(avcConfigM12032EcrQTnpuWeUzy.f11725zyhKqkFVOX).m7454eUzyhK());
            this.f12039oBRSAaY = true;
            return false;
        }
        if (iM8236EcrQTnpuWeU != 1 || !this.f12039oBRSAaY) {
            return false;
        }
        int i = this.f12038qkFVOXoBRSAaY == 1 ? 1 : 0;
        if (!this.f12037jtfZsNJMlC && i == 0) {
            return false;
        }
        byte[] bArrM8269oBRSAaY = this.f12036ixm.m8269oBRSAaY();
        bArrM8269oBRSAaY[0] = 0;
        bArrM8269oBRSAaY[1] = 0;
        bArrM8269oBRSAaY[2] = 0;
        int i2 = 4 - this.f12035RSAaYb;
        int i3 = 0;
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            parsableByteArray.m8227DjtfZs(this.f12036ixm.m8269oBRSAaY(), i2, this.f12035RSAaYb);
            this.f12036ixm.m8246x6428a58a(0);
            int iM8247OXoBRSAa = this.f12036ixm.m8247OXoBRSAa();
            this.f12034EcrQTnpuWeUzy.m8246x6428a58a(0);
            this.f12033zyhKqkFVOX.mo11070RSAaYb(this.f12034EcrQTnpuWeUzy, 4);
            this.f12033zyhKqkFVOX.mo11070RSAaYb(parsableByteArray, iM8247OXoBRSAa);
            i3 = i3 + 4 + iM8247OXoBRSAa;
        }
        this.f12033zyhKqkFVOX.mo9274jtfZsNJMlC(jM8267OXoBRSAaYbL, i, i3, 0, null);
        this.f12037jtfZsNJMlC = true;
        return true;
    }
}
