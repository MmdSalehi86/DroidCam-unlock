package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
abstract class StreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TrackOutput f12615EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f12616DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public OggSeeker f12617RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f12619lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f12620qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ExtractorOutput f12621ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f12622puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f12624YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f12625jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f12626qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f12627oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final OggPacket f12623zyhKqkFVOX = new OggPacket();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public SetupData f12618fZsNJMl = new SetupData();

    public static class SetupData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public OggSeeker f12628EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Format f12629zyhKqkFVOX;
    }

    public static final class UnseekableOggSeeker implements OggSeeker {
        private UnseekableOggSeeker() {
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public SeekMap mo12717EcrQTnpuWeUzy() {
            return new SeekMap.Unseekable(-9223372036854775807L);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo12720ixm(long j) {
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public long mo12722zyhKqkFVOX(ExtractorInput extractorInput) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m12746EcrQTnpuWeUzy(long j) {
        return (j * 1000000) / ((long) this.f12619lCixm);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo12726DjtfZs(boolean z) {
        if (z) {
            this.f12618fZsNJMl = new SetupData();
            this.f12625jtfZsNJMlC = 0L;
            this.f12622puWeUzyhK = 0;
        } else {
            this.f12622puWeUzyhK = 1;
        }
        this.f12627oBRSAaY = -1L;
        this.f12626qkFVOXoBRSAaY = 0L;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m12747RSAaYb(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.f12621ixm = extractorOutput;
        this.f12615EcrQTnpuWeUzy = trackOutput;
        mo12726DjtfZs(true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m12748fZsNJMl(ExtractorInput extractorInput) {
        if (!m12749lCixm(extractorInput)) {
            return -1;
        }
        Format format = this.f12618fZsNJMl.f12629zyhKqkFVOX;
        this.f12619lCixm = format.f7272LdHgwGPDjtfZsNJM;
        if (!this.f12620qkFVOXoB) {
            this.f12615EcrQTnpuWeUzy.mo11108oBRSAaY(format);
            this.f12620qkFVOXoB = true;
        }
        OggSeeker oggSeeker = this.f12618fZsNJMl.f12628EcrQTnpuWeUzy;
        if (oggSeeker != null) {
            this.f12617RSAaYb = oggSeeker;
        } else if (extractorInput.getLength() == -1) {
            this.f12617RSAaYb = new UnseekableOggSeeker();
        } else {
            OggPageHeader oggPageHeaderM12734EcrQTnpuWeUzy = this.f12623zyhKqkFVOX.m12734EcrQTnpuWeUzy();
            this.f12617RSAaYb = new DefaultOggSeeker(this, this.f12625jtfZsNJMlC, extractorInput.getLength(), oggPageHeaderM12734EcrQTnpuWeUzy.f12606puWeUzyhK + oggPageHeaderM12734EcrQTnpuWeUzy.f12604lCixm, oggPageHeaderM12734EcrQTnpuWeUzy.f12605ixm, (oggPageHeaderM12734EcrQTnpuWeUzy.f12601EcrQTnpuWeUzy & 4) != 0);
        }
        this.f12622puWeUzyhK = 2;
        this.f12623zyhKqkFVOX.m12738jtfZsNJMlC();
        return 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m12749lCixm(ExtractorInput extractorInput) {
        while (this.f12623zyhKqkFVOX.m12735RSAaYb(extractorInput)) {
            this.f12624YbLdHgwGPDjtfZsN = extractorInput.getPosition() - this.f12625jtfZsNJMlC;
            if (!mo12727puWeUzyhK(this.f12623zyhKqkFVOX.m12736ixm(), this.f12625jtfZsNJMlC, this.f12618fZsNJMl)) {
                return true;
            }
            this.f12625jtfZsNJMlC = extractorInput.getPosition();
        }
        this.f12622puWeUzyhK = 3;
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m12750qkFVOXoB(long j, long j2) {
        this.f12623zyhKqkFVOX.m12739oBRSAaY();
        if (j == 0) {
            mo12726DjtfZs(!this.f12616DjtfZs);
        } else if (this.f12622puWeUzyhK != 0) {
            this.f12627oBRSAaY = m12751ixm(j2);
            ((OggSeeker) Util.m8338lCixm(this.f12617RSAaYb)).mo12720ixm(this.f12627oBRSAaY);
            this.f12622puWeUzyhK = 2;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long m12751ixm(long j) {
        return (((long) this.f12619lCixm) * j) / 1000000;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract boolean mo12727puWeUzyhK(ParsableByteArray parsableByteArray, long j, SetupData setupData);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m12752zyhKqkFVOX() {
        Assertions.m8060lCixm(this.f12615EcrQTnpuWeUzy);
        Util.m8338lCixm(this.f12621ixm);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m12753YbLdHgwGPDjtfZsN(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long jMo12722zyhKqkFVOX = this.f12617RSAaYb.mo12722zyhKqkFVOX(extractorInput);
        if (jMo12722zyhKqkFVOX >= 0) {
            positionHolder.f11871zyhKqkFVOX = jMo12722zyhKqkFVOX;
            return 1;
        }
        if (jMo12722zyhKqkFVOX < -1) {
            mo12755oBRSAaY(-(jMo12722zyhKqkFVOX + 2));
        }
        if (!this.f12616DjtfZs) {
            this.f12621ixm.mo9269lCixm((SeekMap) Assertions.m8060lCixm(this.f12617RSAaYb.mo12717EcrQTnpuWeUzy()));
            this.f12616DjtfZs = true;
        }
        if (this.f12624YbLdHgwGPDjtfZsN <= 0 && !this.f12623zyhKqkFVOX.m12735RSAaYb(extractorInput)) {
            this.f12622puWeUzyhK = 3;
            return -1;
        }
        this.f12624YbLdHgwGPDjtfZsN = 0L;
        ParsableByteArray parsableByteArrayM12736ixm = this.f12623zyhKqkFVOX.m12736ixm();
        long jMo12729jtfZsNJMlC = mo12729jtfZsNJMlC(parsableByteArrayM12736ixm);
        if (jMo12729jtfZsNJMlC >= 0) {
            long j = this.f12626qkFVOXoBRSAaY;
            if (j + jMo12729jtfZsNJMlC >= this.f12627oBRSAaY) {
                long jM12746EcrQTnpuWeUzy = m12746EcrQTnpuWeUzy(j);
                this.f12615EcrQTnpuWeUzy.mo11070RSAaYb(parsableByteArrayM12736ixm, parsableByteArrayM12736ixm.m8266qkFVOXoBRSAaY());
                this.f12615EcrQTnpuWeUzy.mo9274jtfZsNJMlC(jM12746EcrQTnpuWeUzy, 1, parsableByteArrayM12736ixm.m8266qkFVOXoBRSAaY(), 0, null);
                this.f12627oBRSAaY = -1L;
            }
        }
        this.f12626qkFVOXoBRSAaY += jMo12729jtfZsNJMlC;
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract long mo12729jtfZsNJMlC(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m12754qkFVOXoBRSAaY(ExtractorInput extractorInput, PositionHolder positionHolder) {
        m12752zyhKqkFVOX();
        int i = this.f12622puWeUzyhK;
        if (i == 0) {
            return m12748fZsNJMl(extractorInput);
        }
        if (i == 1) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN((int) this.f12625jtfZsNJMlC);
            this.f12622puWeUzyhK = 2;
            return 0;
        }
        if (i == 2) {
            Util.m8338lCixm(this.f12617RSAaYb);
            return m12753YbLdHgwGPDjtfZsN(extractorInput, positionHolder);
        }
        if (i == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo12755oBRSAaY(long j) {
        this.f12626qkFVOXoBRSAaY = j;
    }
}
