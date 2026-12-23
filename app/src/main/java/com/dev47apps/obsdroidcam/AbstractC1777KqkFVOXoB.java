package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Segment;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᩎKᔱÏ㡲Â㦛qₒÍᯅkዠFጟV㺖ç㧅OᡅÕạØ㬲X㼩ÞⱄöⲊÒᓆä㒷oⶭBᚔíᒣüጂÎ㣓Ô㠗ý, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1777KqkFVOXoB {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final OutputStream f21512zyhKqkFVOX = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᩎKᔱÏ㡲Â㦛qₒÍᯅkዠFጟV㺖ç㧅OᡅÕạØ㬲X㼩ÞⱄöⲊÒᓆä㒷oⶭBᚔíᒣüጂÎ㣓Ô㠗ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends OutputStream {
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            AbstractC0342Vc.m19211fZsNJMl(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            AbstractC0342Vc.m19211fZsNJMl(bArr);
            AbstractC0342Vc.m19220zyhKq(i, i2 + i, bArr.length);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m23448EcrQTnpuWeUzy(InputStream inputStream) {
        AbstractC0342Vc.m19211fZsNJMl(inputStream);
        return m23449ixm(inputStream, new ArrayDeque(20), 0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static byte[] m23449ixm(InputStream inputStream, Queue queue, int i) throws IOException {
        int iMin = Math.min(Segment.SIZE, Math.max(128, Integer.highestOneBit(i) * 2));
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, AbstractC1745zyhKqkFVO.maxArraySize - i);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = inputStream.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return m23450zyhKqkFVOX(queue, i);
                }
                i2 += i3;
                i += i3;
            }
            iMin = AbstractC1316v.m21623ixm(iMin, iMin < 4096 ? 4 : 2);
        }
        if (inputStream.read() == -1) {
            return m23450zyhKqkFVOX(queue, AbstractC1745zyhKqkFVO.maxArraySize);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m23450zyhKqkFVOX(Queue queue, int i) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }
}
