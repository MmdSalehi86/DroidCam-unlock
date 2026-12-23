package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.MediaParser$InputReader;
import android.media.MediaParser$OutputConsumer;
import android.util.Pair;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.NoOpExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1426xb;
import com.dev47apps.obsdroidcam.H7;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class OutputConsumerAdapterV30 implements MediaParser$OutputConsumer {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final Pair f10812lCixm = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final Pattern f10813xm = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f10814EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String f10815DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ArrayList f10816RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MediaParser.SeekMap f10817fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f10818EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ExtractorOutput f10819lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f10820DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public List f10821RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ChunkIndex f10822qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f10823ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f10824ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Format f10825puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f10826zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MediaParser.SeekMap f10827YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public TimestampAdjuster f10828zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f10829jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f10830qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f10831OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f10832zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final DataReaderAdapter f10833oBRSAaY;

    public static final class DataReaderAdapter implements DataReader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public MediaParser$InputReader f10834zyhKqkFVOX;

        private DataReaderAdapter() {
        }

        @Override // androidx.media3.common.DataReader
        public int read(byte[] bArr, int i, int i2) {
            return AbstractC1426xb.m21883zyhKqkFVOX(Util.m8338lCixm(this.f10834zyhKqkFVOX)).read(bArr, i, i2);
        }
    }

    public static final class SeekMapAdapter implements SeekMap {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaParser.SeekMap f10835zyhKqkFVOX;

        public SeekMapAdapter(MediaParser.SeekMap seekMap) {
            this.f10835zyhKqkFVOX = seekMap;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static SeekPoint m11320zyhKqkFVOX(MediaParser.SeekPoint seekPoint) {
            return new SeekPoint(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo11026qkFVOXoB() {
            long durationMicros = this.f10835zyhKqkFVOX.getDurationMicros();
            if (durationMicros != -2147483648L) {
                return durationMicros;
            }
            return -9223372036854775807L;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
            Pair seekPoints = this.f10835zyhKqkFVOX.getSeekPoints(j);
            Object obj = seekPoints.first;
            return obj == seekPoints.second ? new SeekMap.SeekPoints(m11320zyhKqkFVOX(H7.m17622zyhKqkFVOX(obj))) : new SeekMap.SeekPoints(m11320zyhKqkFVOX(H7.m17622zyhKqkFVOX(obj)), m11320zyhKqkFVOX(H7.m17622zyhKqkFVOX(seekPoints.second)));
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean mo11322oBRSAaY() {
            return this.f10835zyhKqkFVOX.isSeekable();
        }
    }

    public OutputConsumerAdapterV30() {
        this(null, -2, false);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m11302RSAaYb(MediaFormat mediaFormat, String str, int i) {
        if (mediaFormat.getInteger(str, 0) != 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static DrmInitData m11303EcrQTnpuWeU(String str, android.media.DrmInitData drmInitData) {
        if (drmInitData == null) {
            return null;
        }
        int schemeInitDataCount = drmInitData.getSchemeInitDataCount();
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[schemeInitDataCount];
        for (int i = 0; i < schemeInitDataCount; i++) {
            android.media.DrmInitData.SchemeInitData schemeInitDataAt = drmInitData.getSchemeInitDataAt(i);
            schemeDataArr[i] = new DrmInitData.SchemeData(schemeInitDataAt.uuid, schemeInitDataAt.mimeType, schemeInitDataAt.data);
        }
        return new DrmInitData(str, schemeDataArr);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m11304lCixm(MediaFormat mediaFormat) {
        return m11302RSAaYb(mediaFormat, "is-forced-subtitle", 2) | m11302RSAaYb(mediaFormat, "is-autoselect", 4) | m11302RSAaYb(mediaFormat, "is-default", 1);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m11306OXoBRSAaYbL(String str) {
        byte b;
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -450004177:
                b = !str.equals("metadata") ? (byte) -1 : (byte) 0;
                break;
            case -284840886:
                b = !str.equals(AppLovinMediationProvider.UNKNOWN) ? (byte) -1 : (byte) 1;
                break;
            case 3556653:
                b = !str.equals("text") ? (byte) -1 : (byte) 2;
                break;
            case 93166550:
                b = !str.equals("audio") ? (byte) -1 : (byte) 3;
                break;
            case 112202875:
                b = !str.equals(NucPvexsjct.bkyvrODAxmoQQtt) ? (byte) -1 : (byte) 4;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return 5;
            case 1:
                return -1;
            case 2:
                return 3;
            case 3:
                return 1;
            case 4:
                return 2;
            default:
                return MimeTypes.m7652puWeUzyhK(str);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static List m11307oBRSAaY(MediaFormat mediaFormat) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            StringBuilder sb = new StringBuilder();
            sb.append("csd-");
            int i2 = i + 1;
            sb.append(i);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb.toString());
            if (byteBuffer == null) {
                return arrayList;
            }
            arrayList.add(MediaFormatUtil.m8189zyhKqkFVOX(byteBuffer));
            i = i2;
        }
    }

    public void onSampleCompleted(int i, long j, int i2, int i3, int i4, MediaCodec.CryptoInfo cryptoInfo) {
        long j2 = this.f10832zyhKqkFVOX;
        if (j2 == -9223372036854775807L || j < j2) {
            TimestampAdjuster timestampAdjuster = this.f10828zyhKq;
            if (timestampAdjuster != null) {
                j = timestampAdjuster.m8306zyhKqkFVOX(j);
            }
            ((TrackOutput) Assertions.m8066oBRSAaY((TrackOutput) this.f10826zyhKqkFVOX.get(i))).mo9274jtfZsNJMlC(j, i2, i3, i4, m11311RSAaYbLdHgwGP(i, cryptoInfo));
        }
    }

    public void onSampleDataFound(int i, MediaParser$InputReader mediaParser$InputReader) {
        m11308EcrQTnpuWeUzy(i);
        this.f10833oBRSAaY.f10834zyhKqkFVOX = mediaParser$InputReader;
        TrackOutput trackOutputMo9268RSAaYb = (TrackOutput) this.f10826zyhKqkFVOX.get(i);
        if (trackOutputMo9268RSAaYb == null) {
            trackOutputMo9268RSAaYb = this.f10819lCixm.mo9268RSAaYb(i, -1);
            this.f10826zyhKqkFVOX.set(i, trackOutputMo9268RSAaYb);
        }
        trackOutputMo9268RSAaYb.mo11067EcrQTnpuWeUzy(this.f10833oBRSAaY, (int) mediaParser$InputReader.getLength(), true);
    }

    public void onSeekMapFound(MediaParser.SeekMap seekMap) {
        SeekMap seekMapAdapter;
        if (this.f10829jtfZsNJMlC && this.f10817fZsNJMl == null) {
            this.f10817fZsNJMl = seekMap;
            return;
        }
        this.f10827YbLdHgwGPDjtfZsN = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        ExtractorOutput extractorOutput = this.f10819lCixm;
        if (this.f10823ixm) {
            if (durationMicros == -2147483648L) {
                durationMicros = -9223372036854775807L;
            }
            seekMapAdapter = new SeekMap.Unseekable(durationMicros);
        } else {
            seekMapAdapter = new SeekMapAdapter(seekMap);
        }
        extractorOutput.mo9269lCixm(seekMapAdapter);
    }

    public void onTrackCountFound(int i) {
        this.f10831OXoBRSAaYbL = true;
        m11310fZsNJMl();
    }

    public void onTrackDataFound(int i, MediaParser.TrackData trackData) {
        if (m11316YbLdHgwGPDjtfZsN(trackData.mediaFormat)) {
            return;
        }
        m11308EcrQTnpuWeUzy(i);
        TrackOutput trackOutput = (TrackOutput) this.f10826zyhKqkFVOX.get(i);
        if (trackOutput == null) {
            String string = trackData.mediaFormat.getString("track-type-string");
            int iM11306OXoBRSAaYbL = m11306OXoBRSAaYbL(string != null ? string : trackData.mediaFormat.getString("mime"));
            if (iM11306OXoBRSAaYbL == this.f10830qkFVOXoBRSAaY) {
                this.f10818EcrQTnpuWeU = i;
            }
            TrackOutput trackOutputMo9268RSAaYb = this.f10819lCixm.mo9268RSAaYb(i, iM11306OXoBRSAaYbL);
            this.f10826zyhKqkFVOX.set(i, trackOutputMo9268RSAaYb);
            if (string != null) {
                return;
            } else {
                trackOutput = trackOutputMo9268RSAaYb;
            }
        }
        Format formatM11319zyhKqkFVOX = m11319zyhKqkFVOX(trackData);
        Format format = this.f10825puWeUzyhK;
        trackOutput.mo11108oBRSAaY((format == null || i != this.f10818EcrQTnpuWeU) ? formatM11319zyhKqkFVOX : formatM11319zyhKqkFVOX.m7401puWeUzyhK(format));
        this.f10814EcrQTnpuWeUzy.set(i, formatM11319zyhKqkFVOX);
        m11310fZsNJMl();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m11308EcrQTnpuWeUzy(int i) {
        for (int size = this.f10826zyhKqkFVOX.size(); size <= i; size++) {
            this.f10826zyhKqkFVOX.add(null);
            this.f10814EcrQTnpuWeUzy.add(null);
            this.f10824ixm.add(null);
            this.f10816RSAaYb.add(null);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m11309DjtfZs(ExtractorOutput extractorOutput) {
        this.f10819lCixm = extractorOutput;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m11310fZsNJMl() {
        if (!this.f10831OXoBRSAaYbL || this.f10820DjtfZsNJMl) {
            return;
        }
        int size = this.f10826zyhKqkFVOX.size();
        for (int i = 0; i < size; i++) {
            if (this.f10826zyhKqkFVOX.get(i) == null) {
                return;
            }
        }
        this.f10819lCixm.mo9270RSAaYbLdHgwGP();
        this.f10820DjtfZsNJMl = true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final TrackOutput.CryptoData m11311RSAaYbLdHgwGP(int i, MediaCodec.CryptoInfo cryptoInfo) {
        int i2;
        int i3;
        if (cryptoInfo == null) {
            return null;
        }
        if (((MediaCodec.CryptoInfo) this.f10824ixm.get(i)) == cryptoInfo) {
            return (TrackOutput.CryptoData) Assertions.m8066oBRSAaY((TrackOutput.CryptoData) this.f10816RSAaYb.get(i));
        }
        try {
            Matcher matcher = f10813xm.matcher(cryptoInfo.toString());
            matcher.find();
            i2 = Integer.parseInt((String) Util.m8338lCixm(matcher.group(1)));
            i3 = Integer.parseInt((String) Util.m8338lCixm(matcher.group(2)));
        } catch (RuntimeException e) {
            Log.m8163RSAaYb("OConsumerAdapterV30", "Unexpected error while parsing CryptoInfo: " + cryptoInfo, e);
            i2 = 0;
            i3 = 0;
        }
        TrackOutput.CryptoData cryptoData = new TrackOutput.CryptoData(cryptoInfo.mode, cryptoInfo.key, i2, i3);
        this.f10824ixm.set(i, cryptoInfo);
        this.f10816RSAaYb.set(i, cryptoData);
        return cryptoData;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m11312qkFVOXoB(long j) {
        this.f10832zyhKqkFVOX = j;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MediaParser.SeekMap m11313ixm() {
        return this.f10817fZsNJMl;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Pair m11314puWeUzyhK(long j) {
        MediaParser.SeekMap seekMap = this.f10827YbLdHgwGPDjtfZsN;
        return seekMap != null ? seekMap.getSeekPoints(j) : f10812lCixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m11315zyhKqkFVOX() {
        this.f10823ixm = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m11316YbLdHgwGPDjtfZsN(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("chunk-index-int-sizes");
        if (byteBuffer == null) {
            return false;
        }
        IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
        LongBuffer longBufferAsLongBuffer = ((ByteBuffer) Assertions.m8066oBRSAaY(mediaFormat.getByteBuffer("chunk-index-long-offsets"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer2 = ((ByteBuffer) Assertions.m8066oBRSAaY(mediaFormat.getByteBuffer("chunk-index-long-us-durations"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer3 = ((ByteBuffer) Assertions.m8066oBRSAaY(mediaFormat.getByteBuffer("chunk-index-long-us-times"))).asLongBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        long[] jArr = new long[longBufferAsLongBuffer.remaining()];
        long[] jArr2 = new long[longBufferAsLongBuffer2.remaining()];
        long[] jArr3 = new long[longBufferAsLongBuffer3.remaining()];
        intBufferAsIntBuffer.get(iArr);
        longBufferAsLongBuffer.get(jArr);
        longBufferAsLongBuffer2.get(jArr2);
        longBufferAsLongBuffer3.get(jArr3);
        ChunkIndex chunkIndex = new ChunkIndex(iArr, jArr, jArr2, jArr3);
        this.f10822qkFVOXoB = chunkIndex;
        this.f10819lCixm.mo9269lCixm(chunkIndex);
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m11317zyhKq(String str) {
        this.f10815DjtfZs = m11305jtfZsNJMlC(str);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Format[] m11318qkFVOXoBRSAaY() {
        if (!this.f10831OXoBRSAaYbL) {
            return null;
        }
        Format[] formatArr = new Format[this.f10814EcrQTnpuWeUzy.size()];
        for (int i = 0; i < this.f10814EcrQTnpuWeUzy.size(); i++) {
            formatArr[i] = (Format) Assertions.m8066oBRSAaY((Format) this.f10814EcrQTnpuWeUzy.get(i));
        }
        return formatArr;
    }

    public OutputConsumerAdapterV30(Format format, int i, boolean z) {
        this.f10829jtfZsNJMlC = z;
        this.f10825puWeUzyhK = format;
        this.f10830qkFVOXoBRSAaY = i;
        this.f10826zyhKqkFVOX = new ArrayList();
        this.f10814EcrQTnpuWeUzy = new ArrayList();
        this.f10824ixm = new ArrayList();
        this.f10816RSAaYb = new ArrayList();
        this.f10833oBRSAaY = new DataReaderAdapter();
        this.f10819lCixm = new NoOpExtractorOutput();
        this.f10832zyhKqkFVOX = -9223372036854775807L;
        this.f10821RSAaYbLdHgwGP = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m11305jtfZsNJMlC(String str) {
        str.getClass();
        switch (str) {
            case "android.media.mediaparser.Mp4Parser":
            case "android.media.mediaparser.FragmentedMp4Parser":
                return "video/mp4";
            case "android.media.mediaparser.OggParser":
                return "audio/ogg";
            case "android.media.mediaparser.TsParser":
                return "video/mp2t";
            case "android.media.mediaparser.AdtsParser":
                return "audio/mp4a-latm";
            case "android.media.mediaparser.WavParser":
                return "audio/raw";
            case "android.media.mediaparser.PsParser":
                return "video/mp2p";
            case "android.media.mediaparser.Ac3Parser":
                return "audio/ac3";
            case "android.media.mediaparser.AmrParser":
                return "audio/amr";
            case "android.media.mediaparser.FlacParser":
                return "audio/flac";
            case "android.media.mediaparser.MatroskaParser":
                return "video/webm";
            case "android.media.mediaparser.Ac4Parser":
                return "audio/ac4";
            case "android.media.mediaparser.Mp3Parser":
                return "audio/mpeg";
            case "android.media.mediaparser.FlvParser":
                return "video/x-flv";
            default:
                throw new IllegalArgumentException(NucPvexsjct.AVttTKbmZNzB + str);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Format m11319zyhKqkFVOX(MediaParser.TrackData trackData) {
        MediaFormat mediaFormat = trackData.mediaFormat;
        String string = mediaFormat.getString("mime");
        int integer = mediaFormat.getInteger("caption-service-number", -1);
        Format.Builder builderM7457OXoBRSAa = new Format.Builder().m7456x6428a58a(m11303EcrQTnpuWeU(mediaFormat.getString("crypto-mode-fourcc"), trackData.drmInitData)).m7461sNJMlCixm(this.f10815DjtfZs).m7470JMlC(mediaFormat.getInteger(wOsbJFEvz.VWPjkDYqnlRV, -1)).m7449OXoBRS(mediaFormat.getInteger("channel-count", -1)).m7471VOXoBRSAaYb(MediaFormatUtil.m8182EcrQTnpuWeUzy(mediaFormat)).m7450AaYbLdH(string).m7447xb13f1487(mediaFormat.getString("codecs-string")).m7452LdHgwGPDjtfZ(mediaFormat.getFloat("frame-rate", -1.0f)).m7475oBRSAaYbLdHgwGPD(mediaFormat.getInteger("width", -1)).m7474tfZsNJMlCixm(mediaFormat.getInteger("height", -1)).m7445(m11307oBRSAaY(mediaFormat)).m7455SAaYbLdH(mediaFormat.getString("language")).m7466zyhK(mediaFormat.getInteger("max-input-size", -1)).m7453kFVOXoBRSAaY(mediaFormat.getInteger("exo-pcm-encoding", -1)).m7446x30d4d93a(mediaFormat.getInteger("rotation-degrees", 0)).m7476oBRSAaYb(mediaFormat.getInteger("sample-rate", -1)).m7462xm(m11304lCixm(mediaFormat)).m7469ixm(mediaFormat.getInteger("encoder-delay", 0)).m7473Cixm(mediaFormat.getInteger("encoder-padding", 0)).m7444EcrQTnpuW(mediaFormat.getFloat("pixel-width-height-ratio-float", 1.0f)).m7443fZsNJMlCixm(mediaFormat.getLong("subsample-offset-us-long", Long.MAX_VALUE)).m7457OXoBRSAa(integer);
        for (int i = 0; i < this.f10821RSAaYbLdHgwGP.size(); i++) {
            Format format = (Format) this.f10821RSAaYbLdHgwGP.get(i);
            if (Util.m8380ixm(format.f7273zyhKq, string) && format.f7259ZsNJMlCixm == integer) {
                builderM7457OXoBRSAa.m7455SAaYbLdH(format.f7248RSAaYb).m7477jtfZsNJMl(format.f7275jtfZsNJMlC).m7462xm(format.f7280oBRSAaY).m7459Cixm(format.f7245EcrQTnpuWeUzy).m7468MlCixm(format.f7267ixm).m7441RSAaYbLdHg(format.f7271YbLdHgwGPDjtfZsN);
                break;
            }
        }
        return builderM7457OXoBRSAa.m7454eUzyhK();
    }
}
