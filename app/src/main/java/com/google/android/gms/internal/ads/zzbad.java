package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbad {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String m30651zyhKqkFVOX(Context context, String str, long j, boolean z) {
        try {
            zzayx zzayxVarM30588SAaYbLdH = zzayy.m30588SAaYbLdH();
            zzayxVarM30588SAaYbLdH.m30583XoBRSAaYbLdHgw(str);
            zzayxVarM30588SAaYbLdH.m30585Cixm("0.828153725");
            zzayxVarM30588SAaYbLdH.m30586YbLdHgw(context.getPackageName());
            zzayxVarM30588SAaYbLdH.m30581xb13f1487((System.currentTimeMillis() - j) / 1000);
            zzayxVarM30588SAaYbLdH.m30584eUzyhK(System.currentTimeMillis() / 1000);
            try {
                zzayxVarM30588SAaYbLdH.m30582OXoBRS(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                zzayxVarM30588SAaYbLdH.m30582OXoBRS(-1L);
            }
            zzaze zzazeVarM30644ixm = zzazo.m30644ixm(((zzayy) zzayxVarM30588SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), null);
            zzazeVarM30644ixm.m30624eUzyhK(5);
            zzazeVarM30644ixm.m30626YbLdHgw(2);
            return Base64.encodeToString(((zzazf) zzazeVarM30644ixm.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 11);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused2) {
            return Integer.toString(7);
        }
    }
}
