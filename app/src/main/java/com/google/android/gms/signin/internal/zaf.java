package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m45677Cixm(IAccountAccessor iAccountAccessor, int i, boolean z) {
        Parcel parcelM41421Cixm = m41421Cixm();
        com.google.android.gms.internal.base.zac.m41423RSAaYb(parcelM41421Cixm, iAccountAccessor);
        parcelM41421Cixm.writeInt(i);
        parcelM41421Cixm.writeInt(z ? 1 : 0);
        m41420DjtfZsNJ(9, parcelM41421Cixm);
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final void m45678XoB(zai zaiVar, zae zaeVar) {
        Parcel parcelM41421Cixm = m41421Cixm();
        com.google.android.gms.internal.base.zac.m41424ixm(parcelM41421Cixm, zaiVar);
        com.google.android.gms.internal.base.zac.m41423RSAaYb(parcelM41421Cixm, zaeVar);
        m41420DjtfZsNJ(12, parcelM41421Cixm);
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m45679ZsNJMlCi(int i) {
        Parcel parcelM41421Cixm = m41421Cixm();
        parcelM41421Cixm.writeInt(i);
        m41420DjtfZsNJ(7, parcelM41421Cixm);
    }
}
