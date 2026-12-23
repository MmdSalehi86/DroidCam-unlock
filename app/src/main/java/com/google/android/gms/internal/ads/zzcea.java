package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcea {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzcea f31432zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized zzcea m32218EcrQTnpuWeUzy(Context context) {
        try {
            zzcea zzceaVar = f31432zyhKqkFVOX;
            if (zzceaVar != null) {
                return zzceaVar;
            }
            Context applicationContext = context.getApplicationContext();
            zzbiq.m31383zyhKqkFVOX(applicationContext);
            com.google.android.gms.ads.internal.util.zzg zzgVarM32287OXoBRSAaYbL = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL();
            zzgVarM32287OXoBRSAaYbL.mo27233Cixm(applicationContext);
            zzcdu zzcduVar = new zzcdu(null);
            zzcduVar.m32185zyhKqkFVOX(applicationContext);
            zzcduVar.m32182EcrQTnpuWeUzy(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP());
            zzcduVar.m32184ixm(zzgVarM32287OXoBRSAaYbL);
            zzcduVar.m32183RSAaYb(com.google.android.gms.ads.internal.zzt.m27394RSAaYb());
            zzcea zzceaVarM32186oBRSAaY = zzcduVar.m32186oBRSAaY();
            f31432zyhKqkFVOX = zzceaVarM32186oBRSAaY;
            ((zzcdo) ((zzcdv) zzceaVarM32186oBRSAaY).f31411oBRSAaY.mo27186EcrQTnpuWeUzy()).m32172zyhKqkFVOX();
            final zzcef zzcefVar = (zzcef) ((zzcdv) f31432zyhKqkFVOX).f31405fZsNJMl.mo27186EcrQTnpuWeUzy();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29853xb182ba07)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                final Map mapM27281kFVOXoBRSAaY = com.google.android.gms.ads.internal.util.zzs.m27281kFVOXoBRSAaY((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29766vIEcrQTnpuWeUz));
                Iterator it = mapM27281kFVOXoBRSAaY.keySet().iterator();
                while (it.hasNext()) {
                    zzcefVar.m32224EcrQTnpuWeUzy((String) it.next());
                }
                zzcefVar.m32227zyhKqkFVOX(new zzced() { // from class: com.google.android.gms.internal.ads.zzcee
                    @Override // com.google.android.gms.internal.ads.zzced
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final /* synthetic */ void mo32223zyhKqkFVOX(SharedPreferences sharedPreferences, String str, String str2) {
                        zzcefVar.m32226ixm(mapM27281kFVOXoBRSAaY, sharedPreferences, str, str2);
                    }
                });
            }
            return f31432zyhKqkFVOX;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract zzcds mo32187zyhKqkFVOX();
}
