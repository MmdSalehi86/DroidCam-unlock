package androidx.media3.common;

import android.net.Uri;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FileTypes {

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private FileTypes() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m7385EcrQTnpuWeUzy(Map map) {
        List list = (List) map.get("Content-Type");
        return m7387zyhKqkFVOX((list == null || list.isEmpty()) ? null : (String) list.get(0));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m7387zyhKqkFVOX(String str) {
        byte b;
        if (str == null) {
            return -1;
        }
        String strM7649RSAaYbLdHgwGP = MimeTypes.m7649RSAaYbLdHgwGP(str);
        strM7649RSAaYbLdHgwGP.getClass();
        switch (strM7649RSAaYbLdHgwGP.hashCode()) {
            case -2123537834:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/eac3-joc") ? (byte) -1 : (byte) 0;
                break;
            case -1662384011:
                b = !strM7649RSAaYbLdHgwGP.equals("video/mp2p") ? (byte) -1 : (byte) 1;
                break;
            case -1662384007:
                b = !strM7649RSAaYbLdHgwGP.equals("video/mp2t") ? (byte) -1 : (byte) 2;
                break;
            case -1662095187:
                b = !strM7649RSAaYbLdHgwGP.equals("video/webm") ? (byte) -1 : (byte) 3;
                break;
            case -1606874997:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/amr-wb") ? (byte) -1 : (byte) 4;
                break;
            case -1487656890:
                b = !strM7649RSAaYbLdHgwGP.equals("image/avif") ? (byte) -1 : (byte) 5;
                break;
            case -1487464693:
                b = !strM7649RSAaYbLdHgwGP.equals("image/heic") ? (byte) -1 : (byte) 6;
                break;
            case -1487464690:
                b = !strM7649RSAaYbLdHgwGP.equals("image/heif") ? (byte) -1 : (byte) 7;
                break;
            case -1487394660:
                b = !strM7649RSAaYbLdHgwGP.equals(DkmxfR.iIKokQDj) ? (byte) -1 : (byte) 8;
                break;
            case -1487018032:
                b = !strM7649RSAaYbLdHgwGP.equals("image/webp") ? (byte) -1 : (byte) 9;
                break;
            case -1248337486:
                b = !strM7649RSAaYbLdHgwGP.equals("application/mp4") ? (byte) -1 : (byte) 10;
                break;
            case -1079884372:
                b = !strM7649RSAaYbLdHgwGP.equals("video/x-msvideo") ? (byte) -1 : (byte) 11;
                break;
            case -1004728940:
                b = !strM7649RSAaYbLdHgwGP.equals("text/vtt") ? (byte) -1 : (byte) 12;
                break;
            case -879272239:
                b = !strM7649RSAaYbLdHgwGP.equals("image/bmp") ? (byte) -1 : (byte) 13;
                break;
            case -879258763:
                b = !strM7649RSAaYbLdHgwGP.equals("image/png") ? (byte) -1 : (byte) 14;
                break;
            case -387023398:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/x-matroska") ? (byte) -1 : (byte) 15;
                break;
            case -43467528:
                b = !strM7649RSAaYbLdHgwGP.equals("application/webm") ? (byte) -1 : (byte) 16;
                break;
            case 13915911:
                b = !strM7649RSAaYbLdHgwGP.equals("video/x-flv") ? (byte) -1 : (byte) 17;
                break;
            case 187078296:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/ac3") ? (byte) -1 : (byte) 18;
                break;
            case 187078297:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/ac4") ? (byte) -1 : (byte) 19;
                break;
            case 187078669:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/amr") ? (byte) -1 : (byte) 20;
                break;
            case 187090232:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/mp4") ? (byte) -1 : (byte) 21;
                break;
            case 187091926:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/ogg") ? (byte) -1 : (byte) 22;
                break;
            case 187099443:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/wav") ? (byte) -1 : (byte) 23;
                break;
            case 1331848029:
                b = !strM7649RSAaYbLdHgwGP.equals("video/mp4") ? (byte) -1 : (byte) 24;
                break;
            case 1503095341:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/3gpp") ? (byte) -1 : (byte) 25;
                break;
            case 1504578661:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/eac3") ? (byte) -1 : (byte) 26;
                break;
            case 1504619009:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/flac") ? (byte) -1 : (byte) 27;
                break;
            case 1504824762:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/midi") ? (byte) -1 : (byte) 28;
                break;
            case 1504831518:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/mpeg") ? (byte) -1 : (byte) 29;
                break;
            case 1505118770:
                b = !strM7649RSAaYbLdHgwGP.equals("audio/webm") ? (byte) -1 : (byte) 30;
                break;
            case 2039520277:
                b = !strM7649RSAaYbLdHgwGP.equals("video/x-matroska") ? (byte) -1 : (byte) 31;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 18:
            case 26:
                return 0;
            case 1:
                return 10;
            case 2:
                return 11;
            case 3:
            case 15:
            case 16:
            case 30:
            case 31:
                return 6;
            case 4:
            case 20:
            case 25:
                return 3;
            case 5:
                return 21;
            case 6:
            case 7:
                return 20;
            case 8:
                return 14;
            case 9:
                return 18;
            case 10:
            case 21:
            case 24:
                return 8;
            case 11:
                return 16;
            case 12:
                return 13;
            case 13:
                return 19;
            case 14:
                return 17;
            case 17:
                return 5;
            case 19:
                return 1;
            case 22:
                return 9;
            case 23:
                return 12;
            case 27:
                return 4;
            case 28:
                return 15;
            case 29:
                return 7;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m7386ixm(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (!lastPathSegment.endsWith(".ac3") && !lastPathSegment.endsWith(xBrkh.AwJe)) {
            if (lastPathSegment.endsWith(".ac4")) {
                return 1;
            }
            if (!lastPathSegment.endsWith(".adts") && !lastPathSegment.endsWith(".aac")) {
                if (lastPathSegment.endsWith(".amr")) {
                    return 3;
                }
                if (lastPathSegment.endsWith(".flac")) {
                    return 4;
                }
                if (lastPathSegment.endsWith(".flv")) {
                    return 5;
                }
                if (!lastPathSegment.endsWith(".mid") && !lastPathSegment.endsWith(".midi") && !lastPathSegment.endsWith(".smf")) {
                    if (!lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) && !lastPathSegment.endsWith(".webm")) {
                        if (lastPathSegment.endsWith(".mp3")) {
                            return 7;
                        }
                        if (!lastPathSegment.endsWith(".mp4") && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                            if (!lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) && !lastPathSegment.endsWith(".opus")) {
                                if (!lastPathSegment.endsWith(".ps") && !lastPathSegment.endsWith(".mpeg") && !lastPathSegment.endsWith(".mpg") && !lastPathSegment.endsWith(".m2p")) {
                                    if (!lastPathSegment.endsWith(".ts") && !lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                                        if (!lastPathSegment.endsWith(".wav") && !lastPathSegment.endsWith(".wave")) {
                                            if (!lastPathSegment.endsWith(".vtt") && !lastPathSegment.endsWith(".webvtt")) {
                                                if (!lastPathSegment.endsWith(".jpg") && !lastPathSegment.endsWith(".jpeg")) {
                                                    if (lastPathSegment.endsWith(".avi")) {
                                                        return 16;
                                                    }
                                                    if (lastPathSegment.endsWith(".png")) {
                                                        return 17;
                                                    }
                                                    if (lastPathSegment.endsWith(".webp")) {
                                                        return 18;
                                                    }
                                                    if (!lastPathSegment.endsWith(".bmp") && !lastPathSegment.endsWith(".dib")) {
                                                        if (!lastPathSegment.endsWith(".heic") && !lastPathSegment.endsWith(".heif")) {
                                                            if (!lastPathSegment.endsWith(".avif")) {
                                                                return -1;
                                                            }
                                                            return 21;
                                                        }
                                                        return 20;
                                                    }
                                                    return 19;
                                                }
                                                return 14;
                                            }
                                            return 13;
                                        }
                                        return 12;
                                    }
                                    return 11;
                                }
                                return 10;
                            }
                            return 9;
                        }
                        return 8;
                    }
                    return 6;
                }
                return 15;
            }
            return 2;
        }
        return 0;
    }
}
