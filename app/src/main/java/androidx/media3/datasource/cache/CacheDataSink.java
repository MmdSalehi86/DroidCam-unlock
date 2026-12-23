package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSpec;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f8517EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public DataSpec f8518RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ReusableBufferedOutputStream f8519fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f8520lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f8521ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f8522puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Cache f8523zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public File f8524jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public OutputStream f8525qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f8526oBRSAaY;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public static final class Factory implements DataSink.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f8527EcrQTnpuWeUzy = 5242880;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f8528ixm = 20480;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Cache f8529zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Factory m8624EcrQTnpuWeUzy(Cache cache) {
            this.f8529zyhKqkFVOX = cache;
            return this;
        }

        @Override // androidx.media3.datasource.DataSink.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public DataSink mo8497zyhKqkFVOX() {
            return new CacheDataSink((Cache) Assertions.m8066oBRSAaY(this.f8529zyhKqkFVOX), this.f8527EcrQTnpuWeUzy, this.f8528ixm);
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        Assertions.m8062puWeUzyhK(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < 2097152) {
            Log.m8166puWeUzyhK("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f8523zyhKqkFVOX = (Cache) Assertions.m8066oBRSAaY(cache);
        this.f8517EcrQTnpuWeUzy = j == -1 ? Long.MAX_VALUE : j;
        this.f8521ixm = i;
    }

    @Override // androidx.media3.datasource.DataSink
    public void close() throws CacheDataSinkException {
        if (this.f8518RSAaYb == null) {
            return;
        }
        try {
            m8623zyhKqkFVOX();
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        DataSpec dataSpec = this.f8518RSAaYb;
        if (dataSpec == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.f8522puWeUzyhK == this.f8526oBRSAaY) {
                    m8623zyhKqkFVOX();
                    m8622ixm(dataSpec);
                }
                int iMin = (int) Math.min(i2 - i3, this.f8526oBRSAaY - this.f8522puWeUzyhK);
                ((OutputStream) Util.m8338lCixm(this.f8525qkFVOXoBRSAaY)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.f8522puWeUzyhK += j;
                this.f8520lCixm += j;
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo8481EcrQTnpuWeUzy(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.m8066oBRSAaY(dataSpec.f8357lCixm);
        if (dataSpec.f8359puWeUzyhK == -1 && dataSpec.m8506RSAaYb(2)) {
            this.f8518RSAaYb = null;
            return;
        }
        this.f8518RSAaYb = dataSpec;
        this.f8526oBRSAaY = dataSpec.m8506RSAaYb(4) ? this.f8517EcrQTnpuWeUzy : Long.MAX_VALUE;
        this.f8520lCixm = 0L;
        try {
            m8622ixm(dataSpec);
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m8622ixm(DataSpec dataSpec) {
        long j = dataSpec.f8359puWeUzyhK;
        this.f8524jtfZsNJMlC = this.f8523zyhKqkFVOX.mo8614zyhKqkFVOX((String) Util.m8338lCixm(dataSpec.f8357lCixm), dataSpec.f8363qkFVOXoBRSAaY + this.f8520lCixm, j != -1 ? Math.min(j - this.f8520lCixm, this.f8526oBRSAaY) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f8524jtfZsNJMlC);
        if (this.f8521ixm > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.f8519fZsNJMl;
            if (reusableBufferedOutputStream == null) {
                this.f8519fZsNJMl = new ReusableBufferedOutputStream(fileOutputStream, this.f8521ixm);
            } else {
                reusableBufferedOutputStream.m8747zyhKqkFVOX(fileOutputStream);
            }
            this.f8525qkFVOXoBRSAaY = this.f8519fZsNJMl;
        } else {
            this.f8525qkFVOXoBRSAaY = fileOutputStream;
        }
        this.f8522puWeUzyhK = 0L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8623zyhKqkFVOX() {
        OutputStream outputStream = this.f8525qkFVOXoBRSAaY;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.m8373qkFVOXoB(this.f8525qkFVOXoBRSAaY);
            this.f8525qkFVOXoBRSAaY = null;
            File file = (File) Util.m8338lCixm(this.f8524jtfZsNJMlC);
            this.f8524jtfZsNJMlC = null;
            this.f8523zyhKqkFVOX.mo8611lCixm(file, this.f8522puWeUzyhK);
        } catch (Throwable th) {
            Util.m8373qkFVOXoB(this.f8525qkFVOXoBRSAaY);
            this.f8525qkFVOXoBRSAaY = null;
            File file2 = (File) Util.m8338lCixm(this.f8524jtfZsNJMlC);
            this.f8524jtfZsNJMlC = null;
            file2.delete();
            throw th;
        }
    }
}
