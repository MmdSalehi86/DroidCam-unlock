package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhem {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzheb m37924zyhKqkFVOX(String str) throws GeneralSecurityException {
        try {
            try {
                try {
                    zzhsz zzhszVarM38708kFVOXoBRSAaY = zzhsz.m38708kFVOXoBRSAaY(zzhdp.m37867zyhKqkFVOX(str).mo37859EcrQTnpuWeUzy().m39282fZsNJMl(), zzido.m39543zyhKqkFVOX());
                    for (zzhsy zzhsyVar : zzhszVarM38708kFVOXoBRSAaY.m38714zyhK()) {
                        if (zzhsyVar.m38704zyhK().m38668Cixm() == zzhsp.UNKNOWN_KEYMATERIAL || zzhsyVar.m38704zyhK().m38668Cixm() == zzhsp.SYMMETRIC || zzhsyVar.m38704zyhK().m38668Cixm() == zzhsp.ASYMMETRIC_PRIVATE) {
                            throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", zzhsyVar.m38704zyhK().m38668Cixm().name(), zzhsyVar.m38704zyhK().m38669SAaYbLdH()));
                        }
                    }
                    return zzheb.m37904EcrQTnpuWeUzy(zzhszVarM38708kFVOXoBRSAaY);
                } catch (zziet unused) {
                    throw new GeneralSecurityException("invalid keyset");
                }
            } catch (zziet unused2) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused3) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }
}
