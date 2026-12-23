package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhjp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f42456EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int[] f42457zyhKqkFVOX;

    public zzhjp(byte[] bArr, int i) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f42457zyhKqkFVOX = zzhjn.m38119RSAaYb(bArr);
        this.f42456EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract int mo38123EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ByteBuffer m38125RSAaYb(byte[] bArr, int i) {
        int[] iArrMo38124zyhKqkFVOX = mo38124zyhKqkFVOX(zzhjn.m38119RSAaYb(bArr), i);
        int[] iArr = (int[]) iArrMo38124zyhKqkFVOX.clone();
        zzhjn.m38118EcrQTnpuWeUzy(iArr);
        for (int i2 = 0; i2 < 16; i2++) {
            iArrMo38124zyhKqkFVOX[i2] = iArrMo38124zyhKqkFVOX[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo38124zyhKqkFVOX, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] m38126ixm(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length != mo38123EcrQTnpuWeUzy()) {
            int iMo38123EcrQTnpuWeUzy = mo38123EcrQTnpuWeUzy();
            StringBuilder sb = new StringBuilder(String.valueOf(iMo38123EcrQTnpuWeUzy).length() + 36);
            sb.append("The nonce length (in bytes) must be ");
            sb.append(iMo38123EcrQTnpuWeUzy);
            throw new GeneralSecurityException(sb.toString());
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining / 64;
        for (int i2 = 0; i2 < i + 1; i2++) {
            ByteBuffer byteBufferM38125RSAaYb = m38125RSAaYb(bArr, this.f42456EcrQTnpuWeUzy + i2);
            if (i2 == i) {
                zzhzl.m39128ixm(byteBufferAllocate, byteBuffer, byteBufferM38125RSAaYb, iRemaining % 64);
            } else {
                zzhzl.m39128ixm(byteBufferAllocate, byteBuffer, byteBufferM38125RSAaYb, 64);
            }
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract int[] mo38124zyhKqkFVOX(int[] iArr, int i);
}
