package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes2.dex */
final class zzar extends com.google.android.gms.location.zzaz {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ListenerHolder f46020hKqkFVOX;

    public zzar(ListenerHolder listenerHolder) {
        this.f46020hKqkFVOX = listenerHolder;
    }

    public final synchronized void zzc() {
        this.f46020hKqkFVOX.m28069zyhKqkFVOX();
    }

    @Override // com.google.android.gms.location.zzba
    /* JADX INFO: renamed from: ṚQ㜁ø㠦TおnⰀÌᵽp㒍uኪW㚏õ㶾eᗪU㓭ÈᄢÉᮿÚ㒝zᡔû, reason: contains not printable characters */
    public final void mo42181QTnpuWeUz(LocationAvailability locationAvailability) {
        this.f46020hKqkFVOX.m28068ixm(new zzaq(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.zzba
    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public final void mo42182EcrQTnpuWeU(LocationResult locationResult) {
        this.f46020hKqkFVOX.m28068ixm(new zzap(this, locationResult));
    }
}
