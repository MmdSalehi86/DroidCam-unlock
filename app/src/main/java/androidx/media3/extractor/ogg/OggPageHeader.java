package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;

/* JADX INFO: loaded from: classes.dex */
final class OggPageHeader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f12601EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f12602RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f12604lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f12605ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f12606puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f12607zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f12609jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f12610qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f12611oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int[] f12603fZsNJMl = new int[255];

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ParsableByteArray f12608YbLdHgwGPDjtfZsN = new ParsableByteArray(255);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m12740EcrQTnpuWeUzy() {
        this.f12607zyhKqkFVOX = 0;
        this.f12601EcrQTnpuWeUzy = 0;
        this.f12605ixm = 0L;
        this.f12602RSAaYb = 0L;
        this.f12611oBRSAaY = 0L;
        this.f12609jtfZsNJMlC = 0L;
        this.f12610qkFVOXoBRSAaY = 0;
        this.f12606puWeUzyhK = 0;
        this.f12604lCixm = 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m12741RSAaYb(ExtractorInput extractorInput, long j) {
        Assertions.m8063zyhKqkFVOX(extractorInput.getPosition() == extractorInput.mo12093jtfZsNJMlC());
        this.f12608YbLdHgwGPDjtfZsN.m8251sNJMlCixm(4);
        while (true) {
            if ((j != -1 && extractorInput.getPosition() + 4 >= j) || !ExtractorUtil.m12127EcrQTnpuWeUzy(extractorInput, this.f12608YbLdHgwGPDjtfZsN.m8269oBRSAaY(), 0, 4, true)) {
                break;
            }
            this.f12608YbLdHgwGPDjtfZsN.m8246x6428a58a(0);
            if (this.f12608YbLdHgwGPDjtfZsN.m8239XoBRSAaYbLdHgw() == 1332176723) {
                extractorInput.mo12082fZsNJMl();
                return true;
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
        }
        do {
            if (j != -1 && extractorInput.getPosition() >= j) {
                break;
            }
        } while (extractorInput.mo12090zyhKqkFVOX(1) != -1);
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m12742ixm(ExtractorInput extractorInput) {
        return m12741RSAaYb(extractorInput, -1L);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m12743zyhKqkFVOX(ExtractorInput extractorInput, boolean z) throws ParserException {
        m12740EcrQTnpuWeUzy();
        this.f12608YbLdHgwGPDjtfZsN.m8251sNJMlCixm(27);
        if (!ExtractorUtil.m12127EcrQTnpuWeUzy(extractorInput, this.f12608YbLdHgwGPDjtfZsN.m8269oBRSAaY(), 0, 27, z) || this.f12608YbLdHgwGPDjtfZsN.m8239XoBRSAaYbLdHgw() != 1332176723) {
            return false;
        }
        int iM8236EcrQTnpuWeU = this.f12608YbLdHgwGPDjtfZsN.m8236EcrQTnpuWeU();
        this.f12607zyhKqkFVOX = iM8236EcrQTnpuWeU;
        if (iM8236EcrQTnpuWeU != 0) {
            if (z) {
                return false;
            }
            throw ParserException.m7661ixm("unsupported bit stream revision");
        }
        this.f12601EcrQTnpuWeUzy = this.f12608YbLdHgwGPDjtfZsN.m8236EcrQTnpuWeU();
        this.f12605ixm = this.f12608YbLdHgwGPDjtfZsN.m8265xm();
        this.f12602RSAaYb = this.f12608YbLdHgwGPDjtfZsN.m8263AaYbLdHgwGPDjtfZ();
        this.f12611oBRSAaY = this.f12608YbLdHgwGPDjtfZsN.m8263AaYbLdHgwGPDjtfZ();
        this.f12609jtfZsNJMlC = this.f12608YbLdHgwGPDjtfZsN.m8263AaYbLdHgwGPDjtfZ();
        int iM8236EcrQTnpuWeU2 = this.f12608YbLdHgwGPDjtfZsN.m8236EcrQTnpuWeU();
        this.f12610qkFVOXoBRSAaY = iM8236EcrQTnpuWeU2;
        this.f12606puWeUzyhK = iM8236EcrQTnpuWeU2 + 27;
        this.f12608YbLdHgwGPDjtfZsN.m8251sNJMlCixm(iM8236EcrQTnpuWeU2);
        if (!ExtractorUtil.m12127EcrQTnpuWeUzy(extractorInput, this.f12608YbLdHgwGPDjtfZsN.m8269oBRSAaY(), 0, this.f12610qkFVOXoBRSAaY, z)) {
            return false;
        }
        for (int i = 0; i < this.f12610qkFVOXoBRSAaY; i++) {
            this.f12603fZsNJMl[i] = this.f12608YbLdHgwGPDjtfZsN.m8236EcrQTnpuWeU();
            this.f12604lCixm += this.f12603fZsNJMl[i];
        }
        return true;
    }
}
