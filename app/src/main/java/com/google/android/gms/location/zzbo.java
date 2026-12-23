package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbo> CREATOR = new zzbp();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f47585VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final long f47586RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f47587EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f47588hKqkFVOX;

    public zzbo(int i, int i2, long j, long j2) {
        this.f47588hKqkFVOX = i;
        this.f47587EcrQTnpuWeUz = i2;
        this.f47585VOXoBRSAa = j;
        this.f47586RSAaY = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbo) {
            zzbo zzboVar = (zzbo) obj;
            if (this.f47588hKqkFVOX == zzboVar.f47588hKqkFVOX && this.f47587EcrQTnpuWeUz == zzboVar.f47587EcrQTnpuWeUz && this.f47585VOXoBRSAa == zzboVar.f47585VOXoBRSAa && this.f47586RSAaY == zzboVar.f47586RSAaY) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f47587EcrQTnpuWeUz), Integer.valueOf(this.f47588hKqkFVOX), Long.valueOf(this.f47586RSAaY), Long.valueOf(this.f47585VOXoBRSAa));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f47588hKqkFVOX + " Cell status: " + this.f47587EcrQTnpuWeUz + " elapsed time NS: " + this.f47586RSAaY + " system time ms: " + this.f47585VOXoBRSAa;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47588hKqkFVOX);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f47587EcrQTnpuWeUz);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 3, this.f47585VOXoBRSAa);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 4, this.f47586RSAaY);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
