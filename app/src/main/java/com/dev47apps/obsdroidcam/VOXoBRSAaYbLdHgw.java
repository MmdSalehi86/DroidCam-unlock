package com.dev47apps.obsdroidcam;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import com.applovin.shadow.okio.Segment;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㑴VᶟçℱO㬔ÕᱹØ㴰XኃÞ㸬öォÒ㙕ä㒇oቼBᒭíㅶü㟄ÎᯒÔ㫠ý㕷R㰯SᆌAⲶÑ㜞a㣔êℕã㧵æᥲY㖇Ð㓵bႼÓ㟪LឈdᣟHጠìᵙgヶw, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract class VOXoBRSAaYbLdHgw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ByteBuffer f22471EcrQTnpuWeUzy = ByteBuffer.allocateDirect(Segment.SHARE_MINIMUM);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f22472zyhKqkFVOX;

    public VOXoBRSAaYbLdHgw(String str) {
        this.f22472zyhKqkFVOX = str;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m24701RSAaYb(Socket socket) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        try {
            ParcelFileDescriptor parcelFileDescriptorFromSocket = ParcelFileDescriptor.fromSocket(socket);
            byteBufferAllocate.putLong(-1L);
            byteBufferAllocate.putInt(-1);
            byteBufferAllocate.flip();
            m24702ixm(parcelFileDescriptorFromSocket.getFileDescriptor(), byteBufferAllocate, 12);
            parcelFileDescriptorFromSocket.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m24702ixm(FileDescriptor fileDescriptor, ByteBuffer byteBuffer, int i) throws ErrnoException, InterruptedIOException {
        while (i > 0) {
            int iWrite = android.system.Os.write(fileDescriptor, byteBuffer);
            if (iWrite <= 0) {
                return;
            } else {
                i -= iWrite;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract void mo23109EcrQTnpuWeUzy(FileDescriptor fileDescriptor);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract void mo23110zyhKqkFVOX(FileDescriptor fileDescriptor, ByteBuffer byteBuffer, long j, int i);
}
