package com.dev47apps.obsdroidcam;

import android.net.Uri;
import androidx.media3.datasource.cache.ContentMetadata;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᴿÁᮒàḏZᢺèⲵÙᲾs㑤NჃJთÀሡð㳪Mጨé, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1819ZsNJM {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Uri m23665EcrQTnpuWeUzy(ContentMetadata contentMetadata) {
        String strMo8728zyhKqkFVOX = contentMetadata.mo8728zyhKqkFVOX("exo_redir", null);
        if (strMo8728zyhKqkFVOX == null) {
            return null;
        }
        return Uri.parse(strMo8728zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static long m23666zyhKqkFVOX(ContentMetadata contentMetadata) {
        return contentMetadata.mo8727EcrQTnpuWeUzy("exo_len", -1L);
    }
}
