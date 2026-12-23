package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbi extends zzav {
    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        if (str == null || str.isEmpty() || !zzgVar.m42489RSAaYb(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        zzao zzaoVarM42491puWeUzyhK = zzgVar.m42491puWeUzyhK(str);
        if (zzaoVarM42491puWeUzyhK instanceof zzai) {
            return ((zzai) zzaoVarM42491puWeUzyhK).mo42290zyhKqkFVOX(zzgVar, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
