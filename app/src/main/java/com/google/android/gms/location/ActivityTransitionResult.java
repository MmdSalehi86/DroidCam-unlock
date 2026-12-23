package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new zzp();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Bundle f47476EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f47477hKqkFVOX;

    public ActivityTransitionResult(List list) {
        this.f47476EcrQTnpuWeUz = null;
        Preconditions.m28489zyhKq(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i = 1; i < list.size(); i++) {
                Preconditions.m28487zyhKqkFVOX(((ActivityTransitionEvent) list.get(i)).m44591AaYbLdH() >= ((ActivityTransitionEvent) list.get(i + (-1))).m44591AaYbLdH());
            }
        }
        this.f47477hKqkFVOX = Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f47477hKqkFVOX.equals(((ActivityTransitionResult) obj).f47477hKqkFVOX);
    }

    public int hashCode() {
        return this.f47477hKqkFVOX.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.m28484qkFVOXoB(parcel);
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28582hKqkFVOX(parcel, 1, m44593x30d4d93a(), false);
        SafeParcelWriter.m28581oBRSAaY(parcel, 2, this.f47476EcrQTnpuWeUz, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public List m44593x30d4d93a() {
        return this.f47477hKqkFVOX;
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.f47476EcrQTnpuWeUz = bundle;
    }
}
