package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f37581EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public MeasurementManagerFutures f37582zyhKqkFVOX;

    public zzelo(Context context) {
        this.f37581EcrQTnpuWeUzy = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34924EcrQTnpuWeUzy(Uri uri, InputEvent inputEvent) {
        try {
            MeasurementManagerFutures measurementManagerFutures = this.f37582zyhKqkFVOX;
            Objects.requireNonNull(measurementManagerFutures);
            return measurementManagerFutures.mo13523ixm(uri, inputEvent);
        } catch (Exception e) {
            return zzhbw.m37805ixm(e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34925zyhKqkFVOX() {
        try {
            MeasurementManagerFutures measurementManagerFuturesM13520zyhKqkFVOX = MeasurementManagerFutures.m13520zyhKqkFVOX(this.f37581EcrQTnpuWeUzy);
            this.f37582zyhKqkFVOX = measurementManagerFuturesM13520zyhKqkFVOX;
            return measurementManagerFuturesM13520zyhKqkFVOX == null ? zzhbw.m37805ixm(new IllegalStateException("MeasurementManagerFutures is null")) : measurementManagerFuturesM13520zyhKqkFVOX.mo13521EcrQTnpuWeUzy();
        } catch (Exception e) {
            return zzhbw.m37805ixm(e);
        }
    }
}
