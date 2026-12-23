package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhye implements zzhek {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f43066EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43067ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhek f43068zyhKqkFVOX;

    public zzhye(zzhek zzhekVar, byte[] bArr, byte[] bArr2) {
        this.f43068zyhKqkFVOX = zzhekVar;
        this.f43066EcrQTnpuWeUzy = bArr;
        this.f43067ixm = bArr2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhek m39084EcrQTnpuWeUzy(zzhlz zzhlzVar) {
        zzhnm zzhnmVarM38240ixm = zzhlzVar.m38240ixm(zzhdo.m37865zyhKqkFVOX());
        return new zzhye((zzhek) zzhlo.m38220zyhKqkFVOX().m38223ixm(zzhnmVarM38240ixm.m38306qkFVOXoBRSAaY(), zzhek.class).mo37871ixm(zzhnmVarM38240ixm.m38302EcrQTnpuWeUzy()), m39086ixm(zzhnmVarM38240ixm), m39085RSAaYb(zzhnmVarM38240ixm));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static byte[] m39085RSAaYb(zzhnm zzhnmVar) {
        return zzhnmVar.m38307oBRSAaY().equals(zzhtm.LEGACY) ? new byte[]{0} : new byte[0];
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static byte[] m39086ixm(zzhnm zzhnmVar) throws GeneralSecurityException {
        int iOrdinal = zzhnmVar.m38307oBRSAaY().ordinal();
        if (iOrdinal == 1) {
            return zzhms.m38274EcrQTnpuWeUzy(zzhnmVar.m38305jtfZsNJMlC().intValue()).m39183ixm();
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return zzhms.f42592zyhKqkFVOX.m39183ixm();
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
        }
        return zzhms.m38275zyhKqkFVOX(zzhnmVar.m38305jtfZsNJMlC().intValue()).m39183ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43066EcrQTnpuWeUzy;
        int length = bArr3.length;
        if (length == 0 && this.f43067ixm.length == 0) {
            this.f43068zyhKqkFVOX.mo37922zyhKqkFVOX(bArr, bArr2);
        } else {
            if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            byte[] bArr4 = this.f43067ixm;
            if (bArr4.length != 0) {
                bArr2 = zzhzl.m39129zyhKqkFVOX(bArr2, bArr4);
            }
            this.f43068zyhKqkFVOX.mo37922zyhKqkFVOX(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }
}
