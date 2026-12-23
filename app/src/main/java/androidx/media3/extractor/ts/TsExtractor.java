package androidx.media3.extractor.ts;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import androidx.media3.extractor.ts.TsExtractor;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class TsExtractor implements Extractor {

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final ExtractorsFactory f13390xm = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.un
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return TsExtractor.m13307RSAaYb();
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
    public final int f13391EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final TsDurationReader f13392DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f13393RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final SparseBooleanArray f13394fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f13395EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final SparseArray f13396lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f13397lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public TsPayloadReader f13398DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13399RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public TsBinarySearchSeeker f13400qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f13401ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f13402ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final SubtitleParser.Factory f13403puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f13404zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final SparseBooleanArray f13405YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ExtractorOutput f13406zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SparseIntArray f13407jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final TsPayloadReader.Factory f13408qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f13409OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f13410zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ParsableByteArray f13411oBRSAaY;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public class PatReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ParsableBitArray f13413zyhKqkFVOX = new ParsableBitArray(new byte[4]);

        public PatReader() {
        }

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13260EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
            if (parsableByteArray.m8236EcrQTnpuWeU() == 0 && (parsableByteArray.m8236EcrQTnpuWeU() & 128) != 0) {
                parsableByteArray.m8261ixm(6);
                int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX() / 4;
                for (int i = 0; i < iM8258zyhKqkFVOX; i++) {
                    parsableByteArray.m8259YbLdHgwGPDjtfZsN(this.f13413zyhKqkFVOX, 4);
                    int iM8217puWeUzyhK = this.f13413zyhKqkFVOX.m8217puWeUzyhK(16);
                    this.f13413zyhKqkFVOX.m8223OXoBRSAaYbL(3);
                    if (iM8217puWeUzyhK == 0) {
                        this.f13413zyhKqkFVOX.m8223OXoBRSAaYbL(13);
                    } else {
                        int iM8217puWeUzyhK2 = this.f13413zyhKqkFVOX.m8217puWeUzyhK(13);
                        if (TsExtractor.this.f13396lCixm.get(iM8217puWeUzyhK2) == null) {
                            TsExtractor.this.f13396lCixm.put(iM8217puWeUzyhK2, new SectionReader(TsExtractor.this.new PmtReader(iM8217puWeUzyhK2)));
                            TsExtractor.m13317zyhKq(TsExtractor.this);
                        }
                    }
                }
                if (TsExtractor.this.f13404zyhKqkFVOX != 2) {
                    TsExtractor.this.f13396lCixm.remove(0);
                }
            }
        }

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13261ixm(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }
    }

    public class PmtReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f13415RSAaYb;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ParsableBitArray f13417zyhKqkFVOX = new ParsableBitArray(new byte[5]);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SparseArray f13414EcrQTnpuWeUzy = new SparseArray();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final SparseIntArray f13416ixm = new SparseIntArray();

        public PmtReader(int i) {
            this.f13415RSAaYb = i;
        }

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13260EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
            TimestampAdjuster timestampAdjuster;
            if (parsableByteArray.m8236EcrQTnpuWeU() != 2) {
                return;
            }
            if (TsExtractor.this.f13404zyhKqkFVOX == 1 || TsExtractor.this.f13404zyhKqkFVOX == 2 || TsExtractor.this.f13399RSAaYbLdHgwGP == 1) {
                timestampAdjuster = (TimestampAdjuster) TsExtractor.this.f13393RSAaYb.get(0);
            } else {
                timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f13393RSAaYb.get(0)).m8303RSAaYb());
                TsExtractor.this.f13393RSAaYb.add(timestampAdjuster);
            }
            if ((parsableByteArray.m8236EcrQTnpuWeU() & 128) == 0) {
                return;
            }
            parsableByteArray.m8261ixm(1);
            int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
            int i = 3;
            parsableByteArray.m8261ixm(3);
            parsableByteArray.m8259YbLdHgwGPDjtfZsN(this.f13417zyhKqkFVOX, 2);
            this.f13417zyhKqkFVOX.m8223OXoBRSAaYbL(3);
            int i2 = 13;
            TsExtractor.this.f13397lCixm = this.f13417zyhKqkFVOX.m8217puWeUzyhK(13);
            parsableByteArray.m8259YbLdHgwGPDjtfZsN(this.f13417zyhKqkFVOX, 2);
            int i3 = 4;
            this.f13417zyhKqkFVOX.m8223OXoBRSAaYbL(4);
            parsableByteArray.m8261ixm(this.f13417zyhKqkFVOX.m8217puWeUzyhK(12));
            if (TsExtractor.this.f13404zyhKqkFVOX == 2 && TsExtractor.this.f13398DjtfZsNJMl == null) {
                TsPayloadReader.EsInfo esInfo = new TsPayloadReader.EsInfo(21, null, 0, null, Util.f8242jtfZsNJMlC);
                TsExtractor tsExtractor = TsExtractor.this;
                tsExtractor.f13398DjtfZsNJMl = tsExtractor.f13408qkFVOXoBRSAaY.mo13166zyhKqkFVOX(21, esInfo);
                if (TsExtractor.this.f13398DjtfZsNJMl != null) {
                    TsExtractor.this.f13398DjtfZsNJMl.mo13265ixm(timestampAdjuster, TsExtractor.this.f13406zyhKq, new TsPayloadReader.TrackIdGenerator(iM8233OXoBRS, 21, Segment.SIZE));
                }
            }
            this.f13414EcrQTnpuWeUzy.clear();
            this.f13416ixm.clear();
            int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
            while (iM8258zyhKqkFVOX > 0) {
                parsableByteArray.m8259YbLdHgwGPDjtfZsN(this.f13417zyhKqkFVOX, 5);
                int iM8217puWeUzyhK = this.f13417zyhKqkFVOX.m8217puWeUzyhK(8);
                this.f13417zyhKqkFVOX.m8223OXoBRSAaYbL(i);
                int iM8217puWeUzyhK2 = this.f13417zyhKqkFVOX.m8217puWeUzyhK(i2);
                this.f13417zyhKqkFVOX.m8223OXoBRSAaYbL(i3);
                int iM8217puWeUzyhK3 = this.f13417zyhKqkFVOX.m8217puWeUzyhK(12);
                TsPayloadReader.EsInfo esInfoM13327zyhKqkFVOX = m13327zyhKqkFVOX(parsableByteArray, iM8217puWeUzyhK3);
                if (iM8217puWeUzyhK == 6 || iM8217puWeUzyhK == 5) {
                    iM8217puWeUzyhK = esInfoM13327zyhKqkFVOX.f13425zyhKqkFVOX;
                }
                iM8258zyhKqkFVOX -= iM8217puWeUzyhK3 + 5;
                int i4 = TsExtractor.this.f13404zyhKqkFVOX == 2 ? iM8217puWeUzyhK : iM8217puWeUzyhK2;
                if (!TsExtractor.this.f13394fZsNJMl.get(i4)) {
                    TsPayloadReader tsPayloadReaderMo13166zyhKqkFVOX = (TsExtractor.this.f13404zyhKqkFVOX == 2 && iM8217puWeUzyhK == 21) ? TsExtractor.this.f13398DjtfZsNJMl : TsExtractor.this.f13408qkFVOXoBRSAaY.mo13166zyhKqkFVOX(iM8217puWeUzyhK, esInfoM13327zyhKqkFVOX);
                    if (TsExtractor.this.f13404zyhKqkFVOX != 2 || iM8217puWeUzyhK2 < this.f13416ixm.get(i4, Segment.SIZE)) {
                        this.f13416ixm.put(i4, iM8217puWeUzyhK2);
                        this.f13414EcrQTnpuWeUzy.put(i4, tsPayloadReaderMo13166zyhKqkFVOX);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f13416ixm.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.f13416ixm.keyAt(i5);
                int iValueAt = this.f13416ixm.valueAt(i5);
                TsExtractor.this.f13394fZsNJMl.put(iKeyAt, true);
                TsExtractor.this.f13405YbLdHgwGPDjtfZsN.put(iValueAt, true);
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.f13414EcrQTnpuWeUzy.valueAt(i5);
                if (tsPayloadReader != null) {
                    if (tsPayloadReader != TsExtractor.this.f13398DjtfZsNJMl) {
                        tsPayloadReader.mo13265ixm(timestampAdjuster, TsExtractor.this.f13406zyhKq, new TsPayloadReader.TrackIdGenerator(iM8233OXoBRS, iKeyAt, Segment.SIZE));
                    }
                    TsExtractor.this.f13396lCixm.put(iValueAt, tsPayloadReader);
                }
            }
            if (TsExtractor.this.f13404zyhKqkFVOX == 2) {
                if (TsExtractor.this.f13395EcrQTnpuWeU) {
                    return;
                }
                TsExtractor.this.f13406zyhKq.mo9270RSAaYbLdHgwGP();
                TsExtractor.this.f13399RSAaYbLdHgwGP = 0;
                TsExtractor.this.f13395EcrQTnpuWeU = true;
                return;
            }
            TsExtractor.this.f13396lCixm.remove(this.f13415RSAaYb);
            TsExtractor tsExtractor2 = TsExtractor.this;
            tsExtractor2.f13399RSAaYbLdHgwGP = tsExtractor2.f13404zyhKqkFVOX == 1 ? 0 : TsExtractor.this.f13399RSAaYbLdHgwGP - 1;
            if (TsExtractor.this.f13399RSAaYbLdHgwGP == 0) {
                TsExtractor.this.f13406zyhKq.mo9270RSAaYbLdHgwGP();
                TsExtractor.this.f13395EcrQTnpuWeU = true;
            }
        }

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13261ixm(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TsPayloadReader.EsInfo m13327zyhKqkFVOX(ParsableByteArray parsableByteArray, int i) {
            int i2;
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int i3 = iM8264jtfZsNJMlC + i;
            int i4 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iM8236EcrQTnpuWeU = 0;
            while (parsableByteArray.m8264jtfZsNJMlC() < i3) {
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                int iM8264jtfZsNJMlC2 = parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8236EcrQTnpuWeU();
                if (iM8264jtfZsNJMlC2 > i3) {
                    break;
                }
                if (iM8236EcrQTnpuWeU2 == 5) {
                    long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
                    if (jM8239XoBRSAaYbLdHgw == 1094921523) {
                        i4 = 129;
                    } else if (jM8239XoBRSAaYbLdHgw == 1161904947) {
                        i4 = 135;
                    } else if (jM8239XoBRSAaYbLdHgw == 1094921524) {
                        i4 = 172;
                    } else if (jM8239XoBRSAaYbLdHgw == 1212503619) {
                        i4 = 36;
                    }
                } else if (iM8236EcrQTnpuWeU2 == 106) {
                    i4 = 129;
                } else if (iM8236EcrQTnpuWeU2 == 122) {
                    i4 = 135;
                } else if (iM8236EcrQTnpuWeU2 == 127) {
                    int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                    if (iM8236EcrQTnpuWeU3 == 21) {
                        i4 = 172;
                    } else if (iM8236EcrQTnpuWeU3 == 14) {
                        i4 = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                    } else if (iM8236EcrQTnpuWeU3 == 33) {
                        i4 = 139;
                    }
                } else {
                    if (iM8236EcrQTnpuWeU2 == 123) {
                        i2 = Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE;
                    } else if (iM8236EcrQTnpuWeU2 == 10) {
                        String strTrim = parsableByteArray.m8240zyhKqkFVO(3).trim();
                        iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                        str = strTrim;
                    } else if (iM8236EcrQTnpuWeU2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (parsableByteArray.m8264jtfZsNJMlC() < iM8264jtfZsNJMlC2) {
                            String strTrim2 = parsableByteArray.m8240zyhKqkFVO(3).trim();
                            int iM8236EcrQTnpuWeU4 = parsableByteArray.m8236EcrQTnpuWeU();
                            byte[] bArr = new byte[4];
                            parsableByteArray.m8227DjtfZs(bArr, 0, 4);
                            arrayList2.add(new TsPayloadReader.DvbSubtitleInfo(strTrim2, iM8236EcrQTnpuWeU4, bArr));
                        }
                        arrayList = arrayList2;
                        i4 = 89;
                    } else if (iM8236EcrQTnpuWeU2 == 111) {
                        i2 = 257;
                    }
                    i4 = i2;
                }
                parsableByteArray.m8261ixm(iM8264jtfZsNJMlC2 - parsableByteArray.m8264jtfZsNJMlC());
            }
            parsableByteArray.m8246x6428a58a(i3);
            return new TsPayloadReader.EsInfo(i4, str, iM8236EcrQTnpuWeU, arrayList, Arrays.copyOfRange(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, i3));
        }
    }

    @Deprecated
    public TsExtractor() {
        this(1, 1, SubtitleParser.Factory.f12666zyhKqkFVOX, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(0), 112800);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m13307RSAaYb() {
        return new Extractor[]{new TsExtractor(1, SubtitleParser.Factory.f12666zyhKqkFVOX)};
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private void m13315EcrQTnpuWeUz(long j) {
        if (this.f13410zyhKqkFVOX) {
            return;
        }
        this.f13410zyhKqkFVOX = true;
        if (this.f13392DjtfZs.m13297EcrQTnpuWeUzy() == -9223372036854775807L) {
            this.f13406zyhKq.mo9269lCixm(new SeekMap.Unseekable(this.f13392DjtfZs.m13297EcrQTnpuWeUzy()));
            return;
        }
        TsBinarySearchSeeker tsBinarySearchSeeker = new TsBinarySearchSeeker(this.f13392DjtfZs.m13300ixm(), this.f13392DjtfZs.m13297EcrQTnpuWeUzy(), j, this.f13397lCixm, this.f13402ixm);
        this.f13400qkFVOXoB = tsBinarySearchSeeker;
        this.f13406zyhKq.mo9269lCixm(tsBinarySearchSeeker.m12034EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ int m13317zyhKq(TsExtractor tsExtractor) {
        int i = tsExtractor.f13399RSAaYbLdHgwGP;
        tsExtractor.f13399RSAaYbLdHgwGP = i + 1;
        return i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i;
        long length = extractorInput.getLength();
        boolean z = this.f13404zyhKqkFVOX == 2;
        if (this.f13395EcrQTnpuWeU) {
            if (length != -1 && !z && !this.f13392DjtfZs.m13298RSAaYb()) {
                return this.f13392DjtfZs.m13305oBRSAaY(extractorInput, positionHolder, this.f13397lCixm);
            }
            m13315EcrQTnpuWeUz(length);
            if (this.f13409OXoBRSAaYbL) {
                this.f13409OXoBRSAaYbL = false;
                mo10896zyhKqkFVOX(0L, 0L);
                if (extractorInput.getPosition() != 0) {
                    positionHolder.f11871zyhKqkFVOX = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker tsBinarySearchSeeker = this.f13400qkFVOXoB;
            if (tsBinarySearchSeeker != null && tsBinarySearchSeeker.m12035RSAaYb()) {
                return this.f13400qkFVOXoB.m12037ixm(extractorInput, positionHolder);
            }
        }
        if (!m13325AaYbLdHgwGPDjtfZ(extractorInput)) {
            for (int i2 = 0; i2 < this.f13396lCixm.size(); i2++) {
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.f13396lCixm.valueAt(i2);
                if (tsPayloadReader instanceof PesReader) {
                    PesReader pesReader = (PesReader) tsPayloadReader;
                    if (pesReader.m13264RSAaYb(z)) {
                        pesReader.mo13263EcrQTnpuWeUzy(new ParsableByteArray(), 1);
                    }
                }
            }
            return -1;
        }
        int iM13326hKqkFVOX = m13326hKqkFVOX();
        int iM8266qkFVOXoBRSAaY = this.f13411oBRSAaY.m8266qkFVOXoBRSAaY();
        if (iM13326hKqkFVOX > iM8266qkFVOXoBRSAaY) {
            return 0;
        }
        int iM8268zyhKqkFVOX = this.f13411oBRSAaY.m8268zyhKqkFVOX();
        if ((8388608 & iM8268zyhKqkFVOX) != 0) {
            this.f13411oBRSAaY.m8246x6428a58a(iM13326hKqkFVOX);
            return 0;
        }
        int i3 = (4194304 & iM8268zyhKqkFVOX) != 0 ? 1 : 0;
        int i4 = (2096896 & iM8268zyhKqkFVOX) >> 8;
        boolean z2 = (iM8268zyhKqkFVOX & 32) != 0;
        TsPayloadReader tsPayloadReader2 = (iM8268zyhKqkFVOX & 16) != 0 ? (TsPayloadReader) this.f13396lCixm.get(i4) : null;
        if (tsPayloadReader2 == null) {
            this.f13411oBRSAaY.m8246x6428a58a(iM13326hKqkFVOX);
            return 0;
        }
        if (this.f13404zyhKqkFVOX != 2) {
            int i5 = iM8268zyhKqkFVOX & 15;
            i = 0;
            int i6 = this.f13407jtfZsNJMlC.get(i4, i5 - 1);
            this.f13407jtfZsNJMlC.put(i4, i5);
            if (i6 == i5) {
                this.f13411oBRSAaY.m8246x6428a58a(iM13326hKqkFVOX);
                return 0;
            }
            if (i5 != ((i6 + 1) & 15)) {
                tsPayloadReader2.mo13267zyhKqkFVOX();
            }
        } else {
            i = 0;
        }
        if (z2) {
            int iM8236EcrQTnpuWeU = this.f13411oBRSAaY.m8236EcrQTnpuWeU();
            i3 |= (this.f13411oBRSAaY.m8236EcrQTnpuWeU() & 64) != 0 ? 2 : i;
            this.f13411oBRSAaY.m8261ixm(iM8236EcrQTnpuWeU - 1);
        }
        boolean z3 = this.f13395EcrQTnpuWeU;
        if (m13324RSAaY(i4)) {
            this.f13411oBRSAaY.m8271Cixm(iM13326hKqkFVOX);
            tsPayloadReader2.mo13263EcrQTnpuWeUzy(this.f13411oBRSAaY, i3);
            this.f13411oBRSAaY.m8271Cixm(iM8266qkFVOXoBRSAaY);
        }
        if (this.f13404zyhKqkFVOX != 2 && !z3 && this.f13395EcrQTnpuWeU && length != -1) {
            this.f13409OXoBRSAaYbL = true;
        }
        this.f13411oBRSAaY.m8246x6428a58a(iM13326hKqkFVOX);
        return i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m13323VOXoBRSAa() {
        this.f13394fZsNJMl.clear();
        this.f13396lCixm.clear();
        SparseArray sparseArrayMo13163EcrQTnpuWeUzy = this.f13408qkFVOXoBRSAaY.mo13163EcrQTnpuWeUzy();
        int size = sparseArrayMo13163EcrQTnpuWeUzy.size();
        for (int i = 0; i < size; i++) {
            this.f13396lCixm.put(sparseArrayMo13163EcrQTnpuWeUzy.keyAt(i), (TsPayloadReader) sparseArrayMo13163EcrQTnpuWeUzy.valueAt(i));
        }
        this.f13396lCixm.put(0, new SectionReader(new PatReader()));
        this.f13398DjtfZsNJMl = null;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m13324RSAaY(int i) {
        return this.f13404zyhKqkFVOX == 2 || this.f13395EcrQTnpuWeU || !this.f13405YbLdHgwGPDjtfZsN.get(i, false);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        if ((this.f13391EcrQTnpuWeUzy & 1) == 0) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.f13403puWeUzyhK);
        }
        this.f13406zyhKq = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        TsBinarySearchSeeker tsBinarySearchSeeker;
        Assertions.m8065qkFVOXoBRSAaY(this.f13404zyhKqkFVOX != 2);
        int size = this.f13393RSAaYb.size();
        for (int i = 0; i < size; i++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f13393RSAaYb.get(i);
            boolean z = timestampAdjuster.m8307jtfZsNJMlC() == -9223372036854775807L;
            if (!z) {
                long jM8303RSAaYb = timestampAdjuster.m8303RSAaYb();
                z = (jM8303RSAaYb == -9223372036854775807L || jM8303RSAaYb == 0 || jM8303RSAaYb == j2) ? false : true;
            }
            if (z) {
                timestampAdjuster.m8304lCixm(j2);
            }
        }
        if (j2 != 0 && (tsBinarySearchSeeker = this.f13400qkFVOXoB) != null) {
            tsBinarySearchSeeker.m12038puWeUzyhK(j2);
        }
        this.f13411oBRSAaY.m8251sNJMlCixm(0);
        this.f13407jtfZsNJMlC.clear();
        for (int i2 = 0; i2 < this.f13396lCixm.size(); i2++) {
            ((TsPayloadReader) this.f13396lCixm.valueAt(i2)).mo13267zyhKqkFVOX();
        }
        this.f13401ixm = 0;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m13325AaYbLdHgwGPDjtfZ(ExtractorInput extractorInput) {
        byte[] bArrM8269oBRSAaY = this.f13411oBRSAaY.m8269oBRSAaY();
        if (9400 - this.f13411oBRSAaY.m8264jtfZsNJMlC() < 188) {
            int iM8258zyhKqkFVOX = this.f13411oBRSAaY.m8258zyhKqkFVOX();
            if (iM8258zyhKqkFVOX > 0) {
                System.arraycopy(bArrM8269oBRSAaY, this.f13411oBRSAaY.m8264jtfZsNJMlC(), bArrM8269oBRSAaY, 0, iM8258zyhKqkFVOX);
            }
            this.f13411oBRSAaY.m8248YbLdHgwGPDjtfZsN(bArrM8269oBRSAaY, iM8258zyhKqkFVOX);
        }
        while (this.f13411oBRSAaY.m8258zyhKqkFVOX() < 188) {
            int iM8266qkFVOXoBRSAaY = this.f13411oBRSAaY.m8266qkFVOXoBRSAaY();
            int i = extractorInput.read(bArrM8269oBRSAaY, iM8266qkFVOXoBRSAaY, 9400 - iM8266qkFVOXoBRSAaY);
            if (i == -1) {
                return false;
            }
            this.f13411oBRSAaY.m8271Cixm(iM8266qkFVOXoBRSAaY + i);
        }
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        byte[] bArrM8269oBRSAaY = this.f13411oBRSAaY.m8269oBRSAaY();
        extractorInput.mo12092zyhKq(bArrM8269oBRSAaY, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    extractorInput.mo12091YbLdHgwGPDjtfZsN(i);
                    return true;
                }
                if (bArrM8269oBRSAaY[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m13326hKqkFVOX() throws ParserException {
        int iM8264jtfZsNJMlC = this.f13411oBRSAaY.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = this.f13411oBRSAaY.m8266qkFVOXoBRSAaY();
        int iM13336zyhKqkFVOX = TsUtil.m13336zyhKqkFVOX(this.f13411oBRSAaY.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        this.f13411oBRSAaY.m8246x6428a58a(iM13336zyhKqkFVOX);
        int i = iM13336zyhKqkFVOX + 188;
        if (i <= iM8266qkFVOXoBRSAaY) {
            this.f13401ixm = 0;
            return i;
        }
        int i2 = this.f13401ixm + (iM13336zyhKqkFVOX - iM8264jtfZsNJMlC);
        this.f13401ixm = i2;
        if (this.f13404zyhKqkFVOX != 2 || i2 <= 376) {
            return i;
        }
        throw ParserException.m7662zyhKqkFVOX("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    public TsExtractor(int i, SubtitleParser.Factory factory) {
        this(1, i, factory, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(0), 112800);
    }

    public TsExtractor(int i, int i2, SubtitleParser.Factory factory, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory2, int i3) {
        this.f13408qkFVOXoBRSAaY = (TsPayloadReader.Factory) Assertions.m8066oBRSAaY(factory2);
        this.f13402ixm = i3;
        this.f13404zyhKqkFVOX = i;
        this.f13391EcrQTnpuWeUzy = i2;
        this.f13403puWeUzyhK = factory;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.f13393RSAaYb = arrayList;
            arrayList.add(timestampAdjuster);
        } else {
            this.f13393RSAaYb = Collections.singletonList(timestampAdjuster);
        }
        this.f13411oBRSAaY = new ParsableByteArray(new byte[9400], 0);
        this.f13394fZsNJMl = new SparseBooleanArray();
        this.f13405YbLdHgwGPDjtfZsN = new SparseBooleanArray();
        this.f13396lCixm = new SparseArray();
        this.f13407jtfZsNJMlC = new SparseIntArray();
        this.f13392DjtfZs = new TsDurationReader(i3);
        this.f13406zyhKq = ExtractorOutput.f11815ixm;
        this.f13397lCixm = -1;
        m13323VOXoBRSAa();
    }
}
