package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfx extends zzbfs {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MessageDigest f29285ixm;

    @Override // com.google.android.gms.internal.ads.zzbfs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo31002zyhKqkFVOX(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = strArrSplit.length;
        int i = 4;
        if (length == 1) {
            int iM31005zyhKqkFVOX = zzbfw.m31005zyhKqkFVOX(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iM31005zyhKqkFVOX);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int iM31005zyhKqkFVOX2 = zzbfw.m31005zyhKqkFVOX(strArrSplit[i2]);
                    int i3 = (iM31005zyhKqkFVOX2 >> 16) ^ ((char) iM31005zyhKqkFVOX2);
                    byte b = (byte) i3;
                    byte b2 = (byte) (i3 >> 8);
                    int i4 = i2 + i2;
                    bArr[i4] = new byte[]{b, b2}[0];
                    bArr[i4 + 1] = b2;
                }
            } else {
                bArr = new byte[length];
                for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                    int iM31005zyhKqkFVOX3 = zzbfw.m31005zyhKqkFVOX(strArrSplit[i5]);
                    bArr[i5] = (byte) ((iM31005zyhKqkFVOX3 >> 24) ^ (((iM31005zyhKqkFVOX3 & 255) ^ ((iM31005zyhKqkFVOX3 >> 8) & 255)) ^ ((iM31005zyhKqkFVOX3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.f29285ixm = m31001EcrQTnpuWeUzy();
        synchronized (this.f29280zyhKqkFVOX) {
            try {
                MessageDigest messageDigest = this.f29285ixm;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.f29285ixm.update(bArrArray);
                byte[] bArrDigest = this.f29285ixm.digest();
                int length2 = bArrDigest.length;
                if (length2 <= 4) {
                    i = length2;
                }
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArrDigest, 0, bArr2, 0, i);
                return bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
