package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzvm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f44889EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f44890DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final MediaCodecInfo.CodecCapabilities f44891RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f44892fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f44893lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f44894ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f44895puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f44896zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f44897YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f44898jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f44899qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f44900oBRSAaY;

    public zzvm(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.f44896zyhKqkFVOX = str;
        this.f44889EcrQTnpuWeUzy = str2;
        this.f44894ixm = str3;
        this.f44891RSAaYb = codecCapabilities;
        this.f44899qkFVOXoBRSAaY = z;
        this.f44900oBRSAaY = z4;
        this.f44898jtfZsNJMlC = z6;
        this.f44895puWeUzyhK = z7;
        this.f44893lCixm = zzas.m30062EcrQTnpuWeUzy(str2);
        this.f44890DjtfZs = -3.4028235E38f;
        this.f44892fZsNJMl = -1;
        this.f44897YbLdHgwGPDjtfZsN = -1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Point m41090RSAaYbLdHgwGP(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzfl.f39469zyhKqkFVOX;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzvm m41091zyhKqkFVOX(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        boolean z7 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        boolean z8 = codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean z9 = z5 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z6 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO")) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        return new zzvm(str, str2, str3, codecCapabilities, z, z2, z3, z7, z8, z9, z6);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m41092zyhKq(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Range<Double> achievableFrameRatesFor;
        Point pointM41090RSAaYbLdHgwGP = m41090RSAaYbLdHgwGP(videoCapabilities, i, i2);
        int i3 = pointM41090RSAaYbLdHgwGP.x;
        int i4 = pointM41090RSAaYbLdHgwGP.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return Build.VERSION.SDK_INT < 24 || (achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4)) == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
        }
        return false;
    }

    public final String toString() {
        return this.f44896zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final MediaCodecInfo.CodecProfileLevel[] m41093EcrQTnpuWeUzy() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f44891RSAaYb;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m41094DjtfZs(zzv zzvVar) {
        return (Objects.equals(zzvVar.f44838EcrQTnpuWeU, "audio/flac") && zzvVar.f44844XoBRSAaYbLdHgw == 22 && Build.VERSION.SDK_INT < 34 && this.f44896zyhKqkFVOX.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m41095RSAaYb(Context context, zzv zzvVar) {
        return m41096fZsNJMl(zzvVar) && m41101YbLdHgwGPDjtfZsN(context, zzvVar, false) && m41094DjtfZs(zzvVar);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m41096fZsNJMl(zzv zzvVar) {
        String str = this.f44889EcrQTnpuWeUzy;
        return str.equals(zzvVar.f44838EcrQTnpuWeU) || str.equals(zzwf.m41170qkFVOXoBRSAaY(zzvVar));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Point m41097lCixm(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f44891RSAaYb;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m41090RSAaYbLdHgwGP(videoCapabilities, i, i2);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m41098qkFVOXoB(String str) {
        String str2 = zzfl.f39469zyhKqkFVOX;
        String str3 = this.f44889EcrQTnpuWeUzy;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length();
        String str4 = this.f44896zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(length3 + 14 + str4.length() + 2 + length + 3 + length2 + 1);
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str4);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str2);
        sb.append("]");
        zzeg.m34739zyhKqkFVOX("MediaCodecInfo", sb.toString());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m41099ixm(Context context, zzv zzvVar) {
        int i;
        int i2;
        if (!m41096fZsNJMl(zzvVar) || !m41101YbLdHgwGPDjtfZsN(context, zzvVar, true) || !m41094DjtfZs(zzvVar)) {
            return false;
        }
        if (this.f44893lCixm) {
            int i3 = zzvVar.f44849sNJMlCixm;
            if (i3 <= 0 || (i2 = zzvVar.f44864AaYbLdHgwGPDjtfZ) <= 0) {
                return true;
            }
            return m41103qkFVOXoBRSAaY(i3, i2, zzvVar.f44842VOXoBRSAa);
        }
        int i4 = zzvVar.f44854Cixm;
        if (i4 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f44891RSAaYb;
            if (codecCapabilities == null) {
                m41098qkFVOXoB("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                m41098qkFVOXoB("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 20);
                sb.append("sampleRate.support, ");
                sb.append(i4);
                m41098qkFVOXoB(sb.toString());
                return false;
            }
        }
        int i5 = zzvVar.f44841EcrQTnpuWeU;
        if (i5 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.f44891RSAaYb;
            if (codecCapabilities2 == null) {
                m41098qkFVOXoB("channelCount.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                m41098qkFVOXoB("channelCount.aCaps");
                return false;
            }
            String str = this.f44896zyhKqkFVOX;
            String str2 = this.f44889EcrQTnpuWeUzy;
            int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
            if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                if ("audio/ac3".equals(str2)) {
                    i = 6;
                } else {
                    i = "audio/eac3".equals(str2) ? 16 : 30;
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 32 + String.valueOf(maxInputChannelCount).length() + 4 + String.valueOf(i).length() + 1);
                sb2.append("AssumedMaxChannelAdjustment: ");
                sb2.append(str);
                sb2.append(", [");
                sb2.append(maxInputChannelCount);
                sb2.append(" to ");
                sb2.append(i);
                sb2.append("]");
                zzeg.m34738ixm("MediaCodecInfo", sb2.toString());
                maxInputChannelCount = i;
            }
            if (maxInputChannelCount < i5) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(i5).length() + 22);
                sb3.append("channelCount.support, ");
                sb3.append(i5);
                m41098qkFVOXoB(sb3.toString());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final float m41100puWeUzyhK(int i, int i2) {
        if (!this.f44893lCixm) {
            return -3.4028235E38f;
        }
        float f = this.f44890DjtfZs;
        if (f != -3.4028235E38f && this.f44892fZsNJMl == i && this.f44897YbLdHgwGPDjtfZsN == i2) {
            return f;
        }
        float f2 = 1024.0f;
        if (!m41103qkFVOXoBRSAaY(i, i2, 1024.0d)) {
            float f3 = 0.0f;
            while (true) {
                float f4 = f2 - f3;
                if (Math.abs(f4) <= 5.0f) {
                    break;
                }
                float f5 = (f4 / 2.0f) + f3;
                boolean zM41103qkFVOXoBRSAaY = m41103qkFVOXoBRSAaY(i, i2, f5);
                if (true == zM41103qkFVOXoBRSAaY) {
                    f3 = f5;
                }
                if (true != zM41103qkFVOXoBRSAaY) {
                    f2 = f5;
                }
            }
            f2 = f3;
        }
        this.f44890DjtfZs = f2;
        this.f44892fZsNJMl = i;
        this.f44897YbLdHgwGPDjtfZsN = i2;
        return f2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m41101YbLdHgwGPDjtfZsN(Context context, zzv zzvVar, boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        zzdp zzdpVarM34076jtfZsNJMlC = zzdq.m34076jtfZsNJMlC(zzvVar);
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (str != null && str.equals("video/mv-hevc")) {
            String strM30067puWeUzyhK = zzas.m30067puWeUzyhK(this.f44894ixm);
            if (strM30067puWeUzyhK.equals("video/mv-hevc")) {
                return true;
            }
            if (strM30067puWeUzyhK.equals("video/hevc")) {
                HashMap map = zzwf.f44994zyhKqkFVOX;
                String strM37200YbLdHgwGPDjtfZsN = zzgp.m37200YbLdHgwGPDjtfZsN(zzvVar.f44850DjtfZsNJMl);
                if (strM37200YbLdHgwGPDjtfZsN == null) {
                    zzdpVarM34076jtfZsNJMlC = null;
                } else {
                    String strTrim = strM37200YbLdHgwGPDjtfZsN.trim();
                    String str2 = zzfl.f39469zyhKqkFVOX;
                    zzdpVarM34076jtfZsNJMlC = zzdq.m34077qkFVOXoBRSAaY(strM37200YbLdHgwGPDjtfZsN, strTrim.split("\\.", -1), zzvVar.f44834lCixm);
                }
            }
        }
        if (zzdpVarM34076jtfZsNJMlC == null) {
            return true;
        }
        if (!zzdpVarM34076jtfZsNJMlC.m33936ixm()) {
            return false;
        }
        int iM33937zyhKqkFVOX = zzdpVarM34076jtfZsNJMlC.m33937zyhKqkFVOX();
        int iM33935EcrQTnpuWeUzy = zzdpVarM34076jtfZsNJMlC.m33935EcrQTnpuWeUzy();
        int i = 8;
        if ("video/dolby-vision".equals(str)) {
            String str3 = this.f44889EcrQTnpuWeUzy;
            int iHashCode = str3.hashCode();
            if (iHashCode != -1662735862) {
                if (iHashCode != -1662541442) {
                    if (iHashCode == 1331836730 && str3.equals("video/avc")) {
                        iM33935EcrQTnpuWeUzy = 0;
                        iM33937zyhKqkFVOX = 8;
                    }
                } else if (str3.equals("video/hevc")) {
                    iM33935EcrQTnpuWeUzy = 0;
                    iM33937zyhKqkFVOX = 2;
                }
            } else if (str3.equals("video/av01")) {
                iM33935EcrQTnpuWeUzy = 0;
                iM33937zyhKqkFVOX = 2;
            }
        }
        if (!this.f44893lCixm && !this.f44889EcrQTnpuWeUzy.equals("audio/ac4") && iM33937zyhKqkFVOX != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM41093EcrQTnpuWeUzy = m41093EcrQTnpuWeUzy();
        String str4 = this.f44889EcrQTnpuWeUzy;
        if (str4.equals("audio/ac4") && codecProfileLevelArrM41093EcrQTnpuWeUzy.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f44891RSAaYb;
            int i2 = (codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null || audioCapabilities.getMaxInputChannelCount() <= 18) ? 8 : 16;
            codecProfileLevelArrM41093EcrQTnpuWeUzy = zzfl.m35713zyhKqkFVOX(context) ? new MediaCodecInfo.CodecProfileLevel[]{zzwf.m41169jtfZsNJMlC(1026, i2)} : new MediaCodecInfo.CodecProfileLevel[]{zzwf.m41169jtfZsNJMlC(257, i2), zzwf.m41169jtfZsNJMlC(513, i2), zzwf.m41169jtfZsNJMlC(514, i2), zzwf.m41169jtfZsNJMlC(1026, i2), zzwf.m41169jtfZsNJMlC(1028, i2)};
        }
        if (Build.VERSION.SDK_INT == 23 && "video/x-vnd.on2.vp9".equals(str4) && codecProfileLevelArrM41093EcrQTnpuWeUzy.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.f44891RSAaYb;
            int iIntValue = (codecCapabilities2 == null || (videoCapabilities = codecCapabilities2.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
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
            } else if (iIntValue < 3600000) {
                i = iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
            }
            codecProfileLevelArrM41093EcrQTnpuWeUzy = new MediaCodecInfo.CodecProfileLevel[]{zzwf.m41169jtfZsNJMlC(1, i)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM41093EcrQTnpuWeUzy) {
            if (codecProfileLevel.profile == iM33937zyhKqkFVOX && (codecProfileLevel.level >= iM33935EcrQTnpuWeUzy || !z)) {
                if ("video/hevc".equals(str4) && iM33937zyhKqkFVOX == 2) {
                    String str5 = Build.DEVICE;
                    if ("sailfish".equals(str5) || "marlin".equals(str5)) {
                    }
                }
                return true;
            }
        }
        String str6 = zzvVar.f44861YbLdHgwGPDjtfZsN;
        String str7 = this.f44894ixm;
        StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 22 + str7.length());
        sb.append("codec.profileLevel, ");
        sb.append(str6);
        sb.append(", ");
        sb.append(str7);
        m41098qkFVOXoB(sb.toString());
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzjc m41102jtfZsNJMlC(zzv zzvVar, zzv zzvVar2) {
        zzv zzvVar3;
        zzv zzvVar4;
        int i;
        String str = zzvVar.f44838EcrQTnpuWeU;
        String str2 = zzvVar2.f44838EcrQTnpuWeU;
        int i2 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.f44893lCixm) {
            if (zzvVar.f44843RSAaY != zzvVar2.f44843RSAaY) {
                i2 |= Segment.SHARE_MINIMUM;
            }
            boolean z = (zzvVar.f44849sNJMlCixm == zzvVar2.f44849sNJMlCixm && zzvVar.f44864AaYbLdHgwGPDjtfZ == zzvVar2.f44864AaYbLdHgwGPDjtfZ) ? false : true;
            if (!this.f44900oBRSAaY && z) {
                i2 |= 512;
            }
            zzi zziVar = zzvVar.f44834lCixm;
            if ((!zzi.m39150zyhKqkFVOX(zziVar) || !zzi.m39150zyhKqkFVOX(zzvVar2.f44834lCixm)) && !Objects.equals(zziVar, zzvVar2.f44834lCixm)) {
                i2 |= 2048;
            }
            String str3 = this.f44896zyhKqkFVOX;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !zzvVar.m41076RSAaYb(zzvVar2)) {
                i2 |= 2;
            }
            int i3 = zzvVar.f44873hKqkFVOX;
            if (i3 != -1 && (i = zzvVar.f44857EcrQTnpuWeUz) != -1 && i3 == zzvVar2.f44873hKqkFVOX && i == zzvVar2.f44857EcrQTnpuWeUz && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(str2, "video/dolby-vision")) {
                Pair pairM34078oBRSAaY = zzdq.m34078oBRSAaY(zzvVar);
                Pair pairM34078oBRSAaY2 = zzdq.m34078oBRSAaY(zzvVar2);
                if (pairM34078oBRSAaY == null || pairM34078oBRSAaY2 == null || !((Integer) pairM34078oBRSAaY.first).equals(pairM34078oBRSAaY2.first)) {
                    i2 = 2;
                }
            }
            if (i2 == 0) {
                return new zzjc(str3, zzvVar, zzvVar2, true == zzvVar.m41076RSAaYb(zzvVar2) ? 3 : 2, 0);
            }
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
        } else {
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
            if (zzvVar3.f44841EcrQTnpuWeU != zzvVar4.f44841EcrQTnpuWeU) {
                i2 |= Buffer.SEGMENTING_THRESHOLD;
            }
            if (zzvVar3.f44854Cixm != zzvVar4.f44854Cixm) {
                i2 |= Segment.SIZE;
            }
            if (zzvVar3.f44844XoBRSAaYbLdHgw != zzvVar4.f44844XoBRSAaYbLdHgw) {
                i2 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i2 == 0) {
                String str4 = this.f44889EcrQTnpuWeUzy;
                if (str4.equals("audio/mp4a-latm") || str4.equals("audio/ac4")) {
                    Pair pairM34078oBRSAaY3 = zzdq.m34078oBRSAaY(zzvVar3);
                    Pair pairM34078oBRSAaY4 = zzdq.m34078oBRSAaY(zzvVar4);
                    if (pairM34078oBRSAaY3 != null && pairM34078oBRSAaY4 != null) {
                        int iIntValue = ((Integer) pairM34078oBRSAaY3.first).intValue();
                        int iIntValue2 = ((Integer) pairM34078oBRSAaY4.first).intValue();
                        if (iIntValue == 42 && iIntValue2 == 42) {
                            return new zzjc(this.f44896zyhKqkFVOX, zzvVar3, zzvVar4, 3, 0);
                        }
                        if (str4.equals("audio/ac4") && pairM34078oBRSAaY3.equals(pairM34078oBRSAaY4)) {
                            return new zzjc(this.f44896zyhKqkFVOX, zzvVar3, zzvVar4, 3, 0);
                        }
                    }
                }
            }
            if (i2 == 0) {
                String str5 = this.f44889EcrQTnpuWeUzy;
                if (str5.equals("audio/eac3-joc") || str5.equals("audio/eac3")) {
                    return new zzjc(this.f44896zyhKqkFVOX, zzvVar3, zzvVar4, 3, 0);
                }
            }
            if (!zzvVar3.m41076RSAaYb(zzvVar4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(this.f44889EcrQTnpuWeUzy)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new zzjc(this.f44896zyhKqkFVOX, zzvVar3, zzvVar4, 1, 0);
            }
        }
        return new zzjc(this.f44896zyhKqkFVOX, zzvVar3, zzvVar4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m41103qkFVOXoBRSAaY(int i, int i2, double d) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f44891RSAaYb;
        if (codecCapabilities == null) {
            m41098qkFVOXoB("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m41098qkFVOXoB("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iM41110zyhKqkFVOX = zzvo.m41110zyhKqkFVOX(videoCapabilities, i, i2, d);
            if (iM41110zyhKqkFVOX != 2) {
                if (iM41110zyhKqkFVOX == 1) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
                    sb.append("sizeAndRate.cover, ");
                    sb.append(i);
                    sb.append("x");
                    sb.append(i2);
                    sb.append("@");
                    sb.append(d);
                    m41098qkFVOXoB(sb.toString());
                    return false;
                }
                if (!m41092zyhKq(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        str = this.f44896zyhKqkFVOX;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 22 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
                            sb2.append("sizeAndRate.rotated, ");
                            sb2.append(i);
                            sb2.append("x");
                            sb2.append(i2);
                            sb2.append("@");
                            sb2.append(d);
                            String string = sb2.toString();
                            String str2 = this.f44889EcrQTnpuWeUzy;
                            int length = str.length();
                            String str3 = zzfl.f39469zyhKqkFVOX;
                            int length2 = String.valueOf(str2).length();
                            StringBuilder sb3 = new StringBuilder(string.length() + 19 + length + 2 + length2 + 3 + String.valueOf(str3).length() + 1);
                            sb3.append("AssumedSupport [");
                            sb3.append(string);
                            sb3.append("] [");
                            sb3.append(str);
                            sb3.append(", ");
                            sb3.append(str2);
                            sb3.append("] [");
                            sb3.append(str3);
                            sb3.append("]");
                            zzeg.m34739zyhKqkFVOX("MediaCodecInfo", sb3.toString());
                        } else {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i).length() + 22 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
                            sb4.append("sizeAndRate.rotated, ");
                            sb4.append(i);
                            sb4.append("x");
                            sb4.append(i2);
                            sb4.append("@");
                            sb4.append(d);
                            String string2 = sb4.toString();
                            String str4 = this.f44889EcrQTnpuWeUzy;
                            int length3 = str.length();
                            String str5 = zzfl.f39469zyhKqkFVOX;
                            int length4 = String.valueOf(str4).length();
                            StringBuilder sb5 = new StringBuilder(string2.length() + 19 + length3 + 2 + length4 + 3 + String.valueOf(str5).length() + 1);
                            sb5.append("AssumedSupport [");
                            sb5.append(string2);
                            sb5.append("] [");
                            sb5.append(str);
                            sb5.append(", ");
                            sb5.append(str4);
                            sb5.append("] [");
                            sb5.append(str5);
                            sb5.append("]");
                            zzeg.m34739zyhKqkFVOX("MediaCodecInfo", sb5.toString());
                        }
                    }
                    StringBuilder sb6 = new StringBuilder(String.valueOf(i).length() + 22 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
                    sb6.append("sizeAndRate.support, ");
                    sb6.append(i);
                    sb6.append("x");
                    sb6.append(i2);
                    sb6.append("@");
                    sb6.append(d);
                    m41098qkFVOXoB(sb6.toString());
                    return false;
                }
            }
        } else if (!m41092zyhKq(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                str = this.f44896zyhKqkFVOX;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && m41092zyhKq(videoCapabilities, i2, i, d)) {
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i).length() + 22 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
                    sb7.append("sizeAndRate.rotated, ");
                    sb7.append(i);
                    sb7.append("x");
                    sb7.append(i2);
                    sb7.append("@");
                    sb7.append(d);
                    String string3 = sb7.toString();
                    String str6 = this.f44889EcrQTnpuWeUzy;
                    int length5 = str.length();
                    String str7 = zzfl.f39469zyhKqkFVOX;
                    int length6 = String.valueOf(str6).length();
                    StringBuilder sb8 = new StringBuilder(string3.length() + 19 + length5 + 2 + length6 + 3 + String.valueOf(str7).length() + 1);
                    sb8.append("AssumedSupport [");
                    sb8.append(string3);
                    sb8.append("] [");
                    sb8.append(str);
                    sb8.append(", ");
                    sb8.append(str6);
                    sb8.append("] [");
                    sb8.append(str7);
                    sb8.append("]");
                    zzeg.m34739zyhKqkFVOX("MediaCodecInfo", sb8.toString());
                }
            }
            StringBuilder sb9 = new StringBuilder(String.valueOf(i).length() + 22 + String.valueOf(i2).length() + 1 + String.valueOf(d).length());
            sb9.append("sizeAndRate.support, ");
            sb9.append(i);
            sb9.append("x");
            sb9.append(i2);
            sb9.append("@");
            sb9.append(d);
            m41098qkFVOXoB(sb9.toString());
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m41104oBRSAaY(zzv zzvVar) {
        if (this.f44893lCixm) {
            return this.f44900oBRSAaY;
        }
        zzdp zzdpVarM34076jtfZsNJMlC = zzdq.m34076jtfZsNJMlC(zzvVar);
        return zzdpVarM34076jtfZsNJMlC != null && zzdpVarM34076jtfZsNJMlC.m33936ixm() && zzdpVarM34076jtfZsNJMlC.m33937zyhKqkFVOX() == 42;
    }
}
