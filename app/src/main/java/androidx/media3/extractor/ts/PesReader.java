package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f13328DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f13329RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f13330fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f13331lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f13333puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ElementaryStreamReader f13334zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f13335YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f13336jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f13337qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TimestampAdjuster f13338oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableBitArray f13327EcrQTnpuWeUzy = new ParsableBitArray(new byte[10]);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f13332ixm = 0;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.f13334zyhKqkFVOX = elementaryStreamReader;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo13263EcrQTnpuWeUzy(ParsableByteArray parsableByteArray, int i) {
        Assertions.m8060lCixm(this.f13338oBRSAaY);
        if ((i & 1) != 0) {
            int i2 = this.f13332ixm;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    Log.m8166puWeUzyhK("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f13330fZsNJMl != -1) {
                        Log.m8166puWeUzyhK("PesReader", "Unexpected start indicator: expected " + this.f13330fZsNJMl + " more bytes");
                    }
                    this.f13334zyhKqkFVOX.mo13129ixm(parsableByteArray.m8266qkFVOXoBRSAaY() == 0);
                }
            }
            m13266puWeUzyhK(1);
        }
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i3 = this.f13332ixm;
            if (i3 == 0) {
                parsableByteArray.m8261ixm(parsableByteArray.m8258zyhKqkFVOX());
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (m13270oBRSAaY(parsableByteArray, this.f13327EcrQTnpuWeUzy.f8199zyhKqkFVOX, Math.min(10, this.f13331lCixm)) && m13270oBRSAaY(parsableByteArray, null, this.f13331lCixm)) {
                        m13269qkFVOXoBRSAaY();
                        i |= this.f13335YbLdHgwGPDjtfZsN ? 4 : 0;
                        this.f13334zyhKqkFVOX.mo13134oBRSAaY(this.f13328DjtfZs, i);
                        m13266puWeUzyhK(3);
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
                    int i4 = this.f13330fZsNJMl;
                    int i5 = i4 == -1 ? 0 : iM8258zyhKqkFVOX - i4;
                    if (i5 > 0) {
                        iM8258zyhKqkFVOX -= i5;
                        parsableByteArray.m8271Cixm(parsableByteArray.m8264jtfZsNJMlC() + iM8258zyhKqkFVOX);
                    }
                    this.f13334zyhKqkFVOX.mo13127EcrQTnpuWeUzy(parsableByteArray);
                    int i6 = this.f13330fZsNJMl;
                    if (i6 != -1) {
                        int i7 = i6 - iM8258zyhKqkFVOX;
                        this.f13330fZsNJMl = i7;
                        if (i7 == 0) {
                            this.f13334zyhKqkFVOX.mo13129ixm(false);
                            m13266puWeUzyhK(1);
                        }
                    }
                }
            } else if (m13270oBRSAaY(parsableByteArray, this.f13327EcrQTnpuWeUzy.f8199zyhKqkFVOX, 9)) {
                m13266puWeUzyhK(m13268jtfZsNJMlC() ? 2 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m13264RSAaYb(boolean z) {
        if (this.f13332ixm == 3 && this.f13330fZsNJMl == -1) {
            return (z && (this.f13334zyhKqkFVOX instanceof H262Reader)) ? false : true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo13265ixm(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f13338oBRSAaY = timestampAdjuster;
        this.f13334zyhKqkFVOX.mo13128RSAaYb(extractorOutput, trackIdGenerator);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13266puWeUzyhK(int i) {
        this.f13332ixm = i;
        this.f13329RSAaYb = 0;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo13267zyhKqkFVOX() {
        this.f13332ixm = 0;
        this.f13329RSAaYb = 0;
        this.f13333puWeUzyhK = false;
        this.f13334zyhKqkFVOX.mo13131zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m13268jtfZsNJMlC() {
        this.f13327EcrQTnpuWeUzy.m8211EcrQTnpuWeU(0);
        int iM8217puWeUzyhK = this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(24);
        if (iM8217puWeUzyhK != 1) {
            Log.m8166puWeUzyhK("PesReader", "Unexpected start code prefix: " + iM8217puWeUzyhK);
            this.f13330fZsNJMl = -1;
            return false;
        }
        this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(8);
        int iM8217puWeUzyhK2 = this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(16);
        this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(5);
        this.f13335YbLdHgwGPDjtfZsN = this.f13327EcrQTnpuWeUzy.m8222qkFVOXoBRSAaY();
        this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(2);
        this.f13336jtfZsNJMlC = this.f13327EcrQTnpuWeUzy.m8222qkFVOXoBRSAaY();
        this.f13337qkFVOXoBRSAaY = this.f13327EcrQTnpuWeUzy.m8222qkFVOXoBRSAaY();
        this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(6);
        int iM8217puWeUzyhK3 = this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(8);
        this.f13331lCixm = iM8217puWeUzyhK3;
        if (iM8217puWeUzyhK2 == 0) {
            this.f13330fZsNJMl = -1;
        } else {
            int i = (iM8217puWeUzyhK2 - 3) - iM8217puWeUzyhK3;
            this.f13330fZsNJMl = i;
            if (i < 0) {
                Log.m8166puWeUzyhK("PesReader", "Found negative packet payload size: " + this.f13330fZsNJMl);
                this.f13330fZsNJMl = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13269qkFVOXoBRSAaY() {
        this.f13327EcrQTnpuWeUzy.m8211EcrQTnpuWeU(0);
        this.f13328DjtfZs = -9223372036854775807L;
        if (this.f13336jtfZsNJMlC) {
            this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(4);
            long jM8217puWeUzyhK = ((long) this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(3)) << 30;
            this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
            long jM8217puWeUzyhK2 = jM8217puWeUzyhK | ((long) (this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(15) << 15));
            this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
            long jM8217puWeUzyhK3 = jM8217puWeUzyhK2 | ((long) this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(15));
            this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
            if (!this.f13333puWeUzyhK && this.f13337qkFVOXoBRSAaY) {
                this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(4);
                long jM8217puWeUzyhK4 = ((long) this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(3)) << 30;
                this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
                long jM8217puWeUzyhK5 = jM8217puWeUzyhK4 | ((long) (this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(15) << 15));
                this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
                long jM8217puWeUzyhK6 = jM8217puWeUzyhK5 | ((long) this.f13327EcrQTnpuWeUzy.m8217puWeUzyhK(15));
                this.f13327EcrQTnpuWeUzy.m8223OXoBRSAaYbL(1);
                this.f13338oBRSAaY.m8302EcrQTnpuWeUzy(jM8217puWeUzyhK6);
                this.f13333puWeUzyhK = true;
            }
            this.f13328DjtfZs = this.f13338oBRSAaY.m8302EcrQTnpuWeUzy(jM8217puWeUzyhK3);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m13270oBRSAaY(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), i - this.f13329RSAaYb);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.m8261ixm(iMin);
        } else {
            parsableByteArray.m8227DjtfZs(bArr, this.f13329RSAaYb, iMin);
        }
        int i2 = this.f13329RSAaYb + iMin;
        this.f13329RSAaYb = i2;
        return i2 == i;
    }
}
