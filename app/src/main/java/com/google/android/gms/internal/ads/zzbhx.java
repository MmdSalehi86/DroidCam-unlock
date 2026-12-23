package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhx {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f29461zyhKqkFVOX;

    public zzbhx(Context context) {
        Preconditions.m28489zyhKq(context, "Context can not be null");
        this.f29461zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31334EcrQTnpuWeUzy() {
        return m31335ixm(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m31336zyhKqkFVOX() {
        Context context = this.f29461zyhKqkFVOX;
        return ((Boolean) com.google.android.gms.ads.internal.util.zzcb.m27187zyhKqkFVOX(context, new Callable() { // from class: com.google.android.gms.internal.ads.zzbhw
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            }
        })).booleanValue() && Wrappers.m28797zyhKqkFVOX(context).m28793zyhKqkFVOX("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m31335ixm(Intent intent) {
        Preconditions.m28489zyhKq(intent, SqRlGGiSd.MaVuWQhlKAFSv);
        return !this.f29461zyhKqkFVOX.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
