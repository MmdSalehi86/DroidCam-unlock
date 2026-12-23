package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import com.google.android.gms.internal.ads.zzbih;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzgua;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CsiParamDefaults {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f25010EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final PackageInfo f25011RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f25012ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f25013zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final DeviceTierManager f25014jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f25015oBRSAaY;

    public CsiParamDefaults(Context context, VersionInfoParcel versionInfoParcel, PackageInfo packageInfo, String str, DeviceTierManager deviceTierManager) {
        this.f25013zyhKqkFVOX = context;
        this.f25010EcrQTnpuWeUzy = context.getPackageName();
        this.f25012ixm = versionInfoParcel.f24340hKqkFVOX;
        this.f25011RSAaYb = packageInfo;
        this.f25015oBRSAaY = str;
        this.f25014jtfZsNJMlC = deviceTierManager;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m27740zyhKqkFVOX(Map map) {
        PackageInfo packageInfo;
        map.put("s", "gmob_sdk");
        map.put("v", "3");
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        zzt.m27416qkFVOXoBRSAaY();
        map.put("device", zzs.m27284SAaYbLdH());
        map.put("app", this.f25010EcrQTnpuWeUzy);
        zzt.m27416qkFVOXoBRSAaY();
        Context context = this.f25013zyhKqkFVOX;
        map.put("is_lite_sdk", true != zzs.m27298puWeUzyhK(context) ? "0" : "1");
        zzbih zzbihVar = zzbiq.f30016zyhKqkFVOX;
        List listM31368jtfZsNJMlC = zzba.m26566EcrQTnpuWeUzy().m31368jtfZsNJMlC();
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29894RSAaY)).booleanValue()) {
            listM31368jtfZsNJMlC.addAll(zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32255puWeUzyhK());
        }
        map.put("e", TextUtils.join(",", listM31368jtfZsNJMlC));
        map.put("sdkVersion", this.f25012ixm);
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30096xee454cfb)).booleanValue()) {
            zzt.m27416qkFVOXoBRSAaY();
            map.put("is_bstar", true != zzs.m27313oBRSAaY(context) ? "0" : "1");
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29674KqkFVOX)).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30183MlCixm)).booleanValue()) {
                map.put("plugin", zzgua.m37411zyhKqkFVOX(zzt.m27393DjtfZs().m32283AaYbLdHgwGPDjtfZ()));
            }
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29600hKqkFVOXoB)).booleanValue()) {
            map.put("uev", zzgua.m37411zyhKqkFVOX(this.f25015oBRSAaY));
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29831QTnpuWeUz)).booleanValue()) {
            map.put("mem_tier", this.f25014jtfZsNJMlC.m27602zyhKqkFVOX().name());
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29635gwGPDjtf)).booleanValue()) {
            map.put("proc_tier", this.f25014jtfZsNJMlC.m27599EcrQTnpuWeUzy().name());
        }
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30175EcrQTnpuWeU)).booleanValue() || (packageInfo = this.f25011RSAaYb) == null) {
            return;
        }
        map.put("vc", String.valueOf(packageInfo.versionCode));
        map.put("vn", String.valueOf(packageInfo.versionName));
    }
}
