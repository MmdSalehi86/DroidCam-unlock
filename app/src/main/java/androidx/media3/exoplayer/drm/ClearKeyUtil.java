package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class ClearKeyUtil {
    private ClearKeyUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m10106EcrQTnpuWeUzy(byte[] bArr) {
        if (Util.f8239zyhKqkFVOX >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.m8376Cixm(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m10107RSAaYb(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m10107RSAaYb(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return Util.m8377xm(sb.toString());
        } catch (JSONException e) {
            Log.m8163RSAaYb("ClearKeyUtil", "Failed to adjust response data: " + Util.m8376Cixm(bArr), e);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m10107RSAaYb(String str) {
        return str.replace('-', '+').replace('_', '/');
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m10108ixm(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m10109zyhKqkFVOX(byte[] bArr) {
        return Util.f8239zyhKqkFVOX >= 27 ? bArr : Util.m8377xm(m10108ixm(Util.m8376Cixm(bArr)));
    }
}
