package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhqa {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzheg m38402zyhKqkFVOX(zzhec zzhecVar, zzhnk zzhnkVar) throws GeneralSecurityException {
        zzhmd zzhmdVar;
        zzhmd zzhmdVarMo38244zyhKqkFVOX;
        zziaz zziazVarM38239RSAaYb;
        zzhna zzhnaVar = new zzhna();
        for (int i = 0; i < zzhecVar.mo37915qkFVOXoBRSAaY(); i++) {
            zzhdz zzhdzVarM37916oBRSAaY = ((zzheb) zzhecVar).m37916oBRSAaY(i);
            if (zzhdzVarM37916oBRSAaY.m37892EcrQTnpuWeUzy().equals(zzhds.f42115EcrQTnpuWeUzy)) {
                zzheg zzhegVar = (zzheg) zzhnkVar.mo37928zyhKqkFVOX(zzhdzVarM37916oBRSAaY);
                zzhdq zzhdqVarM37898zyhKqkFVOX = zzhdzVarM37916oBRSAaY.m37898zyhKqkFVOX();
                if (zzhdqVarM37898zyhKqkFVOX instanceof zzhox) {
                    zziazVarM38239RSAaYb = ((zzhox) zzhdqVarM37898zyhKqkFVOX).mo38344ixm();
                } else {
                    if (!(zzhdqVarM37898zyhKqkFVOX instanceof zzhlz)) {
                        String name = zzhdqVarM37898zyhKqkFVOX.getClass().getName();
                        String strValueOf = String.valueOf(zzhdqVarM37898zyhKqkFVOX.mo37869zyhKqkFVOX());
                        StringBuilder sb = new StringBuilder(name.length() + 59 + strValueOf.length());
                        sb.append("Cannot get output prefix for key of class ");
                        sb.append(name);
                        sb.append(" with parameters ");
                        sb.append(strValueOf);
                        throw new GeneralSecurityException(sb.toString());
                    }
                    zziazVarM38239RSAaYb = ((zzhlz) zzhdqVarM37898zyhKqkFVOX).m38239RSAaYb();
                }
                zzhnaVar.m38285zyhKqkFVOX(zziazVarM38239RSAaYb, new zzhpy(zzhegVar, zzhdzVarM37916oBRSAaY.m37896ixm()));
            }
        }
        zzhmc zzhmcVar = (zzhmc) zzhecVar.mo37913zyhKqkFVOX(zzhmc.class);
        if (zzhmcVar == null || zzhmcVar.m38243zyhKqkFVOX()) {
            zzhmdVar = zzhmg.f42574zyhKqkFVOX;
            zzhmdVarMo38244zyhKqkFVOX = zzhmdVar;
        } else {
            zzhme zzhmeVarM38253EcrQTnpuWeUzy = zzhmm.m38252zyhKqkFVOX().m38253EcrQTnpuWeUzy();
            zzhmd zzhmdVarMo38244zyhKqkFVOX2 = zzhmeVarM38253EcrQTnpuWeUzy.mo38244zyhKqkFVOX(zzhecVar, zzhmcVar, "mac", "compute");
            zzhmdVarMo38244zyhKqkFVOX = zzhmeVarM38253EcrQTnpuWeUzy.mo38244zyhKqkFVOX(zzhecVar, zzhmcVar, "mac", "verify");
            zzhmdVar = zzhmdVarMo38244zyhKqkFVOX2;
        }
        zzheb zzhebVar = (zzheb) zzhecVar;
        return new zzhpz(new zzhpy((zzheg) zzhnkVar.mo37928zyhKqkFVOX(zzhebVar.m37910RSAaYb()), zzhebVar.m37910RSAaYb().m37896ixm()), zzhnaVar.m38284EcrQTnpuWeUzy(), zzhmdVar, zzhmdVarMo38244zyhKqkFVOX, null);
    }
}
