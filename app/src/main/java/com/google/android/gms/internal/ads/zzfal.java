package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.applovin.sdk.AppLovinMediationProvider;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfal implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final PackageInfo f38690EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f38691ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfky f38692zyhKqkFVOX;

    public zzfal(zzfky zzfkyVar, PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.f38692zyhKqkFVOX = zzfkyVar;
        this.f38690EcrQTnpuWeUzy = packageInfo;
        this.f38691ixm = zzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ea  */
    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        zzfky zzfkyVar = this.f38692zyhKqkFVOX;
        ArrayList<String> arrayList = zzfkyVar.f39452puWeUzyhK;
        Bundle bundle = (Bundle) obj;
        if (arrayList == null) {
            return;
        }
        if (arrayList.isEmpty()) {
            bundle.putInt("native_version", 0);
            return;
        }
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", zzfkyVar.f39444lCixm);
        zzblt zzbltVar = zzfkyVar.f39442fZsNJMl;
        if (zzbltVar != null) {
            String str2 = "any";
            if (zzbltVar.f30674hKqkFVOX > 3) {
                bundle.putBoolean("enable_native_media_orientation", true);
                int i = zzbltVar.f30664lCixm;
                if (i == 1) {
                    str = "any";
                } else if (i == 2) {
                    str = "landscape";
                } else if (i != 3) {
                    str = i != 4 ? AppLovinMediationProvider.UNKNOWN : "square";
                } else {
                    str = "portrait";
                }
                if (!AppLovinMediationProvider.UNKNOWN.equals(str)) {
                    bundle.putString("native_media_orientation", str);
                }
            }
            int i2 = zzbltVar.f30666VOXoBRSAa;
            if (i2 != 0) {
                if (i2 != 1) {
                    str2 = i2 != 2 ? AppLovinMediationProvider.UNKNOWN : "landscape";
                } else {
                    str2 = "portrait";
                }
            }
            if (!AppLovinMediationProvider.UNKNOWN.equals(str2)) {
                bundle.putString("native_image_orientation", str2);
            }
            bundle.putBoolean("native_multiple_images", zzbltVar.f30667RSAaY);
            bundle.putBoolean("use_custom_mute", zzbltVar.f30668zyhKqkFVO);
            int i3 = zzbltVar.f30669ZsNJMlCixm;
            if (i3 != 0) {
                bundle.putBoolean("sccg_tap", zzbltVar.f30665EcrQTnpuWeU);
                bundle.putInt("sccg_dir", i3);
            }
        }
        PackageInfo packageInfo = this.f38690EcrQTnpuWeUzy;
        int i4 = packageInfo != null ? packageInfo.versionCode : 0;
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.f38691ixm;
        if (i4 > zzgVar.mo27250oBRSAaY()) {
            zzgVar.mo27249zyhKqkFVOX();
            zzgVar.mo27238EcrQTnpuWeUz(i4);
        }
        JSONObject jSONObjectMo27232RSAaYbLdHgwGP = zzgVar.mo27232RSAaYbLdHgwGP();
        String string = null;
        if (jSONObjectMo27232RSAaYbLdHgwGP != null && (jSONArrayOptJSONArray = jSONObjectMo27232RSAaYbLdHgwGP.optJSONArray(zzfkyVar.f39459qkFVOXoBRSAaY)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i5 = zzfkyVar.f39440DjtfZs;
        if (i5 > 1) {
            bundle.putInt("max_num_ads", i5);
        }
        zzbsb zzbsbVar = zzfkyVar.f39439EcrQTnpuWeUzy;
        if (zzbsbVar != null) {
            String str3 = zzbsbVar.f30832VOXoBRSAa;
            if (TextUtils.isEmpty(str3)) {
                String str4 = "p";
                if (zzbsbVar.f30835hKqkFVOX >= 2) {
                    int i6 = zzbsbVar.f30833RSAaY;
                    if (i6 == 2 || i6 != 3) {
                        str4 = "l";
                    }
                } else {
                    int i7 = zzbsbVar.f30834EcrQTnpuWeUz;
                    if (i7 == 1) {
                        str4 = "l";
                    } else if (i7 != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 41);
                        sb.append("Instream ad video aspect ratio ");
                        sb.append(i7);
                        sb.append(" is wrong.");
                        com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(sb.toString());
                        str4 = "l";
                    }
                }
                bundle.putString("ia_var", str4);
            } else {
                bundle.putString("ad_tag", str3);
            }
            bundle.putBoolean("instr", true);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29946oBRSAaYbLdHgwGPDj)).booleanValue() || zzbltVar == null) {
            return;
        }
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzbltVar.f30673jtfZsNJMlC;
        if (zzfwVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("startMuted", zzfwVar.f24141hKqkFVOX);
            bundle2.putBoolean("clickToExpandRequested", zzfwVar.f24139VOXoBRSAa);
            bundle2.putBoolean("customControlsRequested", zzfwVar.f24140EcrQTnpuWeUz);
            bundle.putBundle("video", bundle2);
        }
        bundle.putBoolean("disable_image_loading", zzbltVar.f30671EcrQTnpuWeUz);
        bundle.putInt(IlwauBJaofeFM.NXmDgULbopGYvMP, zzbltVar.f30672LdHgwGPDjtfZsNJM);
    }
}
