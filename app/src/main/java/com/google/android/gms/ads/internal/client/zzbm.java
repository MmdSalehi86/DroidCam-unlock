package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbm extends zzbef implements zzbn {
    public zzbm() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            zzm zzmVar = (zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzm.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26586puWeUzyh(zzmVar);
            parcel2.writeNoException();
        } else if (i == 2) {
            String strMo26588RSAaYb = mo26588RSAaYb();
            parcel2.writeNoException();
            parcel2.writeString(strMo26588RSAaYb);
        } else if (i == 3) {
            boolean zMo26590oBRSAaY = mo26590oBRSAaY();
            parcel2.writeNoException();
            ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
            parcel2.writeInt(zMo26590oBRSAaY ? 1 : 0);
        } else if (i == 4) {
            String strMo26589jtfZsNJMlC = mo26589jtfZsNJMlC();
            parcel2.writeNoException();
            parcel2.writeString(strMo26589jtfZsNJMlC);
        } else {
            if (i != 5) {
                return false;
            }
            zzm zzmVar2 = (zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzm.CREATOR);
            int i3 = parcel.readInt();
            zzbeg.m30909puWeUzyhK(parcel);
            mo26587xm(zzmVar2, i3);
            parcel2.writeNoException();
        }
        return true;
    }
}
