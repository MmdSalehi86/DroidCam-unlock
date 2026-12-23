package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    public interface Types {
    }

    public final String toString() {
        long jMo28717x30d4d93a = mo28717x30d4d93a();
        int iMo28718AaYbLdH = mo28718AaYbLdH();
        String strMo28719oBRSAaYb = mo28719oBRSAaYb();
        int length = String.valueOf(jMo28717x30d4d93a).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(iMo28718AaYbLdH).length() + 3 + strMo28719oBRSAaYb.length());
        sb.append(jMo28717x30d4d93a);
        sb.append("\t");
        sb.append(iMo28718AaYbLdH);
        sb.append("\t-1");
        sb.append(strMo28719oBRSAaYb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public abstract long mo28717x30d4d93a();

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public abstract int mo28718AaYbLdH();

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public abstract String mo28719oBRSAaYb();
}
