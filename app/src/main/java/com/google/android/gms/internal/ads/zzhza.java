package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzhza implements zzhek {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhnc f43128zyhKqkFVOX;

    public zzhza(zzhnc zzhncVar, zzhmd zzhmdVar) {
        this.f43128zyhKqkFVOX = zzhncVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f43128zyhKqkFVOX.m38286zyhKqkFVOX(bArr).iterator();
        while (it.hasNext()) {
            try {
                ((zzhzb) it.next()).f43130zyhKqkFVOX.mo37922zyhKqkFVOX(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid signature");
    }
}
