package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.JsonReader;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.internal.ads.zzcbd;
import com.google.android.gms.internal.ads.zzeff;
import com.google.android.gms.internal.ads.zzegs;
import com.google.android.gms.internal.ads.zzhbe;
import com.google.android.gms.internal.ads.zzhbw;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzba implements zzhbe {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeff f24915EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f24916zyhKqkFVOX;

    public zzba(Executor executor, zzeff zzeffVar) {
        this.f24916zyhKqkFVOX = executor;
        this.f24915EcrQTnpuWeUzy = zzeffVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbe
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
        final zzcbd zzcbdVar = (zzcbd) obj;
        return zzhbw.m37798fZsNJMl(this.f24915EcrQTnpuWeUzy.m34711zyhKqkFVOX(zzcbdVar), new zzhbe() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaz
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj2) {
                zzegs zzegsVar = (zzegs) obj2;
                zzbc zzbcVar = new zzbc(new JsonReader(new InputStreamReader(zzegsVar.m34758zyhKqkFVOX())), zzegsVar.m34757EcrQTnpuWeUzy());
                try {
                    zzbcVar.f24918EcrQTnpuWeUzy = com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27024hKqkFVOX(zzcbdVar.f31256hKqkFVOX).toString();
                } catch (JSONException unused) {
                    zzbcVar.f24918EcrQTnpuWeUzy = JsonUtils.EMPTY_JSON;
                }
                return zzhbw.m37807zyhKqkFVOX(zzbcVar);
            }
        }, this.f24916zyhKqkFVOX);
    }
}
