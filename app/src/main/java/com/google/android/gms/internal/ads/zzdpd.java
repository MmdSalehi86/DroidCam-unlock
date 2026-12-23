package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdpd implements zzbeq {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzdpo f35921EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f35922hKqkFVOX;

    public zzdpd(zzdpo zzdpoVar, String str) {
        this.f35922hKqkFVOX = str;
        Objects.requireNonNull(zzdpoVar);
        this.f35921EcrQTnpuWeUz = zzdpoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final void mo30929fZsNJMl(zzbep zzbepVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30278NJMlCixm)).booleanValue()) {
            synchronized (this) {
                try {
                    if (zzbepVar.f29171fZsNJMl) {
                        zzdpo zzdpoVar = this.f35921EcrQTnpuWeUz;
                        if (zzdpoVar.m33975YbLdHgw() != null) {
                            zzdpoVar.m33951OXoBRS().put(this.f35922hKqkFVOX, Boolean.TRUE);
                            if (zzdpoVar.m33975YbLdHgw() == null) {
                                return;
                            } else {
                                zzdpoVar.m33962SAaYbLdH(zzdpoVar.m33975YbLdHgw().mo34109xa7fb02d5(), zzdpoVar.m33975YbLdHgw().mo34112YbLdHgwGPDjtfZsN(), zzdpoVar.m33975YbLdHgw().mo34111puWeUzyhK(), true);
                            }
                        }
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (zzbepVar.f29171fZsNJMl) {
            zzdpo zzdpoVar2 = this.f35921EcrQTnpuWeUz;
            if (zzdpoVar2.m33975YbLdHgw() != null) {
                zzdpoVar2.m33951OXoBRS().put(this.f35922hKqkFVOX, Boolean.TRUE);
                if (zzdpoVar2.m33975YbLdHgw() == null) {
                    return;
                }
                zzdpoVar2.m33962SAaYbLdH(zzdpoVar2.m33975YbLdHgw().mo34109xa7fb02d5(), zzdpoVar2.m33975YbLdHgw().mo34112YbLdHgwGPDjtfZsN(), zzdpoVar2.m33975YbLdHgw().mo34111puWeUzyhK(), true);
            }
        }
    }
}
