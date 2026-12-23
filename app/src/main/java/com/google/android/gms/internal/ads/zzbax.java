package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object f28977EcrQTnpuWeUzy = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f28978ixm = new Object();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Cipher f28979zyhKqkFVOX;

    public zzbax(SecureRandom secureRandom) {
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Cipher m30694ixm() {
        Cipher cipher;
        synchronized (f28978ixm) {
            try {
                if (f28979zyhKqkFVOX == null) {
                    f28979zyhKqkFVOX = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f28979zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] m30695EcrQTnpuWeUzy(byte[] bArr, String str) throws zzbaw {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrM30636EcrQTnpuWeUzy = zzazi.m30636EcrQTnpuWeUzy(str, false);
            int length2 = bArrM30636EcrQTnpuWeUzy.length;
            if (length2 <= 16) {
                throw new zzbaw(this);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrM30636EcrQTnpuWeUzy);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f28977EcrQTnpuWeUzy) {
                m30694ixm().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = m30694ixm().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e) {
            throw new zzbaw(this, e);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new zzbaw(this, e2);
        } catch (InvalidKeyException e3) {
            throw new zzbaw(this, e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new zzbaw(this, e4);
        } catch (BadPaddingException e5) {
            throw new zzbaw(this, e5);
        } catch (IllegalBlockSizeException e6) {
            throw new zzbaw(this, e6);
        } catch (NoSuchPaddingException e7) {
            throw new zzbaw(this, e7);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m30696zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws zzbaw {
        byte[] bArrDoFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f28977EcrQTnpuWeUzy) {
                m30694ixm().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = m30694ixm().doFinal(bArr2);
                iv = m30694ixm().getIV();
            }
            int length2 = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length2];
            byteBufferAllocate.get(bArr3);
            return zzazi.m30637zyhKqkFVOX(bArr3, false);
        } catch (InvalidKeyException e) {
            throw new zzbaw(this, e);
        } catch (NoSuchAlgorithmException e2) {
            throw new zzbaw(this, e2);
        } catch (BadPaddingException e3) {
            throw new zzbaw(this, e3);
        } catch (IllegalBlockSizeException e4) {
            throw new zzbaw(this, e4);
        } catch (NoSuchPaddingException e5) {
            throw new zzbaw(this, e5);
        }
    }
}
