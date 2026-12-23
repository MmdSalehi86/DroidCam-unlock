package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbzt> CREATOR = new zzbzu();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f31137EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final View f31138hKqkFVOX;

    public zzbzt(IBinder iBinder, IBinder iBinder2) {
        this.f31138hKqkFVOX = (View) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder));
        this.f31137EcrQTnpuWeUz = (Map) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        View view = this.f31138hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 1, ObjectWrapper.m28858xa7fb02d5(view).asBinder(), false);
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 2, ObjectWrapper.m28858xa7fb02d5(this.f31137EcrQTnpuWeUz).asBinder(), false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
