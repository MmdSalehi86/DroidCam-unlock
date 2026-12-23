package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcen extends zzbee implements zzcep {
    public zzcen(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzcep
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final zzcem mo32230EcrQTnpuWeUzy(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i) {
        zzcem zzcekVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzcekVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            zzcekVar = iInterfaceQueryLocalInterface instanceof zzcem ? (zzcem) iInterfaceQueryLocalInterface : new zzcek(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzcekVar;
    }
}
