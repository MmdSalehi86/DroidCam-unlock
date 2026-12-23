package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DataBufferSafeParcelable<T extends SafeParcelable> extends AbstractDataBuffer<T> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String[] f25616VOXoBRSAa = {"data"};

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Parcelable.Creator f25617EcrQTnpuWeUz;

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SafeParcelable get(int i) {
        DataHolder dataHolder = (DataHolder) Preconditions.m28484qkFVOXoB(this.f25603hKqkFVOX);
        byte[] bArrM28337x30d4d93a = dataHolder.m28337x30d4d93a("data", i, dataHolder.m28341qkFVOXoB(i));
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrM28337x30d4d93a, 0, bArrM28337x30d4d93a.length);
        parcelObtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) this.f25617EcrQTnpuWeUz.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return safeParcelable;
    }
}
