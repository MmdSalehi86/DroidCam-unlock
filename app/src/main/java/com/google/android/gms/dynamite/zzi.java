package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzi implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final DynamiteModule.VersionPolicy.SelectionResult mo28874zyhKqkFVOX(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int iMo28876zyhKqkFVOX = iVersions.mo28876zyhKqkFVOX(context, str, false);
        selectionResult.f26156EcrQTnpuWeUzy = iMo28876zyhKqkFVOX;
        selectionResult.f26157ixm = iMo28876zyhKqkFVOX != 0 ? 1 : 0;
        return selectionResult;
    }
}
