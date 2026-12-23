package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackParameters {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f7625EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f7626ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f7627zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final PlaybackParameters f7622RSAaYb = new PlaybackParameters(1.0f);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f7624oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f7623jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(1);

    public PlaybackParameters(float f) {
        this(f, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PlaybackParameters.class == obj.getClass()) {
            PlaybackParameters playbackParameters = (PlaybackParameters) obj;
            if (this.f7627zyhKqkFVOX == playbackParameters.f7627zyhKqkFVOX && this.f7625EcrQTnpuWeUzy == playbackParameters.f7625EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f7627zyhKqkFVOX)) * 31) + Float.floatToRawIntBits(this.f7625EcrQTnpuWeUzy);
    }

    public String toString() {
        return Util.m8341EcrQTnpuWeU("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f7627zyhKqkFVOX), Float.valueOf(this.f7625EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public PlaybackParameters m7665EcrQTnpuWeUzy(float f) {
        return new PlaybackParameters(f, this.f7625EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m7666zyhKqkFVOX(long j) {
        return j * ((long) this.f7626ixm);
    }

    public PlaybackParameters(float f, float f2) {
        Assertions.m8063zyhKqkFVOX(f > 0.0f);
        Assertions.m8063zyhKqkFVOX(f2 > 0.0f);
        this.f7627zyhKqkFVOX = f;
        this.f7625EcrQTnpuWeUzy = f2;
        this.f7626ixm = Math.round(f * 1000.0f);
    }
}
