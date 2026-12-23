package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventParameters;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzfsa implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfqg f39824EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzfsc f39825RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzdfg f39826ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f39827zyhKqkFVOX;

    public zzfsa(zzfsc zzfscVar, zzfpw zzfpwVar, zzfqg zzfqgVar, zzdfg zzdfgVar) {
        this.f39827zyhKqkFVOX = zzfpwVar;
        this.f39824EcrQTnpuWeUzy = zzfqgVar;
        this.f39826ixm = zzdfgVar;
        Objects.requireNonNull(zzfscVar);
        this.f39825RSAaYb = zzfscVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        int i;
        zzfpw zzfpwVar = this.f39827zyhKqkFVOX;
        com.google.android.gms.ads.internal.util.client.zzt zztVar = (com.google.android.gms.ads.internal.util.client.zzt) obj;
        if (zzfpwVar != null) {
            zzfpwVar.mo35922vIEcrQTnpuWeU(zztVar == com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
            zzfqg zzfqgVar = this.f39824EcrQTnpuWeUzy;
            if (zzfqgVar == null) {
                this.f39825RSAaYb.m36129oBRSAaY().m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
            } else {
                zzfqgVar.m35994zyhKqkFVOX(zzfpwVar);
                zzfqgVar.m35993puWeUzyhK();
            }
        }
        zzdfg zzdfgVar = this.f39826ixm;
        if (zzdfgVar != null) {
            String strM27067zyhKqkFVOX = this.f39825RSAaYb.m36126RSAaYb().m27067zyhKqkFVOX();
            if (TextUtils.isEmpty(strM27067zyhKqkFVOX)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM27067zyhKqkFVOX);
                Parcelable.Creator<com.google.android.gms.ads.internal.client.zzt> creator = com.google.android.gms.ads.internal.client.zzt.CREATOR;
                String strOptString = jSONObject.optString("type");
                String strOptString2 = jSONObject.optString("precision");
                String strOptString3 = jSONObject.optString(AppLovinEventParameters.REVENUE_CURRENCY);
                long jOptLong = jSONObject.optLong("value", 0L);
                int iHashCode = strOptString.hashCode();
                int i2 = 3;
                if (iHashCode != 66934) {
                    if (iHashCode != 66944) {
                        if (iHashCode == 1349395245 && strOptString.equals("ONE_PIXEL")) {
                            jOptLong /= 1000;
                            i = 3;
                        } else {
                            i = 0;
                        }
                    } else if (strOptString.equals("CPM")) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                } else if (strOptString.equals("CPC")) {
                    i = 2;
                } else {
                    i = 0;
                }
                int iHashCode2 = strOptString2.hashCode();
                if (iHashCode2 != -2131980260) {
                    if (iHashCode2 != 399232571) {
                        if (iHashCode2 == 1271254246 && strOptString2.equals("PUBLISHER_PROVIDED")) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                    } else if (!strOptString2.equals("PRECISE")) {
                        i2 = 0;
                    }
                } else if (strOptString2.equals("ESTIMATED")) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                zzdfgVar.m33645GPDjtfZsNJ(new com.google.android.gms.ads.internal.client.zzt(i, i2, strOptString3, jOptLong));
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "UrlPinger.pingUrl");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        zzfpw zzfpwVar = this.f39827zyhKqkFVOX;
        if (zzfpwVar == null) {
            return;
        }
        zzfpwVar.mo35922vIEcrQTnpuWeU(false);
        zzfqg zzfqgVar = this.f39824EcrQTnpuWeUzy;
        if (zzfqgVar != null) {
            zzfqgVar.m35994zyhKqkFVOX(zzfpwVar);
            zzfqgVar.m35993puWeUzyhK();
        } else {
            zzfsc zzfscVar = this.f39825RSAaYb;
            zzfscVar.m36129oBRSAaY().m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
        }
    }
}
