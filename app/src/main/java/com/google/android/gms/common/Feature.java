package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new zzb();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f25132VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f25133RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f25134EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f25135hKqkFVOX;

    public Feature(String str, int i, long j, boolean z) {
        this.f25135hKqkFVOX = str;
        this.f25134EcrQTnpuWeUz = i;
        this.f25132VOXoBRSAa = j;
        this.f25133RSAaY = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (Objects.m28473zyhKqkFVOX(m27828AaYbLdH(), feature.m27828AaYbLdH()) && m27829oBRSAaYb() == feature.m27829oBRSAaYb() && m27827x30d4d93a() == feature.m27827x30d4d93a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(m27828AaYbLdH(), Long.valueOf(m27829oBRSAaYb()), Boolean.valueOf(m27827x30d4d93a()));
    }

    public final String toString() {
        Objects.ToStringHelper toStringHelperM28472ixm = Objects.m28472ixm(this);
        toStringHelperM28472ixm.m28474zyhKqkFVOX("name", m27828AaYbLdH());
        toStringHelperM28472ixm.m28474zyhKqkFVOX("version", Long.valueOf(m27829oBRSAaYb()));
        toStringHelperM28472ixm.m28474zyhKqkFVOX("is_fully_rolled_out", Boolean.valueOf(m27827x30d4d93a()));
        return toStringHelperM28472ixm.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 1, m27828AaYbLdH(), false);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f25134EcrQTnpuWeUz);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 3, m27829oBRSAaYb());
        SafeParcelWriter.m28568ixm(parcel, 4, m27827x30d4d93a());
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean m27827x30d4d93a() {
        return this.f25133RSAaY;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public String m27828AaYbLdH() {
        return this.f25135hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public long m27829oBRSAaYb() {
        long j = this.f25132VOXoBRSAa;
        return j == -1 ? this.f25134EcrQTnpuWeUz : j;
    }

    public Feature(String str, long j) {
        this(str, -1, j, false);
    }

    public Feature(String str, long j, boolean z) {
        this(str, -1, j, z);
    }
}
