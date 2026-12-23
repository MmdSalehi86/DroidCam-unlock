package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class DrawableUtils {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f1345zyhKqkFVOX = {R.attr.state_checked};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f1343EcrQTnpuWeUzy = new int[0];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Rect f1344ixm = new Rect();

    public static class Api18Impl {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final Method f1346EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Field f1347RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Field f1348ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final boolean f1349zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final Field f1350jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final Field f1351oBRSAaY;

        /* JADX WARN: Code duplicated, block: B:25:0x004b  */
        /* JADX WARN: Code duplicated, block: B:26:0x0058  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField(RUOsaeAVubb.ERg);
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            f1346EcrQTnpuWeUzy = method;
                            f1348ixm = field;
                            f1347RSAaYb = field2;
                            f1351oBRSAaY = field3;
                            f1350jtfZsNJMlC = field4;
                            f1349zyhKqkFVOX = true;
                            return;
                        }
                        f1346EcrQTnpuWeUzy = null;
                        f1348ixm = null;
                        f1347RSAaYb = null;
                        f1351oBRSAaY = null;
                        f1350jtfZsNJMlC = null;
                        f1349zyhKqkFVOX = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            f1346EcrQTnpuWeUzy = method;
                            f1348ixm = field;
                            f1347RSAaYb = field2;
                            f1351oBRSAaY = field3;
                            f1350jtfZsNJMlC = field4;
                            f1349zyhKqkFVOX = true;
                            return;
                        }
                        f1346EcrQTnpuWeUzy = null;
                        f1348ixm = null;
                        f1347RSAaYb = null;
                        f1351oBRSAaY = null;
                        f1350jtfZsNJMlC = null;
                        f1349zyhKqkFVOX = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            f1346EcrQTnpuWeUzy = method;
                            f1348ixm = field;
                            f1347RSAaYb = field2;
                            f1351oBRSAaY = field3;
                            f1350jtfZsNJMlC = field4;
                            f1349zyhKqkFVOX = true;
                            return;
                        }
                        f1346EcrQTnpuWeUzy = null;
                        f1348ixm = null;
                        f1347RSAaYb = null;
                        f1351oBRSAaY = null;
                        f1350jtfZsNJMlC = null;
                        f1349zyhKqkFVOX = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f1346EcrQTnpuWeUzy = method;
                        f1348ixm = field;
                        f1347RSAaYb = field2;
                        f1351oBRSAaY = field3;
                        f1350jtfZsNJMlC = field4;
                        f1349zyhKqkFVOX = true;
                        return;
                    }
                    f1346EcrQTnpuWeUzy = null;
                    f1348ixm = null;
                    f1347RSAaYb = null;
                    f1351oBRSAaY = null;
                    f1350jtfZsNJMlC = null;
                    f1349zyhKqkFVOX = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f1346EcrQTnpuWeUzy = method;
                        f1348ixm = field;
                        f1347RSAaYb = field2;
                        f1351oBRSAaY = field3;
                        f1350jtfZsNJMlC = field4;
                        f1349zyhKqkFVOX = true;
                        return;
                    }
                    f1346EcrQTnpuWeUzy = null;
                    f1348ixm = null;
                    f1347RSAaYb = null;
                    f1351oBRSAaY = null;
                    f1350jtfZsNJMlC = null;
                    f1349zyhKqkFVOX = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f1346EcrQTnpuWeUzy = method;
                        f1348ixm = field;
                        f1347RSAaYb = field2;
                        f1351oBRSAaY = field3;
                        f1350jtfZsNJMlC = field4;
                        f1349zyhKqkFVOX = true;
                        return;
                    }
                    f1346EcrQTnpuWeUzy = null;
                    f1348ixm = null;
                    f1347RSAaYb = null;
                    f1351oBRSAaY = null;
                    f1350jtfZsNJMlC = null;
                    f1349zyhKqkFVOX = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z) {
                f1346EcrQTnpuWeUzy = method;
                f1348ixm = field;
                f1347RSAaYb = field2;
                f1351oBRSAaY = field3;
                f1350jtfZsNJMlC = field4;
                f1349zyhKqkFVOX = true;
                return;
            }
            f1346EcrQTnpuWeUzy = null;
            f1348ixm = null;
            f1347RSAaYb = null;
            f1351oBRSAaY = null;
            f1350jtfZsNJMlC = null;
            f1349zyhKqkFVOX = false;
        }

        private Api18Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Rect m1261zyhKqkFVOX(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f1349zyhKqkFVOX) {
                try {
                    Object objInvoke = f1346EcrQTnpuWeUzy.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f1348ixm.getInt(objInvoke), f1347RSAaYb.getInt(objInvoke), f1351oBRSAaY.getInt(objInvoke), f1350jtfZsNJMlC.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return DrawableUtils.f1344ixm;
        }
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Insets m1262zyhKqkFVOX(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    private DrawableUtils() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m1256EcrQTnpuWeUzy(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m1258ixm(drawable);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Rect m1257RSAaYb(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return Api18Impl.m1261zyhKqkFVOX(DrawableCompat.m4346zyhKqkFVOX(drawable));
        }
        Insets insetsM1262zyhKqkFVOX = Api29Impl.m1262zyhKqkFVOX(drawable);
        return new Rect(insetsM1262zyhKqkFVOX.left, insetsM1262zyhKqkFVOX.top, insetsM1262zyhKqkFVOX.right, insetsM1262zyhKqkFVOX.bottom);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m1258ixm(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f1345zyhKqkFVOX);
        } else {
            drawable.setState(f1343EcrQTnpuWeUzy);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m1259zyhKqkFVOX(Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static PorterDuff.Mode m1260oBRSAaY(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
