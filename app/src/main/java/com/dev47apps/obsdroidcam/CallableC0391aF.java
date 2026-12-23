package com.dev47apps.obsdroidcam;

import android.text.TextUtils;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.puWeUzyhK;
import com.android.billingclient.api.zyhKqkFVOX;
import com.google.android.gms.internal.play_billing.zzbs;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzic;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.aF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC0391aF implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ String f18419EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zyhKqkFVOX f18420RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ boolean f18421ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0443be f18422zyhKqkFVOX;

    public CallableC0391aF(zyhKqkFVOX zyhkqkfvox, InterfaceC0443be interfaceC0443be, String str, boolean z) {
        this.f18422zyhKqkFVOX = interfaceC0443be;
        this.f18419EcrQTnpuWeUzy = str;
        this.f18421ixm = z;
        Objects.requireNonNull(zyhkqkfvox);
        this.f18420RSAaYb = zyhkqkfvox;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zyhKqkFVOX zyhkqkfvox = this.f18420RSAaYb;
        if (!zyhkqkfvox.m16286XoBRSAaYbLdHgw(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) {
            zzic zzicVar = zzic.SERVICE_CONNECTION_NOT_READY;
            ixm ixmVar = puWeUzyhK.f16254fZsNJMl;
            zyhkqkfvox.m16275hKqkFVOXoB(zzicVar, 9, ixmVar);
            this.f18422zyhKqkFVOX.mo19709zyhKqkFVOX(ixmVar, zzbs.m43973OXoBRSAaYbL());
            return null;
        }
        String str = this.f18419EcrQTnpuWeUzy;
        if (TextUtils.isEmpty(str)) {
            zzc.m43995qkFVOXoB("BillingClient", "Please provide a valid product type.");
            zzic zzicVar2 = zzic.f47283yhKqkFVOXoB;
            ixm ixmVar2 = puWeUzyhK.f16279oBRSAaY;
            zyhkqkfvox.m16275hKqkFVOXoB(zzicVar2, 9, ixmVar2);
            this.f18422zyhKqkFVOX.mo19709zyhKqkFVOX(ixmVar2, zzbs.m43973OXoBRSAaYbL());
            return null;
        }
        C0705hG c0705hGM16277EcrQTnpuW = zyhkqkfvox.m16277EcrQTnpuW(str, this.f18421ixm, 9);
        if (c0705hGM16277EcrQTnpuW.m20408EcrQTnpuWeUzy() != null) {
            this.f18422zyhKqkFVOX.mo19709zyhKqkFVOX(c0705hGM16277EcrQTnpuW.m20409zyhKqkFVOX(), c0705hGM16277EcrQTnpuW.m20408EcrQTnpuWeUzy());
            return null;
        }
        this.f18422zyhKqkFVOX.mo19709zyhKqkFVOX(c0705hGM16277EcrQTnpuW.m20409zyhKqkFVOX(), zzbs.m43973OXoBRSAaYbL());
        return null;
    }
}
