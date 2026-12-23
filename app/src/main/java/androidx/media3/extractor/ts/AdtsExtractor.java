package androidx.media3.extractor.ts;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.AdtsExtractor;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final ExtractorsFactory f13065qkFVOXoB = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return AdtsExtractor.m13139RSAaYb();
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ Extractor[] mo12104RSAaYb(Uri uri, Map map) {
            return HgwGPDjtfZsNJMlC.m26003zyhKqkFVOX(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ ExtractorsFactory mo12105ixm(boolean z) {
            return HgwGPDjtfZsNJMlC.m26000EcrQTnpuWeUzy(this, z);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ ExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory) {
            return HgwGPDjtfZsNJMlC.m26002ixm(this, factory);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AdtsReader f13066EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f13067DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableByteArray f13068RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13069fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f13070lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13071ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f13072puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f13073zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f13074YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ExtractorOutput f13075jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13076qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ParsableBitArray f13077oBRSAaY;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public AdtsExtractor() {
        this(0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m13139RSAaYb() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    private SeekMap m13140YbLdHgwGPDjtfZsN(long j, boolean z) {
        return new ConstantBitrateSeekMap(j, this.f13072puWeUzyhK, m13141jtfZsNJMlC(this.f13070lCixm, this.f13066EcrQTnpuWeUzy.m13156YbLdHgwGPDjtfZsN()), this.f13070lCixm, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private static int m13141jtfZsNJMlC(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m13142DjtfZs(long j, boolean z) {
        if (this.f13067DjtfZs) {
            return;
        }
        boolean z2 = (this.f13073zyhKqkFVOX & 1) != 0 && this.f13070lCixm > 0;
        if (z2 && this.f13066EcrQTnpuWeUzy.m13156YbLdHgwGPDjtfZsN() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.f13066EcrQTnpuWeUzy.m13156YbLdHgwGPDjtfZsN() == -9223372036854775807L) {
            this.f13075jtfZsNJMlC.mo9269lCixm(new SeekMap.Unseekable(-9223372036854775807L));
        } else {
            this.f13075jtfZsNJMlC.mo9269lCixm(m13140YbLdHgwGPDjtfZsN(j, (this.f13073zyhKqkFVOX & 2) != 0));
        }
        this.f13067DjtfZs = true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m8060lCixm(this.f13075jtfZsNJMlC);
        long length = extractorInput.getLength();
        int i = this.f13073zyhKqkFVOX;
        if ((i & 2) != 0 || ((i & 1) != 0 && length != -1)) {
            m13144oBRSAaY(extractorInput);
        }
        int i2 = extractorInput.read(this.f13071ixm.m8269oBRSAaY(), 0, 2048);
        boolean z = i2 == -1;
        m13142DjtfZs(length, z);
        if (z) {
            return -1;
        }
        this.f13071ixm.m8246x6428a58a(0);
        this.f13071ixm.m8271Cixm(i2);
        if (!this.f13074YbLdHgwGPDjtfZsN) {
            this.f13066EcrQTnpuWeUzy.mo13134oBRSAaY(this.f13076qkFVOXoBRSAaY, 4);
            this.f13074YbLdHgwGPDjtfZsN = true;
        }
        this.f13066EcrQTnpuWeUzy.mo13127EcrQTnpuWeUzy(this.f13071ixm);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m13143qkFVOXoB(ExtractorInput extractorInput) {
        int i = 0;
        while (true) {
            extractorInput.mo12092zyhKq(this.f13068RSAaYb.m8269oBRSAaY(), 0, 10);
            this.f13068RSAaYb.m8246x6428a58a(0);
            if (this.f13068RSAaYb.m8242eUzyhK() != 4801587) {
                break;
            }
            this.f13068RSAaYb.m8261ixm(3);
            int iM8243ZsNJMlCixm = this.f13068RSAaYb.m8243ZsNJMlCixm();
            i += iM8243ZsNJMlCixm + 10;
            extractorInput.mo12094qkFVOXoBRSAaY(iM8243ZsNJMlCixm);
        }
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12094qkFVOXoBRSAaY(i);
        if (this.f13072puWeUzyhK == -1) {
            this.f13072puWeUzyhK = i;
        }
        return i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f13075jtfZsNJMlC = extractorOutput;
        this.f13066EcrQTnpuWeUzy.mo13128RSAaYb(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f13074YbLdHgwGPDjtfZsN = false;
        this.f13066EcrQTnpuWeUzy.mo13131zyhKqkFVOX();
        this.f13076qkFVOXoBRSAaY = j2;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        int iM13143qkFVOXoB = m13143qkFVOXoB(extractorInput);
        int i = iM13143qkFVOXoB;
        int i2 = 0;
        int i3 = 0;
        do {
            extractorInput.mo12092zyhKq(this.f13068RSAaYb.m8269oBRSAaY(), 0, 2);
            this.f13068RSAaYb.m8246x6428a58a(0);
            if (AdtsReader.m13146qkFVOXoB(this.f13068RSAaYb.m8233OXoBRS())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                extractorInput.mo12092zyhKq(this.f13068RSAaYb.m8269oBRSAaY(), 0, 4);
                this.f13077oBRSAaY.m8211EcrQTnpuWeU(14);
                int iM8217puWeUzyhK = this.f13077oBRSAaY.m8217puWeUzyhK(13);
                if (iM8217puWeUzyhK <= 6) {
                    i++;
                    extractorInput.mo12082fZsNJMl();
                    extractorInput.mo12094qkFVOXoBRSAaY(i);
                } else {
                    extractorInput.mo12094qkFVOXoBRSAaY(iM8217puWeUzyhK - 6);
                    i3 += iM8217puWeUzyhK;
                }
            } else {
                i++;
                extractorInput.mo12082fZsNJMl();
                extractorInput.mo12094qkFVOXoBRSAaY(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iM13143qkFVOXoB < 8192);
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m13144oBRSAaY(ExtractorInput extractorInput) throws ParserException {
        if (this.f13069fZsNJMl) {
            return;
        }
        this.f13070lCixm = -1;
        extractorInput.mo12082fZsNJMl();
        long j = 0;
        if (extractorInput.getPosition() == 0) {
            m13143qkFVOXoB(extractorInput);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (extractorInput.mo12097oBRSAaY(this.f13068RSAaYb.m8269oBRSAaY(), 0, 2, true)) {
                    this.f13068RSAaYb.m8246x6428a58a(0);
                    if (!AdtsReader.m13146qkFVOXoB(this.f13068RSAaYb.m8233OXoBRS())) {
                        break;
                    }
                    if (extractorInput.mo12097oBRSAaY(this.f13068RSAaYb.m8269oBRSAaY(), 0, 4, true)) {
                        this.f13077oBRSAaY.m8211EcrQTnpuWeU(14);
                        int iM8217puWeUzyhK = this.f13077oBRSAaY.m8217puWeUzyhK(13);
                        if (iM8217puWeUzyhK <= 6) {
                            this.f13069fZsNJMl = true;
                            throw ParserException.m7662zyhKqkFVOX("Malformed ADTS stream", null);
                        }
                        j += (long) iM8217puWeUzyhK;
                        i2++;
                        if (i2 != 1000 && extractorInput.mo12081DjtfZs(iM8217puWeUzyhK - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        extractorInput.mo12082fZsNJMl();
        if (i > 0) {
            this.f13070lCixm = (int) (j / ((long) i));
        } else {
            this.f13070lCixm = -1;
        }
        this.f13069fZsNJMl = true;
    }

    public AdtsExtractor(int i) {
        this.f13073zyhKqkFVOX = (i & 2) != 0 ? i | 1 : i;
        this.f13066EcrQTnpuWeUzy = new AdtsReader(true);
        this.f13071ixm = new ParsableByteArray(2048);
        this.f13070lCixm = -1;
        this.f13072puWeUzyhK = -1L;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.f13068RSAaYb = parsableByteArray;
        this.f13077oBRSAaY = new ParsableBitArray(parsableByteArray.m8269oBRSAaY());
    }
}
