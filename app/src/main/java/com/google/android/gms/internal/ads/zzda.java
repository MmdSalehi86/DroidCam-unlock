package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class zzda {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String f35254EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f35255RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String f35256ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f35257zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f35258oBRSAaY;

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        f35257zyhKqkFVOX = Integer.toString(0, 36);
        f35254EcrQTnpuWeUzy = Integer.toString(1, 36);
        f35256ixm = Integer.toString(2, 36);
        f35255RSAaYb = Integer.toString(3, 36);
        f35258oBRSAaY = Integer.toString(4, 36);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Bundle m33498EcrQTnpuWeUzy(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f35257zyhKqkFVOX, spanned.getSpanStart(obj));
        bundle2.putInt(f35254EcrQTnpuWeUzy, spanned.getSpanEnd(obj));
        bundle2.putInt(f35256ixm, spanned.getSpanFlags(obj));
        bundle2.putInt(f35255RSAaYb, i);
        if (bundle != null) {
            bundle2.putBundle(f35258oBRSAaY, bundle);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ArrayList m33499zyhKqkFVOX(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (zzdc zzdcVar : (zzdc[]) spanned.getSpans(0, spanned.length(), zzdc.class)) {
            arrayList.add(m33498EcrQTnpuWeUzy(spanned, zzdcVar, 1, zzdcVar.m33555zyhKqkFVOX()));
        }
        for (zzde zzdeVar : (zzde[]) spanned.getSpans(0, spanned.length(), zzde.class)) {
            arrayList.add(m33498EcrQTnpuWeUzy(spanned, zzdeVar, 2, zzdeVar.m33626zyhKqkFVOX()));
        }
        for (zzdb zzdbVar : (zzdb[]) spanned.getSpans(0, spanned.length(), zzdb.class)) {
            arrayList.add(m33498EcrQTnpuWeUzy(spanned, zzdbVar, 3, null));
        }
        for (zzdf zzdfVar : (zzdf[]) spanned.getSpans(0, spanned.length(), zzdf.class)) {
            arrayList.add(m33498EcrQTnpuWeUzy(spanned, zzdfVar, 4, zzdfVar.m33642zyhKqkFVOX()));
        }
        return arrayList;
    }
}
