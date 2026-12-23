package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbza extends zzbef implements zzbzb {
    public zzbza() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbzb m32013hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
        return iInterfaceQueryLocalInterface instanceof zzbzb ? (zzbzb) iInterfaceQueryLocalInterface : new zzbyz(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26912ixm(bundle);
                parcel2.writeNoException();
                return true;
            case 2:
                mo26922YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                return true;
            case 3:
                mo26921puWeUzyhK();
                parcel2.writeNoException();
                return true;
            case 4:
                mo26914fZsNJMl();
                parcel2.writeNoException();
                return true;
            case 5:
                mo26915lCixm();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26919Cixm(bundle2);
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundle2);
                return true;
            case 7:
                mo26923OXoBRSAaYbL();
                parcel2.writeNoException();
                return true;
            case 8:
                mo26911DjtfZs();
                parcel2.writeNoException();
                return true;
            case 9:
                mo26918RSAaYbLdHgwGP();
                parcel2.writeNoException();
                return true;
            case 10:
                mo26920ixm();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean zMo26924oBRSAaY = mo26924oBRSAaY();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26924oBRSAaY ? 1 : 0);
                return true;
            case 12:
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                Intent intent = (Intent) zzbeg.m30906EcrQTnpuWeUzy(parcel, Intent.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26910Cixm(i3, i4, intent);
                parcel2.writeNoException();
                return true;
            case 13:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26917SAaYbLdH(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                return true;
            case 14:
                mo26913RSAaYb();
                parcel2.writeNoException();
                return true;
            case 15:
                int i5 = parcel.readInt();
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26925x6fab2f24(i5, strArrCreateStringArray, iArrCreateIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
