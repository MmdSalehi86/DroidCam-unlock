package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvq extends zzbef implements zzbvr {
    public zzbvq() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbvr m31904hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        return iInterfaceQueryLocalInterface instanceof zzbvr ? (zzbvr) iInterfaceQueryLocalInterface : new zzbvp(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 2:
                String strMo31892ixm = mo31892ixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31892ixm);
                return true;
            case 3:
                List listMo31880RSAaYb = mo31880RSAaYb();
                parcel2.writeNoException();
                parcel2.writeList(listMo31880RSAaYb);
                return true;
            case 4:
                String strMo31901oBRSAaY = mo31901oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeString(strMo31901oBRSAaY);
                return true;
            case 5:
                zzbme zzbmeVarMo31897jtfZsNJMlC = mo31897jtfZsNJMlC();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmeVarMo31897jtfZsNJMlC);
                return true;
            case 6:
                String strMo31894YbLdHgwGPDjtfZsN = mo31894YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                parcel2.writeString(strMo31894YbLdHgwGPDjtfZsN);
                return true;
            case 7:
                String strMo31893puWeUzyhK = mo31893puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo31893puWeUzyhK);
                return true;
            case 8:
                double dMo31881fZsNJMl = mo31881fZsNJMl();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo31881fZsNJMl);
                return true;
            case 9:
                String strMo31883lCixm = mo31883lCixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31883lCixm);
                return true;
            case 10:
                String strMo31891qkFVOXoB = mo31891qkFVOXoB();
                parcel2.writeNoException();
                parcel2.writeString(strMo31891qkFVOXoB);
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31896zyhKq = mo31896zyhKq();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31896zyhKq);
                return true;
            case 12:
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 13:
                IObjectWrapper iObjectWrapperMo31898OXoBRSAaYbL = mo31898OXoBRSAaYbL();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31898OXoBRSAaYbL);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperMo31879DjtfZs = mo31879DjtfZs();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31879DjtfZs);
                return true;
            case 15:
                IObjectWrapper iObjectWrapperMo31887lCixm = mo31887lCixm();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31887lCixm);
                return true;
            case 16:
                Bundle bundleMo31890RSAaYbLdHgwGP = mo31890RSAaYbLdHgwGP();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31890RSAaYbLdHgwGP);
                return true;
            case 17:
                boolean zMo31900zyhKqkFVOX = mo31900zyhKqkFVOX();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31900zyhKqkFVOX ? 1 : 0);
                return true;
            case 18:
                boolean zMo31889DjtfZsNJMl = mo31889DjtfZsNJMl();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31889DjtfZsNJMl ? 1 : 0);
                return true;
            case 19:
                mo31884VOXoBRSAa();
                parcel2.writeNoException();
                return true;
            case 20:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31899Cixm(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                return true;
            case 21:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31886zyhKqkFVO(iObjectWrapperM28857AaYbLdH2, iObjectWrapperM28857AaYbLdH3, iObjectWrapperM28857AaYbLdH4);
                parcel2.writeNoException();
                return true;
            case 22:
                IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31902tfZsNJMl(iObjectWrapperM28857AaYbLdH5);
                parcel2.writeNoException();
                return true;
            case 23:
                float fMo31903hKqkFVOX = mo31903hKqkFVOX();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31903hKqkFVOX);
                return true;
            case 24:
                float fMo31895LdHgwGPDjtfZsNJM = mo31895LdHgwGPDjtfZsNJM();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31895LdHgwGPDjtfZsNJM);
                return true;
            case 25:
                float fMo31885XoBRSAaYbLdHgw = mo31885XoBRSAaYbLdHgw();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31885XoBRSAaYbLdHgw);
                return true;
            case 26:
                mo31888eUzyhK();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
