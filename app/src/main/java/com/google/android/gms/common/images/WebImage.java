package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new zah();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f25649VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f25650RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Uri f25651EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25652hKqkFVOX;

    public WebImage(int i, Uri uri, int i2, int i3) {
        this.f25652hKqkFVOX = i;
        this.f25651EcrQTnpuWeUz = uri;
        this.f25649VOXoBRSAa = i2;
        this.f25650RSAaY = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (Objects.m28473zyhKqkFVOX(this.f25651EcrQTnpuWeUz, webImage.f25651EcrQTnpuWeUz) && this.f25649VOXoBRSAa == webImage.f25649VOXoBRSAa && this.f25650RSAaY == webImage.f25650RSAaY) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f25651EcrQTnpuWeUz, Integer.valueOf(this.f25649VOXoBRSAa), Integer.valueOf(this.f25650RSAaY));
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f25649VOXoBRSAa), Integer.valueOf(this.f25650RSAaY), this.f25651EcrQTnpuWeUz.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f25652hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 2, m28364AaYbLdH(), i, false);
        SafeParcelWriter.m28555DjtfZs(parcel, 3, m28365oBRSAaYb());
        SafeParcelWriter.m28555DjtfZs(parcel, 4, m28363x30d4d93a());
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int m28363x30d4d93a() {
        return this.f25650RSAaY;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public Uri m28364AaYbLdH() {
        return this.f25651EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int m28365oBRSAaYb() {
        return this.f25649VOXoBRSAa;
    }
}
