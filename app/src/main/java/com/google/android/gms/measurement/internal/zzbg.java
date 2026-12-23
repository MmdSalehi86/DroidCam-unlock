package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbg> CREATOR = new zzbh();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f47757VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final long f47758RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbe f47759EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f47760hKqkFVOX;

    public zzbg(zzbg zzbgVar, long j) {
        Preconditions.m28484qkFVOXoB(zzbgVar);
        this.f47760hKqkFVOX = zzbgVar.f47760hKqkFVOX;
        this.f47759EcrQTnpuWeUz = zzbgVar.f47759EcrQTnpuWeUz;
        this.f47757VOXoBRSAa = zzbgVar.f47757VOXoBRSAa;
        this.f47758RSAaY = j;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f47759EcrQTnpuWeUz);
        String str = this.f47757VOXoBRSAa;
        int length = String.valueOf(str).length();
        String str2 = this.f47760hKqkFVOX;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzbh.m44822zyhKqkFVOX(this, parcel, i);
    }

    public zzbg(String str, zzbe zzbeVar, String str2, long j) {
        this.f47760hKqkFVOX = str;
        this.f47759EcrQTnpuWeUz = zzbeVar;
        this.f47757VOXoBRSAa = str2;
        this.f47758RSAaY = j;
    }
}
