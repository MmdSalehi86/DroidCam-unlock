package androidx.media3.exoplayer.video;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class FixedFrameRateEstimator {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f11382RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f11383ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11385jtfZsNJMlC;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Matcher f11384zyhKqkFVOX = new Matcher();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Matcher f11381EcrQTnpuWeUzy = new Matcher();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f11386oBRSAaY = -9223372036854775807L;

    public static final class Matcher {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f11387EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f11388RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f11389ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f11390puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f11391zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long f11392jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean[] f11393qkFVOXoBRSAaY = new boolean[15];

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f11394oBRSAaY;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m11801ixm(long j) {
            return (int) (j % 15);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long m11802EcrQTnpuWeUzy() {
            return this.f11392jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m11803RSAaYb() {
            long j = this.f11388RSAaYb;
            if (j == 0) {
                return false;
            }
            return this.f11393qkFVOXoBRSAaY[m11801ixm(j - 1)];
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long m11804zyhKqkFVOX() {
            long j = this.f11394oBRSAaY;
            if (j == 0) {
                return 0L;
            }
            return this.f11392jtfZsNJMlC / j;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m11805jtfZsNJMlC(long j) {
            long j2 = this.f11388RSAaYb;
            if (j2 == 0) {
                this.f11391zyhKqkFVOX = j;
            } else if (j2 == 1) {
                long j3 = j - this.f11391zyhKqkFVOX;
                this.f11387EcrQTnpuWeUzy = j3;
                this.f11392jtfZsNJMlC = j3;
                this.f11394oBRSAaY = 1L;
            } else {
                long j4 = j - this.f11389ixm;
                int iM11801ixm = m11801ixm(j2);
                if (Math.abs(j4 - this.f11387EcrQTnpuWeUzy) <= 1000000) {
                    this.f11394oBRSAaY++;
                    this.f11392jtfZsNJMlC += j4;
                    boolean[] zArr = this.f11393qkFVOXoBRSAaY;
                    if (zArr[iM11801ixm]) {
                        zArr[iM11801ixm] = false;
                        this.f11390puWeUzyhK--;
                    }
                } else {
                    boolean[] zArr2 = this.f11393qkFVOXoBRSAaY;
                    if (!zArr2[iM11801ixm]) {
                        zArr2[iM11801ixm] = true;
                        this.f11390puWeUzyhK++;
                    }
                }
            }
            this.f11388RSAaYb++;
            this.f11389ixm = j;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m11806qkFVOXoBRSAaY() {
            this.f11388RSAaYb = 0L;
            this.f11394oBRSAaY = 0L;
            this.f11392jtfZsNJMlC = 0L;
            this.f11390puWeUzyhK = 0;
            Arrays.fill(this.f11393qkFVOXoBRSAaY, false);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m11807oBRSAaY() {
            return this.f11388RSAaYb > 15 && this.f11390puWeUzyhK == 0;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m11794EcrQTnpuWeUzy() {
        if (m11800oBRSAaY()) {
            return (float) (1.0E9d / this.f11384zyhKqkFVOX.m11804zyhKqkFVOX());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long m11795RSAaYb() {
        if (m11800oBRSAaY()) {
            return this.f11384zyhKqkFVOX.m11802EcrQTnpuWeUzy();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m11796ixm() {
        return this.f11385jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m11797zyhKqkFVOX() {
        if (m11800oBRSAaY()) {
            return this.f11384zyhKqkFVOX.m11804zyhKqkFVOX();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m11798jtfZsNJMlC(long j) {
        this.f11384zyhKqkFVOX.m11805jtfZsNJMlC(j);
        if (this.f11384zyhKqkFVOX.m11807oBRSAaY() && !this.f11382RSAaYb) {
            this.f11383ixm = false;
        } else if (this.f11386oBRSAaY != -9223372036854775807L) {
            if (!this.f11383ixm || this.f11381EcrQTnpuWeUzy.m11803RSAaYb()) {
                this.f11381EcrQTnpuWeUzy.m11806qkFVOXoBRSAaY();
                this.f11381EcrQTnpuWeUzy.m11805jtfZsNJMlC(this.f11386oBRSAaY);
            }
            this.f11383ixm = true;
            this.f11381EcrQTnpuWeUzy.m11805jtfZsNJMlC(j);
        }
        if (this.f11383ixm && this.f11381EcrQTnpuWeUzy.m11807oBRSAaY()) {
            Matcher matcher = this.f11384zyhKqkFVOX;
            this.f11384zyhKqkFVOX = this.f11381EcrQTnpuWeUzy;
            this.f11381EcrQTnpuWeUzy = matcher;
            this.f11383ixm = false;
            this.f11382RSAaYb = false;
        }
        this.f11386oBRSAaY = j;
        this.f11385jtfZsNJMlC = this.f11384zyhKqkFVOX.m11807oBRSAaY() ? 0 : this.f11385jtfZsNJMlC + 1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m11799qkFVOXoBRSAaY() {
        this.f11384zyhKqkFVOX.m11806qkFVOXoBRSAaY();
        this.f11381EcrQTnpuWeUzy.m11806qkFVOXoBRSAaY();
        this.f11383ixm = false;
        this.f11386oBRSAaY = -9223372036854775807L;
        this.f11385jtfZsNJMlC = 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m11800oBRSAaY() {
        return this.f11384zyhKqkFVOX.m11807oBRSAaY();
    }
}
