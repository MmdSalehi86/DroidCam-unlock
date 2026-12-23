package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new zzt();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float f47610VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f47611RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f47612EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f47613LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f47614hKqkFVOX;

    public zzs() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.f47614hKqkFVOX == zzsVar.f47614hKqkFVOX && this.f47612EcrQTnpuWeUz == zzsVar.f47612EcrQTnpuWeUz && Float.compare(this.f47610VOXoBRSAa, zzsVar.f47610VOXoBRSAa) == 0 && this.f47611RSAaY == zzsVar.f47611RSAaY && this.f47613LdHgwGPDjtfZsNJM == zzsVar.f47613LdHgwGPDjtfZsNJM;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Boolean.valueOf(this.f47614hKqkFVOX), Long.valueOf(this.f47612EcrQTnpuWeUz), Float.valueOf(this.f47610VOXoBRSAa), Long.valueOf(this.f47611RSAaY), Integer.valueOf(this.f47613LdHgwGPDjtfZsNJM));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f47614hKqkFVOX);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f47612EcrQTnpuWeUz);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f47610VOXoBRSAa);
        long j = this.f47611RSAaY;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j - jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f47613LdHgwGPDjtfZsNJM != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f47613LdHgwGPDjtfZsNJM);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28568ixm(parcel, 1, this.f47614hKqkFVOX);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 2, this.f47612EcrQTnpuWeUz);
        SafeParcelWriter.m28559lCixm(parcel, 3, this.f47610VOXoBRSAa);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 4, this.f47611RSAaY);
        SafeParcelWriter.m28555DjtfZs(parcel, 5, this.f47613LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    public zzs(boolean z, long j, float f, long j2, int i) {
        this.f47614hKqkFVOX = z;
        this.f47612EcrQTnpuWeUz = j;
        this.f47610VOXoBRSAa = f;
        this.f47611RSAaY = j2;
        this.f47613LdHgwGPDjtfZsNJM = i;
    }
}
