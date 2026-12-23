package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class TeeDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataSink f8504EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f8505RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f8506ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSource f8507zyhKqkFVOX;

    public TeeDataSource(DataSource dataSource, DataSink dataSink) {
        this.f8507zyhKqkFVOX = (DataSource) Assertions.m8066oBRSAaY(dataSource);
        this.f8504EcrQTnpuWeUzy = (DataSink) Assertions.m8066oBRSAaY(dataSink);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        try {
            this.f8507zyhKqkFVOX.close();
        } finally {
            if (this.f8506ixm) {
                this.f8506ixm = false;
                this.f8504EcrQTnpuWeUzy.close();
            }
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (this.f8505RSAaYb == 0) {
            return -1;
        }
        int i3 = this.f8507zyhKqkFVOX.read(bArr, i, i2);
        if (i3 > 0) {
            this.f8504EcrQTnpuWeUzy.write(bArr, i, i3);
            long j = this.f8505RSAaYb;
            if (j != -1) {
                this.f8505RSAaYb = j - ((long) i3);
            }
        }
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        long jMo8482EcrQTnpuWeUzy = this.f8507zyhKqkFVOX.mo8482EcrQTnpuWeUzy(dataSpec);
        this.f8505RSAaYb = jMo8482EcrQTnpuWeUzy;
        if (jMo8482EcrQTnpuWeUzy == 0) {
            return 0L;
        }
        if (dataSpec.f8359puWeUzyhK == -1 && jMo8482EcrQTnpuWeUzy != -1) {
            dataSpec = dataSpec.m8508jtfZsNJMlC(0L, jMo8482EcrQTnpuWeUzy);
        }
        this.f8506ixm = true;
        this.f8504EcrQTnpuWeUzy.mo8481EcrQTnpuWeUzy(dataSpec);
        return this.f8505RSAaYb;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8507zyhKqkFVOX.mo8483RSAaYb(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        return this.f8507zyhKqkFVOX.mo8484lCixm();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8507zyhKqkFVOX.mo8485qkFVOXoB();
    }
}
