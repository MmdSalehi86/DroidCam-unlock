package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaz extends com.google.android.gms.internal.location.zzb implements zzba {
    public zzaz() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static zzba m44632AaYbLdH(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof zzba ? (zzba) iInterfaceQueryLocalInterface : new zzay(iBinder);
    }

    @Override // com.google.android.gms.internal.location.zzb
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo42156Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            mo42182EcrQTnpuWeU((LocationResult) com.google.android.gms.internal.location.zzc.m42248EcrQTnpuWeUzy(parcel, LocationResult.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            mo42181QTnpuWeUz((LocationAvailability) com.google.android.gms.internal.location.zzc.m42248EcrQTnpuWeUzy(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
