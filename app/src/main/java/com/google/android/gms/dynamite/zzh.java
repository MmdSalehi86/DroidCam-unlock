package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzh implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final DynamiteModule.VersionPolicy.SelectionResult mo28874zyhKqkFVOX(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int iMo28875EcrQTnpuWeUzy = iVersions.mo28875EcrQTnpuWeUzy(context, str);
        selectionResult.f26158zyhKqkFVOX = iMo28875EcrQTnpuWeUzy;
        if (iMo28875EcrQTnpuWeUzy != 0) {
            selectionResult.f26157ixm = -1;
            return selectionResult;
        }
        int iMo28876zyhKqkFVOX = iVersions.mo28876zyhKqkFVOX(context, str, true);
        selectionResult.f26156EcrQTnpuWeUzy = iMo28876zyhKqkFVOX;
        if (iMo28876zyhKqkFVOX != 0) {
            selectionResult.f26157ixm = 1;
        }
        return selectionResult;
    }
}
