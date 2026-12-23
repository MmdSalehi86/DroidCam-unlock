package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzhjx implements zzhdi {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhnc f42464zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f42464zyhKqkFVOX.m38286zyhKqkFVOX(bArr).iterator();
        while (it.hasNext()) {
            try {
                byte[] bArrMo37857zyhKqkFVOX = ((zzhjw) it.next()).f42463zyhKqkFVOX.mo37857zyhKqkFVOX(bArr, bArr2);
                int length = bArr.length;
                return bArrMo37857zyhKqkFVOX;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
