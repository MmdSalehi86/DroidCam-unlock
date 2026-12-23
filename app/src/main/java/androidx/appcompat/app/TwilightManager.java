package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class TwilightManager {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TwilightManager f473RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LocationManager f474EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TwilightState f475ixm = new TwilightState();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f476zyhKqkFVOX;

    public static class TwilightState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f477EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f478zyhKqkFVOX;
    }

    public TwilightManager(Context context, LocationManager locationManager) {
        this.f476zyhKqkFVOX = context;
        this.f474EcrQTnpuWeUzy = locationManager;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static TwilightManager m511zyhKqkFVOX(Context context) {
        if (f473RSAaYb == null) {
            Context applicationContext = context.getApplicationContext();
            f473RSAaYb = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f473RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Location m512EcrQTnpuWeUzy() {
        Location locationM514ixm = PermissionChecker.m4084EcrQTnpuWeUzy(this.f476zyhKqkFVOX, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m514ixm("network") : null;
        Location locationM514ixm2 = PermissionChecker.m4084EcrQTnpuWeUzy(this.f476zyhKqkFVOX, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m514ixm("gps") : null;
        if (locationM514ixm2 == null || locationM514ixm == null) {
            return locationM514ixm2 != null ? locationM514ixm2 : locationM514ixm;
        }
        return locationM514ixm2.getTime() > locationM514ixm.getTime() ? locationM514ixm2 : locationM514ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Location m514ixm(String str) {
        try {
            if (this.f474EcrQTnpuWeUzy.isProviderEnabled(str)) {
                return this.f474EcrQTnpuWeUzy.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m515jtfZsNJMlC(Location location) {
        long j;
        TwilightState twilightState = this.f475ixm;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TwilightCalculator twilightCalculatorM509EcrQTnpuWeUzy = TwilightCalculator.m509EcrQTnpuWeUzy();
        twilightCalculatorM509EcrQTnpuWeUzy.m510zyhKqkFVOX(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        twilightCalculatorM509EcrQTnpuWeUzy.m510zyhKqkFVOX(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = twilightCalculatorM509EcrQTnpuWeUzy.f471ixm == 1;
        long j2 = twilightCalculatorM509EcrQTnpuWeUzy.f470EcrQTnpuWeUzy;
        long j3 = twilightCalculatorM509EcrQTnpuWeUzy.f472zyhKqkFVOX;
        twilightCalculatorM509EcrQTnpuWeUzy.m510zyhKqkFVOX(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j4 = twilightCalculatorM509EcrQTnpuWeUzy.f470EcrQTnpuWeUzy;
        if (j2 == -1 || j3 == -1) {
            j = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j3) {
                j2 = j4;
            } else if (jCurrentTimeMillis > j2) {
                j2 = j3;
            }
            j = j2 + 60000;
        }
        twilightState.f478zyhKqkFVOX = z;
        twilightState.f477EcrQTnpuWeUzy = j;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m516oBRSAaY() {
        return this.f475ixm.f477EcrQTnpuWeUzy > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m513RSAaYb() {
        TwilightState twilightState = this.f475ixm;
        if (m516oBRSAaY()) {
            return twilightState.f478zyhKqkFVOX;
        }
        Location locationM512EcrQTnpuWeUzy = m512EcrQTnpuWeUzy();
        if (locationM512EcrQTnpuWeUzy != null) {
            m515jtfZsNJMlC(locationM512EcrQTnpuWeUzy);
            return twilightState.f478zyhKqkFVOX;
        }
        Log.i("TwilightManager", KLiisXuGtUW.xHiAn);
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
