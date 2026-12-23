package androidx.core.location;

import android.location.LocationRequest;
import android.os.Build;
import androidx.core.util.TimeUtils;
import com.dev47apps.obsdroidcam.D3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequestCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f5035EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f5036RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f5037ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f5038zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float f5039jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long f5040qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f5041oBRSAaY;

    public static class Api19Impl {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Method f5042EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Method f5043RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Method f5044ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Class f5045zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static Method f5046jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Method f5047oBRSAaY;

        private Api19Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Object m4517zyhKqkFVOX(LocationRequestCompat locationRequestCompat, String str) {
            try {
                if (f5045zyhKqkFVOX == null) {
                    f5045zyhKqkFVOX = Class.forName("android.location.LocationRequest");
                }
                Method method = f5042EcrQTnpuWeUzy;
                Class<?> cls = Long.TYPE;
                if (method == null) {
                    Method declaredMethod = f5045zyhKqkFVOX.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                    f5042EcrQTnpuWeUzy = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f5042EcrQTnpuWeUzy.invoke(null, str, Long.valueOf(locationRequestCompat.m4508EcrQTnpuWeUzy()), Float.valueOf(locationRequestCompat.m4516oBRSAaY()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                Method method2 = f5044ixm;
                Class<?> cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = f5045zyhKqkFVOX.getDeclaredMethod("setQuality", cls2);
                    f5044ixm = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f5044ixm.invoke(objInvoke, Integer.valueOf(locationRequestCompat.m4515qkFVOXoBRSAaY()));
                if (f5043RSAaYb == null) {
                    Method declaredMethod3 = f5045zyhKqkFVOX.getDeclaredMethod("setFastestInterval", cls);
                    f5043RSAaYb = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f5043RSAaYb.invoke(objInvoke, Long.valueOf(locationRequestCompat.m4514jtfZsNJMlC()));
                if (locationRequestCompat.m4509RSAaYb() < Integer.MAX_VALUE) {
                    if (f5047oBRSAaY == null) {
                        Method declaredMethod4 = f5045zyhKqkFVOX.getDeclaredMethod("setNumUpdates", cls2);
                        f5047oBRSAaY = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f5047oBRSAaY.invoke(objInvoke, Integer.valueOf(locationRequestCompat.m4509RSAaYb()));
                }
                if (locationRequestCompat.m4513zyhKqkFVOX() < Long.MAX_VALUE) {
                    if (f5046jtfZsNJMlC == null) {
                        Method declaredMethod5 = f5045zyhKqkFVOX.getDeclaredMethod("setExpireIn", cls);
                        f5046jtfZsNJMlC = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f5046jtfZsNJMlC.invoke(objInvoke, Long.valueOf(locationRequestCompat.m4513zyhKqkFVOX()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    public static class Api31Impl {
        private Api31Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static LocationRequest m4518zyhKqkFVOX(LocationRequestCompat locationRequestCompat) {
            return new LocationRequest.Builder(locationRequestCompat.m4508EcrQTnpuWeUzy()).setQuality(locationRequestCompat.m4515qkFVOXoBRSAaY()).setMinUpdateIntervalMillis(locationRequestCompat.m4514jtfZsNJMlC()).setDurationMillis(locationRequestCompat.m4513zyhKqkFVOX()).setMaxUpdates(locationRequestCompat.m4509RSAaYb()).setMinUpdateDistanceMeters(locationRequestCompat.m4516oBRSAaY()).setMaxUpdateDelayMillis(locationRequestCompat.m4511ixm()).build();
        }
    }

    public static final class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Quality {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequestCompat)) {
            return false;
        }
        LocationRequestCompat locationRequestCompat = (LocationRequestCompat) obj;
        return this.f5038zyhKqkFVOX == locationRequestCompat.f5038zyhKqkFVOX && this.f5035EcrQTnpuWeUzy == locationRequestCompat.f5035EcrQTnpuWeUzy && this.f5037ixm == locationRequestCompat.f5037ixm && this.f5036RSAaYb == locationRequestCompat.f5036RSAaYb && this.f5041oBRSAaY == locationRequestCompat.f5041oBRSAaY && Float.compare(locationRequestCompat.f5039jtfZsNJMlC, this.f5039jtfZsNJMlC) == 0 && this.f5040qkFVOXoBRSAaY == locationRequestCompat.f5040qkFVOXoBRSAaY;
    }

    public int hashCode() {
        int i = this.f5038zyhKqkFVOX * 31;
        long j = this.f5035EcrQTnpuWeUzy;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f5037ixm;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f5035EcrQTnpuWeUzy != Long.MAX_VALUE) {
            sb.append("@");
            TimeUtils.m4764oBRSAaY(this.f5035EcrQTnpuWeUzy, sb);
            int i = this.f5038zyhKqkFVOX;
            if (i == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i == 102) {
                sb.append(" BALANCED");
            } else if (i == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        if (this.f5036RSAaYb != Long.MAX_VALUE) {
            sb.append(", duration=");
            TimeUtils.m4764oBRSAaY(this.f5036RSAaYb, sb);
        }
        if (this.f5041oBRSAaY != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f5041oBRSAaY);
        }
        long j = this.f5037ixm;
        if (j != -1 && j < this.f5035EcrQTnpuWeUzy) {
            sb.append(", minUpdateInterval=");
            TimeUtils.m4764oBRSAaY(this.f5037ixm, sb);
        }
        if (this.f5039jtfZsNJMlC > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f5039jtfZsNJMlC);
        }
        if (this.f5040qkFVOXoBRSAaY / 2 > this.f5035EcrQTnpuWeUzy) {
            sb.append(", maxUpdateDelay=");
            TimeUtils.m4764oBRSAaY(this.f5040qkFVOXoBRSAaY, sb);
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m4508EcrQTnpuWeUzy() {
        return this.f5035EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m4509RSAaYb() {
        return this.f5041oBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public LocationRequest m4510lCixm(String str) {
        return Build.VERSION.SDK_INT >= 31 ? m4512puWeUzyhK() : D3.m17221zyhKqkFVOX(Api19Impl.m4517zyhKqkFVOX(this, str));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long m4511ixm() {
        return this.f5040qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public LocationRequest m4512puWeUzyhK() {
        return Api31Impl.m4518zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m4513zyhKqkFVOX() {
        return this.f5036RSAaYb;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long m4514jtfZsNJMlC() {
        long j = this.f5037ixm;
        return j == -1 ? this.f5035EcrQTnpuWeUzy : j;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m4515qkFVOXoBRSAaY() {
        return this.f5038zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float m4516oBRSAaY() {
        return this.f5039jtfZsNJMlC;
    }
}
