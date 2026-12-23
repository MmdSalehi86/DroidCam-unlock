package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes2.dex */
public class BooleanResult implements Result {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f25186EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Status f25187hKqkFVOX;

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        return this.f25187hKqkFVOX.equals(booleanResult.f25187hKqkFVOX) && this.f25186EcrQTnpuWeUz == booleanResult.f25186EcrQTnpuWeUz;
    }

    public final int hashCode() {
        return ((this.f25187hKqkFVOX.hashCode() + 527) * 31) + (this.f25186EcrQTnpuWeUz ? 1 : 0);
    }

    @Override // com.google.android.gms.common.api.Result
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public Status mo27927Cixm() {
        return this.f25187hKqkFVOX;
    }
}
