package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdw extends zzbef implements zzdx {
    public zzdw() {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzdx m26716hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        return iInterfaceQueryLocalInterface instanceof zzdx ? (zzdx) iInterfaceQueryLocalInterface : new zzdv(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                String strMo26711ixm = mo26711ixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo26711ixm);
                return true;
            case 2:
                String strMo26710RSAaYb = mo26710RSAaYb();
                parcel2.writeNoException();
                parcel2.writeString(strMo26710RSAaYb);
                return true;
            case 3:
                List listMo26715oBRSAaY = mo26715oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo26715oBRSAaY);
                return true;
            case 4:
                zzv zzvVarMo26714jtfZsNJMlC = mo26714jtfZsNJMlC();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, zzvVarMo26714jtfZsNJMlC);
                return true;
            case 5:
                Bundle bundleMo26713YbLdHgwGPDjtfZsN = mo26713YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo26713YbLdHgwGPDjtfZsN);
                return true;
            case 6:
                String strMo26712puWeUzyhK = mo26712puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo26712puWeUzyhK);
                return true;
            default:
                return false;
        }
    }
}
