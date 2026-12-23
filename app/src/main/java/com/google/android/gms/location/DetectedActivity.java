package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f47479EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47480hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final Comparator f47478VOXoBRSAa = new zzq();
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new zzr();

    public DetectedActivity(int i, int i2) {
        this.f47480hKqkFVOX = i;
        this.f47479EcrQTnpuWeUz = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f47480hKqkFVOX == detectedActivity.f47480hKqkFVOX && this.f47479EcrQTnpuWeUz == detectedActivity.f47479EcrQTnpuWeUz) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f47480hKqkFVOX), Integer.valueOf(this.f47479EcrQTnpuWeUz));
    }

    public String toString() {
        String string;
        int iM44595AaYbLdH = m44595AaYbLdH();
        if (iM44595AaYbLdH == 0) {
            string = "IN_VEHICLE";
        } else if (iM44595AaYbLdH == 1) {
            string = "ON_BICYCLE";
        } else if (iM44595AaYbLdH == 2) {
            string = "ON_FOOT";
        } else if (iM44595AaYbLdH == 3) {
            string = "STILL";
        } else if (iM44595AaYbLdH == 4) {
            string = "UNKNOWN";
        } else if (iM44595AaYbLdH == 5) {
            string = "TILTING";
        } else if (iM44595AaYbLdH == 7) {
            string = "WALKING";
        } else if (iM44595AaYbLdH == 8) {
            string = "RUNNING";
        } else if (iM44595AaYbLdH != 16) {
            string = iM44595AaYbLdH != 17 ? Integer.toString(iM44595AaYbLdH) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        int i = this.f47479EcrQTnpuWeUz;
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(string);
        sb.append(", confidence=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.m28484qkFVOXoB(parcel);
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47480hKqkFVOX);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f47479EcrQTnpuWeUz);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int m44594x30d4d93a() {
        return this.f47479EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int m44595AaYbLdH() {
        int i = this.f47480hKqkFVOX;
        if (i > 22 || i < 0) {
            return 4;
        }
        return i;
    }
}
