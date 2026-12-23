package com.dev47apps.obsdroidcam;

import androidx.core.util.Consumer;
import com.android.billingclient.api.puWeUzyhK;
import com.android.billingclient.api.qkFVOXoBRSAaY;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzcr;
import com.google.android.gms.internal.play_billing.zzic;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class GF implements zzcr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Runnable f16902EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ int f16903RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ qkFVOXoBRSAaY f16904ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Consumer f16905zyhKqkFVOX;

    public GF(qkFVOXoBRSAaY qkfvoxobrsaay, int i, Consumer consumer, Runnable runnable) {
        this.f16903RSAaYb = i;
        this.f16905zyhKqkFVOX = consumer;
        this.f16902EcrQTnpuWeUzy = runnable;
        Objects.requireNonNull(qkfvoxobrsaay);
        this.f16904ixm = qkfvoxobrsaay;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void mo17553EcrQTnpuWeUzy(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        qkFVOXoBRSAaY qkfvoxobrsaay = this.f16904ixm;
        if (!qkFVOXoBRSAaY.m16332EcrQTnpuWeUzy(iIntValue)) {
            this.f16902EcrQTnpuWeUzy.run();
        } else {
            this.f16905zyhKqkFVOX.accept(qkfvoxobrsaay.m16339kFVOXoB(this.f16903RSAaYb, num.intValue()));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzcr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo17554zyhKqkFVOX(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f16904ixm.m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, puWeUzyhK.f16259zyhKqkFVO);
            zzc.m44000zyhKq("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f16904ixm.m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, puWeUzyhK.f16259zyhKqkFVO);
            zzc.m44000zyhKq("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f16902EcrQTnpuWeUzy.run();
    }
}
