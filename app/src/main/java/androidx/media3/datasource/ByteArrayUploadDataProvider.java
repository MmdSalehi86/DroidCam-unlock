package androidx.media3.datasource;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ByteArrayUploadDataProvider extends UploadDataProvider {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f8334EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final byte[] f8335hKqkFVOX;

    public ByteArrayUploadDataProvider(byte[] bArr) {
        this.f8335hKqkFVOX = bArr;
    }

    public long getLength() {
        return this.f8335hKqkFVOX.length;
    }

    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        int iMin = Math.min(byteBuffer.remaining(), this.f8335hKqkFVOX.length - this.f8334EcrQTnpuWeUz);
        byteBuffer.put(this.f8335hKqkFVOX, this.f8334EcrQTnpuWeUz, iMin);
        this.f8334EcrQTnpuWeUz += iMin;
        uploadDataSink.onReadSucceeded(false);
    }

    public void rewind(UploadDataSink uploadDataSink) {
        this.f8334EcrQTnpuWeUz = 0;
        uploadDataSink.onRewindSucceeded();
    }
}
