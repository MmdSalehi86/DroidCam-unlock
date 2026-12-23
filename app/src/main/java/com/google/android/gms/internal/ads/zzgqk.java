package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgqk extends zzbee implements zzgqm {
    public zzgqk(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public final void mo37263oBRSAaYbL(String str, Bundle bundle, zzgqo zzgqoVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        zzbeg.m30908ixm(parcelM30905Cixm, bundle);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzgqoVar);
        m30902xa7fb02d5(1, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    /* JADX INFO: renamed from: ᦇÿⲷCᵫµᏮñ㸧å㭎iㆩxΉm㛑Ëყëᢄᵡ㦕ᑑ㓨ᑂᯏ㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋố㤈㧝, reason: contains not printable characters */
    public final void mo37264Cixm(Bundle bundle, zzgqo zzgqoVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, bundle);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzgqoVar);
        m30902xa7fb02d5(3, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    /* JADX INFO: renamed from: 㞌Û㽖f㚬Á㻭à㾤ZነèᬫÙᓄsᨊN㔲JᡕÀ㠱ð㐆Mᮎéᄹúᵛl, reason: contains not printable characters */
    public final void mo37265fZsNJMl(Bundle bundle, zzgqo zzgqoVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, bundle);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzgqoVar);
        m30902xa7fb02d5(2, parcelM30905Cixm);
    }
}
