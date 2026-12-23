package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ByteArrayDataSink implements DataSink {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ByteArrayOutputStream f8327zyhKqkFVOX;

    @Override // androidx.media3.datasource.DataSink
    public void close() throws IOException {
        ((ByteArrayOutputStream) Util.m8338lCixm(this.f8327zyhKqkFVOX)).close();
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i, int i2) {
        ((ByteArrayOutputStream) Util.m8338lCixm(this.f8327zyhKqkFVOX)).write(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo8481EcrQTnpuWeUzy(DataSpec dataSpec) {
        long j = dataSpec.f8359puWeUzyhK;
        if (j == -1) {
            this.f8327zyhKqkFVOX = new ByteArrayOutputStream();
        } else {
            Assertions.m8063zyhKqkFVOX(j <= 2147483647L);
            this.f8327zyhKqkFVOX = new ByteArrayOutputStream((int) dataSpec.f8359puWeUzyhK);
        }
    }
}
