package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class SeekParameters {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final SeekParameters f9171RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final SeekParameters f9172ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final SeekParameters f9173jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final SeekParameters f9174qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final SeekParameters f9175oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f9176EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f9177zyhKqkFVOX;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        f9172ixm = seekParameters;
        f9171RSAaYb = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        f9175oBRSAaY = new SeekParameters(Long.MAX_VALUE, 0L);
        f9173jtfZsNJMlC = new SeekParameters(0L, Long.MAX_VALUE);
        f9174qkFVOXoBRSAaY = seekParameters;
    }

    public SeekParameters(long j, long j2) {
        Assertions.m8063zyhKqkFVOX(j >= 0);
        Assertions.m8063zyhKqkFVOX(j2 >= 0);
        this.f9177zyhKqkFVOX = j;
        this.f9176EcrQTnpuWeUzy = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SeekParameters.class == obj.getClass()) {
            SeekParameters seekParameters = (SeekParameters) obj;
            if (this.f9177zyhKqkFVOX == seekParameters.f9177zyhKqkFVOX && this.f9176EcrQTnpuWeUzy == seekParameters.f9176EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f9177zyhKqkFVOX) * 31) + ((int) this.f9176EcrQTnpuWeUzy);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m9462zyhKqkFVOX(long j, long j2, long j3) {
        long j4 = this.f9177zyhKqkFVOX;
        if (j4 == 0 && this.f9176EcrQTnpuWeUzy == 0) {
            return j;
        }
        long jM8362xad4fce11 = Util.m8362xad4fce11(j, j4, Long.MIN_VALUE);
        long jM8314EcrQTnpuWeUzy = Util.m8314EcrQTnpuWeUzy(j, this.f9176EcrQTnpuWeUzy, Long.MAX_VALUE);
        boolean z = false;
        boolean z2 = jM8362xad4fce11 <= j2 && j2 <= jM8314EcrQTnpuWeUzy;
        if (jM8362xad4fce11 <= j3 && j3 <= jM8314EcrQTnpuWeUzy) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z2) {
            if (z) {
                return j3;
            }
            return jM8362xad4fce11;
        }
        return j2;
    }
}
