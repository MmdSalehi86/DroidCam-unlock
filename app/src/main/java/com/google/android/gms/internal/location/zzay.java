package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: classes2.dex */
final class zzay extends zzan {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public BaseImplementation.ResultHolder f46031hKqkFVOX;

    public zzay(BaseImplementation.ResultHolder resultHolder) {
        Preconditions.m28476EcrQTnpuWeUzy(resultHolder != null, "listener can't be null.");
        this.f46031hKqkFVOX = resultHolder;
    }

    @Override // com.google.android.gms.internal.location.zzao
    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð */
    public final void mo42180GPDjtfZsNJ(LocationSettingsResult locationSettingsResult) {
        this.f46031hKqkFVOX.mo28005zyhKqkFVOX(locationSettingsResult);
        this.f46031hKqkFVOX = null;
    }
}
