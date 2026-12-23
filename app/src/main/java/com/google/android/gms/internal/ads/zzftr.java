package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzftr implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzfub f39945VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzdx f39946EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ long f39947hKqkFVOX;

    public zzftr(zzfub zzfubVar, long j, com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        this.f39947hKqkFVOX = j;
        this.f39946EcrQTnpuWeUz = zzdxVar;
        Objects.requireNonNull(zzfubVar);
        this.f39945VOXoBRSAa = zzfubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfub zzfubVar = this.f39945VOXoBRSAa;
        if (zzfubVar.m36287zyhKq() != null) {
            long j = this.f39947hKqkFVOX;
            String strM36250xm = zzfub.m36250xm(this.f39946EcrQTnpuWeUz);
            int iM36257xb13f1487 = zzfubVar.m36257xb13f1487();
            int iM36292VOXoBRSAaYb = zzfubVar.m36292VOXoBRSAaYb();
            String strM36275qkFVOXoB = zzfubVar.m36275qkFVOXoB();
            zzfubVar.m36287zyhKq().m36196lCixm(j, strM36250xm, zzfubVar.m36258EcrQTnpuWeU(), iM36257xb13f1487, iM36292VOXoBRSAaYb, strM36275qkFVOXoB);
        }
    }
}
