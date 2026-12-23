package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AvailabilityException extends Exception {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayMap f25178hKqkFVOX;

    public AvailabilityException(ArrayMap arrayMap) {
        this.f25178hKqkFVOX = arrayMap;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (ApiKey apiKey : this.f25178hKqkFVOX.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.m28484qkFVOXoB((ConnectionResult) this.f25178hKqkFVOX.get(apiKey));
            z &= !connectionResult.m27824sNJMlC();
            arrayList.add(apiKey.m27994EcrQTnpuWeUzy() + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append(hMPwF.rBibcW);
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
