package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbig extends zzbih {
    public zzbig(int i, String str, String str2, String str3) {
        super(1, str, str2, str3, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo31351EcrQTnpuWeUzy(SharedPreferences.Editor editor, Object obj) {
        editor.putString(m31363oBRSAaY(), (String) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo31352RSAaYb(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString(m31363oBRSAaY(), (String) m31361jtfZsNJMlC());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo31353ixm(JSONObject jSONObject) {
        return jSONObject.optString(m31363oBRSAaY(), (String) m31361jtfZsNJMlC());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo31354zyhKqkFVOX(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) ? bundle.getString("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) : (String) m31361jtfZsNJMlC();
    }
}
