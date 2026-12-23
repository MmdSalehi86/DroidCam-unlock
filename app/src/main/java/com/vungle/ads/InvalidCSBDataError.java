package com.vungle.ads;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.vungle.d;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/vungle/ads/InvalidCSBDataError;", "Lcom/vungle/ads/VungleError;", "message", "", "(Ljava/lang/String;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InvalidCSBDataError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidCSBDataError(String str) {
        super(Sdk.SDKError.Reason.INVALID_CSB_DATA, d.a("Invalid CSB data: ", str), null);
        N.m18278jtfZsNJMlC(str, QoFXof.xdAWvyMXxXKW);
    }
}
