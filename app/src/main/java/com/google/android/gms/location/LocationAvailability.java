package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new zzbe();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f47494VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f47495RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f47496EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzbo[] f47497LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47498hKqkFVOX;

    public LocationAvailability(int i, int i2, int i3, long j, zzbo[] zzboVarArr) {
        this.f47495RSAaY = i;
        this.f47498hKqkFVOX = i2;
        this.f47496EcrQTnpuWeUz = i3;
        this.f47494VOXoBRSAa = j;
        this.f47497LdHgwGPDjtfZsNJM = zzboVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f47498hKqkFVOX == locationAvailability.f47498hKqkFVOX && this.f47496EcrQTnpuWeUz == locationAvailability.f47496EcrQTnpuWeUz && this.f47494VOXoBRSAa == locationAvailability.f47494VOXoBRSAa && this.f47495RSAaY == locationAvailability.f47495RSAaY && Arrays.equals(this.f47497LdHgwGPDjtfZsNJM, locationAvailability.f47497LdHgwGPDjtfZsNJM)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f47495RSAaY), Integer.valueOf(this.f47498hKqkFVOX), Integer.valueOf(this.f47496EcrQTnpuWeUz), Long.valueOf(this.f47494VOXoBRSAa), this.f47497LdHgwGPDjtfZsNJM);
    }

    public String toString() {
        boolean zM44603x30d4d93a = m44603x30d4d93a();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zM44603x30d4d93a);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47498hKqkFVOX);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f47496EcrQTnpuWeUz);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 3, this.f47494VOXoBRSAa);
        SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f47495RSAaY);
        SafeParcelWriter.m28575AaYbLdHgwGPDjtfZ(parcel, 5, this.f47497LdHgwGPDjtfZsNJM, i, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean m44603x30d4d93a() {
        return this.f47495RSAaY < 1000;
    }
}
