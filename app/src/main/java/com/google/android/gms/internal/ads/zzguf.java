package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzguf {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgub m37413zyhKqkFVOX(zzgub zzgubVar) {
        if ((zzgubVar instanceof zzgue) || (zzgubVar instanceof zzguc)) {
            return zzgubVar;
        }
        return zzgubVar instanceof Serializable ? new zzguc(zzgubVar) : new zzgue(zzgubVar);
    }
}
