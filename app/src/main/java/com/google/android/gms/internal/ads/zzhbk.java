package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbk extends zzhay {

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public zzhbj f42070OXoBRS;

    public zzhbk(zzgwi zzgwiVar, boolean z, Executor executor, Callable callable) {
        super(zzgwiVar, z, false);
        this.f42070OXoBRS = new zzhbi(this, callable, executor);
        m37776YbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo37767lCixm(int i) {
        super.mo37767lCixm(i);
        if (i == 1) {
            this.f42070OXoBRS = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final void mo37768xb13f1487() {
        zzhbj zzhbjVar = this.f42070OXoBRS;
        if (zzhbjVar != null) {
            zzhbjVar.m37787lCixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo37769OXoBRS(int i, Object obj) {
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final /* synthetic */ void m37790zyhKq(zzhbj zzhbjVar) {
        this.f42070OXoBRS = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo37743ixm() {
        zzhbj zzhbjVar = this.f42070OXoBRS;
        if (zzhbjVar != null) {
            zzhbjVar.m37817qkFVOXoBRSAaY();
        }
    }
}
