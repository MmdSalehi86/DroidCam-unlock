package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import com.inmobi.media.core.config.models.CrashConfig;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
final class DefaultOggSeeker implements OggSeeker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f12573EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f12574DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final StreamReader f12575RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f12576fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f12577lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f12578ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f12579puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final OggPageHeader f12580zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f12581YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f12582jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f12583qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f12584oBRSAaY;

    public final class OggSeekMap implements SeekMap {
        public OggSeekMap() {
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo11026qkFVOXoB() {
            return DefaultOggSeeker.this.f12575RSAaYb.m12746EcrQTnpuWeUzy(DefaultOggSeeker.this.f12582jtfZsNJMlC);
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
            return new SeekMap.SeekPoints(new SeekPoint(j, Util.m8414zyhKqkFVOX((DefaultOggSeeker.this.f12573EcrQTnpuWeUzy + BigInteger.valueOf(DefaultOggSeeker.this.f12575RSAaYb.m12751ixm(j)).multiply(BigInteger.valueOf(DefaultOggSeeker.this.f12578ixm - DefaultOggSeeker.this.f12573EcrQTnpuWeUzy)).divide(BigInteger.valueOf(DefaultOggSeeker.this.f12582jtfZsNJMlC)).longValue()) - CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, DefaultOggSeeker.this.f12573EcrQTnpuWeUzy, DefaultOggSeeker.this.f12578ixm - 1)));
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo11322oBRSAaY() {
            return true;
        }
    }

    public DefaultOggSeeker(StreamReader streamReader, long j, long j2, long j3, long j4, boolean z) {
        Assertions.m8063zyhKqkFVOX(j >= 0 && j2 > j);
        this.f12575RSAaYb = streamReader;
        this.f12573EcrQTnpuWeUzy = j;
        this.f12578ixm = j2;
        if (j3 == j2 - j || z) {
            this.f12582jtfZsNJMlC = j4;
            this.f12584oBRSAaY = 4;
        } else {
            this.f12584oBRSAaY = 0;
        }
        this.f12580zyhKqkFVOX = new OggPageHeader();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long m12718fZsNJMl(ExtractorInput extractorInput) throws ParserException, EOFException {
        this.f12580zyhKqkFVOX.m12740EcrQTnpuWeUzy();
        if (!this.f12580zyhKqkFVOX.m12742ixm(extractorInput)) {
            throw new EOFException();
        }
        this.f12580zyhKqkFVOX.m12743zyhKqkFVOX(extractorInput, false);
        OggPageHeader oggPageHeader = this.f12580zyhKqkFVOX;
        extractorInput.mo12091YbLdHgwGPDjtfZsN(oggPageHeader.f12606puWeUzyhK + oggPageHeader.f12604lCixm);
        long j = this.f12580zyhKqkFVOX.f12605ixm;
        while (true) {
            OggPageHeader oggPageHeader2 = this.f12580zyhKqkFVOX;
            if ((oggPageHeader2.f12601EcrQTnpuWeUzy & 4) == 4 || !oggPageHeader2.m12742ixm(extractorInput) || extractorInput.getPosition() >= this.f12578ixm || !this.f12580zyhKqkFVOX.m12743zyhKqkFVOX(extractorInput, true)) {
                break;
            }
            OggPageHeader oggPageHeader3 = this.f12580zyhKqkFVOX;
            if (!ExtractorUtil.m12131oBRSAaY(extractorInput, oggPageHeader3.f12606puWeUzyhK + oggPageHeader3.f12604lCixm)) {
                break;
            }
            j = this.f12580zyhKqkFVOX.f12605ixm;
        }
        return j;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m12719lCixm(ExtractorInput extractorInput) throws IOException {
        if (this.f12577lCixm == this.f12576fZsNJMl) {
            return -1L;
        }
        long position = extractorInput.getPosition();
        if (!this.f12580zyhKqkFVOX.m12741RSAaYb(extractorInput, this.f12576fZsNJMl)) {
            long j = this.f12577lCixm;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f12580zyhKqkFVOX.m12743zyhKqkFVOX(extractorInput, false);
        extractorInput.mo12082fZsNJMl();
        long j2 = this.f12579puWeUzyhK;
        OggPageHeader oggPageHeader = this.f12580zyhKqkFVOX;
        long j3 = oggPageHeader.f12605ixm;
        long j4 = j2 - j3;
        int i = oggPageHeader.f12606puWeUzyhK + oggPageHeader.f12604lCixm;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.f12576fZsNJMl = position;
            this.f12574DjtfZs = j3;
        } else {
            this.f12577lCixm = extractorInput.getPosition() + ((long) i);
            this.f12581YbLdHgwGPDjtfZsN = this.f12580zyhKqkFVOX.f12605ixm;
        }
        long j5 = this.f12576fZsNJMl;
        long j6 = this.f12577lCixm;
        if (j5 - j6 < 100000) {
            this.f12576fZsNJMl = j6;
            return j6;
        }
        long position2 = extractorInput.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j7 = this.f12576fZsNJMl;
        long j8 = this.f12577lCixm;
        return Util.m8414zyhKqkFVOX(position2 + ((j4 * (j7 - j8)) / (this.f12574DjtfZs - this.f12581YbLdHgwGPDjtfZsN)), j8, j7 - 1);
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo12720ixm(long j) {
        this.f12579puWeUzyhK = Util.m8414zyhKqkFVOX(j, 0L, this.f12582jtfZsNJMlC - 1);
        this.f12584oBRSAaY = 2;
        this.f12577lCixm = this.f12573EcrQTnpuWeUzy;
        this.f12576fZsNJMl = this.f12578ixm;
        this.f12581YbLdHgwGPDjtfZsN = 0L;
        this.f12574DjtfZs = this.f12582jtfZsNJMlC;
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OggSeekMap mo12717EcrQTnpuWeUzy() {
        if (this.f12582jtfZsNJMlC != 0) {
            return new OggSeekMap();
        }
        return null;
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long mo12722zyhKqkFVOX(ExtractorInput extractorInput) throws IOException {
        int i = this.f12584oBRSAaY;
        if (i == 0) {
            long position = extractorInput.getPosition();
            this.f12583qkFVOXoBRSAaY = position;
            this.f12584oBRSAaY = 1;
            long j = this.f12578ixm - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jM12719lCixm = m12719lCixm(extractorInput);
                if (jM12719lCixm != -1) {
                    return jM12719lCixm;
                }
                this.f12584oBRSAaY = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m12723YbLdHgwGPDjtfZsN(extractorInput);
            this.f12584oBRSAaY = 4;
            return -(this.f12581YbLdHgwGPDjtfZsN + 2);
        }
        this.f12582jtfZsNJMlC = m12718fZsNJMl(extractorInput);
        this.f12584oBRSAaY = 4;
        return this.f12583qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m12723YbLdHgwGPDjtfZsN(ExtractorInput extractorInput) throws ParserException {
        while (true) {
            this.f12580zyhKqkFVOX.m12742ixm(extractorInput);
            this.f12580zyhKqkFVOX.m12743zyhKqkFVOX(extractorInput, false);
            OggPageHeader oggPageHeader = this.f12580zyhKqkFVOX;
            if (oggPageHeader.f12605ixm > this.f12579puWeUzyhK) {
                extractorInput.mo12082fZsNJMl();
                return;
            } else {
                extractorInput.mo12091YbLdHgwGPDjtfZsN(oggPageHeader.f12606puWeUzyhK + oggPageHeader.f12604lCixm);
                this.f12577lCixm = extractorInput.getPosition();
                this.f12581YbLdHgwGPDjtfZsN = this.f12580zyhKqkFVOX.f12605ixm;
            }
        }
    }
}
