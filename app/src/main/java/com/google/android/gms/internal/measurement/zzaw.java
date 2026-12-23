package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaw {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f46146zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbi f46145EcrQTnpuWeUzy = new zzbi();

    public zzaw() {
        m42298zyhKqkFVOX(new zzau());
        m42298zyhKqkFVOX(new zzax());
        m42298zyhKqkFVOX(new zzay());
        m42298zyhKqkFVOX(new zzbb());
        m42298zyhKqkFVOX(new zzbg());
        m42298zyhKqkFVOX(new zzbh());
        m42298zyhKqkFVOX(new zzbj());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzao m42297EcrQTnpuWeUzy(zzg zzgVar, zzao zzaoVar) {
        zzh.m42590DjtfZs(zzgVar);
        if (!(zzaoVar instanceof zzap)) {
            return zzaoVar;
        }
        zzap zzapVar = (zzap) zzaoVar;
        ArrayList arrayListM42292EcrQTnpuWeUzy = zzapVar.m42292EcrQTnpuWeUzy();
        String strM42293zyhKqkFVOX = zzapVar.m42293zyhKqkFVOX();
        Map map = this.f46146zyhKqkFVOX;
        return (map.containsKey(strM42293zyhKqkFVOX) ? (zzav) map.get(strM42293zyhKqkFVOX) : this.f46145EcrQTnpuWeUzy).mo42295zyhKqkFVOX(strM42293zyhKqkFVOX, zzgVar, arrayListM42292EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m42298zyhKqkFVOX(zzav zzavVar) {
        Iterator it = zzavVar.f46144zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            this.f46146zyhKqkFVOX.put(((zzbk) it.next()).m42311oBRSAaY().toString(), zzavVar);
        }
    }
}
