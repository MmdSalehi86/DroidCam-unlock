package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowCompat;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ძzὴû㾰y㬁ÅᙹÃⷌÄ㵘ïḻÝ㡯h㚍ôᯋKㄙÏ㯘Â㩈q㠾ÍἏkⴡFㇷVᄞçᏔOᔲÕᡒØ㢭XⱫÞᴒöᅵÒⵄä㫚o㲣B㑳í㓲ü, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1547zyhKqkFVOXoB {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m22123EcrQTnpuWeUzy(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 27) {
            return ColorUtils.m4234YbLdHgwGPDjtfZsN(AbstractC0827k5.m20603EcrQTnpuWeUzy(context, android.R.attr.navigationBarColor, -16777216), 128);
        }
        if (z) {
            return 0;
        }
        return AbstractC0827k5.m20603EcrQTnpuWeUzy(context, android.R.attr.navigationBarColor, -16777216);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m22124RSAaYb(int i, boolean z) {
        if (AbstractC0827k5.m20609puWeUzyhK(i)) {
            return true;
        }
        return i == 0 && z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m22125ixm(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return AbstractC0827k5.m20603EcrQTnpuWeUzy(context, android.R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m22126zyhKqkFVOX(Window window, boolean z, Integer num, Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int iM20603EcrQTnpuWeUzy = AbstractC0827k5.m20603EcrQTnpuWeUzy(window.getContext(), android.R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(iM20603EcrQTnpuWeUzy);
            }
            if (z3) {
                num2 = Integer.valueOf(iM20603EcrQTnpuWeUzy);
            }
        }
        WindowCompat.m5179EcrQTnpuWeUzy(window, !z);
        int iM22125ixm = m22125ixm(window.getContext(), z);
        int iM22123EcrQTnpuWeUzy = m22123EcrQTnpuWeUzy(window.getContext(), z);
        window.setStatusBarColor(iM22125ixm);
        window.setNavigationBarColor(iM22123EcrQTnpuWeUzy);
        m22127jtfZsNJMlC(window, m22124RSAaYb(iM22125ixm, AbstractC0827k5.m20609puWeUzyhK(num.intValue())));
        m22128oBRSAaY(window, m22124RSAaYb(iM22123EcrQTnpuWeUzy, AbstractC0827k5.m20609puWeUzyhK(num2.intValue())));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m22127jtfZsNJMlC(Window window, boolean z) {
        WindowCompat.m5180zyhKqkFVOX(window, window.getDecorView()).m5295ixm(z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m22128oBRSAaY(Window window, boolean z) {
        WindowCompat.m5180zyhKqkFVOX(window, window.getDecorView()).m5293EcrQTnpuWeUzy(z);
    }
}
