package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzp implements zzjo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ AppMeasurementDynamiteService f48766EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzda f48767zyhKqkFVOX;

    public zzp(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzda zzdaVar) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f48766EcrQTnpuWeUzy = appMeasurementDynamiteService;
        this.f48767zyhKqkFVOX = zzdaVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzjo
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo45207zyhKqkFVOX(String str, String str2, Bundle bundle, long j) {
        try {
            this.f48767zyhKqkFVOX.mo42358vIEcrQTnpuWeUz(str, str2, bundle, j);
        } catch (RemoteException e) {
            zzib zzibVar = this.f48766EcrQTnpuWeUzy.f47637hKqkFVOX;
            if (zzibVar != null) {
                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Event interceptor threw exception", e);
            }
        }
    }
}
