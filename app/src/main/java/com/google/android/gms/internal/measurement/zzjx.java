package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.dev47apps.obsdroidcam.AbstractC0342Vc;
import com.dev47apps.obsdroidcam.MG;

/* JADX INFO: loaded from: classes2.dex */
final class zzjx implements zzju {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzjx f46461RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ContentObserver f46462EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f46463ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f46464zyhKqkFVOX;

    private zzjx() {
        this.f46463ixm = false;
        this.f46464zyhKqkFVOX = null;
        this.f46462EcrQTnpuWeUzy = null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static synchronized void m43198ixm() {
        Context context;
        try {
            zzjx zzjxVar = f46461RSAaYb;
            if (zzjxVar != null && (context = zzjxVar.f46464zyhKqkFVOX) != null && zzjxVar.f46462EcrQTnpuWeUzy != null && zzjxVar.f46463ixm) {
                context.getContentResolver().unregisterContentObserver(f46461RSAaYb.f46462EcrQTnpuWeUzy);
            }
            f46461RSAaYb = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzjx m43199zyhKqkFVOX(Context context) {
        zzjx zzjxVar;
        synchronized (zzjx.class) {
            try {
                if (f46461RSAaYb == null) {
                    f46461RSAaYb = PermissionChecker.m4084EcrQTnpuWeUzy(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzjx(context) : new zzjx();
                }
                zzjx zzjxVar2 = f46461RSAaYb;
                if (zzjxVar2 != null && zzjxVar2.f46462EcrQTnpuWeUzy != null && !zzjxVar2.f46463ixm) {
                    try {
                        context.getContentResolver().registerContentObserver(zzjg.f46431zyhKqkFVOX, true, f46461RSAaYb.f46462EcrQTnpuWeUzy);
                        ((zzjx) AbstractC0342Vc.m19211fZsNJMl(f46461RSAaYb)).f46463ixm = true;
                    } catch (SecurityException e) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e);
                    }
                }
                zzjxVar = (zzjx) AbstractC0342Vc.m19211fZsNJMl(f46461RSAaYb);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzjxVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzju
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final String mo43193sNJMlCixm(final String str) {
        Context context = this.f46464zyhKqkFVOX;
        if (context != null && !zzjm.m43183EcrQTnpuWeUzy(context)) {
            try {
                return (String) MG.m18127zyhKqkFVOX(new zzjt() { // from class: com.google.android.gms.internal.measurement.zzjw
                    @Override // com.google.android.gms.internal.measurement.zzjt
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final /* synthetic */ Object mo43189zyhKqkFVOX() {
                        return this.f46460zyhKqkFVOX.m43201RSAaYb(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ String m43201RSAaYb(String str) {
        return zzjf.m43178zyhKqkFVOX(((Context) AbstractC0342Vc.m19211fZsNJMl(this.f46464zyhKqkFVOX)).getContentResolver(), str, null);
    }

    public zzjx(Context context) {
        this.f46463ixm = false;
        this.f46464zyhKqkFVOX = context;
        this.f46462EcrQTnpuWeUzy = new zzjv(this, null);
    }
}
