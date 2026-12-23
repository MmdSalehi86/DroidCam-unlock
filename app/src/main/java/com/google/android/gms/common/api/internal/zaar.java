package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zaar extends com.google.android.gms.signin.internal.zac {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WeakReference f25385hKqkFVOX;

    public zaar(zaaw zaawVar) {
        this.f25385hKqkFVOX = new WeakReference(zaawVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public final void mo28161QTnpuWeUzyhK(com.google.android.gms.signin.internal.zak zakVar) {
        zaaw zaawVar = (zaaw) this.f25385hKqkFVOX.get();
        if (zaawVar == null) {
            return;
        }
        zaawVar.f25401zyhKqkFVOX.m28210DjtfZs(new zaaq(this, zaawVar, zaawVar, zakVar));
    }
}
