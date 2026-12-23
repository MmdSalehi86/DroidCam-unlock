package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbmr extends zzbef implements zzbms {
    public zzbmr() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 2:
                IObjectWrapper iObjectWrapperMo31544EcrQTnpuWeUzy = mo31544EcrQTnpuWeUzy();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31544EcrQTnpuWeUzy);
                return true;
            case 3:
                String strZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeString(strZzc);
                return true;
            case 4:
                List listMo31555qkFVOXoBRSAaY = mo31555qkFVOXoBRSAaY();
                parcel2.writeNoException();
                parcel2.writeList(listMo31555qkFVOXoBRSAaY);
                return true;
            case 5:
                String strMo31551ixm = mo31551ixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31551ixm);
                return true;
            case 6:
                zzbme zzbmeVarMo31546RSAaYb = mo31546RSAaYb();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmeVarMo31546RSAaYb);
                return true;
            case 7:
                String strMo31557oBRSAaY = mo31557oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeString(strMo31557oBRSAaY);
                return true;
            case 8:
                String strMo31554jtfZsNJMlC = mo31554jtfZsNJMlC();
                parcel2.writeNoException();
                parcel2.writeString(strMo31554jtfZsNJMlC);
                return true;
            case 9:
                Bundle bundleMo31553YbLdHgwGPDjtfZsN = mo31553YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31553YbLdHgwGPDjtfZsN);
                return true;
            case 10:
                mo31552puWeUzyhK();
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31547fZsNJMl = mo31547fZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31547fZsNJMl);
                return true;
            case 12:
                Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31549kFVOXo(bundle);
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo31543ixm = mo31543ixm(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo31543ixm ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31550hKqkFVO(bundle3);
                parcel2.writeNoException();
                return true;
            case 15:
                zzblx zzblxVarMo31548EcrQTnpuWeU = mo31548EcrQTnpuWeU();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzblxVarMo31548EcrQTnpuWeU);
                return true;
            case 16:
                IObjectWrapper iObjectWrapperMo31556OXoBRSAaYbL = mo31556OXoBRSAaYbL();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31556OXoBRSAaYbL);
                return true;
            case 17:
                String strMo31545DjtfZs = mo31545DjtfZs();
                parcel2.writeNoException();
                parcel2.writeString(strMo31545DjtfZs);
                return true;
            default:
                return false;
        }
    }
}
