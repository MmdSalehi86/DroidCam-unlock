package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbx> CREATOR = new zzby();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f47594VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f47595RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f47596EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f47597hKqkFVOX;

    public zzbx(int i, int i2, int i3, int i4) {
        Preconditions.m28492OXoBRSAaYbL(i >= 0 && i <= 23, "Start hour must be in range [0, 23].");
        Preconditions.m28492OXoBRSAaYbL(i2 >= 0 && i2 <= 59, "Start minute must be in range [0, 59].");
        Preconditions.m28492OXoBRSAaYbL(i3 >= 0 && i3 <= 23, "End hour must be in range [0, 23].");
        Preconditions.m28492OXoBRSAaYbL(i4 >= 0 && i4 <= 59, "End minute must be in range [0, 59].");
        Preconditions.m28492OXoBRSAaYbL(((i + i2) + i3) + i4 > 0, "Parameters can't be all 0.");
        this.f47597hKqkFVOX = i;
        this.f47596EcrQTnpuWeUz = i2;
        this.f47594VOXoBRSAa = i3;
        this.f47595RSAaY = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbx)) {
            return false;
        }
        zzbx zzbxVar = (zzbx) obj;
        return this.f47597hKqkFVOX == zzbxVar.f47597hKqkFVOX && this.f47596EcrQTnpuWeUz == zzbxVar.f47596EcrQTnpuWeUz && this.f47594VOXoBRSAa == zzbxVar.f47594VOXoBRSAa && this.f47595RSAaY == zzbxVar.f47595RSAaY;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f47597hKqkFVOX), Integer.valueOf(this.f47596EcrQTnpuWeUz), Integer.valueOf(this.f47594VOXoBRSAa), Integer.valueOf(this.f47595RSAaY));
    }

    public final String toString() {
        int i = this.f47597hKqkFVOX;
        int i2 = this.f47596EcrQTnpuWeUz;
        int i3 = this.f47594VOXoBRSAa;
        int i4 = this.f47595RSAaY;
        StringBuilder sb = new StringBuilder(117);
        sb.append("UserPreferredSleepWindow [startHour=");
        sb.append(i);
        sb.append(", startMinute=");
        sb.append(i2);
        sb.append(", endHour=");
        sb.append(i3);
        sb.append(", endMinute=");
        sb.append(i4);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Preconditions.m28484qkFVOXoB(parcel);
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47597hKqkFVOX);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f47596EcrQTnpuWeUz);
        SafeParcelWriter.m28555DjtfZs(parcel, 3, this.f47594VOXoBRSAa);
        SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f47595RSAaY);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
