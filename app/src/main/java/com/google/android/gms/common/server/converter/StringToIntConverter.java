package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new zad();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final SparseArray f25944VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final HashMap f25945EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25946hKqkFVOX;

    public StringToIntConverter() {
        this.f25946hKqkFVOX = 1;
        this.f25945EcrQTnpuWeUz = new HashMap();
        this.f25944VOXoBRSAa = new SparseArray();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f25946hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f25945EcrQTnpuWeUz.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.f25945EcrQTnpuWeUz.get(str)).intValue()));
        }
        SafeParcelWriter.m28582hKqkFVOX(parcel, 2, arrayList, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public StringToIntConverter m28680x30d4d93a(String str, int i) {
        this.f25945EcrQTnpuWeUz.put(str, Integer.valueOf(i));
        this.f25944VOXoBRSAa.put(i, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo28681ixm(Object obj) {
        String str = (String) this.f25944VOXoBRSAa.get(((Integer) obj).intValue());
        return (str == null && this.f25945EcrQTnpuWeUz.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public StringToIntConverter(int i, ArrayList arrayList) {
        this.f25946hKqkFVOX = i;
        this.f25945EcrQTnpuWeUz = new HashMap();
        this.f25944VOXoBRSAa = new SparseArray();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zac zacVar = (zac) arrayList.get(i2);
            m28680x30d4d93a(zacVar.f25950EcrQTnpuWeUz, zacVar.f25949VOXoBRSAa);
        }
    }
}
