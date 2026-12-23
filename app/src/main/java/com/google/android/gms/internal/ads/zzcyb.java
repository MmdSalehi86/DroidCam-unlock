package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcyb implements zzepe {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f35154zyhKqkFVOX;

    public zzcyb(List list) {
        this.f35154zyhKqkFVOX = list;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzels m33421EcrQTnpuWeUzy(zzels zzelsVar) {
        return new zzelt(zzelsVar, new zzgta() { // from class: com.google.android.gms.internal.ads.zzcxz
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return new zzcyb((zzcxt) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzels m33422zyhKqkFVOX(zzeny zzenyVar) {
        return new zzelt(zzenyVar, new zzgta() { // from class: com.google.android.gms.internal.ads.zzcya
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return new zzcyb((List) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzepe
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33413qkFVOXoB() {
        Iterator it = this.f35154zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            zzhbw.m37812OXoBRSAaYbL((InterfaceFutureC0647g3) it.next(), new zzcxy(this), zzhcn.m37826zyhKqkFVOX());
        }
    }

    public zzcyb(zzcxt zzcxtVar) {
        this.f35154zyhKqkFVOX = Collections.singletonList(zzhbw.m37807zyhKqkFVOX(zzcxtVar));
    }
}
