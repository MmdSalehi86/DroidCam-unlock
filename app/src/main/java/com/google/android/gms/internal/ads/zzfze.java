package com.google.android.gms.internal.ads;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfze extends zzbef implements zzfzf {
    public zzfze() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 2:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 5:
                parcel.createByteArray();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 6:
                parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 7:
                parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 8:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
