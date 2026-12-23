package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;

/* JADX INFO: loaded from: classes.dex */
public final class MediaCodecInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f9918EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final android.media.MediaCodecInfo.CodecCapabilities f9919RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean f9920fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f9921lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f9922ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f9923puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f9924zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f9925YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f9926jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f9927qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f9928oBRSAaY;

    public MediaCodecInfo(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f9924zyhKqkFVOX = (String) Assertions.m8066oBRSAaY(str);
        this.f9918EcrQTnpuWeUzy = str2;
        this.f9922ixm = str3;
        this.f9919RSAaYb = codecCapabilities;
        this.f9923puWeUzyhK = z;
        this.f9921lCixm = z2;
        this.f9920fZsNJMl = z3;
        this.f9928oBRSAaY = z4;
        this.f9926jtfZsNJMlC = z5;
        this.f9927qkFVOXoBRSAaY = z6;
        this.f9925YbLdHgwGPDjtfZsN = MimeTypes.m7655zyhKq(str2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m10380RSAaYb(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointM10385ixm = m10385ixm(videoCapabilities, i, i2);
        int i3 = pointM10385ixm.x;
        int i4 = pointM10385ixm.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static boolean m10381VOXoBRSAa(String str, int i) {
        if (!"video/hevc".equals(str) || 2 != i) {
            return false;
        }
        String str2 = Util.f8229EcrQTnpuWeUzy;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m10382RSAaY(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Util.f8229EcrQTnpuWeUzy)) ? false : true;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m10383DjtfZsNJMl(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f8239zyhKqkFVOX >= 21 && m10384ixm(codecCapabilities);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m10384ixm(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Point m10385ixm(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.m8393YbLdHgwGPDjtfZsN(i, widthAlignment) * widthAlignment, Util.m8393YbLdHgwGPDjtfZsN(i2, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static boolean m10386EcrQTnpuWeUz(String str) {
        if (Util.f8239zyhKqkFVOX > 22) {
            return false;
        }
        String str2 = Util.f8231RSAaYb;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m10387puWeUzyhK(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m10388zyhKqkFVOX(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((Util.f8239zyhKqkFVOX >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        Log.m8166puWeUzyhK("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + FVRkcAUBdBL.RTbXd);
        return i2;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static MediaCodecInfo m10389LdHgwGPDjtfZsNJM(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z, z2, z3, (z4 || codecCapabilities == null || !m10387puWeUzyhK(codecCapabilities) || m10386EcrQTnpuWeUz(str)) ? false : true, codecCapabilities != null && m10383DjtfZsNJMl(codecCapabilities), z5 || (codecCapabilities != null && m10393zyhKqkFVOX(codecCapabilities)));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m10390AaYbLdHgwGPDjtfZ(String str) {
        return "audio/opus".equals(str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static android.media.MediaCodecInfo.CodecProfileLevel[] m10391jtfZsNJMlC(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i;
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i = Segment.SHARE_MINIMUM;
        } else if (iIntValue >= 120000000) {
            i = 512;
        } else if (iIntValue >= 60000000) {
            i = 256;
        } else if (iIntValue >= 30000000) {
            i = 128;
        } else if (iIntValue >= 18000000) {
            i = 64;
        } else if (iIntValue >= 12000000) {
            i = 32;
        } else if (iIntValue >= 7200000) {
            i = 16;
        } else if (iIntValue >= 3600000) {
            i = 8;
        } else if (iIntValue >= 1800000) {
            i = 4;
        } else {
            i = iIntValue >= 800000 ? 2 : 1;
        }
        android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel = new android.media.MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new android.media.MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m10392OXoBRSAaYbL(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m10393zyhKqkFVOX(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f8239zyhKqkFVOX >= 21 && m10392OXoBRSAaYbL(codecCapabilities);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static boolean m10394hKqkFVOX(String str) {
        return Util.f8231RSAaYb.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public String toString() {
        return this.f9924zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Point m10395EcrQTnpuWeUzy(int i, int i2) {
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9919RSAaYb;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m10385ixm(videoCapabilities, i, i2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m10396DjtfZs(Format format) {
        return m10402RSAaYbLdHgwGP(format) && m10404YbLdHgwGPDjtfZsN(format, false);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m10397fZsNJMl(int i) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9919RSAaYb;
        if (codecCapabilities == null) {
            m10401sNJMlCixm("sampleRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m10401sNJMlCixm("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        m10401sNJMlCixm("sampleRate.support, " + i);
        return false;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m10398EcrQTnpuWeU(Format format) {
        if (this.f9925YbLdHgwGPDjtfZsN) {
            return this.f9928oBRSAaY;
        }
        Pair pairM10528OXoBRSAaYbL = MediaCodecUtil.m10528OXoBRSAaYbL(format);
        return pairM10528OXoBRSAaYbL != null && ((Integer) pairM10528OXoBRSAaYbL.first).intValue() == 42;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m10399lCixm(int i) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9919RSAaYb;
        if (codecCapabilities == null) {
            m10401sNJMlCixm("channelCount.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m10401sNJMlCixm("channelCount.aCaps");
            return false;
        }
        if (m10388zyhKqkFVOX(this.f9924zyhKqkFVOX, this.f9918EcrQTnpuWeUzy, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        m10401sNJMlCixm("channelCount.support, " + i);
        return false;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean m10400lCixm(int i, int i2, double d) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9919RSAaYb;
        if (codecCapabilities == null) {
            m10401sNJMlCixm("sizeAndRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m10401sNJMlCixm("sizeAndRate.vCaps");
            return false;
        }
        if (Util.f8239zyhKqkFVOX >= 29) {
            int iM10410ixm = MediaCodecPerformancePointCoverageProvider.m10410ixm(videoCapabilities, i, i2, d);
            if (iM10410ixm == 2) {
                return true;
            }
            if (iM10410ixm == 1) {
                m10401sNJMlCixm("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                return false;
            }
        }
        if (!m10380RSAaYb(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !m10382RSAaY(this.f9924zyhKqkFVOX) || !m10380RSAaYb(videoCapabilities, i2, i, d)) {
                m10401sNJMlCixm("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
            m10406xm("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d);
        }
        return true;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m10401sNJMlCixm(String str) {
        Log.m8162EcrQTnpuWeUzy("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f9924zyhKqkFVOX + ", " + this.f9918EcrQTnpuWeUzy + "] [" + Util.f8245oBRSAaY + "]");
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m10402RSAaYbLdHgwGP(Format format) {
        return this.f9918EcrQTnpuWeUzy.equals(format.f7273zyhKq) || this.f9918EcrQTnpuWeUzy.equals(MediaCodecUtil.m10513qkFVOXoB(format));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m10403qkFVOXoB(Format format) {
        int i;
        int i2;
        int i3;
        if (!m10402RSAaYbLdHgwGP(format) || !m10404YbLdHgwGPDjtfZsN(format, true)) {
            return false;
        }
        if (!this.f9925YbLdHgwGPDjtfZsN) {
            return Util.f8239zyhKqkFVOX < 21 || (((i = format.f7272LdHgwGPDjtfZsNJM) == -1 || m10397fZsNJMl(i)) && ((i2 = format.f7254RSAaY) == -1 || m10399lCixm(i2)));
        }
        int i4 = format.f7266ixm;
        if (i4 <= 0 || (i3 = format.f7257lCixm) <= 0) {
            return true;
        }
        if (Util.f8239zyhKqkFVOX >= 21) {
            return m10400lCixm(i4, i3, format.f7276xm);
        }
        boolean z = i4 * i3 <= MediaCodecUtil.m10511OXoBRSAa();
        if (!z) {
            m10401sNJMlCixm("legacyFrameSize, " + format.f7266ixm + "x" + format.f7257lCixm);
        }
        return z;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m10405zyhKq() {
        if (Util.f8239zyhKqkFVOX >= 29 && "video/x-vnd.on2.vp9".equals(this.f9918EcrQTnpuWeUzy)) {
            for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : m10407qkFVOXoBRSAaY()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m10406xm(String str) {
        Log.m8162EcrQTnpuWeUzy("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f9924zyhKqkFVOX + ", " + this.f9918EcrQTnpuWeUzy + "] [" + Util.f8245oBRSAaY + "]");
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public android.media.MediaCodecInfo.CodecProfileLevel[] m10407qkFVOXoBRSAaY() {
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9919RSAaYb;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new android.media.MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DecoderReuseEvaluation m10408oBRSAaY(Format format, Format format2) {
        Format format3;
        Format format4;
        int i = !Util.m8380ixm(format.f7273zyhKq, format2.f7273zyhKq) ? 8 : 0;
        if (this.f9925YbLdHgwGPDjtfZsN) {
            if (format.f7260sNJMlCixm != format2.f7260sNJMlCixm) {
                i |= Segment.SHARE_MINIMUM;
            }
            if (!this.f9928oBRSAaY && (format.f7266ixm != format2.f7266ixm || format.f7257lCixm != format2.f7257lCixm)) {
                i |= 512;
            }
            if ((!ColorInfo.m7351puWeUzyhK(format.f7253VOXoBRSAa) || !ColorInfo.m7351puWeUzyhK(format2.f7253VOXoBRSAa)) && !Util.m8380ixm(format.f7253VOXoBRSAa, format2.f7253VOXoBRSAa)) {
                i |= 2048;
            }
            if (m10394hKqkFVOX(this.f9924zyhKqkFVOX) && !format.m7403oBRSAaY(format2)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f9924zyhKqkFVOX, format, format2, format.m7403oBRSAaY(format2) ? 3 : 2, 0);
            }
            format3 = format;
            format4 = format2;
        } else {
            format3 = format;
            format4 = format2;
            if (format3.f7254RSAaY != format4.f7254RSAaY) {
                i |= Buffer.SEGMENTING_THRESHOLD;
            }
            if (format3.f7272LdHgwGPDjtfZsNJM != format4.f7272LdHgwGPDjtfZsNJM) {
                i |= Segment.SIZE;
            }
            if (format3.f7281jtfZsNJMlC != format4.f7281jtfZsNJMlC) {
                i |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f9918EcrQTnpuWeUzy)) {
                Pair pairM10528OXoBRSAaYbL = MediaCodecUtil.m10528OXoBRSAaYbL(format3);
                Pair pairM10528OXoBRSAaYbL2 = MediaCodecUtil.m10528OXoBRSAaYbL(format4);
                if (pairM10528OXoBRSAaYbL != null && pairM10528OXoBRSAaYbL2 != null) {
                    int iIntValue = ((Integer) pairM10528OXoBRSAaYbL.first).intValue();
                    int iIntValue2 = ((Integer) pairM10528OXoBRSAaYbL2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new DecoderReuseEvaluation(this.f9924zyhKqkFVOX, format3, format4, 3, 0);
                    }
                }
            }
            if (!format3.m7403oBRSAaY(format4)) {
                i |= 32;
            }
            if (m10390AaYbLdHgwGPDjtfZ(this.f9918EcrQTnpuWeUzy)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f9924zyhKqkFVOX, format3, format4, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.f9924zyhKqkFVOX, format3, format4, 0, i);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m10404YbLdHgwGPDjtfZsN(Format format, boolean z) {
        Pair pairM10528OXoBRSAaYbL = MediaCodecUtil.m10528OXoBRSAaYbL(format);
        if (pairM10528OXoBRSAaYbL == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM10528OXoBRSAaYbL.first).intValue();
        int iIntValue2 = ((Integer) pairM10528OXoBRSAaYbL.second).intValue();
        if (NIUmUeJA.vNUvOZX.equals(format.f7273zyhKq)) {
            if ("video/avc".equals(this.f9918EcrQTnpuWeUzy)) {
                iIntValue = 8;
            } else if ("video/hevc".equals(this.f9918EcrQTnpuWeUzy)) {
                iIntValue = 2;
            }
            iIntValue2 = 0;
        }
        if (!this.f9925YbLdHgwGPDjtfZsN && iIntValue != 42) {
            return true;
        }
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM10407qkFVOXoBRSAaY = m10407qkFVOXoBRSAaY();
        if (Util.f8239zyhKqkFVOX <= 23 && "video/x-vnd.on2.vp9".equals(this.f9918EcrQTnpuWeUzy) && codecProfileLevelArrM10407qkFVOXoBRSAaY.length == 0) {
            codecProfileLevelArrM10407qkFVOXoBRSAaY = m10391jtfZsNJMlC(this.f9919RSAaYb);
        }
        for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM10407qkFVOXoBRSAaY) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z) && !m10381VOXoBRSAa(this.f9918EcrQTnpuWeUzy, iIntValue))) {
                return true;
            }
        }
        m10401sNJMlCixm("codec.profileLevel, " + format.f7249fZsNJMl + ", " + this.f9922ixm);
        return false;
    }
}
