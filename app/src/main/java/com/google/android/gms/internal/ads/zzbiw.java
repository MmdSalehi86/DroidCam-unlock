package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbiw {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m31399zyhKqkFVOX(zzbiv zzbivVar, zzbit zzbitVar) {
        if (zzbitVar.m31388EcrQTnpuWeUzy() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zzbitVar.m31390ixm())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        zzbivVar.m31395zyhKqkFVOX(zzbitVar.m31388EcrQTnpuWeUzy(), zzbitVar.m31390ixm(), zzbitVar.m31391zyhKqkFVOX(), zzbitVar.m31389RSAaYb());
    }
}
