package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbmu extends zzbef implements zzbmv {
    public zzbmu() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbmv m31562hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzbmv ? (zzbmv) iInterfaceQueryLocalInterface : new zzbmt(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                String string = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                String strMo31567sNJMlCixm = mo31567sNJMlCixm(string);
                parcel2.writeNoException();
                parcel2.writeString(strMo31567sNJMlCixm);
                return true;
            case 2:
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbme zzbmeVarMo31569ixm = mo31569ixm(string2);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmeVarMo31569ixm);
                return true;
            case 3:
                List<String> listMo31573oBRSAaY = mo31573oBRSAaY();
                parcel2.writeNoException();
                parcel2.writeStringList(listMo31573oBRSAaY);
                return true;
            case 4:
                String strMo31561jtfZsNJMlC = mo31561jtfZsNJMlC();
                parcel2.writeNoException();
                parcel2.writeString(strMo31561jtfZsNJMlC);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31570YbLdHgwG(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                mo31571puWeUzyhK();
                parcel2.writeNoException();
                return true;
            case 7:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31563fZsNJMl = mo31563fZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31563fZsNJMl);
                return true;
            case 8:
                mo31565lCixm();
                parcel2.writeNoException();
                return true;
            case 9:
                IObjectWrapper iObjectWrapperMo31559qkFVOXoB = mo31559qkFVOXoB();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31559qkFVOXoB);
                return true;
            case 10:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo31558SAaYbLdH = mo31558SAaYbLdH(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                parcel2.writeInt(zMo31558SAaYbLdH ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 12:
                boolean zMo31564EcrQTnpuWeU = mo31564EcrQTnpuWeU();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31564EcrQTnpuWeU ? 1 : 0);
                return true;
            case 13:
                boolean zMo31572OXoBRSAaYbL = mo31572OXoBRSAaYbL();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31572OXoBRSAaYbL ? 1 : 0);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31574hKqkFV(iObjectWrapperM28857AaYbLdH2);
                parcel2.writeNoException();
                return true;
            case 15:
                mo31566lCixm();
                parcel2.writeNoException();
                return true;
            case 16:
                zzbmb zzbmbVarMo31568RSAaYbLdHgwGP = mo31568RSAaYbLdHgwGP();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmbVarMo31568RSAaYbLdHgwGP);
                return true;
            case 17:
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo31560sNJMlC = mo31560sNJMlC(iObjectWrapperM28857AaYbLdH3);
                parcel2.writeNoException();
                parcel2.writeInt(zMo31560sNJMlC ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
