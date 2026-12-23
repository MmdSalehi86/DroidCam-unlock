package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.ExtractorInput;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class DefaultEbmlReader implements EbmlReader {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public EbmlProcessor f12198RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f12201jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f12202qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f12203oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f12200zyhKqkFVOX = new byte[8];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayDeque f12197EcrQTnpuWeUzy = new ArrayDeque();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VarintReader f12199ixm = new VarintReader();

    public static final class MasterElement {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f12204EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12205zyhKqkFVOX;

        public MasterElement(int i, long j) {
            this.f12205zyhKqkFVOX = i;
            this.f12204EcrQTnpuWeUzy = j;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m12443jtfZsNJMlC(ExtractorInput extractorInput, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        extractorInput.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public void reset() {
        this.f12203oBRSAaY = 0;
        this.f12197EcrQTnpuWeUzy.clear();
        this.f12199ixm.m12513oBRSAaY();
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo12444EcrQTnpuWeUzy(EbmlProcessor ebmlProcessor) {
        this.f12198RSAaYb = ebmlProcessor;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final double m12445RSAaYb(ExtractorInput extractorInput, int i) {
        long jM12448oBRSAaY = m12448oBRSAaY(extractorInput, i);
        return i == 4 ? Float.intBitsToFloat((int) jM12448oBRSAaY) : Double.longBitsToDouble(jM12448oBRSAaY);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m12446ixm(ExtractorInput extractorInput) {
        extractorInput.mo12082fZsNJMl();
        while (true) {
            extractorInput.mo12092zyhKq(this.f12200zyhKqkFVOX, 0, 4);
            int iM12509ixm = VarintReader.m12509ixm(this.f12200zyhKqkFVOX[0]);
            if (iM12509ixm != -1 && iM12509ixm <= 4) {
                int iM12510zyhKqkFVOX = (int) VarintReader.m12510zyhKqkFVOX(this.f12200zyhKqkFVOX, iM12509ixm, false);
                if (this.f12198RSAaYb.mo12453ixm(iM12510zyhKqkFVOX)) {
                    extractorInput.mo12091YbLdHgwGPDjtfZsN(iM12509ixm);
                    return iM12510zyhKqkFVOX;
                }
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
        }
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo12447zyhKqkFVOX(ExtractorInput extractorInput) throws ParserException {
        Assertions.m8060lCixm(this.f12198RSAaYb);
        while (true) {
            MasterElement masterElement = (MasterElement) this.f12197EcrQTnpuWeUzy.peek();
            if (masterElement != null && extractorInput.getPosition() >= masterElement.f12204EcrQTnpuWeUzy) {
                this.f12198RSAaYb.mo12455zyhKqkFVOX(((MasterElement) this.f12197EcrQTnpuWeUzy.pop()).f12205zyhKqkFVOX);
                return true;
            }
            if (this.f12203oBRSAaY == 0) {
                long jM12512RSAaYb = this.f12199ixm.m12512RSAaYb(extractorInput, true, false, 4);
                if (jM12512RSAaYb == -2) {
                    jM12512RSAaYb = m12446ixm(extractorInput);
                }
                if (jM12512RSAaYb == -1) {
                    return false;
                }
                this.f12201jtfZsNJMlC = (int) jM12512RSAaYb;
                this.f12203oBRSAaY = 1;
            }
            if (this.f12203oBRSAaY == 1) {
                this.f12202qkFVOXoBRSAaY = this.f12199ixm.m12512RSAaYb(extractorInput, false, true, 8);
                this.f12203oBRSAaY = 2;
            }
            int iMo12451EcrQTnpuWeUzy = this.f12198RSAaYb.mo12451EcrQTnpuWeUzy(this.f12201jtfZsNJMlC);
            if (iMo12451EcrQTnpuWeUzy != 0) {
                if (iMo12451EcrQTnpuWeUzy == 1) {
                    long position = extractorInput.getPosition();
                    this.f12197EcrQTnpuWeUzy.push(new MasterElement(this.f12201jtfZsNJMlC, this.f12202qkFVOXoBRSAaY + position));
                    this.f12198RSAaYb.mo12457qkFVOXoBRSAaY(this.f12201jtfZsNJMlC, position, this.f12202qkFVOXoBRSAaY);
                    this.f12203oBRSAaY = 0;
                    return true;
                }
                if (iMo12451EcrQTnpuWeUzy == 2) {
                    long j = this.f12202qkFVOXoBRSAaY;
                    if (j <= 8) {
                        this.f12198RSAaYb.mo12454puWeUzyhK(this.f12201jtfZsNJMlC, m12448oBRSAaY(extractorInput, (int) j));
                        this.f12203oBRSAaY = 0;
                        return true;
                    }
                    throw ParserException.m7662zyhKqkFVOX("Invalid integer size: " + this.f12202qkFVOXoBRSAaY, null);
                }
                if (iMo12451EcrQTnpuWeUzy == 3) {
                    long j2 = this.f12202qkFVOXoBRSAaY;
                    if (j2 <= 2147483647L) {
                        this.f12198RSAaYb.mo12452RSAaYb(this.f12201jtfZsNJMlC, m12443jtfZsNJMlC(extractorInput, (int) j2));
                        this.f12203oBRSAaY = 0;
                        return true;
                    }
                    throw ParserException.m7662zyhKqkFVOX("String element size: " + this.f12202qkFVOXoBRSAaY, null);
                }
                if (iMo12451EcrQTnpuWeUzy == 4) {
                    this.f12198RSAaYb.mo12456jtfZsNJMlC(this.f12201jtfZsNJMlC, (int) this.f12202qkFVOXoBRSAaY, extractorInput);
                    this.f12203oBRSAaY = 0;
                    return true;
                }
                if (iMo12451EcrQTnpuWeUzy != 5) {
                    throw ParserException.m7662zyhKqkFVOX("Invalid element type " + iMo12451EcrQTnpuWeUzy, null);
                }
                long j3 = this.f12202qkFVOXoBRSAaY;
                if (j3 == 4 || j3 == 8) {
                    this.f12198RSAaYb.mo12458oBRSAaY(this.f12201jtfZsNJMlC, m12445RSAaYb(extractorInput, (int) j3));
                    this.f12203oBRSAaY = 0;
                    return true;
                }
                throw ParserException.m7662zyhKqkFVOX("Invalid float size: " + this.f12202qkFVOXoBRSAaY, null);
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN((int) this.f12202qkFVOXoBRSAaY);
            this.f12203oBRSAaY = 0;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m12448oBRSAaY(ExtractorInput extractorInput, int i) {
        extractorInput.readFully(this.f12200zyhKqkFVOX, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.f12200zyhKqkFVOX[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        return j;
    }
}
