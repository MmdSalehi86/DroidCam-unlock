package com.google.android.gms.internal.ads;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgq implements zzhdi {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Set f42286RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final byte[] f42287ixm = new byte[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhdi f42288EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f42289zyhKqkFVOX;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f42286RSAaYb = Collections.unmodifiableSet(hashSet);
    }

    public zzhgq(zzhst zzhstVar, zzhdi zzhdiVar) throws GeneralSecurityException {
        if (f42286RSAaYb.contains(zzhstVar.m38684SAaYbLdH())) {
            this.f42289zyhKqkFVOX = zzhstVar.m38684SAaYbLdH();
            zzhss zzhssVarM38680JMlC = zzhst.m38680JMlC(zzhstVar);
            zzhssVarM38680JMlC.m38674eUzyhK(zzhtm.RAW);
            zzhen.m37925EcrQTnpuWeUzy(((zzhst) zzhssVarM38680JMlC.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl());
            this.f42288EcrQTnpuWeUzy = zzhdiVar;
            return;
        }
        String strM38684SAaYbLdH = zzhstVar.m38684SAaYbLdH();
        StringBuilder sb = new StringBuilder(String.valueOf(strM38684SAaYbLdH).length() + 67);
        sb.append("Unsupported DEK key type: ");
        sb.append(strM38684SAaYbLdH);
        sb.append(". Only Tink AEAD key types are supported.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrMo37857zyhKqkFVOX = this.f42288EcrQTnpuWeUzy.mo37857zyhKqkFVOX(bArr3, f42287ixm);
            String str = this.f42289zyhKqkFVOX;
            zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
            return ((zzhdi) zzhmo.m38258zyhKqkFVOX().m38260RSAaYb(zzhmr.m38263zyhKqkFVOX().m38272qkFVOXoBRSAaY(zzhnm.m38301zyhKqkFVOX(str, zzida.m39347LdHgwGPDjtfZsNJM(bArrMo37857zyhKqkFVOX, 0, bArrMo37857zyhKqkFVOX.length), zzhsp.SYMMETRIC, zzhtm.RAW, null), zzhdo.m37865zyhKqkFVOX()), zzhdi.class)).mo37857zyhKqkFVOX(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e) {
            e = e;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e2) {
            e = e2;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e3) {
            e = e3;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
