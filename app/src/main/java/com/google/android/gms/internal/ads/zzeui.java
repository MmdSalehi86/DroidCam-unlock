package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeui implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f38324EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f38325ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfky f38326zyhKqkFVOX;

    public zzeui(zzfky zzfkyVar, long j, long j2) {
        this.f38326zyhKqkFVOX = zzfkyVar;
        this.f38324EcrQTnpuWeUzy = j;
        this.f38325ixm = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfky zzfkyVar = this.f38326zyhKqkFVOX;
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfkyVar.f39441RSAaYb;
        bundle.putInt("http_timeout_millis", zzmVar.f24159x6428a58a);
        bundle.putString("slotname", zzfkyVar.f39459qkFVOXoBRSAaY);
        int i = zzfkyVar.f39443EcrQTnpuWeU.f39400zyhKqkFVOX;
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i2 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        long j = this.f38324EcrQTnpuWeUzy;
        bundle.putLong("start_signals_timestamp", j);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29886hKqkFVOXoBRSA)).booleanValue()) {
            bundle.putLong("tsi", j - this.f38325ixm);
        }
        zzfln.m35737RSAaYb(bundle, "is_sdk_preload", true, zzmVar.zzc());
        zzfln.m35736EcrQTnpuWeUzy(bundle, "prefetch_type", "zenith_v2", zzmVar.m26876oBRSAaYb());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        long j2 = zzmVar.f24164EcrQTnpuWeUz;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "cust_age", simpleDateFormat.format(new Date(j2)), j2 != -1);
        zzfln.m35741jtfZsNJMlC(bundle, "extras", zzmVar.f24152VOXoBRSAa);
        int i3 = zzmVar.f24154RSAaY;
        zzfln.m35738ixm(bundle, "cust_gender", i3, i3 != -1);
        zzfln.m35742qkFVOXoBRSAaY(bundle, "kw", zzmVar.f24167LdHgwGPDjtfZsNJM);
        int i4 = zzmVar.f24156zyhKqkFVO;
        zzfln.m35738ixm(bundle, "tag_for_child_directed_treatment", i4, i4 != -1);
        if (zzmVar.f24171jtfZsNJMlC) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", zzmVar.f24172Cixm);
        int i5 = zzmVar.f24174hKqkFVOX;
        zzfln.m35738ixm(bundle, "d_imp_hdr", 1, i5 >= 2 && zzmVar.f24147lCixm);
        String str = zzmVar.f24158ZsNJMlCixm;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "ppid", str, i5 >= 2 && !TextUtils.isEmpty(str));
        Location location = zzmVar.f24163Cixm;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("radius", accuracy);
            bundle2.putLong("lat", (long) latitude);
            bundle2.putLong("long", (long) longitude);
            bundle2.putLong("time", time);
            bundle.putBundle("uule", bundle2);
        }
        zzfln.m35743oBRSAaY(bundle, "url", zzmVar.f24155XoBRSAaYbLdHgw);
        zzfln.m35742qkFVOXoBRSAaY(bundle, "neighboring_content_urls", zzmVar.f24170Cixm);
        zzfln.m35741jtfZsNJMlC(bundle, "custom_targeting", zzmVar.f24160OXoBRSAa);
        zzfln.m35742qkFVOXoBRSAaY(bundle, "category_exclusions", zzmVar.f24166YbLdHgw);
        zzfln.m35743oBRSAaY(bundle, "request_agent", zzmVar.f24149OXoBRS);
        zzfln.m35743oBRSAaY(bundle, "request_pkg", zzmVar.f24148xb13f1487);
        zzfln.m35737RSAaYb(bundle, "is_designed_for_families", zzmVar.f24169VOXoBRSAaYb, i5 >= 7);
        if (i5 >= 8) {
            int i6 = zzmVar.f24150zyhKq;
            zzfln.m35738ixm(bundle, "tag_for_under_age_of_consent", i6, i6 != -1);
            zzfln.m35743oBRSAaY(bundle, "max_ad_content_rating", zzmVar.f24161YbLdHgwGPDjtfZsN);
        }
        Bundle bundle3 = zzfkyVar.f39462oBRSAaY;
        zzfln.m35739puWeUzyhK(bundle, "plcs", Integer.valueOf(bundle3.getInt("plcs")));
        zzfln.m35739puWeUzyhK(bundle, "plbs", Integer.valueOf(bundle3.getInt("plbs")));
        zzfln.m35743oBRSAaY(bundle, "plid", bundle3.getString("plid"));
        zzfln.m35738ixm(bundle, "s2s_rr", 1, zzfkyVar.f39458xm && !(zzmVar.f24162sNJMlCixm == null && zzmVar.f24168ixm == null));
    }
}
