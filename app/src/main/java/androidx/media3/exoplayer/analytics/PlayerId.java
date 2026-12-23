package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class PlayerId {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final PlayerId f9388RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LogSessionIdApi31 f9389EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f9390ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f9391zyhKqkFVOX;

    public static final class LogSessionIdApi31 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final LogSessionIdApi31 f9392EcrQTnpuWeUzy = new LogSessionIdApi31(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final LogSessionId f9393zyhKqkFVOX;

        public LogSessionIdApi31(LogSessionId logSessionId) {
            this.f9393zyhKqkFVOX = logSessionId;
        }
    }

    static {
        f9388RSAaYb = Util.f8239zyhKqkFVOX < 31 ? new PlayerId("") : new PlayerId(LogSessionIdApi31.f9392EcrQTnpuWeUzy, "");
    }

    public PlayerId(String str) {
        Assertions.m8065qkFVOXoBRSAaY(Util.f8239zyhKqkFVOX < 31);
        this.f9391zyhKqkFVOX = str;
        this.f9389EcrQTnpuWeUzy = null;
        this.f9390ixm = new Object();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerId)) {
            return false;
        }
        PlayerId playerId = (PlayerId) obj;
        return Objects.equals(this.f9391zyhKqkFVOX, playerId.f9391zyhKqkFVOX) && Objects.equals(this.f9389EcrQTnpuWeUzy, playerId.f9389EcrQTnpuWeUzy) && Objects.equals(this.f9390ixm, playerId.f9390ixm);
    }

    public int hashCode() {
        return Objects.hash(this.f9391zyhKqkFVOX, this.f9389EcrQTnpuWeUzy, this.f9390ixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public LogSessionId m9762zyhKqkFVOX() {
        return ((LogSessionIdApi31) Assertions.m8066oBRSAaY(this.f9389EcrQTnpuWeUzy)).f9393zyhKqkFVOX;
    }

    public PlayerId(LogSessionId logSessionId, String str) {
        this(new LogSessionIdApi31(logSessionId), str);
    }

    public PlayerId(LogSessionIdApi31 logSessionIdApi31, String str) {
        this.f9389EcrQTnpuWeUzy = logSessionIdApi31;
        this.f9391zyhKqkFVOX = str;
        this.f9390ixm = new Object();
    }
}
