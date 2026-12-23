package com.dev47apps.obsdroidcam;

import android.system.ErrnoException;
import com.vungle.ads.internal.protos.Sdk;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㘑ÙⵍsሦNᝯJᤓÀ㻔ðᆜMᅾéᣨúᨽl㲀þ㱤ù㨯ò㲙ÿ㦐C㬎µᛙñ㰤å㥋iソxᒆmỡË㑖ë, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2144sNJMlCixm extends VOXoBRSAaYbLdHgw {
    public C2144sNJMlCixm() {
        super("HTTP");
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo23109EcrQTnpuWeUzy(FileDescriptor fileDescriptor) throws ErrnoException, InterruptedIOException {
        this.f22471EcrQTnpuWeUzy.clear();
        this.f22471EcrQTnpuWeUzy.put("HTTP/1.1 200 OK\r\nAccess-Control-Allow-Origin: *\r\nAccess-Control-Allow-Methods: GET\r\nContent-Type: multipart/x-mixed-replace;boundary=--dcmjpeg\r\nConnection: Keep-Alive\r\nExpires: 0\r\nCache-Control: no-store, must-revalidate\r\n\r\n".getBytes());
        this.f22471EcrQTnpuWeUzy.flip();
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, this.f22471EcrQTnpuWeUzy, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE);
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo23110zyhKqkFVOX(FileDescriptor fileDescriptor, ByteBuffer byteBuffer, long j, int i) throws ErrnoException, InterruptedIOException {
        this.f22471EcrQTnpuWeUzy.clear();
        this.f22471EcrQTnpuWeUzy.put("--dcmjpeg\r\nAccess-Control-Allow-Origin: *\r\nAccess-Control-Allow-Methods: GET\r\nContent-Type: image/jpeg\r\nContent-Length: ".getBytes());
        this.f22471EcrQTnpuWeUzy.put(Integer.toString(i).getBytes());
        this.f22471EcrQTnpuWeUzy.put("\r\n\r\n".getBytes());
        this.f22471EcrQTnpuWeUzy.flip();
        ByteBuffer byteBuffer2 = this.f22471EcrQTnpuWeUzy;
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, byteBuffer2, byteBuffer2.limit());
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, byteBuffer, i);
    }
}
