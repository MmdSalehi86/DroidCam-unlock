package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;

/* JADX INFO: loaded from: classes.dex */
public final class LoadingInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f9024EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f9025ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f9026zyhKqkFVOX;

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f9027EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f9028ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f9029zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public LoadingInfo m9256RSAaYb() {
            return new LoadingInfo(this);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m9257jtfZsNJMlC(long j) {
            this.f9029zyhKqkFVOX = j;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Builder m9258qkFVOXoBRSAaY(float f) {
            Assertions.m8063zyhKqkFVOX(f > 0.0f || f == -3.4028235E38f);
            this.f9027EcrQTnpuWeUzy = f;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m9259oBRSAaY(long j) {
            Assertions.m8063zyhKqkFVOX(j >= 0 || j == -9223372036854775807L);
            this.f9028ixm = j;
            return this;
        }

        public Builder() {
            this.f9029zyhKqkFVOX = -9223372036854775807L;
            this.f9027EcrQTnpuWeUzy = -3.4028235E38f;
            this.f9028ixm = -9223372036854775807L;
        }

        public Builder(LoadingInfo loadingInfo) {
            this.f9029zyhKqkFVOX = loadingInfo.f9026zyhKqkFVOX;
            this.f9027EcrQTnpuWeUzy = loadingInfo.f9024EcrQTnpuWeUzy;
            this.f9028ixm = loadingInfo.f9025ixm;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadingInfo)) {
            return false;
        }
        LoadingInfo loadingInfo = (LoadingInfo) obj;
        return this.f9026zyhKqkFVOX == loadingInfo.f9026zyhKqkFVOX && this.f9024EcrQTnpuWeUzy == loadingInfo.f9024EcrQTnpuWeUzy && this.f9025ixm == loadingInfo.f9025ixm;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(Long.valueOf(this.f9026zyhKqkFVOX), Float.valueOf(this.f9024EcrQTnpuWeUzy), Long.valueOf(this.f9025ixm));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Builder m9252zyhKqkFVOX() {
        return new Builder();
    }

    public LoadingInfo(Builder builder) {
        this.f9026zyhKqkFVOX = builder.f9029zyhKqkFVOX;
        this.f9024EcrQTnpuWeUzy = builder.f9027EcrQTnpuWeUzy;
        this.f9025ixm = builder.f9028ixm;
    }
}
