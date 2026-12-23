package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceInputStream extends InputStream {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final DataSpec f8350EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f8352jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final DataSource f8353hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f8349RSAaY = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f8351LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f8348VOXoBRSAa = new byte[1];

    public DataSourceInputStream(DataSource dataSource, DataSpec dataSpec) {
        this.f8353hKqkFVOX = dataSource;
        this.f8350EcrQTnpuWeUz = dataSpec;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f8351LdHgwGPDjtfZsNJM) {
            return;
        }
        this.f8353hKqkFVOX.close();
        this.f8351LdHgwGPDjtfZsNJM = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f8348VOXoBRSAa) == -1) {
            return -1;
        }
        return this.f8348VOXoBRSAa[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8501ixm() {
        m8502zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8502zyhKqkFVOX() {
        if (this.f8349RSAaY) {
            return;
        }
        this.f8353hKqkFVOX.mo8482EcrQTnpuWeUzy(this.f8350EcrQTnpuWeUz);
        this.f8349RSAaY = true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8351LdHgwGPDjtfZsNJM);
        m8502zyhKqkFVOX();
        int i3 = this.f8353hKqkFVOX.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f8352jtfZsNJMlC += (long) i3;
        return i3;
    }
}
