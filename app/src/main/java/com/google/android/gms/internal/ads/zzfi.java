package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f39151EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ThreadLocal f39152RSAaYb = new ThreadLocal();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f39153ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f39154zyhKqkFVOX;

    public zzfi(long j) {
        m35550RSAaYb(0L);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static long m35547fZsNJMl(long j) {
        return zzfl.m35691x6428a58a(j, 90000L, 1000000L, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static long m35548lCixm(long j) {
        return zzfl.m35691x6428a58a(j, 1000000L, 90000L, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized long m35549EcrQTnpuWeUzy() {
        long j;
        try {
            j = this.f39153ixm;
        } catch (Throwable th) {
            throw th;
        }
        return j != -9223372036854775807L ? j + this.f39151EcrQTnpuWeUzy : m35553zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m35550RSAaYb(long j) {
        this.f39154zyhKqkFVOX = j;
        this.f39151EcrQTnpuWeUzy = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f39153ixm = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized long m35551ixm() {
        return this.f39151EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized boolean m35552puWeUzyhK() {
        return this.f39151EcrQTnpuWeUzy != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized long m35553zyhKqkFVOX() {
        long j = this.f39154zyhKqkFVOX;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized long m35554jtfZsNJMlC(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.f39153ixm;
        if (j2 != -9223372036854775807L) {
            long jM35547fZsNJMl = m35547fZsNJMl(j2);
            long j3 = jM35547fZsNJMl / 8589934592L;
            Long.signum(j3);
            long j4 = (j3 * 8589934592L) + j;
            j += (j3 + 1) * 8589934592L;
            if (j4 >= jM35547fZsNJMl) {
                j = j4;
            }
        }
        return m35555qkFVOXoBRSAaY(m35548lCixm(j));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized long m35555qkFVOXoBRSAaY(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m35552puWeUzyhK()) {
                long jLongValue = this.f39154zyhKqkFVOX;
                if (jLongValue == 9223372036854775806L) {
                    Long l = (Long) this.f39152RSAaYb.get();
                    if (l == null) {
                        throw null;
                    }
                    jLongValue = l.longValue();
                }
                this.f39151EcrQTnpuWeUzy = jLongValue - j;
                notifyAll();
            }
            this.f39153ixm = j;
            return j + this.f39151EcrQTnpuWeUzy;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized long m35556oBRSAaY(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.f39153ixm;
            if (j2 != -9223372036854775807L) {
                long jM35547fZsNJMl = m35547fZsNJMl(j2);
                long j3 = (4294967296L + jM35547fZsNJMl) / 8589934592L;
                long j4 = (((-1) + j3) * 8589934592L) + j;
                j += j3 * 8589934592L;
                if (Math.abs(j4 - jM35547fZsNJMl) < Math.abs(j - jM35547fZsNJMl)) {
                    j = j4;
                }
            }
            return m35555qkFVOXoBRSAaY(m35548lCixm(j));
        } catch (Throwable th) {
            throw th;
        }
    }
}
