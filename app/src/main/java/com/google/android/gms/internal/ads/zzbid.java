package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbid extends zzbih {
    public zzbid(int i, String str, Integer num, Integer num2) {
        super(1, str, num, num2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo31351EcrQTnpuWeUzy(SharedPreferences.Editor editor, Object obj) {
        editor.putInt(m31363oBRSAaY(), ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo31352RSAaYb(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt(m31363oBRSAaY(), ((Integer) m31361jtfZsNJMlC()).intValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo31353ixm(JSONObject jSONObject) {
        return Integer.valueOf(jSONObject.optInt(m31363oBRSAaY(), ((Integer) m31361jtfZsNJMlC()).intValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo31354zyhKqkFVOX(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) ? Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY()))) : (Integer) m31361jtfZsNJMlC();
    }
}
