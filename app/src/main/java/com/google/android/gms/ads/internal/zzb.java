package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzcak;
import com.google.android.gms.internal.ads.zzcdn;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f24584EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcak f24585RSAaYb = new zzcak(false, Collections.EMPTY_LIST);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzcdn f24586ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f24587zyhKqkFVOX;

    public zzb(Context context, zzcdn zzcdnVar, zzcak zzcakVar) {
        this.f24587zyhKqkFVOX = context;
        this.f24586ixm = zzcdnVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m27341EcrQTnpuWeUzy() {
        return !m27342RSAaYb() || this.f24584EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m27342RSAaYb() {
        zzcdn zzcdnVar = this.f24586ixm;
        return (zzcdnVar != null && zzcdnVar.mo32163zyhKqkFVOX().f31382jtfZsNJMlC) || this.f24585RSAaYb.f31227hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m27343ixm(String str) {
        List<String> list;
        if (m27342RSAaYb()) {
            if (str == null) {
                str = "";
            }
            zzcdn zzcdnVar = this.f24586ixm;
            if (zzcdnVar != null) {
                zzcdnVar.mo32162ixm(str, null, 3);
                return;
            }
            zzcak zzcakVar = this.f24585RSAaYb;
            if (!zzcakVar.f31227hKqkFVOX || (list = zzcakVar.f31226EcrQTnpuWeUz) == null) {
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                    Context context = this.f24587zyhKqkFVOX;
                    zzt.m27416qkFVOXoBRSAaY();
                    com.google.android.gms.ads.internal.util.zzs.m27290RSAaYbLdHgwGP(context, "", strReplace);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27344zyhKqkFVOX() {
        this.f24584EcrQTnpuWeUzy = true;
    }
}
