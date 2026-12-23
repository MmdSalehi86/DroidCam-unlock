package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.collection.ArrayMap;
import com.dev47apps.obsdroidcam.AbstractC0342Vc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkn implements zzju {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Map f46489jtfZsNJMlC = new ArrayMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SharedPreferences.OnSharedPreferenceChangeListener f46490EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile Map f46491RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SharedPreferences f46493zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f46492ixm = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f46494oBRSAaY = new ArrayList();

    public zzkn(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f46493zyhKqkFVOX = sharedPreferences;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized void m43215EcrQTnpuWeUzy() {
        try {
            Map map = f46489jtfZsNJMlC;
            for (zzkn zzknVar : map.values()) {
                zzknVar.f46493zyhKqkFVOX.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) AbstractC0342Vc.m19211fZsNJMl(zzknVar.f46490EcrQTnpuWeUzy));
            }
            map.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzkn m43216zyhKqkFVOX(Context context, String str, Runnable runnable) {
        final zzkn zzknVar;
        SharedPreferences sharedPreferencesM42348zyhKqkFVOX;
        if (zzjm.m43186zyhKqkFVOX() && !str.startsWith("direct_boot:") && !zzjm.m43185ixm(context)) {
            return null;
        }
        synchronized (zzkn.class) {
            Map map = f46489jtfZsNJMlC;
            zzknVar = (zzkn) map.get(str);
            if (zzknVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (zzjm.m43186zyhKqkFVOX()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesM42348zyhKqkFVOX = zzcf.m42348zyhKqkFVOX(context, str.substring(12), 0, zzcb.f46241zyhKqkFVOX);
                    } else {
                        sharedPreferencesM42348zyhKqkFVOX = zzcf.m42348zyhKqkFVOX(context, str, 0, zzcb.f46241zyhKqkFVOX);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    zzknVar = new zzkn(sharedPreferencesM42348zyhKqkFVOX, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.zzkm
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f46488hKqkFVOX.m43217ixm(sharedPreferences, str2);
                        }
                    };
                    zzknVar.f46490EcrQTnpuWeUzy = onSharedPreferenceChangeListener;
                    zzknVar.f46493zyhKqkFVOX.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, zzknVar);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return zzknVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzju
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final Object mo43193sNJMlCixm(String str) {
        Map<String, ?> map = this.f46491RSAaYb;
        if (map == null) {
            synchronized (this.f46492ixm) {
                try {
                    map = this.f46491RSAaYb;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f46493zyhKqkFVOX.getAll();
                            this.f46491RSAaYb = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m43217ixm(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f46492ixm) {
            this.f46491RSAaYb = null;
            zzkl.m43213ixm();
        }
        synchronized (this) {
            try {
                Iterator it = this.f46494oBRSAaY.iterator();
                while (it.hasNext()) {
                    ((zzjr) it.next()).m43196zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
