package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzj implements DynamiteModule.VersionPolicy {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
  0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final DynamiteModule.VersionPolicy.SelectionResult mo28874zyhKqkFVOX(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.f26158zyhKqkFVOX = iVersions.mo28875EcrQTnpuWeUzy(context, str);
        int i = 1;
        int iMo28876zyhKqkFVOX = iVersions.mo28876zyhKqkFVOX(context, str, true);
        selectionResult.f26156EcrQTnpuWeUzy = iMo28876zyhKqkFVOX;
        int i2 = selectionResult.f26158zyhKqkFVOX;
        if (i2 == 0) {
            i2 = 0;
            if (iMo28876zyhKqkFVOX == 0) {
                i = 0;
            } else if (i2 >= iMo28876zyhKqkFVOX) {
                i = -1;
            }
        } else if (i2 >= iMo28876zyhKqkFVOX) {
            i = -1;
        }
        selectionResult.f26157ixm = i;
        return selectionResult;
    }
}
