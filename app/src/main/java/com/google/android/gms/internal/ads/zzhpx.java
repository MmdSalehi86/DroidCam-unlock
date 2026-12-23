package com.google.android.gms.internal.ads;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhpx {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhoj m38401zyhKqkFVOX(zzhec zzhecVar, zzhnk zzhnkVar) throws GeneralSecurityException {
        zziaz zziazVarM38239RSAaYb;
        zzhdz zzhdzVarM37910RSAaYb = ((zzheb) zzhecVar).m37910RSAaYb();
        zzhna zzhnaVar = new zzhna();
        for (int i = 0; i < zzhecVar.mo37915qkFVOXoBRSAaY(); i++) {
            zzhdz zzhdzVarM37916oBRSAaY = ((zzheb) zzhecVar).m37916oBRSAaY(i);
            if (zzhdzVarM37916oBRSAaY.m37892EcrQTnpuWeUzy().equals(zzhds.f42115EcrQTnpuWeUzy)) {
                zzhoj zzhojVar = (zzhoj) zzhnkVar.mo37928zyhKqkFVOX(zzhdzVarM37916oBRSAaY);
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
                        sb.append(SqRlGGiSd.OZqEwsPdYqoNktO);
                        sb.append(strValueOf);
                        throw new GeneralSecurityException(sb.toString());
                    }
                    zziazVarM38239RSAaYb = ((zzhlz) zzhdqVarM37898zyhKqkFVOX).m38239RSAaYb();
                }
                zzhnaVar.m38285zyhKqkFVOX(zziazVarM38239RSAaYb, zzhojVar);
            }
        }
        return new zzhpw(zzhnaVar.m38284EcrQTnpuWeUzy(), (zzhoj) zzhnkVar.mo37928zyhKqkFVOX(zzhdzVarM37910RSAaYb), null);
    }
}
