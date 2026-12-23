package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new zac();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Comparator f25902LdHgwGPDjtfZsNJM = new Comparator() { // from class: com.google.android.gms.common.moduleinstall.internal.zab
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.m27828AaYbLdH().equals(feature2.m27828AaYbLdH()) ? feature.m27828AaYbLdH().compareTo(feature2.m27828AaYbLdH()) : (feature.m27829oBRSAaYb() > feature2.m27829oBRSAaYb() ? 1 : (feature.m27829oBRSAaYb() == feature2.m27829oBRSAaYb() ? 0 : -1));
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f25903VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f25904RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f25905EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f25906hKqkFVOX;

    public ApiFeatureRequest(List list, boolean z, String str, String str2) {
        Preconditions.m28484qkFVOXoB(list);
        this.f25906hKqkFVOX = list;
        this.f25905EcrQTnpuWeUz = z;
        this.f25903VOXoBRSAa = str;
        this.f25904RSAaY = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f25905EcrQTnpuWeUz == apiFeatureRequest.f25905EcrQTnpuWeUz && Objects.m28473zyhKqkFVOX(this.f25906hKqkFVOX, apiFeatureRequest.f25906hKqkFVOX) && Objects.m28473zyhKqkFVOX(this.f25903VOXoBRSAa, apiFeatureRequest.f25903VOXoBRSAa) && Objects.m28473zyhKqkFVOX(this.f25904RSAaY, apiFeatureRequest.f25904RSAaY);
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Boolean.valueOf(this.f25905EcrQTnpuWeUz), this.f25906hKqkFVOX, this.f25903VOXoBRSAa, this.f25904RSAaY);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28582hKqkFVOX(parcel, 1, m28669x30d4d93a(), false);
        SafeParcelWriter.m28568ixm(parcel, 2, this.f25905EcrQTnpuWeUz);
        SafeParcelWriter.m28562lCixm(parcel, 3, this.f25903VOXoBRSAa, false);
        SafeParcelWriter.m28562lCixm(parcel, 4, this.f25904RSAaY, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public List m28669x30d4d93a() {
        return this.f25906hKqkFVOX;
    }
}
