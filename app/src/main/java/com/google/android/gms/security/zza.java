package com.google.android.gms.security;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;

/* JADX INFO: loaded from: classes2.dex */
final class zza extends AsyncTask {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ ProviderInstaller.ProviderInstallListener f48913EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Context f48914zyhKqkFVOX;

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            ProviderInstaller.m45669zyhKqkFVOX(this.f48914zyhKqkFVOX);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e) {
            return Integer.valueOf(e.f25146hKqkFVOX);
        } catch (GooglePlayServicesRepairableException e2) {
            return Integer.valueOf(e2.m27857zyhKqkFVOX());
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() == 0) {
            this.f48913EcrQTnpuWeUzy.m45671zyhKqkFVOX();
            return;
        }
        Context context = this.f48914zyhKqkFVOX;
        GoogleApiAvailabilityLight googleApiAvailabilityLight = ProviderInstaller.f48912zyhKqkFVOX;
        this.f48913EcrQTnpuWeUzy.m45670EcrQTnpuWeUzy(num.intValue(), ProviderInstaller.f48912zyhKqkFVOX.mo27831RSAaYb(context, num.intValue(), "pi"));
    }
}
