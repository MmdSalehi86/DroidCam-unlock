package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmy implements zzfmx {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object[] f39564zyhKqkFVOX;

    public zzfmy(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, int i, String str2, com.google.android.gms.ads.internal.client.zzx zzxVar) {
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(zzmVar.f24164EcrQTnpuWeUz));
        }
        if (hashSet.contains("extras")) {
            arrayList.add(m35835zyhKqkFVOX(zzmVar.f24152VOXoBRSAa));
        } else if (hashSet.contains("npa")) {
            arrayList.add(zzmVar.f24152VOXoBRSAa.getString("npa"));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(zzmVar.f24154RSAaY));
        }
        if (hashSet.contains("keywords")) {
            List list = zzmVar.f24167LdHgwGPDjtfZsNJM;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(zzmVar.f24171jtfZsNJMlC));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(zzmVar.f24156zyhKqkFVO));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(zzmVar.f24147lCixm));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(zzmVar.f24158ZsNJMlCixm);
        }
        if (hashSet.contains("location")) {
            Location location = zzmVar.f24163Cixm;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(zzmVar.f24155XoBRSAaYbLdHgw);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(m35835zyhKqkFVOX(zzmVar.f24157eUzyhK));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(m35835zyhKqkFVOX(zzmVar.f24160OXoBRSAa));
        }
        if (hashSet.contains("categoryExclusions")) {
            List list2 = zzmVar.f24166YbLdHgw;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(zzmVar.f24149OXoBRS);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(zzmVar.f24148xb13f1487);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(zzmVar.f24169VOXoBRSAaYb));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(zzmVar.f24150zyhKq));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(zzmVar.f24161YbLdHgwGPDjtfZsN);
        }
        if (hashSet.contains("orientation")) {
            if (zzxVar != null) {
                arrayList.add(Integer.valueOf(zzxVar.f24218hKqkFVOX));
            } else {
                arrayList.add(null);
            }
        }
        this.f39564zyhKqkFVOX = arrayList.toArray();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m35835zyhKqkFVOX(Bundle bundle) {
        String strM35835zyhKqkFVOX;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            if (obj == null) {
                strM35835zyhKqkFVOX = "null";
            } else {
                strM35835zyhKqkFVOX = obj instanceof Bundle ? m35835zyhKqkFVOX((Bundle) obj) : obj.toString();
            }
            sb.append(strM35835zyhKqkFVOX);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzfmy) {
            return Arrays.equals(this.f39564zyhKqkFVOX, ((zzfmy) obj).f39564zyhKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f39564zyhKqkFVOX);
    }

    public final String toString() {
        Object[] objArr = this.f39564zyhKqkFVOX;
        int iHashCode = Arrays.hashCode(objArr);
        String string = Arrays.toString(objArr);
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 10 + String.valueOf(string).length() + 1);
        sb.append("[PoolKey#");
        sb.append(iHashCode);
        sb.append(" ");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}
