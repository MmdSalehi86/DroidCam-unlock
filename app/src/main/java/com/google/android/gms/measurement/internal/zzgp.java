package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgp {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzgp f48035RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TelemetryLoggingClient f48036EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AtomicLong f48037ixm = new AtomicLong(-1);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzib f48038zyhKqkFVOX;

    public zzgp(Context context, zzib zzibVar) {
        this.f48036EcrQTnpuWeUzy = TelemetryLogging.m28507EcrQTnpuWeUzy(context, TelemetryLoggingOptions.m28510zyhKqkFVOX().m28512EcrQTnpuWeUzy("measurement:api").m28513zyhKqkFVOX());
        this.f48038zyhKqkFVOX = zzibVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgp m44905zyhKqkFVOX(zzib zzibVar) {
        if (f48035RSAaYb == null) {
            f48035RSAaYb = new zzgp(zzibVar.mo45158oBRSAaY(), zzibVar);
        }
        return f48035RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m44906EcrQTnpuWeUzy(int i, int i2, long j, long j2, int i3) {
        final long jMo28735EcrQTnpuWeUzy = this.f48038zyhKqkFVOX.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
        AtomicLong atomicLong = this.f48037ixm;
        if (atomicLong.get() != -1 && jMo28735EcrQTnpuWeUzy - atomicLong.get() <= 1800000) {
            return;
        }
        this.f48036EcrQTnpuWeUzy.mo28509zyhKqkFVOX(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i2, 0, j, j2, null, null, 0, i3)))).addOnFailureListener(new OnFailureListener() { // from class: com.google.android.gms.measurement.internal.zzgo
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final /* synthetic */ void onFailure(Exception exc) {
                this.f48034zyhKqkFVOX.m44907ixm(jMo28735EcrQTnpuWeUzy, exc);
            }
        });
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m44907ixm(long j, Exception exc) {
        this.f48037ixm.set(j);
    }
}
