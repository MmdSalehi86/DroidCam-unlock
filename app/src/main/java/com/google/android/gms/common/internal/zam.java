package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zam extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final IObjectWrapper m28612ZsNJMlCi(IObjectWrapper iObjectWrapper, zax zaxVar) {
        Parcel parcelM41421Cixm = m41421Cixm();
        com.google.android.gms.internal.base.zac.m41423RSAaYb(parcelM41421Cixm, iObjectWrapper);
        com.google.android.gms.internal.base.zac.m41424ixm(parcelM41421Cixm, zaxVar);
        Parcel parcelM41419AaYbLdH = m41419AaYbLdH(2, parcelM41421Cixm);
        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcelM41419AaYbLdH.readStrongBinder());
        parcelM41419AaYbLdH.recycle();
        return iObjectWrapperM28857AaYbLdH;
    }
}
