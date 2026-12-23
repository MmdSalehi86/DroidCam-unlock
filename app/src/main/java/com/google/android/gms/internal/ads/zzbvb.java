package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvb extends zzbef implements zzbvc {
    public zzbvb() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbvc m31774hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzbvc ? (zzbvc) iInterfaceQueryLocalInterface : new zzbva(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            zzbvf zzbvfVarMo31772xm = mo31772xm(string);
            parcel2.writeNoException();
            zzbeg.m30913oBRSAaY(parcel2, zzbvfVarMo31772xm);
        } else if (i == 2) {
            String string2 = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            boolean zMo31770zyhKq = mo31770zyhKq(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zMo31770zyhKq ? 1 : 0);
        } else if (i == 3) {
            String string3 = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            zzbxb zzbxbVarMo31771sNJMlCixm = mo31771sNJMlCixm(string3);
            parcel2.writeNoException();
            zzbeg.m30913oBRSAaY(parcel2, zzbxbVarMo31771sNJMlCixm);
        } else {
            if (i != 4) {
                return false;
            }
            String string4 = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            boolean zMo31769EcrQTnpuW = mo31769EcrQTnpuW(string4);
            parcel2.writeNoException();
            parcel2.writeInt(zMo31769EcrQTnpuW ? 1 : 0);
        }
        return true;
    }
}
