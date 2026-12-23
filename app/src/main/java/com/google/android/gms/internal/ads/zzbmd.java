package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbmd extends zzbef implements zzbme {
    public zzbmd() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbme m31520hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof zzbme ? (zzbme) iInterfaceQueryLocalInterface : new zzbmc(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperMo31498EcrQTnpuWeUzy = mo31498EcrQTnpuWeUzy();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31498EcrQTnpuWeUzy);
                return true;
            case 2:
                Uri uriZzc = zzc();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, uriZzc);
                return true;
            case 3:
                double dMo31501qkFVOXoBRSAaY = mo31501qkFVOXoBRSAaY();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo31501qkFVOXoBRSAaY);
                return true;
            case 4:
                int iMo31500ixm = mo31500ixm();
                parcel2.writeNoException();
                parcel2.writeInt(iMo31500ixm);
                return true;
            case 5:
                int iMo31499RSAaYb = mo31499RSAaYb();
                parcel2.writeNoException();
                parcel2.writeInt(iMo31499RSAaYb);
                return true;
            case 6:
                Map mapMo31502oBRSAaY = mo31502oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeMap(mapMo31502oBRSAaY);
                return true;
            default:
                return false;
        }
    }
}
