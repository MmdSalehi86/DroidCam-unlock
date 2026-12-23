package androidx.media3.extractor.ts;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.PsExtractor;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final ExtractorsFactory f13349DjtfZs = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.Zd
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return PsExtractor.m13288RSAaYb();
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
    public final SparseArray f13350EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final PsDurationReader f13351RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ExtractorOutput f13352fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public PsBinarySearchSeeker f13353lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13354ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f13355puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TimestampAdjuster f13356zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f13357YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f13358jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f13359qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f13360oBRSAaY;

    public static final class PesReader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TimestampAdjuster f13361EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f13362RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ParsableBitArray f13363ixm = new ParsableBitArray(new byte[64]);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public long f13364puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ElementaryStreamReader f13365zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f13366jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f13367qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f13368oBRSAaY;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.f13365zyhKqkFVOX = elementaryStreamReader;
            this.f13361EcrQTnpuWeUzy = timestampAdjuster;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m13290EcrQTnpuWeUzy() {
            this.f13363ixm.m8223OXoBRSAaYbL(8);
            this.f13362RSAaYb = this.f13363ixm.m8222qkFVOXoBRSAaY();
            this.f13368oBRSAaY = this.f13363ixm.m8222qkFVOXoBRSAaY();
            this.f13363ixm.m8223OXoBRSAaYbL(6);
            this.f13367qkFVOXoBRSAaY = this.f13363ixm.m8217puWeUzyhK(8);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m13291RSAaYb() {
            this.f13366jtfZsNJMlC = false;
            this.f13365zyhKqkFVOX.mo13131zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m13292ixm() {
            this.f13364puWeUzyhK = 0L;
            if (this.f13362RSAaYb) {
                this.f13363ixm.m8223OXoBRSAaYbL(4);
                long jM8217puWeUzyhK = ((long) this.f13363ixm.m8217puWeUzyhK(3)) << 30;
                this.f13363ixm.m8223OXoBRSAaYbL(1);
                long jM8217puWeUzyhK2 = jM8217puWeUzyhK | ((long) (this.f13363ixm.m8217puWeUzyhK(15) << 15));
                this.f13363ixm.m8223OXoBRSAaYbL(1);
                long jM8217puWeUzyhK3 = jM8217puWeUzyhK2 | ((long) this.f13363ixm.m8217puWeUzyhK(15));
                this.f13363ixm.m8223OXoBRSAaYbL(1);
                if (!this.f13366jtfZsNJMlC && this.f13368oBRSAaY) {
                    this.f13363ixm.m8223OXoBRSAaYbL(4);
                    long jM8217puWeUzyhK4 = ((long) this.f13363ixm.m8217puWeUzyhK(3)) << 30;
                    this.f13363ixm.m8223OXoBRSAaYbL(1);
                    long jM8217puWeUzyhK5 = jM8217puWeUzyhK4 | ((long) (this.f13363ixm.m8217puWeUzyhK(15) << 15));
                    this.f13363ixm.m8223OXoBRSAaYbL(1);
                    long jM8217puWeUzyhK6 = jM8217puWeUzyhK5 | ((long) this.f13363ixm.m8217puWeUzyhK(15));
                    this.f13363ixm.m8223OXoBRSAaYbL(1);
                    this.f13361EcrQTnpuWeUzy.m8302EcrQTnpuWeUzy(jM8217puWeUzyhK6);
                    this.f13366jtfZsNJMlC = true;
                }
                this.f13364puWeUzyhK = this.f13361EcrQTnpuWeUzy.m8302EcrQTnpuWeUzy(jM8217puWeUzyhK3);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13293zyhKqkFVOX(ParsableByteArray parsableByteArray) {
            parsableByteArray.m8227DjtfZs(this.f13363ixm.f8199zyhKqkFVOX, 0, 3);
            this.f13363ixm.m8211EcrQTnpuWeU(0);
            m13290EcrQTnpuWeUzy();
            parsableByteArray.m8227DjtfZs(this.f13363ixm.f8199zyhKqkFVOX, 0, this.f13367qkFVOXoBRSAaY);
            this.f13363ixm.m8211EcrQTnpuWeU(0);
            m13292ixm();
            this.f13365zyhKqkFVOX.mo13134oBRSAaY(this.f13364puWeUzyhK, 4);
            this.f13365zyhKqkFVOX.mo13127EcrQTnpuWeUzy(parsableByteArray);
            this.f13365zyhKqkFVOX.mo13129ixm(false);
        }
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m13288RSAaYb() {
        return new Extractor[]{new PsExtractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ElementaryStreamReader h262Reader;
        Assertions.m8060lCixm(this.f13352fZsNJMl);
        long length = extractorInput.getLength();
        if (length != -1 && !this.f13351RSAaYb.m13287oBRSAaY()) {
            return this.f13351RSAaYb.m13286qkFVOXoBRSAaY(extractorInput, positionHolder);
        }
        m13289oBRSAaY(length);
        PsBinarySearchSeeker psBinarySearchSeeker = this.f13353lCixm;
        if (psBinarySearchSeeker != null && psBinarySearchSeeker.m12035RSAaYb()) {
            return this.f13353lCixm.m12037ixm(extractorInput, positionHolder);
        }
        extractorInput.mo12082fZsNJMl();
        long jMo12093jtfZsNJMlC = length != -1 ? length - extractorInput.mo12093jtfZsNJMlC() : -1L;
        if ((jMo12093jtfZsNJMlC != -1 && jMo12093jtfZsNJMlC < 4) || !extractorInput.mo12097oBRSAaY(this.f13354ixm.m8269oBRSAaY(), 0, 4, true)) {
            return -1;
        }
        this.f13354ixm.m8246x6428a58a(0);
        int iM8268zyhKqkFVOX = this.f13354ixm.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX == 441) {
            return -1;
        }
        if (iM8268zyhKqkFVOX == 442) {
            extractorInput.mo12092zyhKq(this.f13354ixm.m8269oBRSAaY(), 0, 10);
            this.f13354ixm.m8246x6428a58a(9);
            extractorInput.mo12091YbLdHgwGPDjtfZsN((this.f13354ixm.m8236EcrQTnpuWeU() & 7) + 14);
            return 0;
        }
        if (iM8268zyhKqkFVOX == 443) {
            extractorInput.mo12092zyhKq(this.f13354ixm.m8269oBRSAaY(), 0, 2);
            this.f13354ixm.m8246x6428a58a(0);
            extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f13354ixm.m8233OXoBRS() + 6);
            return 0;
        }
        if (((iM8268zyhKqkFVOX & (-256)) >> 8) != 1) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
            return 0;
        }
        int i = iM8268zyhKqkFVOX & 255;
        PesReader pesReader = (PesReader) this.f13350EcrQTnpuWeUzy.get(i);
        if (!this.f13360oBRSAaY) {
            if (pesReader == null) {
                if (i == 189) {
                    h262Reader = new Ac3Reader();
                    this.f13358jtfZsNJMlC = true;
                    this.f13355puWeUzyhK = extractorInput.getPosition();
                } else if ((iM8268zyhKqkFVOX & Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE) == 192) {
                    h262Reader = new MpegAudioReader();
                    this.f13358jtfZsNJMlC = true;
                    this.f13355puWeUzyhK = extractorInput.getPosition();
                } else if ((iM8268zyhKqkFVOX & 240) == 224) {
                    h262Reader = new H262Reader();
                    this.f13359qkFVOXoBRSAaY = true;
                    this.f13355puWeUzyhK = extractorInput.getPosition();
                } else {
                    h262Reader = null;
                }
                if (h262Reader != null) {
                    h262Reader.mo13128RSAaYb(this.f13352fZsNJMl, new TsPayloadReader.TrackIdGenerator(i, 256));
                    pesReader = new PesReader(h262Reader, this.f13356zyhKqkFVOX);
                    this.f13350EcrQTnpuWeUzy.put(i, pesReader);
                }
            }
            if (extractorInput.getPosition() > ((this.f13358jtfZsNJMlC && this.f13359qkFVOXoBRSAaY) ? this.f13355puWeUzyhK + 8192 : 1048576L)) {
                this.f13360oBRSAaY = true;
                this.f13352fZsNJMl.mo9270RSAaYbLdHgwGP();
            }
        }
        extractorInput.mo12092zyhKq(this.f13354ixm.m8269oBRSAaY(), 0, 2);
        this.f13354ixm.m8246x6428a58a(0);
        int iM8233OXoBRS = this.f13354ixm.m8233OXoBRS() + 6;
        if (pesReader == null) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(iM8233OXoBRS);
        } else {
            this.f13354ixm.m8251sNJMlCixm(iM8233OXoBRS);
            extractorInput.readFully(this.f13354ixm.m8269oBRSAaY(), 0, iM8233OXoBRS);
            this.f13354ixm.m8246x6428a58a(6);
            pesReader.m13293zyhKqkFVOX(this.f13354ixm);
            ParsableByteArray parsableByteArray = this.f13354ixm;
            parsableByteArray.m8271Cixm(parsableByteArray.m8226EcrQTnpuWeUzy());
        }
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f13352fZsNJMl = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        boolean z = this.f13356zyhKqkFVOX.m8307jtfZsNJMlC() == -9223372036854775807L;
        if (!z) {
            long jM8303RSAaYb = this.f13356zyhKqkFVOX.m8303RSAaYb();
            z = (jM8303RSAaYb == -9223372036854775807L || jM8303RSAaYb == 0 || jM8303RSAaYb == j2) ? false : true;
        }
        if (z) {
            this.f13356zyhKqkFVOX.m8304lCixm(j2);
        }
        PsBinarySearchSeeker psBinarySearchSeeker = this.f13353lCixm;
        if (psBinarySearchSeeker != null) {
            psBinarySearchSeeker.m12038puWeUzyhK(j2);
        }
        for (int i = 0; i < this.f13350EcrQTnpuWeUzy.size(); i++) {
            ((PesReader) this.f13350EcrQTnpuWeUzy.valueAt(i)).m13291RSAaYb();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        byte[] bArr = new byte[14];
        extractorInput.mo12092zyhKq(bArr, 0, 14);
        if (442 != (((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.mo12094qkFVOXoBRSAaY(bArr[13] & 7);
        extractorInput.mo12092zyhKq(bArr, 0, 3);
        return 1 == ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m13289oBRSAaY(long j) {
        if (this.f13357YbLdHgwGPDjtfZsN) {
            return;
        }
        this.f13357YbLdHgwGPDjtfZsN = true;
        if (this.f13351RSAaYb.m13282ixm() == -9223372036854775807L) {
            this.f13352fZsNJMl.mo9269lCixm(new SeekMap.Unseekable(this.f13351RSAaYb.m13282ixm()));
            return;
        }
        PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(this.f13351RSAaYb.m13279RSAaYb(), this.f13351RSAaYb.m13282ixm(), j);
        this.f13353lCixm = psBinarySearchSeeker;
        this.f13352fZsNJMl.mo9269lCixm(psBinarySearchSeeker.m12034EcrQTnpuWeUzy());
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.f13356zyhKqkFVOX = timestampAdjuster;
        this.f13354ixm = new ParsableByteArray(Buffer.SEGMENTING_THRESHOLD);
        this.f13350EcrQTnpuWeUzy = new SparseArray();
        this.f13351RSAaYb = new PsDurationReader();
    }
}
