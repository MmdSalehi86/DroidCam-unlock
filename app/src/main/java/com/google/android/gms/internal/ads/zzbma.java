package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbma extends zzbef implements zzbmb {
    public zzbma() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbnj zzbnjVar;
        switch (i) {
            case 2:
                float fMo31515ixm = mo31515ixm();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31515ixm);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzf(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                return true;
            case 4:
                IObjectWrapper iObjectWrapperMo31510oBRSAaY = mo31510oBRSAaY();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31510oBRSAaY);
                return true;
            case 5:
                float fMo31518jtfZsNJMlC = mo31518jtfZsNJMlC();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31518jtfZsNJMlC);
                return true;
            case 6:
                float fMo31517YbLdHgwGPDjtfZsN = mo31517YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo31517YbLdHgwGPDjtfZsN);
                return true;
            case 7:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31516puWeUzyhK = mo31516puWeUzyhK();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31516puWeUzyhK);
                return true;
            case 8:
                boolean zMo31508fZsNJMl = mo31508fZsNJMl();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31508fZsNJMl ? 1 : 0);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbnjVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    zzbnjVar = iInterfaceQueryLocalInterface instanceof zzbnj ? (zzbnj) iInterfaceQueryLocalInterface : new zzbnj(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31519oBRSAaYbLdHgwGPDj(zzbnjVar);
                parcel2.writeNoException();
                return true;
            case 10:
                boolean zMo31509lCixm = mo31509lCixm();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31509lCixm ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
