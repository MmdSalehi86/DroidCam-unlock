package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbgi extends zzbef implements zzbgj {
    public zzbgi() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbgq zzbgoVar;
        switch (i) {
            case 2:
                com.google.android.gms.ads.internal.client.zzbu zzbuVarMo31031ixm = mo31031ixm();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo31031ixm);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                }
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzbgoVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    zzbgoVar = iInterfaceQueryLocalInterface instanceof zzbgq ? (zzbgq) iInterfaceQueryLocalInterface : new zzbgo(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31027xbcfa214d(iObjectWrapperM28857AaYbLdH, zzbgoVar);
                parcel2.writeNoException();
                return true;
            case 5:
                com.google.android.gms.ads.internal.client.zzdx zzdxVarMo31026oBRSAaY = mo31026oBRSAaY();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzdxVarMo31026oBRSAaY);
                return true;
            case 6:
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31025hKqkFVOXoB(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 7:
                com.google.android.gms.ads.internal.client.zzdq zzdqVarM26707hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdp.m26707hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31029YbLdHgwGPD(zzdqVarM26707hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 8:
                String strMo31032puWeUzyhK = mo31032puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo31032puWeUzyhK);
                return true;
            case 9:
                long jMo31028fZsNJMl = mo31028fZsNJMl();
                parcel2.writeNoException();
                parcel2.writeLong(jMo31028fZsNJMl);
                return true;
            case 10:
                long j = parcel.readLong();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31030JMlC(j);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
