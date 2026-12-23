package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgch {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzgch f40429EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgci f40430zyhKqkFVOX;

    public zzgch(Context context) {
        this.f40430zyhKqkFVOX = zzgci.m36760zyhKqkFVOX(context);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzgch m36755zyhKqkFVOX(Context context) {
        zzgch zzgchVar;
        synchronized (zzgch.class) {
            try {
                if (f40429EcrQTnpuWeUzy == null) {
                    f40429EcrQTnpuWeUzy = new zzgch(context);
                }
                zzgchVar = f40429EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgchVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36756EcrQTnpuWeUzy(boolean z) {
        synchronized (zzgch.class) {
            try {
                zzgci zzgciVar = this.f40430zyhKqkFVOX;
                zzgciVar.m36761EcrQTnpuWeUzy("paidv2_publisher_option", Boolean.valueOf(z));
                if (!z) {
                    zzgciVar.m36764jtfZsNJMlC("paidv2_creation_time");
                    zzgciVar.m36764jtfZsNJMlC("paidv2_id");
                    zzgciVar.m36764jtfZsNJMlC("vendor_scoped_gpid_v2_id");
                    zzgciVar.m36764jtfZsNJMlC("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36757RSAaYb(boolean z) {
        synchronized (zzgch.class) {
            this.f40430zyhKqkFVOX.m36761EcrQTnpuWeUzy("paidv2_user_option", Boolean.valueOf(z));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m36758ixm() {
        boolean zM36766oBRSAaY;
        synchronized (zzgch.class) {
            zM36766oBRSAaY = this.f40430zyhKqkFVOX.m36766oBRSAaY("paidv2_publisher_option", true);
        }
        return zM36766oBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m36759oBRSAaY() {
        boolean zM36766oBRSAaY;
        synchronized (zzgch.class) {
            zM36766oBRSAaY = this.f40430zyhKqkFVOX.m36766oBRSAaY("paidv2_user_option", true);
        }
        return zM36766oBRSAaY;
    }
}
