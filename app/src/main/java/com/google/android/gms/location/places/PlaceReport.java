package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new zza();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f47547VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f47548RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f47549EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f47550hKqkFVOX;

    public PlaceReport(int i, String str, String str2, String str3) {
        this.f47550hKqkFVOX = i;
        this.f47549EcrQTnpuWeUz = str;
        this.f47547VOXoBRSAa = str2;
        this.f47548RSAaY = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return Objects.m28473zyhKqkFVOX(this.f47549EcrQTnpuWeUz, placeReport.f47549EcrQTnpuWeUz) && Objects.m28473zyhKqkFVOX(this.f47547VOXoBRSAa, placeReport.f47547VOXoBRSAa) && Objects.m28473zyhKqkFVOX(this.f47548RSAaY, placeReport.f47548RSAaY);
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f47549EcrQTnpuWeUz, this.f47547VOXoBRSAa, this.f47548RSAaY);
    }

    public String toString() {
        Objects.ToStringHelper toStringHelperM28472ixm = Objects.m28472ixm(this);
        toStringHelperM28472ixm.m28474zyhKqkFVOX("placeId", this.f47549EcrQTnpuWeUz);
        toStringHelperM28472ixm.m28474zyhKqkFVOX("tag", this.f47547VOXoBRSAa);
        if (!AppLovinMediationProvider.UNKNOWN.equals(this.f47548RSAaY)) {
            toStringHelperM28472ixm.m28474zyhKqkFVOX("source", this.f47548RSAaY);
        }
        return toStringHelperM28472ixm.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47550hKqkFVOX);
        SafeParcelWriter.m28562lCixm(parcel, 2, m44626x30d4d93a(), false);
        SafeParcelWriter.m28562lCixm(parcel, 3, m44627AaYbLdH(), false);
        SafeParcelWriter.m28562lCixm(parcel, 4, this.f47548RSAaY, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public String m44626x30d4d93a() {
        return this.f47549EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public String m44627AaYbLdH() {
        return this.f47547VOXoBRSAa;
    }
}
