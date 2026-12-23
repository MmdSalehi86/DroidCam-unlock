package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.p001datastore.core.DataStore;
import androidx.p001datastore.core.DataStoreFactory;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgbc implements zzimu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f40337zyhKqkFVOX;

    public zzgbc(zzind zzindVar, zzind zzindVar2) {
        this.f40337zyhKqkFVOX = zzindVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgbc m36723zyhKqkFVOX(zzind zzindVar, zzind zzindVar2) {
        return new zzgbc(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        final Context contextM32923zyhKqkFVOX = ((zzcnq) this.f40337zyhKqkFVOX).m32923zyhKqkFVOX();
        zzgbg zzgbgVarM32931ixm = zzcnu.m32931ixm();
        N.m18278jtfZsNJMlC(contextM32923zyhKqkFVOX, "context");
        N.m18278jtfZsNJMlC(zzgbgVarM32931ixm, "coroutineScopeProvider");
        DataStore dataStoreM5845EcrQTnpuWeUzy = DataStoreFactory.m5845EcrQTnpuWeUzy(DataStoreFactory.f5762zyhKqkFVOX, zzgba.f40335zyhKqkFVOX, null, null, zzgbgVarM32931ixm.mo36725zyhKqkFVOX(), new gwGPDjtfZ() { // from class: com.google.android.gms.internal.ads.zzgbb
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final /* synthetic */ Object invoke() {
                return androidx.p001datastore.Context.m5829zyhKqkFVOX(contextM32923zyhKqkFVOX, "ad_quality_data.pb");
            }
        }, 6, null);
        zzinc.m40063EcrQTnpuWeUzy(dataStoreM5845EcrQTnpuWeUzy);
        return dataStoreM5845EcrQTnpuWeUzy;
    }
}
