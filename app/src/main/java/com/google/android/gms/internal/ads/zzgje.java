package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgje {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgqh f41168EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f41169RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgha f41170ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f41171zyhKqkFVOX;

    public zzgje(Context context, zzgqh zzgqhVar, zzgha zzghaVar, zzgdf zzgdfVar) {
        this.f41171zyhKqkFVOX = context;
        this.f41168EcrQTnpuWeUzy = zzgqhVar;
        this.f41170ixm = zzghaVar;
        this.f41169RSAaYb = zzgdfVar.m36830fZsNJMlCixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m37052zyhKqkFVOX(boolean z, long j) {
        zzgqf zzgqfVarM37255zyhKqkFVOX = this.f41168EcrQTnpuWeUzy.m37255zyhKqkFVOX(55);
        try {
            zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
            zzayx zzayxVarM30588SAaYbLdH = zzayy.m30588SAaYbLdH();
            zzayxVarM30588SAaYbLdH.m30583XoBRSAaYbLdHgw(this.f41169RSAaYb);
            zzayxVarM30588SAaYbLdH.m30585Cixm("0.878096153");
            Context context = this.f41171zyhKqkFVOX;
            zzayxVarM30588SAaYbLdH.m30586YbLdHgw(context.getPackageName());
            zzayxVarM30588SAaYbLdH.m30584eUzyhK(System.currentTimeMillis() / 1000);
            zzayxVarM30588SAaYbLdH.m30581xb13f1487((System.currentTimeMillis() - j) / 1000);
            try {
                zzayxVarM30588SAaYbLdH.m30582OXoBRS(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                zzayxVarM30588SAaYbLdH.m30582OXoBRS(-1L);
            }
            zzgha zzghaVar = this.f41170ixm;
            if (!zzghaVar.m37012ixm()) {
                zzghaVar.m37013zyhKqkFVOX();
            }
            zzaze zzazeVarM37014jtfZsNJMlC = zzghaVar.m37014jtfZsNJMlC(((zzayy) zzayxVarM30588SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), null);
            zzazeVarM37014jtfZsNJMlC.m30624eUzyhK(5);
            zzazeVarM37014jtfZsNJMlC.m30626YbLdHgw(2);
            String strM36907zyhKqkFVOX = zzgea.m36907zyhKqkFVOX(((zzazf) zzazeVarM37014jtfZsNJMlC.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), true);
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            return strM36907zyhKqkFVOX;
        } catch (Throwable th) {
            try {
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(th);
                throw th;
            } catch (Throwable th2) {
                zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                throw th2;
            }
        }
    }
}
