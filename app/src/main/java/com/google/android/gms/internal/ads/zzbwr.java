package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbwr extends zzbef implements zzbws {
    public zzbwr() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            mo31927ixm();
        } else if (i == 3) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            mo31926ixm(string);
        } else {
            if (i != 4) {
                return false;
            }
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo31928AaYbLdHgwGPDjtfZ(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
