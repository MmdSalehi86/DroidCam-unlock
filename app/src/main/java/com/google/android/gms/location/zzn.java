package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzn implements Comparator<ActivityTransition> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(ActivityTransition activityTransition, ActivityTransition activityTransition2) {
        ActivityTransition activityTransition3 = activityTransition;
        ActivityTransition activityTransition4 = activityTransition2;
        Preconditions.m28484qkFVOXoB(activityTransition3);
        Preconditions.m28484qkFVOXoB(activityTransition4);
        int iM44588x30d4d93a = activityTransition3.m44588x30d4d93a();
        int iM44588x30d4d93a2 = activityTransition4.m44588x30d4d93a();
        if (iM44588x30d4d93a != iM44588x30d4d93a2) {
            return iM44588x30d4d93a >= iM44588x30d4d93a2 ? 1 : -1;
        }
        int iM44589AaYbLdH = activityTransition3.m44589AaYbLdH();
        int iM44589AaYbLdH2 = activityTransition4.m44589AaYbLdH();
        if (iM44589AaYbLdH == iM44589AaYbLdH2) {
            return 0;
        }
        return iM44589AaYbLdH < iM44589AaYbLdH2 ? -1 : 1;
    }
}
