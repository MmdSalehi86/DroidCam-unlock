package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzghs {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Charset f41028zyhKqkFVOX = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Cipher f41025EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f41027ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object f41026RSAaYb = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Cipher m37020ixm() {
        Cipher cipher;
        synchronized (f41026RSAaYb) {
            try {
                if (f41025EcrQTnpuWeUzy == null) {
                    f41025EcrQTnpuWeUzy = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f41025EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m37021EcrQTnpuWeUzy(byte[] bArr, String str) {
        return new String(m37022zyhKqkFVOX(bArr, str), f41028zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] m37022zyhKqkFVOX(byte[] bArr, String str) throws zzghr {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrM36905EcrQTnpuWeUzy = zzgea.m36905EcrQTnpuWeUzy(str, false);
            int length2 = bArrM36905EcrQTnpuWeUzy.length;
            if (length2 <= 16) {
                throw new zzghr();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrM36905EcrQTnpuWeUzy);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f41027ixm) {
                m37020ixm().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = m37020ixm().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e) {
            e = e;
            throw new zzghr(e);
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            throw new zzghr(e);
        } catch (InvalidKeyException e3) {
            e = e3;
            throw new zzghr(e);
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            throw new zzghr(e);
        } catch (BadPaddingException e5) {
            e = e5;
            throw new zzghr(e);
        } catch (IllegalBlockSizeException e6) {
            e = e6;
            throw new zzghr(e);
        } catch (NoSuchPaddingException e7) {
            e = e7;
            throw new zzghr(e);
        }
    }
}
