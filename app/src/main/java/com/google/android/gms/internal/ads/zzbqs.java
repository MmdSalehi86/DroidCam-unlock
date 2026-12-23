package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.coordinatorlayout.vvWU.tyUi;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbqs extends zzbef implements zzbqt {
    public zzbqs() {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            mo31677sNJMlCixm(string);
        } else {
            if (i != 2) {
                return false;
            }
            mo31679RSAaYb();
        }
        parcel2.writeNoException();
        return true;
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbqt m31678hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(tyUi.RvQDYsIt);
        return iInterfaceQueryLocalInterface instanceof zzbqt ? (zzbqt) iInterfaceQueryLocalInterface : new zzbqr(iBinder);
    }
}
