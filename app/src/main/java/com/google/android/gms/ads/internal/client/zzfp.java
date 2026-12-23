package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfp> CREATOR = new zzfq();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzm f24130VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f24131RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f24132EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f24133LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f24134hKqkFVOX;

    public zzfp(String str, int i, zzm zzmVar, int i2, boolean z) {
        this.f24134hKqkFVOX = str;
        this.f24132EcrQTnpuWeUz = i;
        this.f24130VOXoBRSAa = zzmVar;
        this.f24131RSAaY = i2;
        this.f24133LdHgwGPDjtfZsNJM = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfp) {
            zzfp zzfpVar = (zzfp) obj;
            if (this.f24134hKqkFVOX.equals(zzfpVar.f24134hKqkFVOX) && this.f24132EcrQTnpuWeUz == zzfpVar.f24132EcrQTnpuWeUz && this.f24130VOXoBRSAa.m26874x30d4d93a(zzfpVar.f24130VOXoBRSAa)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f24134hKqkFVOX, Integer.valueOf(this.f24132EcrQTnpuWeUz), this.f24130VOXoBRSAa);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f24134hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 1, str, false);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f24132EcrQTnpuWeUz);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 3, this.f24130VOXoBRSAa, i, false);
        SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f24131RSAaY);
        SafeParcelWriter.m28568ixm(parcel, 5, this.f24133LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final zzfp m26869x30d4d93a(int i) {
        if (i <= 0) {
            i = this.f24131RSAaY;
        }
        zzm zzmVar = this.f24130VOXoBRSAa;
        int i2 = this.f24132EcrQTnpuWeUz;
        return new zzfp(this.f24134hKqkFVOX, i2, zzmVar, i, this.f24133LdHgwGPDjtfZsNJM);
    }
}
