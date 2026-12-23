package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzc extends zzbee implements zzbze {
    public zzbzc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbze
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final IBinder mo32014YbLdHgwGPDjtfZsN(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        parcelM30903AaYbLdH.recycle();
        return strongBinder;
    }
}
