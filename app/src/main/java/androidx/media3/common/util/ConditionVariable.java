package androidx.media3.common.util;

/* JADX INFO: loaded from: classes.dex */
public class ConditionVariable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f8133EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Clock f8134zyhKqkFVOX;

    public ConditionVariable() {
        this(Clock.f8126zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized boolean m8089EcrQTnpuWeUzy(long j) {
        try {
            if (j <= 0) {
                return this.f8133EcrQTnpuWeUzy;
            }
            long jMo8075EcrQTnpuWeUzy = this.f8134zyhKqkFVOX.mo8075EcrQTnpuWeUzy();
            long j2 = j + jMo8075EcrQTnpuWeUzy;
            if (j2 < jMo8075EcrQTnpuWeUzy) {
                m8092zyhKqkFVOX();
            } else {
                while (!this.f8133EcrQTnpuWeUzy && jMo8075EcrQTnpuWeUzy < j2) {
                    wait(j2 - jMo8075EcrQTnpuWeUzy);
                    jMo8075EcrQTnpuWeUzy = this.f8134zyhKqkFVOX.mo8075EcrQTnpuWeUzy();
                }
            }
            return this.f8133EcrQTnpuWeUzy;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public synchronized boolean m8090RSAaYb() {
        boolean z;
        z = this.f8133EcrQTnpuWeUzy;
        this.f8133EcrQTnpuWeUzy = false;
        return z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized void m8091ixm() {
        boolean z = false;
        while (!this.f8133EcrQTnpuWeUzy) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public synchronized void m8092zyhKqkFVOX() {
        while (!this.f8133EcrQTnpuWeUzy) {
            wait();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public synchronized boolean m8093jtfZsNJMlC() {
        if (this.f8133EcrQTnpuWeUzy) {
            return false;
        }
        this.f8133EcrQTnpuWeUzy = true;
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public synchronized boolean m8094oBRSAaY() {
        return this.f8133EcrQTnpuWeUzy;
    }

    public ConditionVariable(Clock clock) {
        this.f8134zyhKqkFVOX = clock;
    }
}
