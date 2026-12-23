package androidx.media3.datasource.cache;

import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class CacheWriter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Cache f8573EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f8574RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public volatile boolean f8575fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f8576lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final DataSpec f8577ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f8578puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CacheDataSource f8579zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ProgressListener f8580jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f8581qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f8582oBRSAaY;

    public interface ProgressListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo8673zyhKqkFVOX(long j, long j2, long j3);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, byte[] bArr, ProgressListener progressListener) {
        this.f8579zyhKqkFVOX = cacheDataSource;
        this.f8573EcrQTnpuWeUzy = cacheDataSource.m8626EcrQTnpuWeU();
        this.f8577ixm = dataSpec;
        this.f8582oBRSAaY = bArr == null ? new byte[131072] : bArr;
        this.f8580jtfZsNJMlC = progressListener;
        this.f8574RSAaYb = cacheDataSource.m8637zyhKqkFVOX().mo8662zyhKqkFVOX(dataSpec);
        this.f8581qkFVOXoBRSAaY = dataSpec.f8363qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m8666EcrQTnpuWeUzy() {
        this.f8575fZsNJMl = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m8667RSAaYb(long j) {
        this.f8576lCixm += j;
        ProgressListener progressListener = this.f8580jtfZsNJMlC;
        if (progressListener != null) {
            progressListener.mo8673zyhKqkFVOX(m8668ixm(), this.f8576lCixm, j);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m8668ixm() {
        long j = this.f8578puWeUzyhK;
        if (j == -1) {
            return -1L;
        }
        return j - this.f8577ixm.f8363qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m8669zyhKqkFVOX() throws InterruptedIOException {
        m8671qkFVOXoBRSAaY();
        Cache cache = this.f8573EcrQTnpuWeUzy;
        String str = this.f8574RSAaYb;
        DataSpec dataSpec = this.f8577ixm;
        this.f8576lCixm = cache.mo8609RSAaYb(str, dataSpec.f8363qkFVOXoBRSAaY, dataSpec.f8359puWeUzyhK);
        DataSpec dataSpec2 = this.f8577ixm;
        long j = dataSpec2.f8359puWeUzyhK;
        if (j != -1) {
            this.f8578puWeUzyhK = dataSpec2.f8363qkFVOXoBRSAaY + j;
        } else {
            long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(this.f8573EcrQTnpuWeUzy.mo8612ixm(this.f8574RSAaYb));
            if (jM23666zyhKqkFVOX == -1) {
                jM23666zyhKqkFVOX = -1;
            }
            this.f8578puWeUzyhK = jM23666zyhKqkFVOX;
        }
        ProgressListener progressListener = this.f8580jtfZsNJMlC;
        if (progressListener != null) {
            progressListener.mo8673zyhKqkFVOX(m8668ixm(), this.f8576lCixm, 0L);
        }
        while (true) {
            long j2 = this.f8578puWeUzyhK;
            if (j2 != -1 && this.f8581qkFVOXoBRSAaY >= j2) {
                return;
            }
            m8671qkFVOXoBRSAaY();
            long j3 = this.f8578puWeUzyhK;
            long jMo8617qkFVOXoBRSAaY = this.f8573EcrQTnpuWeUzy.mo8617qkFVOXoBRSAaY(this.f8574RSAaYb, this.f8581qkFVOXoBRSAaY, j3 == -1 ? Long.MAX_VALUE : j3 - this.f8581qkFVOXoBRSAaY);
            if (jMo8617qkFVOXoBRSAaY > 0) {
                this.f8581qkFVOXoBRSAaY += jMo8617qkFVOXoBRSAaY;
            } else {
                long j4 = -jMo8617qkFVOXoBRSAaY;
                if (j4 == Long.MAX_VALUE) {
                    j4 = -1;
                }
                long j5 = this.f8581qkFVOXoBRSAaY;
                this.f8581qkFVOXoBRSAaY = j5 + m8670jtfZsNJMlC(j5, j4);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long m8670jtfZsNJMlC(long j, long j2) throws IOException {
        long jMo8482EcrQTnpuWeUzy;
        boolean z = true;
        boolean z2 = j + j2 == this.f8578puWeUzyhK || j2 == -1;
        if (j2 != -1) {
            try {
                jMo8482EcrQTnpuWeUzy = this.f8579zyhKqkFVOX.mo8482EcrQTnpuWeUzy(this.f8577ixm.m8507zyhKqkFVOX().m8516puWeUzyhK(j).m8520qkFVOXoBRSAaY(j2).m8517zyhKqkFVOX());
            } catch (IOException unused) {
                DataSourceUtil.m8503zyhKqkFVOX(this.f8579zyhKqkFVOX);
                z = false;
                jMo8482EcrQTnpuWeUzy = -1;
            }
        } else {
            z = false;
            jMo8482EcrQTnpuWeUzy = -1;
        }
        if (!z) {
            m8671qkFVOXoBRSAaY();
            try {
                jMo8482EcrQTnpuWeUzy = this.f8579zyhKqkFVOX.mo8482EcrQTnpuWeUzy(this.f8577ixm.m8507zyhKqkFVOX().m8516puWeUzyhK(j).m8520qkFVOXoBRSAaY(-1L).m8517zyhKqkFVOX());
            } catch (IOException e) {
                DataSourceUtil.m8503zyhKqkFVOX(this.f8579zyhKqkFVOX);
                throw e;
            }
        }
        if (z2 && jMo8482EcrQTnpuWeUzy != -1) {
            try {
                m8672oBRSAaY(jMo8482EcrQTnpuWeUzy + j);
            } catch (IOException e2) {
                DataSourceUtil.m8503zyhKqkFVOX(this.f8579zyhKqkFVOX);
                throw e2;
            }
        }
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            m8671qkFVOXoBRSAaY();
            CacheDataSource cacheDataSource = this.f8579zyhKqkFVOX;
            byte[] bArr = this.f8582oBRSAaY;
            i = cacheDataSource.read(bArr, 0, bArr.length);
            if (i != -1) {
                m8667RSAaYb(i);
                i2 += i;
            }
        }
        if (z2) {
            m8672oBRSAaY(j + ((long) i2));
        }
        this.f8579zyhKqkFVOX.close();
        return i2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m8671qkFVOXoBRSAaY() throws InterruptedIOException {
        if (this.f8575fZsNJMl) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m8672oBRSAaY(long j) {
        if (this.f8578puWeUzyhK == j) {
            return;
        }
        this.f8578puWeUzyhK = j;
        ProgressListener progressListener = this.f8580jtfZsNJMlC;
        if (progressListener != null) {
            progressListener.mo8673zyhKqkFVOX(m8668ixm(), this.f8576lCixm, 0L);
        }
    }
}
