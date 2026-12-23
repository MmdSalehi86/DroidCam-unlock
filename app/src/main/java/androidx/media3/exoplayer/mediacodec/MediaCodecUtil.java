package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Pattern f10012zyhKqkFVOX = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final HashMap f10010EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int f10011ixm = -1;

    public static final class CodecKey {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f10013EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f10014ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f10015zyhKqkFVOX;

        public CodecKey(String str, boolean z, boolean z2) {
            this.f10015zyhKqkFVOX = str;
            this.f10013EcrQTnpuWeUzy = z;
            this.f10014ixm = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == CodecKey.class) {
                CodecKey codecKey = (CodecKey) obj;
                if (TextUtils.equals(this.f10015zyhKqkFVOX, codecKey.f10015zyhKqkFVOX) && this.f10013EcrQTnpuWeUzy == codecKey.f10013EcrQTnpuWeUzy && this.f10014ixm == codecKey.f10014ixm) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f10015zyhKqkFVOX.hashCode() + 31) * 31) + (this.f10013EcrQTnpuWeUzy ? 1231 : 1237)) * 31) + (this.f10014ixm ? 1231 : 1237);
        }
    }

    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public interface MediaCodecListCompat {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        boolean mo10534EcrQTnpuWeUzy(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        int mo10535RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        boolean mo10536ixm(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        android.media.MediaCodecInfo mo10537zyhKqkFVOX(int i);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        boolean mo10538oBRSAaY();
    }

    public static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo10535RSAaYb() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo10536ixm(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public android.media.MediaCodecInfo mo10537zyhKqkFVOX(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo10538oBRSAaY() {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo10534EcrQTnpuWeUzy(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return hMPwF.JBAtd.equals(str) && "video/avc".equals(str2);
        }
    }

    public static final class MediaCodecListCompatV21 implements MediaCodecListCompat {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public android.media.MediaCodecInfo[] f10016EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10017zyhKqkFVOX;

        public MediaCodecListCompatV21(boolean z, boolean z2) {
            this.f10017zyhKqkFVOX = (z || z2) ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo10534EcrQTnpuWeUzy(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo10535RSAaYb() {
            m10539jtfZsNJMlC();
            return this.f10016EcrQTnpuWeUzy.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo10536ixm(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public android.media.MediaCodecInfo mo10537zyhKqkFVOX(int i) {
            m10539jtfZsNJMlC();
            return this.f10016EcrQTnpuWeUzy[i];
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m10539jtfZsNJMlC() {
            if (this.f10016EcrQTnpuWeUzy == null) {
                this.f10016EcrQTnpuWeUzy = new MediaCodecList(this.f10017zyhKqkFVOX).getCodecInfos();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo10538oBRSAaY() {
            return true;
        }
    }

    public interface ScoreProvider<T> {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        int mo10540zyhKqkFVOX(Object obj);
    }

    private MediaCodecUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ int m10492EcrQTnpuWeUzy(ScoreProvider scoreProvider, Object obj, Object obj2) {
        return scoreProvider.mo10540zyhKqkFVOX(obj2) - scoreProvider.mo10540zyhKqkFVOX(obj);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Pair m10493DjtfZs(String str, String[] strArr) {
        int iM10518YbLdHgw;
        if (strArr.length != 3) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(MimeTypes.m7658oBRSAaY(Integer.parseInt(strArr[1], 16))) && (iM10518YbLdHgw = m10518YbLdHgw(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM10518YbLdHgw), 0);
            }
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m10494lCixm(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        return Util.f8239zyhKqkFVOX >= 29 ? m10508ZsNJMlCixm(mediaCodecInfo) : !m10501EcrQTnpuWeU(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ int m10495RSAaYb(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f9924zyhKqkFVOX;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.f8239zyhKqkFVOX >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Integer m10496fZsNJMl(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return Integer.valueOf(Segment.SHARE_MINIMUM);
            case "12":
                return 2048;
            case "13":
                return Integer.valueOf(Buffer.SEGMENTING_THRESHOLD);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static int m10497xb13f1487(int i) {
        if (i == 10) {
            return 1;
        }
        if (i == 11) {
            return 2;
        }
        if (i == 20) {
            return 4;
        }
        if (i == 21) {
            return 8;
        }
        if (i == 30) {
            return 16;
        }
        if (i == 31) {
            return 32;
        }
        if (i == 40) {
            return 64;
        }
        if (i == 41) {
            return 128;
        }
        if (i == 50) {
            return 256;
        }
        if (i == 51) {
            return 512;
        }
        switch (i) {
            case 60:
                return 2048;
            case 61:
                return Buffer.SEGMENTING_THRESHOLD;
            case 62:
                return Segment.SIZE;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Pair m10498EcrQTnpuWeU(String str, String[] strArr) {
        int i;
        int i2;
        if (strArr.length < 2) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i2 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i3 = Integer.parseInt(strArr[1]);
                i = Integer.parseInt(strArr[2]);
                i2 = i3;
            }
            int iM10500lCixm = m10500lCixm(i2);
            if (iM10500lCixm == -1) {
                Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown AVC profile: " + i2);
                return null;
            }
            int iM10527qkFVOXoBRSAaY = m10527qkFVOXoBRSAaY(i);
            if (iM10527qkFVOXoBRSAaY != -1) {
                return new Pair(Integer.valueOf(iM10500lCixm), Integer.valueOf(iM10527qkFVOXoBRSAaY));
            }
            Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown AVC level: " + i);
            return null;
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m10499OXoBRS(List list, final ScoreProvider scoreProvider) {
        Collections.sort(list, new Comparator() { // from class: androidx.media3.exoplayer.mediacodec.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m10492EcrQTnpuWeUzy(scoreProvider, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m10500lCixm(int i) {
        if (i == 66) {
            return 1;
        }
        if (i == 77) {
            return 2;
        }
        if (i == 88) {
            return 4;
        }
        if (i == 100) {
            return 8;
        }
        if (i == 110) {
            return 16;
        }
        if (i != 122) {
            return i != 244 ? -1 : 64;
        }
        return 32;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static boolean m10501EcrQTnpuWeU(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.f8239zyhKqkFVOX >= 29) {
            return m10514Cixm(mediaCodecInfo);
        }
        if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str)) {
            return true;
        }
        String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(mediaCodecInfo.getName());
        if (strM25456oBRSAaY.startsWith("arc.")) {
            return false;
        }
        return strM25456oBRSAaY.startsWith("omx.google.") || strM25456oBRSAaY.startsWith("omx.ffmpeg.") || (strM25456oBRSAaY.startsWith("omx.sec.") && strM25456oBRSAaY.contains(".sw.")) || strM25456oBRSAaY.equals("omx.qcom.video.decoder.hevcswvdec") || strM25456oBRSAaY.startsWith("c2.android.") || strM25456oBRSAaY.startsWith("c2.google.") || !(strM25456oBRSAaY.startsWith("omx.") || strM25456oBRSAaY.startsWith("c2."));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static Pair m10502VOXoBRSAa(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i = Integer.parseInt(strArr[1]);
            int i2 = Integer.parseInt(strArr[2]);
            int iM10531VOXoBRSAaYb = m10531VOXoBRSAaYb(i);
            if (iM10531VOXoBRSAaYb == -1) {
                Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown VP9 profile: " + i);
                return null;
            }
            int iM10497xb13f1487 = m10497xb13f1487(i2);
            if (iM10497xb13f1487 != -1) {
                return new Pair(Integer.valueOf(iM10531VOXoBRSAaYb), Integer.valueOf(iM10497xb13f1487));
            }
            Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown VP9 level: " + i2);
            return null;
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static Integer m10503RSAaY(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return Integer.valueOf(Segment.SIZE);
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return Integer.valueOf(Segment.SHARE_MINIMUM);
            case "L123":
                return Integer.valueOf(Buffer.SEGMENTING_THRESHOLD);
            case "L150":
                return Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return Integer.valueOf(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static boolean m10504XoBRSAaYbLdHgw(android.media.MediaCodecInfo mediaCodecInfo) {
        if (Util.f8239zyhKqkFVOX >= 29) {
            return m10507eUzyhK(mediaCodecInfo);
        }
        String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(mediaCodecInfo.getName());
        return (strM25456oBRSAaY.startsWith("omx.google.") || strM25456oBRSAaY.startsWith("c2.android.") || strM25456oBRSAaY.startsWith("c2.google.")) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
  0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static ArrayList m10506lCixm(CodecKey codecKey, MediaCodecListCompat mediaCodecListCompat) throws DecoderQueryException {
        int i;
        boolean z;
        boolean z2;
        CodecKey codecKey2 = codecKey;
        try {
            ArrayList arrayList = new ArrayList();
            String str = codecKey2.f10015zyhKqkFVOX;
            int iMo10535RSAaYb = mediaCodecListCompat.mo10535RSAaYb();
            boolean zMo10538oBRSAaY = mediaCodecListCompat.mo10538oBRSAaY();
            int i2 = 0;
            while (i2 < iMo10535RSAaYb) {
                android.media.MediaCodecInfo mediaCodecInfoMo10537zyhKqkFVOX = mediaCodecListCompat.mo10537zyhKqkFVOX(i2);
                if (m10522LdHgwGPDjtfZsNJM(mediaCodecInfoMo10537zyhKqkFVOX)) {
                    z = zMo10538oBRSAaY;
                    i = i2;
                } else {
                    String name = mediaCodecInfoMo10537zyhKqkFVOX.getName();
                    if (m10505zyhKqkFVO(mediaCodecInfoMo10537zyhKqkFVOX, name, zMo10538oBRSAaY, str)) {
                        int i3 = i2;
                        String strM10529zyhKqkFVOX = m10529zyhKqkFVOX(mediaCodecInfoMo10537zyhKqkFVOX, name, str);
                        if (strM10529zyhKqkFVOX == null) {
                            z = zMo10538oBRSAaY;
                            i = i3;
                        } else {
                            boolean z3 = zMo10538oBRSAaY;
                            try {
                                android.media.MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo10537zyhKqkFVOX.getCapabilitiesForType(strM10529zyhKqkFVOX);
                                boolean zMo10534EcrQTnpuWeUzy = mediaCodecListCompat.mo10534EcrQTnpuWeUzy("tunneled-playback", strM10529zyhKqkFVOX, capabilitiesForType);
                                boolean zMo10536ixm = mediaCodecListCompat.mo10536ixm("tunneled-playback", strM10529zyhKqkFVOX, capabilitiesForType);
                                boolean z4 = codecKey2.f10014ixm;
                                if ((z4 || !zMo10536ixm) && (!z4 || zMo10534EcrQTnpuWeUzy)) {
                                    boolean zMo10534EcrQTnpuWeUzy2 = mediaCodecListCompat.mo10534EcrQTnpuWeUzy("secure-playback", strM10529zyhKqkFVOX, capabilitiesForType);
                                    boolean zMo10536ixm2 = mediaCodecListCompat.mo10536ixm("secure-playback", strM10529zyhKqkFVOX, capabilitiesForType);
                                    boolean z5 = codecKey2.f10013EcrQTnpuWeUzy;
                                    if ((z5 || !zMo10536ixm2) && (!z5 || zMo10534EcrQTnpuWeUzy2)) {
                                        try {
                                            boolean zM10494lCixm = m10494lCixm(mediaCodecInfoMo10537zyhKqkFVOX, str);
                                            try {
                                                boolean zM10501EcrQTnpuWeU = m10501EcrQTnpuWeU(mediaCodecInfoMo10537zyhKqkFVOX, str);
                                                boolean zM10504XoBRSAaYbLdHgw = m10504XoBRSAaYbLdHgw(mediaCodecInfoMo10537zyhKqkFVOX);
                                                if (z3) {
                                                    z2 = zM10504XoBRSAaYbLdHgw;
                                                    if (codecKey2.f10013EcrQTnpuWeUzy == zMo10534EcrQTnpuWeUzy2) {
                                                        z = z3;
                                                        boolean z6 = z2;
                                                        i = i3;
                                                        try {
                                                            arrayList.add(MediaCodecInfo.m10389LdHgwGPDjtfZsNJM(name, str, strM10529zyhKqkFVOX, capabilitiesForType, zM10494lCixm, zM10501EcrQTnpuWeU, z6, false, false));
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (Util.f8239zyhKqkFVOX <= 23) {
                                                            }
                                                            Log.m8165ixm("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM10529zyhKqkFVOX + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z2 = zM10504XoBRSAaYbLdHgw;
                                                }
                                                if (!z3) {
                                                    try {
                                                        if (!codecKey2.f10013EcrQTnpuWeUzy) {
                                                            z = z3;
                                                            boolean z7 = z2;
                                                            i = i3;
                                                            arrayList.add(MediaCodecInfo.m10389LdHgwGPDjtfZsNJM(name, str, strM10529zyhKqkFVOX, capabilitiesForType, zM10494lCixm, zM10501EcrQTnpuWeU, z7, false, false));
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        i = i3;
                                                        z = z3;
                                                        if (Util.f8239zyhKqkFVOX <= 23 || arrayList.isEmpty()) {
                                                            Log.m8165ixm("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM10529zyhKqkFVOX + ")");
                                                            throw e;
                                                        }
                                                        Log.m8165ixm("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                        i2 = i + 1;
                                                        codecKey2 = codecKey;
                                                        zMo10538oBRSAaY = z;
                                                    }
                                                }
                                                z = z3;
                                                boolean z8 = z2;
                                                i = i3;
                                                if (!z && zMo10534EcrQTnpuWeUzy2) {
                                                    try {
                                                        arrayList.add(MediaCodecInfo.m10389LdHgwGPDjtfZsNJM(name + ".secure", str, strM10529zyhKqkFVOX, capabilitiesForType, zM10494lCixm, zM10501EcrQTnpuWeU, z8, false, true));
                                                        break;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        if (Util.f8239zyhKqkFVOX <= 23) {
                                                        }
                                                        Log.m8165ixm("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM10529zyhKqkFVOX + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                i = i3;
                                                z = z3;
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z = z3;
                                            i = i3;
                                        }
                                    } else {
                                        i = i3;
                                        z = z3;
                                    }
                                } else {
                                    i = i3;
                                    z = z3;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                i = i3;
                                z = z3;
                            }
                        }
                    } else {
                        z = zMo10538oBRSAaY;
                        i = i2;
                    }
                }
                i2 = i + 1;
                codecKey2 = codecKey;
                zMo10538oBRSAaY = z;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new DecoderQueryException(e7);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static boolean m10507eUzyhK(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m10508ZsNJMlCixm(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static List m10509sNJMlCixm(List list, final Format format) {
        ArrayList arrayList = new ArrayList(list);
        m10499OXoBRS(arrayList, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final int mo10540zyhKqkFVOX(Object obj) {
                return MediaCodecUtil.m10516ixm(format, (MediaCodecInfo) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static MediaCodecInfo m10510DjtfZsNJMl(String str, boolean z, boolean z2) {
        List listM10515ixm = m10515ixm(str, z, z2);
        if (listM10515ixm.isEmpty()) {
            return null;
        }
        return (MediaCodecInfo) listM10515ixm.get(0);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static int m10511OXoBRSAa() {
        if (f10011ixm == -1) {
            int iMax = 0;
            MediaCodecInfo mediaCodecInfoM10510DjtfZsNJMl = m10510DjtfZsNJMl("video/avc", false, false);
            if (mediaCodecInfoM10510DjtfZsNJMl != null) {
                android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM10407qkFVOXoBRSAaY = mediaCodecInfoM10510DjtfZsNJMl.m10407qkFVOXoBRSAaY();
                int length = codecProfileLevelArrM10407qkFVOXoBRSAaY.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m10519puWeUzyhK(codecProfileLevelArrM10407qkFVOXoBRSAaY[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, Util.f8239zyhKqkFVOX >= 21 ? 345600 : AdConfig.DEFAULT_PING_V2_EXPIRY_HIGH);
            }
            f10011ixm = iMax;
        }
        return f10011ixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Pair m10512RSAaYbLdHgwGP(String str, String[] strArr, ColorInfo colorInfo) {
        int i;
        if (strArr.length < 4) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i2 = 1;
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2].substring(0, 2));
            int i5 = Integer.parseInt(strArr[3]);
            if (i3 != 0) {
                Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown AV1 profile: " + i3);
                return null;
            }
            if (i5 != 8 && i5 != 10) {
                Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown AV1 bit depth: " + i5);
                return null;
            }
            if (i5 != 8) {
                i2 = (colorInfo == null || !(colorInfo.f7173RSAaYb != null || (i = colorInfo.f7174ixm) == 7 || i == 6)) ? 2 : Buffer.SEGMENTING_THRESHOLD;
            }
            int iM10525jtfZsNJMlC = m10525jtfZsNJMlC(i4);
            if (iM10525jtfZsNJMlC != -1) {
                return new Pair(Integer.valueOf(i2), Integer.valueOf(iM10525jtfZsNJMlC));
            }
            Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown AV1 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static String m10513qkFVOXoB(Format format) {
        Pair pairM10528OXoBRSAaYbL;
        if ("audio/eac3-joc".equals(format.f7273zyhKq)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(format.f7273zyhKq) || (pairM10528OXoBRSAaYbL = m10528OXoBRSAaYbL(format)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM10528OXoBRSAaYbL.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static boolean m10514Cixm(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static synchronized List m10515ixm(String str, boolean z, boolean z2) {
        try {
            CodecKey codecKey = new CodecKey(str, z, z2);
            HashMap map = f10010EcrQTnpuWeUzy;
            List list = (List) map.get(codecKey);
            if (list != null) {
                return list;
            }
            int i = Util.f8239zyhKqkFVOX;
            ArrayList arrayListM10506lCixm = m10506lCixm(codecKey, i >= 21 ? new MediaCodecListCompatV21(z, z2) : new MediaCodecListCompatV16());
            if (z && arrayListM10506lCixm.isEmpty() && 21 <= i && i <= 23) {
                arrayListM10506lCixm = m10506lCixm(codecKey, new MediaCodecListCompatV16());
                if (!arrayListM10506lCixm.isEmpty()) {
                    Log.m8166puWeUzyhK("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((MediaCodecInfo) arrayListM10506lCixm.get(0)).f9924zyhKqkFVOX);
                }
            }
            m10530oBRSAaY(str, arrayListM10506lCixm);
            TnpuWeUzyhK tnpuWeUzyhKM22163DjtfZsNJMl = TnpuWeUzyhK.m22163DjtfZsNJMl(arrayListM10506lCixm);
            map.put(codecKey, tnpuWeUzyhKM22163DjtfZsNJMl);
            return tnpuWeUzyhKM22163DjtfZsNJMl;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ int m10516ixm(Format format, MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.m10396DjtfZs(format) ? 1 : 0;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static Pair m10517EcrQTnpuWeUz(String str, String[] strArr, ColorInfo colorInfo) {
        if (strArr.length < 4) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i = 1;
        Matcher matcher = f10012zyhKqkFVOX.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i = (colorInfo == null || colorInfo.f7174ixm != 6) ? 2 : Buffer.SEGMENTING_THRESHOLD;
        }
        String str2 = strArr[3];
        Integer numM10503RSAaY = m10503RSAaY(str2);
        if (numM10503RSAaY != null) {
            return new Pair(Integer.valueOf(i), numM10503RSAaY);
        }
        Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static int m10518YbLdHgw(int i) {
        int i2 = 17;
        if (i != 17) {
            i2 = 20;
            if (i != 20) {
                i2 = 23;
                if (i != 23) {
                    i2 = 29;
                    if (i != 29) {
                        i2 = 39;
                        if (i != 39) {
                            i2 = 42;
                            if (i != 42) {
                                switch (i) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m10519puWeUzyhK(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case Segment.SHARE_MINIMUM /* 1024 */:
                return 1310720;
            case 2048:
            case Buffer.SEGMENTING_THRESHOLD /* 4096 */:
                return 2097152;
            case Segment.SIZE /* 8192 */:
                return 2228224;
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ int m10520zyhKqkFVOX(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.f9924zyhKqkFVOX.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Integer m10521YbLdHgwGPDjtfZsN(String str) {
        if (str == null) {
            return null;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case 1536:
                if (str.equals("00")) {
                    b = 0;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    b = 1;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b = 2;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b = 3;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b = 4;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b = 5;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b = 6;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b = 7;
                }
                break;
            case 1544:
                if (str.equals(SqRlGGiSd.AJBfNOAP)) {
                    b = 8;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b = 9;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b = 10;
                }
                break;
        }
        switch (b) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return Integer.valueOf(Segment.SHARE_MINIMUM);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m10522LdHgwGPDjtfZsNJM(android.media.MediaCodecInfo mediaCodecInfo) {
        return Util.f8239zyhKqkFVOX >= 29 && m10532jtfZsNJMlC(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static List m10523zyhKq(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) {
        String strM10513qkFVOXoB = m10513qkFVOXoB(format);
        return strM10513qkFVOXoB == null ? TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ() : mediaCodecSelector.mo10491zyhKqkFVOX(strM10513qkFVOXoB, z, z2);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static MediaCodecInfo m10524AaYbLdHgwGPDjtfZ() {
        return m10510DjtfZsNJMl("audio/raw", false, false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m10525jtfZsNJMlC(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return Segment.SHARE_MINIMUM;
            case 11:
                return 2048;
            case 12:
                return Buffer.SEGMENTING_THRESHOLD;
            case 13:
                return Segment.SIZE;
            case 14:
                return Http2.INITIAL_MAX_FRAME_SIZE;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static List m10526xm(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) {
        List listMo10491zyhKqkFVOX = mediaCodecSelector.mo10491zyhKqkFVOX(format.f7273zyhKq, z, z2);
        return TnpuWeUzyhK.m22160EcrQTnpuWeU().m22179fZsNJMl(listMo10491zyhKqkFVOX).m22179fZsNJMl(m10523zyhKq(mediaCodecSelector, format, z, z2)).m22183YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m10527qkFVOXoBRSAaY(int i) {
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return Segment.SHARE_MINIMUM;
                            default:
                                switch (i) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return Buffer.SEGMENTING_THRESHOLD;
                                    case 42:
                                        return Segment.SIZE;
                                    default:
                                        switch (i) {
                                            case 50:
                                                return Http2.INITIAL_MAX_FRAME_SIZE;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Pair m10528OXoBRSAaYbL(Format format) {
        String str = format.f7249fZsNJMl;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.f7273zyhKq)) {
            return m10533hKqkFVOX(format.f7249fZsNJMl, strArrSplit);
        }
        byte b = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b = -1;
                }
                break;
            case 3006243:
                b = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return m10512RSAaYbLdHgwGP(format.f7249fZsNJMl, strArrSplit, format.f7253VOXoBRSAa);
            case 1:
            case 2:
                return m10498EcrQTnpuWeU(format.f7249fZsNJMl, strArrSplit);
            case 3:
            case 4:
                return m10517EcrQTnpuWeUz(format.f7249fZsNJMl, strArrSplit, format.f7253VOXoBRSAa);
            case 5:
                return m10493DjtfZs(format.f7249fZsNJMl, strArrSplit);
            case 6:
                return m10502VOXoBRSAa(format.f7249fZsNJMl, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static String m10529zyhKqkFVOX(android.media.MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m10530oBRSAaY(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (Util.f8239zyhKqkFVOX < 26 && Util.f8229EcrQTnpuWeUzy.equals("R9") && list.size() == 1 && ((MediaCodecInfo) list.get(0)).f9924zyhKqkFVOX.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(MediaCodecInfo.m10389LdHgwGPDjtfZsNJM("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m10499OXoBRS(list, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final int mo10540zyhKqkFVOX(Object obj) {
                    return MediaCodecUtil.m10495RSAaYb((MediaCodecInfo) obj);
                }
            });
        }
        int i = Util.f8239zyhKqkFVOX;
        if (i < 21 && list.size() > 1) {
            String str2 = ((MediaCodecInfo) list.get(0)).f9924zyhKqkFVOX;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m10499OXoBRS(list, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final int mo10540zyhKqkFVOX(Object obj) {
                        return MediaCodecUtil.m10520zyhKqkFVOX((MediaCodecInfo) obj);
                    }
                });
            }
        }
        if (i >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((MediaCodecInfo) list.get(0)).f9924zyhKqkFVOX)) {
            return;
        }
        list.add((MediaCodecInfo) list.remove(0));
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static int m10531VOXoBRSAaYb(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m10532jtfZsNJMlC(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static Pair m10533hKqkFVOX(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f10012zyhKqkFVOX.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM10521YbLdHgwGPDjtfZsN = m10521YbLdHgwGPDjtfZsN(strGroup);
        if (numM10521YbLdHgwGPDjtfZsN == null) {
            Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM10496fZsNJMl = m10496fZsNJMl(str2);
        if (numM10496fZsNJMl != null) {
            return new Pair(numM10521YbLdHgwGPDjtfZsN, numM10496fZsNJMl);
        }
        Log.m8166puWeUzyhK("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static boolean m10505zyhKqkFVO(android.media.MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = Util.f8239zyhKqkFVOX;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || wOsbJFEvz.Pjv.equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Util.f8237ixm))) {
            String str3 = Util.f8229EcrQTnpuWeUzy;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        String str4 = xBrkh.JTnfCL;
        if (i == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(Util.f8237ixm)) {
            String str5 = Util.f8229EcrQTnpuWeUzy;
            if (str5.startsWith("d2") || str5.startsWith(NSeizlmZ.MEkSsihFYWyddOe) || str5.startsWith(str4) || str5.startsWith("santos") || str5.startsWith("t0")) {
                return false;
            }
        }
        if (i == 19 && Util.f8229EcrQTnpuWeUzy.startsWith(str4) && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        if (i <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) {
            return false;
        }
        return true;
    }
}
