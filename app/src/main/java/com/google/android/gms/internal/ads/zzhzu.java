package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhzu implements zzhdi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzheg f43163EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43164RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f43165ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zziak f43166zyhKqkFVOX;

    public zzhzu(zziak zziakVar, zzheg zzhegVar, int i, byte[] bArr) {
        this.f43166zyhKqkFVOX = zziakVar;
        this.f43163EcrQTnpuWeUzy = zzhegVar;
        this.f43165ixm = i;
        this.f43164RSAaYb = bArr;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhdi m39141EcrQTnpuWeUzy(zzhey zzheyVar) {
        zzhze zzhzeVar = new zzhze(zzheyVar.m37944oBRSAaY().m39189ixm(zzhdo.m37865zyhKqkFVOX()), zzheyVar.m37943qkFVOXoBRSAaY().m37958jtfZsNJMlC());
        String strValueOf = String.valueOf(zzheyVar.m37943qkFVOXoBRSAaY().m37957puWeUzyhK());
        return new zzhzu(zzhzeVar, new zziap(new zziao("HMAC".concat(strValueOf), new SecretKeySpec(zzheyVar.m37942jtfZsNJMlC().m39189ixm(zzhdo.m37865zyhKqkFVOX()), "HMAC")), zzheyVar.m37943qkFVOXoBRSAaY().m37960oBRSAaY()), zzheyVar.m37943qkFVOXoBRSAaY().m37960oBRSAaY(), zzheyVar.mo37930ixm().m39183ixm());
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43164RSAaYb;
        int length = bArr.length;
        int i = this.f43165ixm;
        int length2 = bArr3.length;
        if (length < i + length2) {
            throw new GeneralSecurityException(OinyKsWeRKQE.OoH);
        }
        if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int i2 = length - i;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        if (MessageDigest.isEqual(((zziap) this.f43163EcrQTnpuWeUzy).m39166ixm(zzhzl.m39129zyhKqkFVOX(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))), bArrCopyOfRange2)) {
            return this.f43166zyhKqkFVOX.mo39120zyhKqkFVOX(bArrCopyOfRange);
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
