package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezv implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Intent f38657EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f38658zyhKqkFVOX;

    public zzezv(Context context, Intent intent) {
        this.f38658zyhKqkFVOX = context;
        this.f38657EcrQTnpuWeUzy = intent;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 60;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("HsdpMigrationSignal.produce");
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29963x31335c44)).booleanValue()) {
            return zzhbw.m37807zyhKqkFVOX(new zzezw(null));
        }
        boolean z = false;
        try {
            if (this.f38657EcrQTnpuWeUzy.resolveActivity(this.f38658zyhKqkFVOX.getPackageManager()) != null) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("HSDP intent is supported");
                z = true;
            }
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "HsdpMigrationSignal.isHsdpMigrationSupported");
        }
        return zzhbw.m37807zyhKqkFVOX(new zzezw(Boolean.valueOf(z)));
    }
}
