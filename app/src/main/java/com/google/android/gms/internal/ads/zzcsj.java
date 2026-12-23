package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcsj implements zzcrt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f34716EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f34717zyhKqkFVOX;

    public zzcsj(Context context) {
        this.f34717zyhKqkFVOX = context;
    }

    @Override // com.google.android.gms.internal.ads.zzcrt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33163zyhKqkFVOX(Map map) {
        String str;
        if (map.isEmpty() || (str = (String) map.get("gad_idless")) == null) {
            return;
        }
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.f34716EcrQTnpuWeUzy;
        boolean z = Boolean.parseBoolean(str);
        zzgVar.mo27239qkFVOXoB(z);
        if (z) {
            com.google.android.gms.ads.internal.util.zzac.m27083zyhKqkFVOX(this.f34717zyhKqkFVOX);
        }
    }
}
