package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new zak();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final FastJsonResponse.Field f25993VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f25994EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25995hKqkFVOX;

    public zam(int i, String str, FastJsonResponse.Field field) {
        this.f25995hKqkFVOX = i;
        this.f25994EcrQTnpuWeUz = str;
        this.f25993VOXoBRSAa = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f25995hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        SafeParcelWriter.m28562lCixm(parcel, 2, this.f25994EcrQTnpuWeUz, false);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 3, this.f25993VOXoBRSAa, i, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    public zam(String str, FastJsonResponse.Field field) {
        this.f25995hKqkFVOX = 1;
        this.f25994EcrQTnpuWeUz = str;
        this.f25993VOXoBRSAa = field;
    }
}
