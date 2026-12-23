package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new zzo();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Comparator f47471LdHgwGPDjtfZsNJM = new zzn();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final List f47472VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public String f47473RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f47474EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f47475hKqkFVOX;

    public ActivityTransitionRequest(List list, String str, List list2, String str2) {
        Preconditions.m28489zyhKq(list, "transitions can't be null");
        Preconditions.m28476EcrQTnpuWeUzy(list.size() > 0, "transitions can't be empty.");
        Preconditions.m28484qkFVOXoB(list);
        TreeSet treeSet = new TreeSet(f47471LdHgwGPDjtfZsNJM);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            Preconditions.m28476EcrQTnpuWeUzy(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f47475hKqkFVOX = Collections.unmodifiableList(list);
        this.f47474EcrQTnpuWeUz = str;
        this.f47472VOXoBRSAa = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f47473RSAaY = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (Objects.m28473zyhKqkFVOX(this.f47475hKqkFVOX, activityTransitionRequest.f47475hKqkFVOX) && Objects.m28473zyhKqkFVOX(this.f47474EcrQTnpuWeUz, activityTransitionRequest.f47474EcrQTnpuWeUz) && Objects.m28473zyhKqkFVOX(this.f47473RSAaY, activityTransitionRequest.f47473RSAaY) && Objects.m28473zyhKqkFVOX(this.f47472VOXoBRSAa, activityTransitionRequest.f47472VOXoBRSAa)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f47475hKqkFVOX.hashCode() * 31;
        String str = this.f47474EcrQTnpuWeUz;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.f47472VOXoBRSAa;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f47473RSAaY;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f47475hKqkFVOX);
        String str = this.f47474EcrQTnpuWeUz;
        String strValueOf2 = String.valueOf(this.f47472VOXoBRSAa);
        String str2 = this.f47473RSAaY;
        int length = strValueOf.length();
        int length2 = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 79 + length2 + strValueOf2.length() + String.valueOf(str2).length());
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(strValueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append("', mClients=");
        sb.append(strValueOf2);
        sb.append(", mAttributionTag=");
        sb.append(str2);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.m28484qkFVOXoB(parcel);
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28582hKqkFVOX(parcel, 1, this.f47475hKqkFVOX, false);
        SafeParcelWriter.m28562lCixm(parcel, 2, this.f47474EcrQTnpuWeUz, false);
        SafeParcelWriter.m28582hKqkFVOX(parcel, 3, this.f47472VOXoBRSAa, false);
        SafeParcelWriter.m28562lCixm(parcel, 4, this.f47473RSAaY, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
