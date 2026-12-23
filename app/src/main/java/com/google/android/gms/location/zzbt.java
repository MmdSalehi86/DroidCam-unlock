package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzbt implements BaseImplementation.ResultHolder<LocationSettingsResult> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TaskCompletionSource f47593zyhKqkFVOX;

    public zzbt(TaskCompletionSource taskCompletionSource) {
        this.f47593zyhKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo28005zyhKqkFVOX(Object obj) {
        LocationSettingsResult locationSettingsResult = (LocationSettingsResult) obj;
        Status statusMo27927Cixm = locationSettingsResult.mo27927Cixm();
        if (statusMo27927Cixm.m27989sNJMlC()) {
            this.f47593zyhKqkFVOX.setResult(new LocationSettingsResponse(locationSettingsResult));
        } else if (statusMo27927Cixm.m27987xm()) {
            this.f47593zyhKqkFVOX.setException(new ResolvableApiException(statusMo27927Cixm));
        } else {
            this.f47593zyhKqkFVOX.setException(new ApiException(statusMo27927Cixm));
        }
    }
}
