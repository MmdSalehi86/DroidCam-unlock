package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Jl {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m17792EcrQTnpuWeUzy(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        } else if (j <= -999500) {
            str = ((j - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j <= 0) {
            str = ((j - ((long) Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE)) / ((long) 1000)) + " µs";
        } else if (j < 999500) {
            str = ((j + ((long) Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE)) / ((long) 1000)) + " µs";
        } else if (j < 999500000) {
            str = ((j + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j + ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        }
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        N.m18281oBRSAaY(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m17793ixm(Gl gl, Ll ll, String str) {
        Logger loggerM18221zyhKqkFVOX = Ml.f17325puWeUzyhK.m18221zyhKqkFVOX();
        StringBuilder sb = new StringBuilder();
        sb.append(ll.m18059jtfZsNJMlC());
        sb.append(' ');
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        N.m18281oBRSAaY(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(gl.m17589EcrQTnpuWeUzy());
        loggerM18221zyhKqkFVOX.fine(sb.toString());
    }
}
