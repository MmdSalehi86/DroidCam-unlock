package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbmp extends zzbef implements zzbmq {
    public zzbmp() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 2:
                IObjectWrapper iObjectWrapperMo31526EcrQTnpuWeUzy = mo31526EcrQTnpuWeUzy();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31526EcrQTnpuWeUzy);
                return true;
            case 3:
                String strZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeString(strZzc);
                return true;
            case 4:
                List listMo31541qkFVOXoBRSAaY = mo31541qkFVOXoBRSAaY();
                parcel2.writeNoException();
                parcel2.writeList(listMo31541qkFVOXoBRSAaY);
                return true;
            case 5:
                String strMo31537ixm = mo31537ixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31537ixm);
                return true;
            case 6:
                zzbme zzbmeVarMo31529RSAaYb = mo31529RSAaYb();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmeVarMo31529RSAaYb);
                return true;
            case 7:
                String strMo31542oBRSAaY = mo31542oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeString(strMo31542oBRSAaY);
                return true;
            case 8:
                double dMo31540jtfZsNJMlC = mo31540jtfZsNJMlC();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo31540jtfZsNJMlC);
                return true;
            case 9:
                String strMo31539YbLdHgwGPDjtfZsN = mo31539YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                parcel2.writeString(strMo31539YbLdHgwGPDjtfZsN);
                return true;
            case 10:
                String strMo31538puWeUzyhK = mo31538puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo31538puWeUzyhK);
                return true;
            case 11:
                Bundle bundleMo31530fZsNJMl = mo31530fZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31530fZsNJMl);
                return true;
            case 12:
                mo31531lCixm();
                parcel2.writeNoException();
                return true;
            case 13:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31536qkFVOXoB = mo31536qkFVOXoB();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31536qkFVOXoB);
                return true;
            case 14:
                Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31533hKqkFVO(bundle);
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo31535Cixm = mo31535Cixm(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo31535Cixm ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31527yhKqkFVOX(bundle3);
                parcel2.writeNoException();
                return true;
            case 17:
                zzblx zzblxVarMo31528DjtfZs = mo31528DjtfZs();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzblxVarMo31528DjtfZs);
                return true;
            case 18:
                IObjectWrapper iObjectWrapperMo31532lCixm = mo31532lCixm();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31532lCixm);
                return true;
            case 19:
                String strMo31534RSAaYbLdHgwGP = mo31534RSAaYbLdHgwGP();
                parcel2.writeNoException();
                parcel2.writeString(strMo31534RSAaYbLdHgwGP);
                return true;
            default:
                return false;
        }
    }
}
