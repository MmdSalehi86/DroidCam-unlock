package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbie extends zzbih {
    public zzbie(int i, String str, Long l, Long l2) {
        super(1, str, l, l2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo31351EcrQTnpuWeUzy(SharedPreferences.Editor editor, Object obj) {
        editor.putLong(m31363oBRSAaY(), ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo31352RSAaYb(SharedPreferences sharedPreferences) {
        return Long.valueOf(sharedPreferences.getLong(m31363oBRSAaY(), ((Long) m31361jtfZsNJMlC()).longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo31353ixm(JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(m31363oBRSAaY(), ((Long) m31361jtfZsNJMlC()).longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo31354zyhKqkFVOX(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) ? Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY()))) : (Long) m31361jtfZsNJMlC();
    }
}
