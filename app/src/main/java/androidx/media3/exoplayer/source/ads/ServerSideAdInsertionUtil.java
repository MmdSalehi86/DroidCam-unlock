package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final class ServerSideAdInsertionUtil {
    private ServerSideAdInsertionUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m11239EcrQTnpuWeUzy(long j, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m10936ixm() ? m11241ixm(j, mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm, adPlaybackState) : m11240RSAaYb(j, mediaPeriodId.f10409oBRSAaY, adPlaybackState);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static long m11240RSAaYb(long j, int i, AdPlaybackState adPlaybackState) {
        if (i == -1) {
            i = adPlaybackState.f7112EcrQTnpuWeUzy;
        }
        long j2 = 0;
        for (int i2 = adPlaybackState.f7117oBRSAaY; i2 < i; i2++) {
            AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(i2);
            long j3 = adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX;
            if (j3 == Long.MIN_VALUE || j3 > j - j2) {
                break;
            }
            for (int i3 = 0; i3 < m11242zyhKqkFVOX(adPlaybackState, i2); i3++) {
                j2 += adGroupM7314zyhKqkFVOX.f7134qkFVOXoBRSAaY[i3];
            }
            long j4 = adGroupM7314zyhKqkFVOX.f7131puWeUzyhK;
            j2 -= j4;
            long j5 = adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX;
            long j6 = j - j2;
            if (j4 + j5 > j6) {
                return Math.max(j5, j6);
            }
        }
        return j - j2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m11241ixm(long j, int i, int i2, AdPlaybackState adPlaybackState) {
        int i3;
        AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(i);
        long j2 = j - adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX;
        int i4 = adPlaybackState.f7117oBRSAaY;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX2 = adPlaybackState.m7314zyhKqkFVOX(i4);
            while (i3 < m11242zyhKqkFVOX(adPlaybackState, i4)) {
                j2 -= adGroupM7314zyhKqkFVOX2.f7134qkFVOXoBRSAaY[i3];
                i3++;
            }
            j2 += adGroupM7314zyhKqkFVOX2.f7131puWeUzyhK;
            i4++;
        }
        if (i2 < m11242zyhKqkFVOX(adPlaybackState, i)) {
            while (i3 < i2) {
                j2 -= adGroupM7314zyhKqkFVOX.f7134qkFVOXoBRSAaY[i3];
                i3++;
            }
        }
        return j2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m11242zyhKqkFVOX(AdPlaybackState adPlaybackState, int i) {
        int i2 = adPlaybackState.m7314zyhKqkFVOX(i).f7127EcrQTnpuWeUzy;
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static long m11243jtfZsNJMlC(long j, int i, int i2, AdPlaybackState adPlaybackState) {
        int i3;
        AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(i);
        long j2 = j + adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX;
        int i4 = adPlaybackState.f7117oBRSAaY;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX2 = adPlaybackState.m7314zyhKqkFVOX(i4);
            while (i3 < m11242zyhKqkFVOX(adPlaybackState, i4)) {
                j2 += adGroupM7314zyhKqkFVOX2.f7134qkFVOXoBRSAaY[i3];
                i3++;
            }
            j2 -= adGroupM7314zyhKqkFVOX2.f7131puWeUzyhK;
            i4++;
        }
        if (i2 < m11242zyhKqkFVOX(adPlaybackState, i)) {
            while (i3 < i2) {
                j2 += adGroupM7314zyhKqkFVOX.f7134qkFVOXoBRSAaY[i3];
                i3++;
            }
        }
        return j2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static long m11244qkFVOXoBRSAaY(long j, int i, AdPlaybackState adPlaybackState) {
        if (i == -1) {
            i = adPlaybackState.f7112EcrQTnpuWeUzy;
        }
        long j2 = 0;
        for (int i2 = adPlaybackState.f7117oBRSAaY; i2 < i; i2++) {
            AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(i2);
            long j3 = adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX;
            if (j3 == Long.MIN_VALUE || j3 > j) {
                break;
            }
            long j4 = j3 + j2;
            for (int i3 = 0; i3 < m11242zyhKqkFVOX(adPlaybackState, i2); i3++) {
                j2 += adGroupM7314zyhKqkFVOX.f7134qkFVOXoBRSAaY[i3];
            }
            long j5 = adGroupM7314zyhKqkFVOX.f7131puWeUzyhK;
            j2 -= j5;
            if (adGroupM7314zyhKqkFVOX.f7132zyhKqkFVOX + j5 > j) {
                return Math.max(j4, j + j2);
            }
        }
        return j + j2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m11245oBRSAaY(long j, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m10936ixm() ? m11243jtfZsNJMlC(j, mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm, adPlaybackState) : m11244qkFVOXoBRSAaY(j, mediaPeriodId.f10409oBRSAaY, adPlaybackState);
    }
}
