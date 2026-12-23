package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegb extends zzcat {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcbd f37267EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcfw f37268hKqkFVOX;

    public zzegb(zzcfw zzcfwVar, zzcbd zzcbdVar) {
        this.f37268hKqkFVOX = zzcfwVar;
        this.f37267EcrQTnpuWeUz = zzcbdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh */
    public final void mo32050TnpuWeUzyh(ParcelFileDescriptor parcelFileDescriptor, zzcbd zzcbdVar) {
        this.f37268hKqkFVOX.m32324EcrQTnpuWeUzy(new zzegs(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), zzcbdVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù */
    public final void mo32051ZsNJMl(com.google.android.gms.ads.internal.util.zzba zzbaVar) {
        this.f37268hKqkFVOX.m32325ixm(zzbaVar.m27127AaYbLdH());
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    /* JADX INFO: renamed from: 㽀dၯHᩎìᔱg㡲w㦛áₒGᯅPዠDጟj㺖Ç㧅tᡅâạÛ㬲f㼩ÁⱄàⲊZᓆè㒷ÙⶭsᚔNᒣJጂÀ㣓ð㠗M */
    public final void mo32052dHgwGPDjtfZsNJM(ParcelFileDescriptor parcelFileDescriptor) {
        this.f37268hKqkFVOX.m32324EcrQTnpuWeUzy(new zzegs(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f37267EcrQTnpuWeUz));
    }
}
