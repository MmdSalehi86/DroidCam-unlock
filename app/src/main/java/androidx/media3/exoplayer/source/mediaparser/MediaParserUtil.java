package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes.dex */
public final class MediaParserUtil {

    public static final class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m11301zyhKqkFVOX(MediaParser mediaParser, PlayerId playerId) {
            LogSessionId logSessionIdM9762zyhKqkFVOX = playerId.m9762zyhKqkFVOX();
            if (logSessionIdM9762zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionIdM9762zyhKqkFVOX);
        }
    }

    private MediaParserUtil() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m11300zyhKqkFVOX(MediaParser mediaParser, PlayerId playerId) {
        Api31.m11301zyhKqkFVOX(mediaParser, playerId);
    }
}
