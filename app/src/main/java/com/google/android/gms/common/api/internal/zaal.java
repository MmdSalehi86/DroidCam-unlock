package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zaal implements BaseGmsClient.ConnectionProgressReportCallbacks {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Api f25373EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f25374ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f25375zyhKqkFVOX;

    public zaal(zaaw zaawVar, Api api, boolean z) {
        this.f25375zyhKqkFVOX = new WeakReference(zaawVar);
        this.f25373EcrQTnpuWeUzy = api;
        this.f25374ixm = z;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28159zyhKqkFVOX(ConnectionResult connectionResult) {
        zaaw zaawVar = (zaaw) this.f25375zyhKqkFVOX.get();
        if (zaawVar == null) {
            return;
        }
        Preconditions.m28492OXoBRSAaYbL(Looper.myLooper() == zaawVar.f25401zyhKqkFVOX.f25455OXoBRSAa.mo27961puWeUzyhK(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        zaawVar.f25388EcrQTnpuWeUzy.lock();
        try {
            if (zaawVar.m28189zyhKq(0)) {
                if (!connectionResult.m27824sNJMlC()) {
                    zaawVar.m28180DjtfZs(connectionResult, this.f25373EcrQTnpuWeUzy, this.f25374ixm);
                }
                if (zaawVar.m28184RSAaYbLdHgwGP()) {
                    zaawVar.m28185qkFVOXoB();
                }
            }
        } finally {
            zaawVar.f25388EcrQTnpuWeUzy.unlock();
        }
    }
}
