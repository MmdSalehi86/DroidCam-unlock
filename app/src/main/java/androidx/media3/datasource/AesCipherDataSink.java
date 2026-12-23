package androidx.media3.datasource;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class AesCipherDataSink implements DataSink {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f8306EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AesFlushingCipher f8307RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f8308ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSink f8309zyhKqkFVOX;

    @Override // androidx.media3.datasource.DataSink
    public void close() {
        this.f8307RSAaYb = null;
        this.f8309zyhKqkFVOX.close();
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i, int i2) {
        if (this.f8308ixm == null) {
            ((AesFlushingCipher) Util.m8338lCixm(this.f8307RSAaYb)).m8490oBRSAaY(bArr, i, i2);
            this.f8309zyhKqkFVOX.write(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int iMin = Math.min(i2 - i3, this.f8308ixm.length);
            byte[] bArr2 = bArr;
            ((AesFlushingCipher) Util.m8338lCixm(this.f8307RSAaYb)).m8488RSAaYb(bArr2, i + i3, iMin, this.f8308ixm, 0);
            this.f8309zyhKqkFVOX.write(this.f8308ixm, 0, iMin);
            i3 += iMin;
            bArr = bArr2;
        }
    }

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo8481EcrQTnpuWeUzy(DataSpec dataSpec) {
        this.f8309zyhKqkFVOX.mo8481EcrQTnpuWeUzy(dataSpec);
        this.f8307RSAaYb = new AesFlushingCipher(1, this.f8306EcrQTnpuWeUzy, dataSpec.f8357lCixm, dataSpec.f8354EcrQTnpuWeUzy + dataSpec.f8363qkFVOXoBRSAaY);
    }
}
