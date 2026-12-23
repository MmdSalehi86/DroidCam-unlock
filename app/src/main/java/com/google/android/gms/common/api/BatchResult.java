package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes2.dex */
public final class BatchResult implements Result {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final PendingResult[] f25184EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Status f25185hKqkFVOX;

    public BatchResult(Status status, PendingResult[] pendingResultArr) {
        this.f25185hKqkFVOX = status;
        this.f25184EcrQTnpuWeUz = pendingResultArr;
    }

    @Override // com.google.android.gms.common.api.Result
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public Status mo27927Cixm() {
        return this.f25185hKqkFVOX;
    }
}
