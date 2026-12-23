package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new zzbv();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f47540VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f47541RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f47542EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f47543LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f47544hKqkFVOX;

    public SleepSegmentEvent(long j, long j2, int i, int i2, int i3) {
        Preconditions.m28476EcrQTnpuWeUzy(j <= j2, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f47544hKqkFVOX = j;
        this.f47542EcrQTnpuWeUz = j2;
        this.f47540VOXoBRSAa = i;
        this.f47541RSAaY = i2;
        this.f47543LdHgwGPDjtfZsNJM = i3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f47544hKqkFVOX == sleepSegmentEvent.m44623AaYbLdH() && this.f47542EcrQTnpuWeUz == sleepSegmentEvent.m44622x30d4d93a() && this.f47540VOXoBRSAa == sleepSegmentEvent.m44624oBRSAaYb() && this.f47541RSAaY == sleepSegmentEvent.f47541RSAaY && this.f47543LdHgwGPDjtfZsNJM == sleepSegmentEvent.f47543LdHgwGPDjtfZsNJM) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Long.valueOf(this.f47544hKqkFVOX), Long.valueOf(this.f47542EcrQTnpuWeUz), Integer.valueOf(this.f47540VOXoBRSAa));
    }

    public String toString() {
        long j = this.f47544hKqkFVOX;
        long j2 = this.f47542EcrQTnpuWeUz;
        int i = this.f47540VOXoBRSAa;
        StringBuilder sb = new StringBuilder(84);
        sb.append("startMillis=");
        sb.append(j);
        sb.append(", endMillis=");
        sb.append(j2);
        sb.append(", status=");
        sb.append(i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.m28484qkFVOXoB(parcel);
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 1, m44623AaYbLdH());
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 2, m44622x30d4d93a());
        SafeParcelWriter.m28555DjtfZs(parcel, 3, m44624oBRSAaYb());
        SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f47541RSAaY);
        SafeParcelWriter.m28555DjtfZs(parcel, 5, this.f47543LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public long m44622x30d4d93a() {
        return this.f47542EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public long m44623AaYbLdH() {
        return this.f47544hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int m44624oBRSAaYb() {
        return this.f47540VOXoBRSAa;
    }
}
