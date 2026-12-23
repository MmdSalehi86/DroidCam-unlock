package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbnu extends zzbef implements zzbnv {
    public zzbnu() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbns zzbnqVar;
        switch (i) {
            case 2:
                String strMo31602ixm = mo31602ixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31602ixm);
                return true;
            case 3:
                List listMo31595RSAaYb = mo31595RSAaYb();
                parcel2.writeNoException();
                parcel2.writeList(listMo31595RSAaYb);
                return true;
            case 4:
                String strMo31608oBRSAaY = mo31608oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeString(strMo31608oBRSAaY);
                return true;
            case 5:
                zzbme zzbmeVarMo31606jtfZsNJMlC = mo31606jtfZsNJMlC();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmeVarMo31606jtfZsNJMlC);
                return true;
            case 6:
                String strMo31604YbLdHgwGPDjtfZsN = mo31604YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                parcel2.writeString(strMo31604YbLdHgwGPDjtfZsN);
                return true;
            case 7:
                String strMo31603puWeUzyhK = mo31603puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo31603puWeUzyhK);
                return true;
            case 8:
                double dMo31596fZsNJMl = mo31596fZsNJMl();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo31596fZsNJMl);
                return true;
            case 9:
                String strMo31597lCixm = mo31597lCixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo31597lCixm);
                return true;
            case 10:
                String strMo31601qkFVOXoB = mo31601qkFVOXoB();
                parcel2.writeNoException();
                parcel2.writeString(strMo31601qkFVOXoB);
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31605zyhKq = mo31605zyhKq();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31605zyhKq);
                return true;
            case 12:
                String strMo31612EcrQTnpuWeU = mo31612EcrQTnpuWeU();
                parcel2.writeNoException();
                parcel2.writeString(strMo31612EcrQTnpuWeU);
                return true;
            case 13:
                mo31623OXoBRSAaYbL();
                parcel2.writeNoException();
                return true;
            case 14:
                zzblx zzblxVarMo31594DjtfZs = mo31594DjtfZs();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzblxVarMo31594DjtfZs);
                return true;
            case 15:
                Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31619vIEcrQT(bundle);
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo31610x2afb572 = mo31610x2afb572(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo31610x2afb572 ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31613SAaYbLdHgwGPDjt(bundle3);
                parcel2.writeNoException();
                return true;
            case 18:
                IObjectWrapper iObjectWrapperMo31599DjtfZsNJMl = mo31599DjtfZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31599DjtfZsNJMl);
                return true;
            case 19:
                IObjectWrapper iObjectWrapperMo31598VOXoBRSAa = mo31598VOXoBRSAa();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31598VOXoBRSAa);
                return true;
            case 20:
                Bundle bundleMo31615zyhKqkFVO = mo31615zyhKqkFVO();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31615zyhKqkFVO);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbnqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    zzbnqVar = iInterfaceQueryLocalInterface instanceof zzbns ? (zzbns) iInterfaceQueryLocalInterface : new zzbnq(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31627Cixm(zzbnqVar);
                parcel2.writeNoException();
                return true;
            case 22:
                mo31614EcrQTnpuWeU();
                parcel2.writeNoException();
                return true;
            case 23:
                List listMo31609hKqkFVOX = mo31609hKqkFVOX();
                parcel2.writeNoException();
                parcel2.writeList(listMo31609hKqkFVOX);
                return true;
            case 24:
                boolean zMo31620LdHgwGPDjtfZsNJM = mo31620LdHgwGPDjtfZsNJM();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31620LdHgwGPDjtfZsNJM ? 1 : 0);
                return true;
            case 25:
                com.google.android.gms.ads.internal.client.zzdg zzdgVarM26701hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdf.m26701hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31616kFVOXoBRSAaY(zzdgVarM26701hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 26:
                com.google.android.gms.ads.internal.client.zzdc zzdcVarM26698hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdb.m26698hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31622npuWeUzy(zzdcVarM26698hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 27:
                mo31617Cixm();
                parcel2.writeNoException();
                return true;
            case 28:
                mo31621ixm();
                parcel2.writeNoException();
                return true;
            case 29:
                zzbmb zzbmbVarMo31626jtfZsNJMlC = mo31626jtfZsNJMlC();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmbVarMo31626jtfZsNJMlC);
                return true;
            case 30:
                boolean zMo31611 = mo31611();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31611 ? 1 : 0);
                return true;
            case 31:
                com.google.android.gms.ads.internal.client.zzdx zzdxVarMo31600OXoBRSAa = mo31600OXoBRSAa();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzdxVarMo31600OXoBRSAa);
                return true;
            case 32:
                com.google.android.gms.ads.internal.client.zzdq zzdqVarM26707hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdp.m26707hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31618qkFVOXoBR(zzdqVarM26707hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 33:
                Bundle bundle4 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31607npuWeUzyh(bundle4);
                parcel2.writeNoException();
                return true;
            case 34:
                long jMo31624VOXoBRSAaYb = mo31624VOXoBRSAaYb();
                parcel2.writeNoException();
                parcel2.writeLong(jMo31624VOXoBRSAaYb);
                return true;
            case 35:
                long j = parcel.readLong();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31625Cixm(j);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
