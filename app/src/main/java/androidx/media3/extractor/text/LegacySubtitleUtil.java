package androidx.media3.extractor.text;

import androidx.media3.common.util.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LegacySubtitleUtil {
    private LegacySubtitleUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m12773EcrQTnpuWeUzy(Subtitle subtitle, int i, Consumer consumer) {
        long jMo12769oBRSAaY = subtitle.mo12769oBRSAaY(i);
        List listMo12768puWeUzyhK = subtitle.mo12768puWeUzyhK(jMo12769oBRSAaY);
        if (listMo12768puWeUzyhK.isEmpty()) {
            return;
        }
        if (i == subtitle.mo12767lCixm() - 1) {
            throw new IllegalStateException();
        }
        long jMo12769oBRSAaY2 = subtitle.mo12769oBRSAaY(i + 1) - subtitle.mo12769oBRSAaY(i);
        if (jMo12769oBRSAaY2 > 0) {
            consumer.accept(new CuesWithTiming(listMo12768puWeUzyhK, jMo12769oBRSAaY, jMo12769oBRSAaY2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m12774ixm(Subtitle subtitle, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        boolean z;
        int iM12775zyhKqkFVOX = m12775zyhKqkFVOX(subtitle, outputOptions.f12669zyhKqkFVOX);
        if (outputOptions.f12669zyhKqkFVOX == -9223372036854775807L || iM12775zyhKqkFVOX >= subtitle.mo12767lCixm()) {
            z = false;
        } else {
            List listMo12768puWeUzyhK = subtitle.mo12768puWeUzyhK(outputOptions.f12669zyhKqkFVOX);
            long jMo12769oBRSAaY = subtitle.mo12769oBRSAaY(iM12775zyhKqkFVOX);
            if (listMo12768puWeUzyhK.isEmpty()) {
                z = false;
            } else {
                long j = outputOptions.f12669zyhKqkFVOX;
                if (j < jMo12769oBRSAaY) {
                    consumer.accept(new CuesWithTiming(listMo12768puWeUzyhK, j, jMo12769oBRSAaY - j));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iM12775zyhKqkFVOX; i < subtitle.mo12767lCixm(); i++) {
            m12773EcrQTnpuWeUzy(subtitle, i, consumer);
        }
        if (outputOptions.f12668EcrQTnpuWeUzy) {
            if (z) {
                iM12775zyhKqkFVOX--;
            }
            for (int i2 = 0; i2 < iM12775zyhKqkFVOX; i2++) {
                m12773EcrQTnpuWeUzy(subtitle, i2, consumer);
            }
            if (z) {
                consumer.accept(new CuesWithTiming(subtitle.mo12768puWeUzyhK(outputOptions.f12669zyhKqkFVOX), subtitle.mo12769oBRSAaY(iM12775zyhKqkFVOX), outputOptions.f12669zyhKqkFVOX - subtitle.mo12769oBRSAaY(iM12775zyhKqkFVOX)));
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m12775zyhKqkFVOX(Subtitle subtitle, long j) {
        if (j == -9223372036854775807L) {
            return 0;
        }
        int iMo12766RSAaYb = subtitle.mo12766RSAaYb(j);
        if (iMo12766RSAaYb == -1) {
            iMo12766RSAaYb = subtitle.mo12767lCixm();
        }
        return (iMo12766RSAaYb <= 0 || subtitle.mo12769oBRSAaY(iMo12766RSAaYb + (-1)) != j) ? iMo12766RSAaYb : iMo12766RSAaYb - 1;
    }
}
