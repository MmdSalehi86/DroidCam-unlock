package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbia;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkv;
import com.google.android.gms.internal.ads.zzgww;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zza {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ApplicationInfo f24820EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f24821RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f24822ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f24823zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final JSONObject f24825oBRSAaY = new JSONObject();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicBoolean f24824jtfZsNJMlC = new AtomicBoolean(false);

    public zza(Context context, zzbia zzbiaVar, List list, VersionInfoParcel versionInfoParcel) {
        this.f24823zyhKqkFVOX = context;
        this.f24820EcrQTnpuWeUzy = context.getApplicationInfo();
        this.f24822ixm = list;
        this.f24821RSAaYb = versionInfoParcel;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final JSONObject m27616EcrQTnpuWeUzy() {
        if (!this.f24824jtfZsNJMlC.get()) {
            m27617zyhKqkFVOX(null);
        }
        return this.f24825oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27617zyhKqkFVOX(WebView webView) {
        if (this.f24824jtfZsNJMlC.getAndSet(true)) {
            return;
        }
        PackageInfo packageInfoM28794jtfZsNJMlC = null;
        try {
            ApplicationInfo applicationInfo = this.f24820EcrQTnpuWeUzy;
            if (applicationInfo != null) {
                packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(this.f24823zyhKqkFVOX).m28794jtfZsNJMlC(applicationInfo.packageName, 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfoM28794jtfZsNJMlC != null) {
            try {
                JSONObject jSONObject = this.f24825oBRSAaY;
                jSONObject.put("vc", packageInfoM28794jtfZsNJMlC.versionCode);
                jSONObject.put("vnm", packageInfoM28794jtfZsNJMlC.versionName);
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "PawAppSignalGenerator.initialize");
            }
        }
        ApplicationInfo applicationInfo2 = this.f24820EcrQTnpuWeUzy;
        if (applicationInfo2 != null) {
            this.f24825oBRSAaY.put("pn", applicationInfo2.packageName);
        }
        JSONObject jSONObject2 = this.f24825oBRSAaY;
        List list = this.f24822ixm;
        ArrayList arrayList = new ArrayList();
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30026PDjtfZsNJMlC)).split(",", -1)) {
            if (list.contains(str)) {
                arrayList.add(str);
            }
        }
        jSONObject2.put("eid", arrayList);
        jSONObject2.put("js", this.f24821RSAaYb.f24340hKqkFVOX);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject2.get(next);
            if (obj != null) {
                jSONObject2.put(next, Base64.encodeToString(obj.toString().getBytes(), 2));
            }
        }
        if (((Boolean) zzbkv.f30575EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue() && WebViewFeature.m15540zyhKqkFVOX("DOCUMENT_START_SCRIPT") && webView != null) {
            WebViewCompat.m15534zyhKqkFVOX(webView, String.format(Locale.getDefault(), (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30070fZsNJMlCixm), m27616EcrQTnpuWeUzy()), zzgww.m37588EcrQTnpuWeU("*"));
        }
    }
}
