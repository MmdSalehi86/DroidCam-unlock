package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbif extends zzbih {
    public zzbif(int i, String str, Float f, Float f2) {
        super(1, str, f, f2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo31351EcrQTnpuWeUzy(SharedPreferences.Editor editor, Object obj) {
        editor.putFloat(m31363oBRSAaY(), ((Float) obj).floatValue());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo31352RSAaYb(SharedPreferences sharedPreferences) {
        return Float.valueOf(sharedPreferences.getFloat(m31363oBRSAaY(), ((Float) m31361jtfZsNJMlC()).floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo31353ixm(JSONObject jSONObject) {
        return Float.valueOf((float) jSONObject.optDouble(m31363oBRSAaY(), ((Float) m31361jtfZsNJMlC()).floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo31354zyhKqkFVOX(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) ? Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY()))) : (Float) m31361jtfZsNJMlC();
    }
}
