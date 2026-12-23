package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbwu extends zzbef implements zzbwv {
    public zzbwu() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            zzbvr zzbvrVarM31904hKqkFVOXoBRS = zzbvq.m31904hKqkFVOXoBRS(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            mo31930NJMlCixm(zzbvrVarM31904hKqkFVOXoBRS);
        } else if (i == 2) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            mo31929ixm(string);
        } else {
            if (i != 3) {
                return false;
            }
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo31931AaYbLdHgwGPDjtfZ(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
