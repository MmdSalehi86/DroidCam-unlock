package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhpv implements zzheg {
    public zzhpv(zzheg zzhegVar, zzhtm zzhtmVar, byte[] bArr) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzheg m38400zyhKqkFVOX(zzhlz zzhlzVar) throws GeneralSecurityException {
        byte[] bArrM39183ixm;
        zzhnm zzhnmVarM38240ixm = zzhlzVar.m38240ixm(zzhdo.m37865zyhKqkFVOX());
        zzheg zzhegVar = (zzheg) zzhlo.m38220zyhKqkFVOX().m38223ixm(zzhnmVarM38240ixm.m38306qkFVOXoBRSAaY(), zzheg.class).mo37871ixm(zzhnmVarM38240ixm.m38302EcrQTnpuWeUzy());
        zzhtm zzhtmVarM38307oBRSAaY = zzhnmVarM38240ixm.m38307oBRSAaY();
        int iOrdinal = zzhtmVarM38307oBRSAaY.ordinal();
        if (iOrdinal == 1) {
            bArrM39183ixm = zzhms.m38274EcrQTnpuWeUzy(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else if (iOrdinal == 2) {
            bArrM39183ixm = zzhms.m38275zyhKqkFVOX(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrM39183ixm = zzhms.m38275zyhKqkFVOX(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else {
            bArrM39183ixm = zzhms.f42592zyhKqkFVOX.m39183ixm();
        }
        return new zzhpv(zzhegVar, zzhtmVarM38307oBRSAaY, bArrM39183ixm);
    }
}
