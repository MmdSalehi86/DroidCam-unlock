package androidx.media3.common.util;

/* JADX INFO: loaded from: classes.dex */
public final class TimestampAdjuster {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f8225EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ThreadLocal f8226RSAaYb = new ThreadLocal();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f8227ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f8228zyhKqkFVOX;

    public TimestampAdjuster(long j) {
        m8304lCixm(j);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static long m8300fZsNJMl(long j) {
        return (j * 90000) / 1000000;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static long m8301puWeUzyhK(long j) {
        return (j * 1000000) / 90000;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized long m8302EcrQTnpuWeUzy(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.f8227ixm;
            if (j2 != -9223372036854775807L) {
                long jM8300fZsNJMl = m8300fZsNJMl(j2);
                long j3 = (4294967296L + jM8300fZsNJMl) / 8589934592L;
                long j4 = ((j3 - 1) * 8589934592L) + j;
                j += j3 * 8589934592L;
                if (Math.abs(j4 - jM8300fZsNJMl) < Math.abs(j - jM8300fZsNJMl)) {
                    j = j4;
                }
            }
            return m8306zyhKqkFVOX(m8301puWeUzyhK(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public synchronized long m8303RSAaYb() {
        long j;
        j = this.f8228zyhKqkFVOX;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public synchronized void m8304lCixm(long j) {
        this.f8228zyhKqkFVOX = j;
        this.f8225EcrQTnpuWeUzy = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f8227ixm = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized long m8305ixm(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.f8227ixm;
        if (j2 != -9223372036854775807L) {
            long jM8300fZsNJMl = m8300fZsNJMl(j2);
            long j3 = jM8300fZsNJMl / 8589934592L;
            Long.signum(j3);
            long j4 = (j3 * 8589934592L) + j;
            j += (j3 + 1) * 8589934592L;
            if (j4 >= jM8300fZsNJMl) {
                j = j4;
            }
        }
        return m8306zyhKqkFVOX(m8301puWeUzyhK(j));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public synchronized long m8306zyhKqkFVOX(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m8308qkFVOXoBRSAaY()) {
                long jLongValue = this.f8228zyhKqkFVOX;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) Assertions.m8066oBRSAaY((Long) this.f8226RSAaYb.get())).longValue();
                }
                this.f8225EcrQTnpuWeUzy = jLongValue - j;
                notifyAll();
            }
            this.f8227ixm = j;
            return j + this.f8225EcrQTnpuWeUzy;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public synchronized long m8307jtfZsNJMlC() {
        return this.f8225EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized boolean m8308qkFVOXoBRSAaY() {
        return this.f8225EcrQTnpuWeUzy != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public synchronized long m8309oBRSAaY() {
        long j;
        try {
            j = this.f8227ixm;
        } catch (Throwable th) {
            throw th;
        }
        return j != -9223372036854775807L ? j + this.f8225EcrQTnpuWeUzy : m8303RSAaYb();
    }
}
