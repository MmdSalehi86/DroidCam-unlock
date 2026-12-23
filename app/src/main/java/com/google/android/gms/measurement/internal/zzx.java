package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class zzx {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzib f48893zyhKqkFVOX;

    public zzx(zzib zzibVar) {
        this.f48893zyhKqkFVOX = zzibVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45658EcrQTnpuWeUzy(String str, Bundle bundle) {
        String string;
        zzib zzibVar = this.f48893zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        if (zzibVar.m45157qkFVOXoBRSAaY()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48168AaYbLdHgwGPDjtfZ.m45041EcrQTnpuWeUzy(string);
        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48175hKqkFVOX.m45035EcrQTnpuWeUzy(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m45659RSAaYb() {
        if (!m45662oBRSAaY()) {
            return false;
        }
        zzib zzibVar = this.f48893zyhKqkFVOX;
        return zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() - zzibVar.m45154AaYbLdHgwGPDjtfZ().f48175hKqkFVOX.m45036zyhKqkFVOX() > zzibVar.m45141sNJMlCixm().m44695jtfZsNJMlC(null, zzfx.f47903EcrQTnpuW);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45660ixm() {
        if (m45662oBRSAaY() && m45659RSAaYb()) {
            this.f48893zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48168AaYbLdHgwGPDjtfZ.m45041EcrQTnpuWeUzy(null);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45661zyhKqkFVOX() {
        zzib zzibVar = this.f48893zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        if (m45662oBRSAaY()) {
            if (m45659RSAaYb()) {
                zzibVar.m45154AaYbLdHgwGPDjtfZ().f48168AaYbLdHgwGPDjtfZ.m45041EcrQTnpuWeUzy(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                zzibVar.m45136RSAaY().m45253ixm("auto", "_cmpx", bundle);
            } else {
                String strM45042zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48168AaYbLdHgwGPDjtfZ.m45042zyhKqkFVOX();
                if (TextUtils.isEmpty(strM45042zyhKqkFVOX)) {
                    zzibVar.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("Cache still valid but referrer not found");
                } else {
                    long jM45036zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48175hKqkFVOX.m45036zyhKqkFVOX() / 3600000;
                    Uri uri = Uri.parse(strM45042zyhKqkFVOX);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jM45036zyhKqkFVOX - 1) * 3600000);
                    Object obj = pair.first;
                    zzibVar.m45136RSAaY().m45253ixm(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                zzibVar.m45154AaYbLdHgwGPDjtfZ().f48168AaYbLdHgwGPDjtfZ.m45041EcrQTnpuWeUzy(null);
            }
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48175hKqkFVOX.m45035EcrQTnpuWeUzy(0L);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m45662oBRSAaY() {
        return this.f48893zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48175hKqkFVOX.m45036zyhKqkFVOX() > 0;
    }
}
