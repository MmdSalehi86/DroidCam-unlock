package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
final class MediaPeriodInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f9060EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f9061RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f9062lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f9063ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f9064puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaSource.MediaPeriodId f9065zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f9066jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f9067qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f9068oBRSAaY;

    public MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        Assertions.m8063zyhKqkFVOX(!z4 || z2);
        Assertions.m8063zyhKqkFVOX(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        Assertions.m8063zyhKqkFVOX(z5);
        this.f9065zyhKqkFVOX = mediaPeriodId;
        this.f9060EcrQTnpuWeUzy = j;
        this.f9063ixm = j2;
        this.f9061RSAaYb = j3;
        this.f9068oBRSAaY = j4;
        this.f9066jtfZsNJMlC = z;
        this.f9067qkFVOXoBRSAaY = z2;
        this.f9064puWeUzyhK = z3;
        this.f9062lCixm = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MediaPeriodInfo.class == obj.getClass()) {
            MediaPeriodInfo mediaPeriodInfo = (MediaPeriodInfo) obj;
            if (this.f9060EcrQTnpuWeUzy == mediaPeriodInfo.f9060EcrQTnpuWeUzy && this.f9063ixm == mediaPeriodInfo.f9063ixm && this.f9061RSAaYb == mediaPeriodInfo.f9061RSAaYb && this.f9068oBRSAaY == mediaPeriodInfo.f9068oBRSAaY && this.f9066jtfZsNJMlC == mediaPeriodInfo.f9066jtfZsNJMlC && this.f9067qkFVOXoBRSAaY == mediaPeriodInfo.f9067qkFVOXoBRSAaY && this.f9064puWeUzyhK == mediaPeriodInfo.f9064puWeUzyhK && this.f9062lCixm == mediaPeriodInfo.f9062lCixm && Util.m8380ixm(this.f9065zyhKqkFVOX, mediaPeriodInfo.f9065zyhKqkFVOX)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f9065zyhKqkFVOX.hashCode()) * 31) + ((int) this.f9060EcrQTnpuWeUzy)) * 31) + ((int) this.f9063ixm)) * 31) + ((int) this.f9061RSAaYb)) * 31) + ((int) this.f9068oBRSAaY)) * 31) + (this.f9066jtfZsNJMlC ? 1 : 0)) * 31) + (this.f9067qkFVOXoBRSAaY ? 1 : 0)) * 31) + (this.f9064puWeUzyhK ? 1 : 0)) * 31) + (this.f9062lCixm ? 1 : 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MediaPeriodInfo m9305EcrQTnpuWeUzy(long j) {
        return j == this.f9060EcrQTnpuWeUzy ? this : new MediaPeriodInfo(this.f9065zyhKqkFVOX, j, this.f9063ixm, this.f9061RSAaYb, this.f9068oBRSAaY, this.f9066jtfZsNJMlC, this.f9067qkFVOXoBRSAaY, this.f9064puWeUzyhK, this.f9062lCixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public MediaPeriodInfo m9306zyhKqkFVOX(long j) {
        return j == this.f9063ixm ? this : new MediaPeriodInfo(this.f9065zyhKqkFVOX, this.f9060EcrQTnpuWeUzy, j, this.f9061RSAaYb, this.f9068oBRSAaY, this.f9066jtfZsNJMlC, this.f9067qkFVOXoBRSAaY, this.f9064puWeUzyhK, this.f9062lCixm);
    }
}
