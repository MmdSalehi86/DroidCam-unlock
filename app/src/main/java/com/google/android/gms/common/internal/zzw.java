package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzw extends com.google.android.gms.internal.common.zzb implements zzx {
    public zzw() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static zzx m28659AaYbLdH(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof zzx ? (zzx) iInterfaceQueryLocalInterface : new zzv(iBinder);
    }

    @Override // com.google.android.gms.internal.common.zzb
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo28466Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            IObjectWrapper iObjectWrapperMo28658qkFVOXoBRSAaY = mo28658qkFVOXoBRSAaY();
            parcel2.writeNoException();
            com.google.android.gms.internal.common.zzc.m41466oBRSAaY(parcel2, iObjectWrapperMo28658qkFVOXoBRSAaY);
        } else {
            if (i != 2) {
                return false;
            }
            int iMo28657ixm = mo28657ixm();
            parcel2.writeNoException();
            parcel2.writeInt(iMo28657ixm);
        }
        return true;
    }
}
