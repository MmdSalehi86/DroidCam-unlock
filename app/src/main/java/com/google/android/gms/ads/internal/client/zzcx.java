package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbrv;
import com.google.android.gms.internal.ads.zzbrw;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzbvc;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcx extends zzbef implements zzcy {
    public zzcx() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzdk zzdiVar;
        switch (i) {
            case 1:
                mo26683ixm();
                parcel2.writeNoException();
                return true;
            case 2:
                float f = parcel.readFloat();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26694Cixm(f);
                parcel2.writeNoException();
                return true;
            case 3:
                String string = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26687x30d4d93a(string);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26686hKqkFVOXoB(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 5:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26693XoB(iObjectWrapperM28857AaYbLdH, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                String string3 = parcel.readString();
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26684fZsNJMl(string3, iObjectWrapperM28857AaYbLdH2);
                parcel2.writeNoException();
                return true;
            case 7:
                float fMo26688fZsNJMl = mo26688fZsNJMl();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo26688fZsNJMl);
                return true;
            case 8:
                boolean zMo26689lCixm = mo26689lCixm();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26689lCixm ? 1 : 0);
                return true;
            case 9:
                String strMo26691qkFVOXoB = mo26691qkFVOXoB();
                parcel2.writeNoException();
                parcel2.writeString(strMo26691qkFVOXoB);
                return true;
            case 10:
                String string4 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26695JMlC(string4);
                parcel2.writeNoException();
                return true;
            case 11:
                zzbvc zzbvcVarM31774hKqkFVOXoBRS = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26680x7af84746(zzbvcVarM31774hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 12:
                zzbrw zzbrwVarM31694hKqkFVOXoBRS = zzbrv.m31694hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26678fZsNJMlCixm(zzbrwVarM31694hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 13:
                List listMo26677DjtfZs = mo26677DjtfZs();
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo26677DjtfZs);
                return true;
            case 14:
                zzfr zzfrVar = (zzfr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzfr.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26682m(zzfrVar);
                parcel2.writeNoException();
                return true;
            case 15:
                mo26690RSAaYbLdHgwGP();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzdiVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    zzdiVar = iInterfaceQueryLocalInterface instanceof zzdk ? (zzdk) iInterfaceQueryLocalInterface : new zzdi(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26692ixm(zzdiVar);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean zM30910zyhKqkFVOX2 = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26685yhKqkFVOXoB(zM30910zyhKqkFVOX2);
                parcel2.writeNoException();
                return true;
            case 18:
                String string5 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26679Cixm(string5);
                parcel2.writeNoException();
                return true;
            case 19:
                mo26681zyhKqkFVO();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
