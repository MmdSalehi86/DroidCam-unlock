package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewp implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38467EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38468zyhKqkFVOX;

    public zzewp(zzhcg zzhcgVar, Context context) {
        this.f38468zyhKqkFVOX = zzhcgVar;
        this.f38467EcrQTnpuWeUzy = context;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m35269oBRSAaY(Intent intent) {
        if (intent == null) {
            return false;
        }
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 14;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzewq m35271ixm() {
        double intExtra;
        boolean zIsCharging;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30204YbLdHgwGPDj)).booleanValue()) {
            BatteryManager batteryManager = (BatteryManager) this.f38467EcrQTnpuWeUzy.getSystemService("batterymanager");
            intExtra = batteryManager != null ? ((double) batteryManager.getIntProperty(4)) / 100.0d : -1.0d;
            zIsCharging = batteryManager != null ? batteryManager.isCharging() : m35269oBRSAaY(m35270RSAaYb());
        } else {
            Intent intentM35270RSAaYb = m35270RSAaYb();
            boolean zM35269oBRSAaY = m35269oBRSAaY(intentM35270RSAaYb);
            intExtra = intentM35270RSAaYb != null ? ((double) intentM35270RSAaYb.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1)) / ((double) intentM35270RSAaYb.getIntExtra("scale", -1)) : -1.0d;
            zIsCharging = zM35269oBRSAaY;
        }
        return new zzewq(intExtra, zIsCharging);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38468zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzewo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38466zyhKqkFVOX.m35271ixm();
            }
        });
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Intent m35270RSAaYb() {
        IntentFilter intentFilter = new IntentFilter(SnuEYR.QOhErNm);
        return (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29857qkFVOXoBRSAaY)).booleanValue() || Build.VERSION.SDK_INT < 33) ? this.f38467EcrQTnpuWeUzy.registerReceiver(null, intentFilter) : this.f38467EcrQTnpuWeUzy.registerReceiver(null, intentFilter, 4);
    }
}
