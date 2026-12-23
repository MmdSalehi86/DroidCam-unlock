package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleExtractor;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.Q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SubtitleExtractor implements Extractor {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Format f12654ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f12655puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SubtitleParser f12656zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public TrackOutput f12659qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CueEncoder f12650EcrQTnpuWeUzy = new CueEncoder();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte[] f12658jtfZsNJMlC = Util.f8242jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ParsableByteArray f12660oBRSAaY = new ParsableByteArray();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f12651RSAaYb = new ArrayList();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f12653lCixm = 0;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long[] f12652fZsNJMl = Util.f8243qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f12657YbLdHgwGPDjtfZsN = -9223372036854775807L;

    public static class Sample implements Comparable<Sample> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final byte[] f12661EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long f12662hKqkFVOX;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(Sample sample) {
            return Long.compare(this.f12662hKqkFVOX, sample.f12662hKqkFVOX);
        }

        public Sample(long j, byte[] bArr) {
            this.f12662hKqkFVOX = j;
            this.f12661EcrQTnpuWeUz = bArr;
        }
    }

    public SubtitleExtractor(SubtitleParser subtitleParser, Format format) {
        this.f12656zyhKqkFVOX = subtitleParser;
        this.f12654ixm = format.m7402zyhKqkFVOX().m7450AaYbLdH("application/x-media3-cues").m7447xb13f1487(format.f7273zyhKq).m7458YbLdHgwGPDjtfZsN(subtitleParser.mo12793ixm()).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ void m12782RSAaYb(SubtitleExtractor subtitleExtractor, CuesWithTiming cuesWithTiming) {
        subtitleExtractor.getClass();
        Sample sample = new Sample(cuesWithTiming.f12641EcrQTnpuWeUzy, subtitleExtractor.f12650EcrQTnpuWeUzy.m12762zyhKqkFVOX(cuesWithTiming.f12644zyhKqkFVOX, cuesWithTiming.f12643ixm));
        subtitleExtractor.f12651RSAaYb.add(sample);
        long j = subtitleExtractor.f12657YbLdHgwGPDjtfZsN;
        if (j == -9223372036854775807L || cuesWithTiming.f12641EcrQTnpuWeUzy >= j) {
            subtitleExtractor.m12784qkFVOXoB(sample);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m12783DjtfZs() {
        long j = this.f12657YbLdHgwGPDjtfZsN;
        for (int iM8388puWeUzyhK = j == -9223372036854775807L ? 0 : Util.m8388puWeUzyhK(this.f12652fZsNJMl, j, true, true); iM8388puWeUzyhK < this.f12651RSAaYb.size(); iM8388puWeUzyhK++) {
            m12784qkFVOXoB((Sample) this.f12651RSAaYb.get(iM8388puWeUzyhK));
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i = this.f12653lCixm;
        Assertions.m8065qkFVOXoBRSAaY((i == 0 || i == 5) ? false : true);
        if (this.f12653lCixm == 1) {
            int iM18592RSAaYb = extractorInput.getLength() != -1 ? Q.m18592RSAaYb(extractorInput.getLength()) : Segment.SHARE_MINIMUM;
            if (iM18592RSAaYb > this.f12658jtfZsNJMlC.length) {
                this.f12658jtfZsNJMlC = new byte[iM18592RSAaYb];
            }
            this.f12655puWeUzyhK = 0;
            this.f12653lCixm = 2;
        }
        if (this.f12653lCixm == 2 && m12786jtfZsNJMlC(extractorInput)) {
            m12787oBRSAaY();
            this.f12653lCixm = 4;
        }
        if (this.f12653lCixm == 3 && m12785YbLdHgwGPDjtfZsN(extractorInput)) {
            m12783DjtfZs();
            this.f12653lCixm = 4;
        }
        return this.f12653lCixm == 4 ? -1 : 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m12784qkFVOXoB(Sample sample) {
        Assertions.m8060lCixm(this.f12659qkFVOXoBRSAaY);
        int length = sample.f12661EcrQTnpuWeUz.length;
        this.f12660oBRSAaY.m8235zyhKq(sample.f12661EcrQTnpuWeUz);
        this.f12659qkFVOXoBRSAaY.mo11070RSAaYb(this.f12660oBRSAaY, length);
        this.f12659qkFVOXoBRSAaY.mo9274jtfZsNJMlC(sample.f12662hKqkFVOX, 1, length, 0, null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
        if (this.f12653lCixm == 5) {
            return;
        }
        this.f12656zyhKqkFVOX.reset();
        this.f12653lCixm = 5;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        Assertions.m8065qkFVOXoBRSAaY(this.f12653lCixm == 0);
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(0, 3);
        this.f12659qkFVOXoBRSAaY = trackOutputMo9268RSAaYb;
        trackOutputMo9268RSAaYb.mo11108oBRSAaY(this.f12654ixm);
        extractorOutput.mo9270RSAaYbLdHgwGP();
        extractorOutput.mo9269lCixm(new IndexSeekMap(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f12653lCixm = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        int i = this.f12653lCixm;
        Assertions.m8065qkFVOXoBRSAaY((i == 0 || i == 5) ? false : true);
        this.f12657YbLdHgwGPDjtfZsN = j2;
        if (this.f12653lCixm == 2) {
            this.f12653lCixm = 1;
        }
        if (this.f12653lCixm == 4) {
            this.f12653lCixm = 3;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m12785YbLdHgwGPDjtfZsN(ExtractorInput extractorInput) {
        return extractorInput.mo12090zyhKqkFVOX((extractorInput.getLength() > (-1L) ? 1 : (extractorInput.getLength() == (-1L) ? 0 : -1)) != 0 ? Q.m18592RSAaYb(extractorInput.getLength()) : Segment.SHARE_MINIMUM) == -1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m12786jtfZsNJMlC(ExtractorInput extractorInput) {
        byte[] bArr = this.f12658jtfZsNJMlC;
        if (bArr.length == this.f12655puWeUzyhK) {
            this.f12658jtfZsNJMlC = Arrays.copyOf(bArr, bArr.length + Segment.SHARE_MINIMUM);
        }
        byte[] bArr2 = this.f12658jtfZsNJMlC;
        int i = this.f12655puWeUzyhK;
        int i2 = extractorInput.read(bArr2, i, bArr2.length - i);
        if (i2 != -1) {
            this.f12655puWeUzyhK += i2;
        }
        long length = extractorInput.getLength();
        return (length != -1 && ((long) this.f12655puWeUzyhK) == length) || i2 == -1;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12787oBRSAaY() throws ParserException {
        try {
            long j = this.f12657YbLdHgwGPDjtfZsN;
            this.f12656zyhKqkFVOX.mo12794zyhKqkFVOX(this.f12658jtfZsNJMlC, 0, this.f12655puWeUzyhK, j != -9223372036854775807L ? SubtitleParser.OutputOptions.m12796ixm(j) : SubtitleParser.OutputOptions.m12795EcrQTnpuWeUzy(), new Consumer() { // from class: com.dev47apps.obsdroidcam.Wk
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    SubtitleExtractor.m12782RSAaYb(this.f18117zyhKqkFVOX, (CuesWithTiming) obj);
                }
            });
            Collections.sort(this.f12651RSAaYb);
            this.f12652fZsNJMl = new long[this.f12651RSAaYb.size()];
            for (int i = 0; i < this.f12651RSAaYb.size(); i++) {
                this.f12652fZsNJMl[i] = ((Sample) this.f12651RSAaYb.get(i)).f12662hKqkFVOX;
            }
            this.f12658jtfZsNJMlC = Util.f8242jtfZsNJMlC;
        } catch (RuntimeException e) {
            throw ParserException.m7662zyhKqkFVOX("SubtitleParser failed.", e);
        }
    }
}
