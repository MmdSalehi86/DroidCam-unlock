package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzec extends zzbef implements zzed {
    public zzec() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            mo26734ixm();
        } else if (i == 2) {
            mo26733RSAaYb();
        } else if (i == 3) {
            mo26736oBRSAaY();
        } else if (i == 4) {
            mo26735jtfZsNJMlC();
        } else {
            if (i != 5) {
                return false;
            }
            boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26737YbLdHgwGPDjtfZsNJ(zM30910zyhKqkFVOX);
        }
        parcel2.writeNoException();
        return true;
    }
}
