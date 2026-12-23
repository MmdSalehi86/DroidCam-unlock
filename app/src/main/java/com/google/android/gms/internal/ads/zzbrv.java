package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbrv extends zzbef implements zzbrw {
    public zzbrv() {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbrw m31694hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
        return iInterfaceQueryLocalInterface instanceof zzbrw ? (zzbrw) iInterfaceQueryLocalInterface : new zzbru(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbrp.CREATOR);
        zzbeg.m30909puWeUzyhK(parcel);
        mo26814ixm(arrayListCreateTypedArrayList);
        parcel2.writeNoException();
        return true;
    }
}
