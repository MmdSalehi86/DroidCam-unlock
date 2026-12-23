package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhpo implements zzhoj {
    public zzhpo(zzhob zzhobVar) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhoj m38393zyhKqkFVOX(zzhob zzhobVar) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
        }
        Provider providerM38162zyhKqkFVOX = zzhkv.m38162zyhKqkFVOX();
        if (providerM38162zyhKqkFVOX != null) {
            try {
                return zzhpn.m38392zyhKqkFVOX(zzhobVar, providerM38162zyhKqkFVOX);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new zzhpo(zzhobVar);
    }
}
