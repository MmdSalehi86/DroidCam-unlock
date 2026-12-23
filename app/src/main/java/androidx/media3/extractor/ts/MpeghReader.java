package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
public final class MpeghReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f13292DjtfZs;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13296lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f13297lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f13298DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13299RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f13305YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f13306zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TrackOutput f13307jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f13311oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f13293RSAaYb = 0;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f13304zyhKqkFVOX = new ParsableByteArray(new byte[15], 2);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableBitArray f13291EcrQTnpuWeUzy = new ParsableBitArray();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13302ixm = new ParsableByteArray();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public MpeghUtil.MhasPacketHeader f13295EcrQTnpuWeU = new MpeghUtil.MhasPacketHeader();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f13310zyhKqkFVOX = -2147483647;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f13309OXoBRSAaYbL = -1;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f13301ixm = -1;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13294fZsNJMl = true;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f13300qkFVOXoB = true;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public double f13308qkFVOXoBRSAaY = -9.223372036854776E18d;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public double f13303puWeUzyhK = -9.223372036854776E18d;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    private boolean m13232YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray) {
        int i = this.f13305YbLdHgwGPDjtfZsN;
        if ((i & 2) == 0) {
            parsableByteArray.m8246x6428a58a(parsableByteArray.m8266qkFVOXoBRSAaY());
            return false;
        }
        if ((i & 4) != 0) {
            return true;
        }
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i2 = this.f13292DjtfZs << 8;
            this.f13292DjtfZs = i2;
            int iM8236EcrQTnpuWeU = i2 | parsableByteArray.m8236EcrQTnpuWeU();
            this.f13292DjtfZs = iM8236EcrQTnpuWeU;
            if (MpeghUtil.m13254oBRSAaY(iM8236EcrQTnpuWeU)) {
                parsableByteArray.m8246x6428a58a(parsableByteArray.m8264jtfZsNJMlC() - 3);
                this.f13292DjtfZs = 0;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m8060lCixm(this.f13307jtfZsNJMlC);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13293RSAaYb;
            if (i != 0) {
                if (i == 1) {
                    m13237jtfZsNJMlC(parsableByteArray, this.f13304zyhKqkFVOX, false);
                    if (this.f13304zyhKqkFVOX.m8258zyhKqkFVOX() != 0) {
                        this.f13300qkFVOXoB = false;
                    } else if (m13235lCixm()) {
                        this.f13304zyhKqkFVOX.m8246x6428a58a(0);
                        TrackOutput trackOutput = this.f13307jtfZsNJMlC;
                        ParsableByteArray parsableByteArray2 = this.f13304zyhKqkFVOX;
                        trackOutput.mo11070RSAaYb(parsableByteArray2, parsableByteArray2.m8266qkFVOXoBRSAaY());
                        this.f13304zyhKqkFVOX.m8251sNJMlCixm(2);
                        this.f13302ixm.m8251sNJMlCixm(this.f13295EcrQTnpuWeU.f13313ixm);
                        this.f13300qkFVOXoB = true;
                        this.f13293RSAaYb = 2;
                    } else if (this.f13304zyhKqkFVOX.m8266qkFVOXoBRSAaY() < 15) {
                        ParsableByteArray parsableByteArray3 = this.f13304zyhKqkFVOX;
                        parsableByteArray3.m8271Cixm(parsableByteArray3.m8266qkFVOXoBRSAaY() + 1);
                        this.f13300qkFVOXoB = false;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    if (m13234fZsNJMl(this.f13295EcrQTnpuWeU.f13314zyhKqkFVOX)) {
                        m13237jtfZsNJMlC(parsableByteArray, this.f13302ixm, true);
                    }
                    m13233DjtfZs(parsableByteArray);
                    int i2 = this.f13306zyhKq;
                    MpeghUtil.MhasPacketHeader mhasPacketHeader = this.f13295EcrQTnpuWeU;
                    if (i2 == mhasPacketHeader.f13313ixm) {
                        int i3 = mhasPacketHeader.f13314zyhKqkFVOX;
                        if (i3 == 1) {
                            m13236puWeUzyhK(new ParsableBitArray(this.f13302ixm.m8269oBRSAaY()));
                        } else if (i3 == 17) {
                            this.f13298DjtfZsNJMl = MpeghUtil.m13252jtfZsNJMlC(new ParsableBitArray(this.f13302ixm.m8269oBRSAaY()));
                        } else if (i3 == 2) {
                            m13238qkFVOXoBRSAaY();
                        }
                        this.f13293RSAaYb = 1;
                    }
                }
            } else if (m13232YbLdHgwGPDjtfZsN(parsableByteArray)) {
                this.f13293RSAaYb = 1;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m13233DjtfZs(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13295EcrQTnpuWeU.f13313ixm - this.f13306zyhKq);
        this.f13307jtfZsNJMlC.mo11070RSAaYb(parsableByteArray, iMin);
        this.f13306zyhKq += iMin;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13311oBRSAaY = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13307jtfZsNJMlC = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m13234fZsNJMl(int i) {
        return i == 1 || i == 17;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m13235lCixm() throws ParserException {
        int iM8266qkFVOXoBRSAaY = this.f13304zyhKqkFVOX.m8266qkFVOXoBRSAaY();
        this.f13291EcrQTnpuWeUzy.m8214RSAaYbLdHgwGP(this.f13304zyhKqkFVOX.m8269oBRSAaY(), iM8266qkFVOXoBRSAaY);
        boolean zM13253qkFVOXoBRSAaY = MpeghUtil.m13253qkFVOXoBRSAaY(this.f13291EcrQTnpuWeUzy, this.f13295EcrQTnpuWeU);
        if (zM13253qkFVOXoBRSAaY) {
            this.f13306zyhKq = 0;
            this.f13299RSAaYbLdHgwGP += this.f13295EcrQTnpuWeU.f13313ixm + iM8266qkFVOXoBRSAaY;
        }
        return zM13253qkFVOXoBRSAaY;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13236puWeUzyhK(ParsableBitArray parsableBitArray) throws ParserException {
        MpeghUtil.Mpegh3daConfig mpegh3daConfigM13248puWeUzyhK = MpeghUtil.m13248puWeUzyhK(parsableBitArray);
        this.f13310zyhKqkFVOX = mpegh3daConfigM13248puWeUzyhK.f13315EcrQTnpuWeUzy;
        this.f13309OXoBRSAaYbL = mpegh3daConfigM13248puWeUzyhK.f13317ixm;
        long j = this.f13301ixm;
        long j2 = this.f13295EcrQTnpuWeU.f13312EcrQTnpuWeUzy;
        if (j != j2) {
            this.f13301ixm = j2;
            String str = "mhm1";
            if (mpegh3daConfigM13248puWeUzyhK.f13318zyhKqkFVOX != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(mpegh3daConfigM13248puWeUzyhK.f13318zyhKqkFVOX));
            }
            byte[] bArr = mpegh3daConfigM13248puWeUzyhK.f13316RSAaYb;
            this.f13307jtfZsNJMlC.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(this.f13311oBRSAaY).m7450AaYbLdH("audio/mhm1").m7476oBRSAaYb(this.f13310zyhKqkFVOX).m7447xb13f1487(str).m7445((bArr == null || bArr.length <= 0) ? null : TnpuWeUzyhK.m22161VOXoBRSAa(Util.f8242jtfZsNJMlC, bArr)).m7454eUzyhK());
        }
        this.f13297lCixm = true;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13293RSAaYb = 0;
        this.f13292DjtfZs = 0;
        this.f13304zyhKqkFVOX.m8251sNJMlCixm(2);
        this.f13306zyhKq = 0;
        this.f13299RSAaYbLdHgwGP = 0;
        this.f13310zyhKqkFVOX = -2147483647;
        this.f13309OXoBRSAaYbL = -1;
        this.f13298DjtfZsNJMl = 0;
        this.f13301ixm = -1L;
        this.f13297lCixm = false;
        this.f13296lCixm = false;
        this.f13300qkFVOXoB = true;
        this.f13294fZsNJMl = true;
        this.f13308qkFVOXoBRSAaY = -9.223372036854776E18d;
        this.f13303puWeUzyhK = -9.223372036854776E18d;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m13237jtfZsNJMlC(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), parsableByteArray2.m8258zyhKqkFVOX());
        parsableByteArray.m8227DjtfZs(parsableByteArray2.m8269oBRSAaY(), parsableByteArray2.m8264jtfZsNJMlC(), iMin);
        parsableByteArray2.m8261ixm(iMin);
        if (z) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13238qkFVOXoBRSAaY() {
        int i;
        if (this.f13297lCixm) {
            this.f13294fZsNJMl = false;
            i = 1;
        } else {
            i = 0;
        }
        double d = (((double) (this.f13309OXoBRSAaYbL - this.f13298DjtfZsNJMl)) * 1000000.0d) / ((double) this.f13310zyhKqkFVOX);
        long jRound = Math.round(this.f13308qkFVOXoBRSAaY);
        if (this.f13296lCixm) {
            this.f13296lCixm = false;
            this.f13308qkFVOXoBRSAaY = this.f13303puWeUzyhK;
        } else {
            this.f13308qkFVOXoBRSAaY += d;
        }
        this.f13307jtfZsNJMlC.mo9274jtfZsNJMlC(jRound, i, this.f13299RSAaYbLdHgwGP, 0, null);
        this.f13297lCixm = false;
        this.f13298DjtfZsNJMl = 0;
        this.f13299RSAaYbLdHgwGP = 0;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13305YbLdHgwGPDjtfZsN = i;
        if (!this.f13294fZsNJMl && (this.f13299RSAaYbLdHgwGP != 0 || !this.f13300qkFVOXoB)) {
            this.f13296lCixm = true;
        }
        if (j != -9223372036854775807L) {
            if (this.f13296lCixm) {
                this.f13303puWeUzyhK = j;
            } else {
                this.f13308qkFVOXoBRSAaY = j;
            }
        }
    }
}
