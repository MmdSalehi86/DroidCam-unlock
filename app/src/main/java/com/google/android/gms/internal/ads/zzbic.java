package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbic extends zzbih {
    public zzbic(int i, String str, Boolean bool, Boolean bool2) {
        super(i, str, bool, bool2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void mo31351EcrQTnpuWeUzy(SharedPreferences.Editor editor, Object obj) {
        editor.putBoolean(m31363oBRSAaY(), ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo31352RSAaYb(SharedPreferences sharedPreferences) {
        return Boolean.valueOf(sharedPreferences.getBoolean(m31363oBRSAaY(), ((Boolean) m31361jtfZsNJMlC()).booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo31353ixm(JSONObject jSONObject) {
        return Boolean.valueOf(jSONObject.optBoolean(m31363oBRSAaY(), ((Boolean) m31361jtfZsNJMlC()).booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbih
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo31354zyhKqkFVOX(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY())) ? Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(m31363oBRSAaY()))) : (Boolean) m31361jtfZsNJMlC();
    }
}
