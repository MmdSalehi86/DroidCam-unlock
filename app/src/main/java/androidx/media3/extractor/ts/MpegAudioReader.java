package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.TrackOutput;
import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final MpegAudioUtil.Header f13278EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f13279DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f13280RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13281fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13282lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f13283qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f13284ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13285puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f13286zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f13287YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f13288jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f13289qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TrackOutput f13290oBRSAaY;

    public MpegAudioReader() {
        this(null, 0);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        Assertions.m8060lCixm(this.f13290oBRSAaY);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13289qkFVOXoBRSAaY;
            if (i == 0) {
                m13230jtfZsNJMlC(parsableByteArray);
            } else if (i == 1) {
                m13229puWeUzyhK(parsableByteArray);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                m13231qkFVOXoBRSAaY(parsableByteArray);
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13288jtfZsNJMlC = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13290oBRSAaY = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13229puWeUzyhK(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), 4 - this.f13285puWeUzyhK);
        parsableByteArray.m8227DjtfZs(this.f13286zyhKqkFVOX.m8269oBRSAaY(), this.f13285puWeUzyhK, iMin);
        int i = this.f13285puWeUzyhK + iMin;
        this.f13285puWeUzyhK = i;
        if (i < 4) {
            return;
        }
        this.f13286zyhKqkFVOX.m8246x6428a58a(0);
        if (!this.f13278EcrQTnpuWeUzy.m12181zyhKqkFVOX(this.f13286zyhKqkFVOX.m8268zyhKqkFVOX())) {
            this.f13285puWeUzyhK = 0;
            this.f13289qkFVOXoBRSAaY = 1;
            return;
        }
        MpegAudioUtil.Header header = this.f13278EcrQTnpuWeUzy;
        this.f13279DjtfZs = header.f11866ixm;
        if (!this.f13282lCixm) {
            this.f13287YbLdHgwGPDjtfZsN = (((long) header.f11869qkFVOXoBRSAaY) * 1000000) / ((long) header.f11865RSAaYb);
            this.f13290oBRSAaY.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(this.f13288jtfZsNJMlC).m7450AaYbLdH(this.f13278EcrQTnpuWeUzy.f11864EcrQTnpuWeUzy).m7466zyhK(Buffer.SEGMENTING_THRESHOLD).m7449OXoBRS(this.f13278EcrQTnpuWeUzy.f11870oBRSAaY).m7476oBRSAaYb(this.f13278EcrQTnpuWeUzy.f11865RSAaYb).m7455SAaYbLdH(this.f13284ixm).m7477jtfZsNJMl(this.f13280RSAaYb).m7454eUzyhK());
            this.f13282lCixm = true;
        }
        this.f13286zyhKqkFVOX.m8246x6428a58a(0);
        this.f13290oBRSAaY.mo11070RSAaYb(this.f13286zyhKqkFVOX, 4);
        this.f13289qkFVOXoBRSAaY = 2;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13289qkFVOXoBRSAaY = 0;
        this.f13285puWeUzyhK = 0;
        this.f13281fZsNJMl = false;
        this.f13283qkFVOXoB = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m13230jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        for (int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC(); iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY; iM8264jtfZsNJMlC++) {
            byte b = bArrM8269oBRSAaY[iM8264jtfZsNJMlC];
            boolean z = (b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255;
            boolean z2 = this.f13281fZsNJMl && (b & 224) == 224;
            this.f13281fZsNJMl = z;
            if (z2) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 1);
                this.f13281fZsNJMl = false;
                this.f13286zyhKqkFVOX.m8269oBRSAaY()[1] = bArrM8269oBRSAaY[iM8264jtfZsNJMlC];
                this.f13285puWeUzyhK = 2;
                this.f13289qkFVOXoBRSAaY = 1;
                return;
            }
        }
        parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13231qkFVOXoBRSAaY(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13279DjtfZs - this.f13285puWeUzyhK);
        this.f13290oBRSAaY.mo11070RSAaYb(parsableByteArray, iMin);
        int i = this.f13285puWeUzyhK + iMin;
        this.f13285puWeUzyhK = i;
        if (i < this.f13279DjtfZs) {
            return;
        }
        Assertions.m8065qkFVOXoBRSAaY(this.f13283qkFVOXoB != -9223372036854775807L);
        this.f13290oBRSAaY.mo9274jtfZsNJMlC(this.f13283qkFVOXoB, 1, this.f13279DjtfZs, 0, null);
        this.f13283qkFVOXoB += this.f13287YbLdHgwGPDjtfZsN;
        this.f13285puWeUzyhK = 0;
        this.f13289qkFVOXoBRSAaY = 0;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13283qkFVOXoB = j;
    }

    public MpegAudioReader(String str, int i) {
        this.f13289qkFVOXoBRSAaY = 0;
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        this.f13286zyhKqkFVOX = parsableByteArray;
        parsableByteArray.m8269oBRSAaY()[0] = -1;
        this.f13278EcrQTnpuWeUzy = new MpegAudioUtil.Header();
        this.f13283qkFVOXoB = -9223372036854775807L;
        this.f13284ixm = str;
        this.f13280RSAaYb = i;
    }
}
