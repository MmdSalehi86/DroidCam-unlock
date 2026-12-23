package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwt extends zzbee implements zzbwv {
    public zzbwt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo31929ixm(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString("Adapter returned null.");
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    /* JADX INFO: renamed from: づN㽀JၯÀᩎðᔱM㡲é㦛úₒlᯅþዠùጟò㺖ÿ㧅Cᡅµạñ㬲å㼩iⱄxⲊmᓆË㒷ëⶭᚔᒣጂ㣓㠗㿳㒮㯨ᇘᖏᥫ, reason: contains not printable characters */
    public final void mo31930NJMlCixm(zzbvr zzbvrVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvrVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo31931AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzeVar);
        m30904DjtfZsNJ(3, parcelM30905Cixm);
    }
}
