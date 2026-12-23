package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcz extends zzbm implements zzda {
    public zzcz() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzbm
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo42316Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) zzbn.m42317EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
            long j = parcel.readLong();
            zzbn.m42321jtfZsNJMlC(parcel);
            mo42358vIEcrQTnpuWeUz(string, string2, bundle, j);
            parcel2.writeNoException();
        } else {
            if (i != 2) {
                return false;
            }
            int iMo42357RSAaYb = mo42357RSAaYb();
            parcel2.writeNoException();
            parcel2.writeInt(iMo42357RSAaYb);
        }
        return true;
    }
}
