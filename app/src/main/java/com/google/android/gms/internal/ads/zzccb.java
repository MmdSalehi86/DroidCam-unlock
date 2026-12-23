package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzccb> CREATOR = new zzccc();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f31322EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f31323hKqkFVOX;

    public zzccb(String str, int i) {
        this.f31323hKqkFVOX = str;
        this.f31322EcrQTnpuWeUz = i;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static zzccb m32129x30d4d93a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzccb(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzccb)) {
            return false;
        }
        zzccb zzccbVar = (zzccb) obj;
        return Objects.m28473zyhKqkFVOX(this.f31323hKqkFVOX, zzccbVar.f31323hKqkFVOX) && Objects.m28473zyhKqkFVOX(Integer.valueOf(this.f31322EcrQTnpuWeUz), Integer.valueOf(zzccbVar.f31322EcrQTnpuWeUz));
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f31323hKqkFVOX, Integer.valueOf(this.f31322EcrQTnpuWeUz));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f31323hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 2, str, false);
        SafeParcelWriter.m28555DjtfZs(parcel, 3, this.f31322EcrQTnpuWeUz);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
