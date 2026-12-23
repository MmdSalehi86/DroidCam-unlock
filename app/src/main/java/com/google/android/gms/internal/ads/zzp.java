package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp implements Parcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzo();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f44282VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f44283RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final UUID f44284EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final byte[] f44285LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f44286hKqkFVOX;

    public zzp(Parcel parcel) {
        this.f44284EcrQTnpuWeUz = new UUID(parcel.readLong(), parcel.readLong());
        this.f44282VOXoBRSAa = parcel.readString();
        String string = parcel.readString();
        String str = zzfl.f39469zyhKqkFVOX;
        this.f44283RSAaY = string;
        this.f44285LdHgwGPDjtfZsNJM = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzp)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        zzp zzpVar = (zzp) obj;
        return Objects.equals(this.f44282VOXoBRSAa, zzpVar.f44282VOXoBRSAa) && Objects.equals(this.f44283RSAaY, zzpVar.f44283RSAaY) && Objects.equals(this.f44284EcrQTnpuWeUz, zzpVar.f44284EcrQTnpuWeUz) && Arrays.equals(this.f44285LdHgwGPDjtfZsNJM, zzpVar.f44285LdHgwGPDjtfZsNJM);
    }

    public final int hashCode() {
        int i = this.f44286hKqkFVOX;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f44284EcrQTnpuWeUz.hashCode() * 31;
        String str = this.f44282VOXoBRSAa;
        int iHashCode2 = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f44283RSAaY.hashCode()) * 31) + Arrays.hashCode(this.f44285LdHgwGPDjtfZsNJM);
        this.f44286hKqkFVOX = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.f44284EcrQTnpuWeUz;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f44282VOXoBRSAa);
        parcel.writeString(this.f44283RSAaY);
        parcel.writeByteArray(this.f44285LdHgwGPDjtfZsNJM);
    }

    public zzp(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f44284EcrQTnpuWeUz = uuid;
        this.f44282VOXoBRSAa = null;
        this.f44283RSAaY = zzas.m30067puWeUzyhK(str2);
        this.f44285LdHgwGPDjtfZsNJM = bArr;
    }
}
