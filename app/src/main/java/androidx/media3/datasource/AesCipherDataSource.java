package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AesCipherDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f8310EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AesFlushingCipher f8311ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSource f8312zyhKqkFVOX;

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8311ixm = null;
        this.f8312zyhKqkFVOX.close();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f8312zyhKqkFVOX.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        ((AesFlushingCipher) Util.m8338lCixm(this.f8311ixm)).m8490oBRSAaY(bArr, i, i3);
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        long jMo8482EcrQTnpuWeUzy = this.f8312zyhKqkFVOX.mo8482EcrQTnpuWeUzy(dataSpec);
        this.f8311ixm = new AesFlushingCipher(2, this.f8310EcrQTnpuWeUzy, dataSpec.f8357lCixm, dataSpec.f8354EcrQTnpuWeUzy + dataSpec.f8363qkFVOXoBRSAaY);
        return jMo8482EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8312zyhKqkFVOX.mo8483RSAaYb(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Map mo8484lCixm() {
        return this.f8312zyhKqkFVOX.mo8484lCixm();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public Uri mo8485qkFVOXoB() {
        return this.f8312zyhKqkFVOX.mo8485qkFVOXoB();
    }
}
