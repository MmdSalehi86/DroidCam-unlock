package com.google.android.gms.internal.ads;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbwo extends zzbef implements zzbwp {
    public zzbwo() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            mo31922YbLdHgwGPDjtfZsN(iObjectWrapperM28857AaYbLdH);
        } else if (i == 2) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            mo31923ixm(string);
        } else if (i == 3) {
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo31924AaYbLdHgwGPDjtfZ(zzeVar);
        } else {
            if (i != 4) {
                return false;
            }
            zzbvl zzbvlVarM31838hKqkFVOXoBRS = zzbvk.m31838hKqkFVOXoBRS(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            mo31925wGPDjtfZ(zzbvlVarM31838hKqkFVOXoBRS);
        }
        parcel2.writeNoException();
        return true;
    }
}
