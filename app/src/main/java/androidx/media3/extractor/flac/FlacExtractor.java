package androidx.media3.extractor.flac;

import android.net.Uri;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FlacExtractor implements Extractor {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final ExtractorsFactory f11994RSAaYbLdHgwGP = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㿅ÂᱻqᄭÍ㨮kᘣF㪪V㿽çᗗOᶣÕ㿟ØᆰXၕÞᎉö㹺ÒὈäιo㕴B㾲í
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return FlacExtractor.m12277RSAaYb();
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
    public final ParsableByteArray f11995EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public FlacBinarySearchSeeker f11996DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final FlacFrameReader.SampleNumberHolder f11997RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f11998fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public FlacStreamMetadata f11999lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f12000qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f12001ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Metadata f12002puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f12003zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f12004YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f12005zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TrackOutput f12006jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f12007qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ExtractorOutput f12008oBRSAaY;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public FlacExtractor() {
        this(0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12277RSAaYb() {
        return new Extractor[]{new FlacExtractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m12278DjtfZs(ExtractorInput extractorInput) {
        byte[] bArr = this.f12003zyhKqkFVOX;
        extractorInput.mo12092zyhKq(bArr, 0, bArr.length);
        extractorInput.mo12082fZsNJMl();
        this.f12007qkFVOXoBRSAaY = 2;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i = this.f12007qkFVOXoBRSAaY;
        if (i == 0) {
            m12280RSAaYbLdHgwGP(extractorInput);
            return 0;
        }
        if (i == 1) {
            m12278DjtfZs(extractorInput);
            return 0;
        }
        if (i == 2) {
            m12285zyhKqkFVOX(extractorInput);
            return 0;
        }
        if (i == 3) {
            m12279EcrQTnpuWeU(extractorInput);
            return 0;
        }
        if (i == 4) {
            m12284jtfZsNJMlC(extractorInput);
            return 0;
        }
        if (i == 5) {
            return m12283zyhKq(extractorInput, positionHolder);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12279EcrQTnpuWeU(ExtractorInput extractorInput) {
        FlacMetadataReader.FlacStreamMetadataHolder flacStreamMetadataHolder = new FlacMetadataReader.FlacStreamMetadataHolder(this.f11999lCixm);
        boolean zM12151oBRSAaY = false;
        while (!zM12151oBRSAaY) {
            zM12151oBRSAaY = FlacMetadataReader.m12151oBRSAaY(extractorInput, flacStreamMetadataHolder);
            this.f11999lCixm = (FlacStreamMetadata) Util.m8338lCixm(flacStreamMetadataHolder.f11818zyhKqkFVOX);
        }
        Assertions.m8066oBRSAaY(this.f11999lCixm);
        this.f11998fZsNJMl = Math.max(this.f11999lCixm.f11826ixm, 6);
        ((TrackOutput) Util.m8338lCixm(this.f12006jtfZsNJMlC)).mo11108oBRSAaY(this.f11999lCixm.m12162qkFVOXoBRSAaY(this.f12003zyhKqkFVOX, this.f12002puWeUzyhK));
        this.f12007qkFVOXoBRSAaY = 4;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12280RSAaYbLdHgwGP(ExtractorInput extractorInput) {
        this.f12002puWeUzyhK = FlacMetadataReader.m12143RSAaYb(extractorInput, !this.f12001ixm);
        this.f12007qkFVOXoBRSAaY = 1;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m12281qkFVOXoB() {
        ((TrackOutput) Util.m8338lCixm(this.f12006jtfZsNJMlC)).mo9274jtfZsNJMlC((this.f12005zyhKq * 1000000) / ((long) ((FlacStreamMetadata) Util.m8338lCixm(this.f11999lCixm)).f11832oBRSAaY), 1, this.f12000qkFVOXoB, 0, null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12008oBRSAaY = extractorOutput;
        this.f12006jtfZsNJMlC = extractorOutput.mo9268RSAaYb(0, 1);
        extractorOutput.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        if (j == 0) {
            this.f12007qkFVOXoBRSAaY = 0;
        } else {
            FlacBinarySearchSeeker flacBinarySearchSeeker = this.f11996DjtfZs;
            if (flacBinarySearchSeeker != null) {
                flacBinarySearchSeeker.m12038puWeUzyhK(j2);
            }
        }
        this.f12005zyhKq = j2 != 0 ? -1L : 0L;
        this.f12000qkFVOXoB = 0;
        this.f11995EcrQTnpuWeUzy.m8251sNJMlCixm(0);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final SeekMap m12282YbLdHgwGPDjtfZsN(long j, long j2) {
        Assertions.m8066oBRSAaY(this.f11999lCixm);
        FlacStreamMetadata flacStreamMetadata = this.f11999lCixm;
        if (flacStreamMetadata.f11829YbLdHgwGPDjtfZsN != null) {
            return new FlacSeekTableSeekMap(flacStreamMetadata, j);
        }
        if (j2 == -1 || flacStreamMetadata.f11824fZsNJMl <= 0) {
            return new SeekMap.Unseekable(flacStreamMetadata.m12161jtfZsNJMlC());
        }
        FlacBinarySearchSeeker flacBinarySearchSeeker = new FlacBinarySearchSeeker(flacStreamMetadata, this.f12004YbLdHgwGPDjtfZsN, j, j2);
        this.f11996DjtfZs = flacBinarySearchSeeker;
        return flacBinarySearchSeeker.m12034EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m12283zyhKq(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z;
        Assertions.m8066oBRSAaY(this.f12006jtfZsNJMlC);
        Assertions.m8066oBRSAaY(this.f11999lCixm);
        FlacBinarySearchSeeker flacBinarySearchSeeker = this.f11996DjtfZs;
        if (flacBinarySearchSeeker != null && flacBinarySearchSeeker.m12035RSAaYb()) {
            return this.f11996DjtfZs.m12037ixm(extractorInput, positionHolder);
        }
        if (this.f12005zyhKq == -1) {
            this.f12005zyhKq = FlacFrameReader.m12135lCixm(extractorInput, this.f11999lCixm);
            return 0;
        }
        int iM8266qkFVOXoBRSAaY = this.f11995EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY();
        if (iM8266qkFVOXoBRSAaY < 32768) {
            int i = extractorInput.read(this.f11995EcrQTnpuWeUzy.m8269oBRSAaY(), iM8266qkFVOXoBRSAaY, 32768 - iM8266qkFVOXoBRSAaY);
            z = i == -1;
            if (!z) {
                this.f11995EcrQTnpuWeUzy.m8271Cixm(iM8266qkFVOXoBRSAaY + i);
            } else if (this.f11995EcrQTnpuWeUzy.m8258zyhKqkFVOX() == 0) {
                m12281qkFVOXoB();
                return -1;
            }
        } else {
            z = false;
        }
        int iM8264jtfZsNJMlC = this.f11995EcrQTnpuWeUzy.m8264jtfZsNJMlC();
        int i2 = this.f12000qkFVOXoB;
        int i3 = this.f11998fZsNJMl;
        if (i2 < i3) {
            ParsableByteArray parsableByteArray = this.f11995EcrQTnpuWeUzy;
            parsableByteArray.m8261ixm(Math.min(i3 - i2, parsableByteArray.m8258zyhKqkFVOX()));
        }
        long jM12286oBRSAaY = m12286oBRSAaY(this.f11995EcrQTnpuWeUzy, z);
        int iM8264jtfZsNJMlC2 = this.f11995EcrQTnpuWeUzy.m8264jtfZsNJMlC() - iM8264jtfZsNJMlC;
        this.f11995EcrQTnpuWeUzy.m8246x6428a58a(iM8264jtfZsNJMlC);
        this.f12006jtfZsNJMlC.mo11070RSAaYb(this.f11995EcrQTnpuWeUzy, iM8264jtfZsNJMlC2);
        this.f12000qkFVOXoB += iM8264jtfZsNJMlC2;
        if (jM12286oBRSAaY != -1) {
            m12281qkFVOXoB();
            this.f12000qkFVOXoB = 0;
            this.f12005zyhKq = jM12286oBRSAaY;
        }
        if (this.f11995EcrQTnpuWeUzy.m8258zyhKqkFVOX() < 16) {
            int iM8258zyhKqkFVOX = this.f11995EcrQTnpuWeUzy.m8258zyhKqkFVOX();
            System.arraycopy(this.f11995EcrQTnpuWeUzy.m8269oBRSAaY(), this.f11995EcrQTnpuWeUzy.m8264jtfZsNJMlC(), this.f11995EcrQTnpuWeUzy.m8269oBRSAaY(), 0, iM8258zyhKqkFVOX);
            this.f11995EcrQTnpuWeUzy.m8246x6428a58a(0);
            this.f11995EcrQTnpuWeUzy.m8271Cixm(iM8258zyhKqkFVOX);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m12284jtfZsNJMlC(ExtractorInput extractorInput) {
        this.f12004YbLdHgwGPDjtfZsN = FlacMetadataReader.m12142EcrQTnpuWeUzy(extractorInput);
        ((ExtractorOutput) Util.m8338lCixm(this.f12008oBRSAaY)).mo9269lCixm(m12282YbLdHgwGPDjtfZsN(extractorInput.getPosition(), extractorInput.getLength()));
        this.f12007qkFVOXoBRSAaY = 5;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) throws Throwable {
        FlacMetadataReader.m12146ixm(extractorInput, false);
        return FlacMetadataReader.m12148zyhKqkFVOX(extractorInput);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m12285zyhKqkFVOX(ExtractorInput extractorInput) throws ParserException {
        FlacMetadataReader.m12145lCixm(extractorInput);
        this.f12007qkFVOXoBRSAaY = 3;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m12286oBRSAaY(ParsableByteArray parsableByteArray, boolean z) {
        boolean zM12133RSAaYb;
        Assertions.m8066oBRSAaY(this.f11999lCixm);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        while (iM8264jtfZsNJMlC <= parsableByteArray.m8266qkFVOXoBRSAaY() - 16) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            if (FlacFrameReader.m12133RSAaYb(parsableByteArray, this.f11999lCixm, this.f12004YbLdHgwGPDjtfZsN, this.f11997RSAaYb)) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                return this.f11997RSAaYb.f11817zyhKqkFVOX;
            }
            iM8264jtfZsNJMlC++;
        }
        if (!z) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            return -1L;
        }
        while (iM8264jtfZsNJMlC <= parsableByteArray.m8266qkFVOXoBRSAaY() - this.f11998fZsNJMl) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            try {
                zM12133RSAaYb = FlacFrameReader.m12133RSAaYb(parsableByteArray, this.f11999lCixm, this.f12004YbLdHgwGPDjtfZsN, this.f11997RSAaYb);
            } catch (IndexOutOfBoundsException unused) {
                zM12133RSAaYb = false;
            }
            if (parsableByteArray.m8264jtfZsNJMlC() <= parsableByteArray.m8266qkFVOXoBRSAaY() ? zM12133RSAaYb : false) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                return this.f11997RSAaYb.f11817zyhKqkFVOX;
            }
            iM8264jtfZsNJMlC++;
        }
        parsableByteArray.m8246x6428a58a(parsableByteArray.m8266qkFVOXoBRSAaY());
        return -1L;
    }

    public FlacExtractor(int i) {
        this.f12003zyhKqkFVOX = new byte[42];
        this.f11995EcrQTnpuWeUzy = new ParsableByteArray(new byte[32768], 0);
        this.f12001ixm = (i & 1) != 0;
        this.f11997RSAaYb = new FlacFrameReader.SampleNumberHolder();
        this.f12007qkFVOXoBRSAaY = 0;
    }
}
