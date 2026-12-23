package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures;
import androidx.privacysandbox.ads.adservices.topics.GetTopicsRequest;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37584zyhKqkFVOX;

    public zzelq(Context context) {
        this.f37584zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34927zyhKqkFVOX(boolean z) {
        try {
            GetTopicsRequest getTopicsRequestM13585zyhKqkFVOX = new GetTopicsRequest.Builder().m13583EcrQTnpuWeUzy("com.google.android.gms.ads").m13584ixm(z).m13585zyhKqkFVOX();
            TopicsManagerFutures topicsManagerFuturesM13540zyhKqkFVOX = TopicsManagerFutures.m13540zyhKqkFVOX(this.f37584zyhKqkFVOX);
            return topicsManagerFuturesM13540zyhKqkFVOX != null ? topicsManagerFuturesM13540zyhKqkFVOX.mo13541EcrQTnpuWeUzy(getTopicsRequestM13585zyhKqkFVOX) : zzhbw.m37805ixm(new IllegalStateException());
        } catch (Exception e) {
            return zzhbw.m37805ixm(e);
        }
    }
}
