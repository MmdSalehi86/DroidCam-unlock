package com.google.android.gms.internal.ads;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgqj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final ClipData f41610zyhKqkFVOX = ClipData.newIntent("", new Intent());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static PendingIntent m37259EcrQTnpuWeUzy(Context context, int i, Intent intent, int i2, int i3) {
        return PendingIntent.getService(context, 0, m37261ixm(intent, 1140850688, 0), 1140850688);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m37260RSAaYb(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static PendingIntent m37262zyhKqkFVOX(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getActivity(context, 0, m37261ixm(intent, 201326592, 0), 201326592);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Intent m37261ixm(Intent intent, int i, int i2) {
        zzgtj.m37377EcrQTnpuWeUzy((i & 88) == 0, GbCuehJmsKna.NOfhuHPeoZBcHi);
        zzgtj.m37377EcrQTnpuWeUzy((i & 1) == 0 || m37260RSAaYb(0, 3), "Cannot use Intent.FILL_IN_ACTION unless the action is marked as mutable.");
        zzgtj.m37377EcrQTnpuWeUzy((i & 2) == 0 || m37260RSAaYb(0, 5), "Cannot use Intent.FILL_IN_DATA unless the data is marked as mutable.");
        zzgtj.m37377EcrQTnpuWeUzy((i & 4) == 0 || m37260RSAaYb(0, 9), "Cannot use Intent.FILL_IN_CATEGORIES unless the category is marked as mutable.");
        zzgtj.m37377EcrQTnpuWeUzy((i & 128) == 0 || m37260RSAaYb(0, 17), "Cannot use Intent.FILL_IN_CLIP_DATA unless the clip data is marked as mutable.");
        zzgtj.m37377EcrQTnpuWeUzy(intent.getComponent() != null, "Must set component on Intent.");
        if (m37260RSAaYb(0, 1)) {
            zzgtj.m37377EcrQTnpuWeUzy(!m37260RSAaYb(i, 67108864), "Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.");
        } else {
            zzgtj.m37377EcrQTnpuWeUzy(m37260RSAaYb(i, 67108864), "Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.");
        }
        Intent intent2 = new Intent(intent);
        if (!m37260RSAaYb(i, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!m37260RSAaYb(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!m37260RSAaYb(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!m37260RSAaYb(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!m37260RSAaYb(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f41610zyhKqkFVOX);
            }
        }
        return intent2;
    }
}
