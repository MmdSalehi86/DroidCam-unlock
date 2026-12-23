package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.shadow.okio.Segment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final PorterDuff.Mode f4959YbLdHgwGPDjtfZsN = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object f4960EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Parcelable f4961RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public String f4962fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String f4963lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public byte[] f4964ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public PorterDuff.Mode f4965puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f4966zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f4967jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ColorStateList f4968qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f4969oBRSAaY;

    public static class Api23Impl {
        private Api23Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m4384EcrQTnpuWeUzy(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m4396zyhKqkFVOX(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e) {
                Log.e("IconCompat", "Unable to get icon resource", e);
                return 0;
            } catch (NoSuchMethodException e2) {
                Log.e("IconCompat", "Unable to get icon resource", e2);
                return 0;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", "Unable to get icon resource", e3);
                return 0;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static int m4385RSAaYb(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m4395ixm(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e);
                return -1;
            } catch (NoSuchMethodException e2) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e2);
                return -1;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e3);
                return -1;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static IconCompat m4387zyhKqkFVOX(Object obj) {
            Preconditions.m4747puWeUzyhK(obj);
            int iM4385RSAaYb = m4385RSAaYb(obj);
            if (iM4385RSAaYb == 2) {
                return IconCompat.m4366YbLdHgwGPDjtfZsN(null, m4386ixm(obj), m4384EcrQTnpuWeUzy(obj));
            }
            if (iM4385RSAaYb == 4) {
                return IconCompat.m4365puWeUzyhK(m4390oBRSAaY(obj));
            }
            if (iM4385RSAaYb == 6) {
                return IconCompat.m4369oBRSAaY(m4390oBRSAaY(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f4960EcrQTnpuWeUzy = obj;
            return iconCompat;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static Drawable m4388jtfZsNJMlC(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Icon m4389qkFVOXoBRSAaY(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f4966zyhKqkFVOX) {
                case -1:
                    return (Icon) iconCompat.f4960EcrQTnpuWeUzy;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f4960EcrQTnpuWeUzy);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m4379zyhKq(), iconCompat.f4969oBRSAaY);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f4960EcrQTnpuWeUzy, iconCompat.f4969oBRSAaY, iconCompat.f4967jtfZsNJMlC);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f4960EcrQTnpuWeUzy);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.m4360RSAaYb((Bitmap) iconCompat.f4960EcrQTnpuWeUzy, false)) : Api26Impl.m4391EcrQTnpuWeUzy((Bitmap) iconCompat.f4960EcrQTnpuWeUzy);
                    break;
                case 6:
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 30) {
                        iconCreateWithBitmap = Api30Impl.m4397zyhKqkFVOX(iconCompat.m4383zyhKqkFVOX());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m4383zyhKqkFVOX());
                        }
                        InputStream inputStreamM4382OXoBRSAaYbL = iconCompat.m4382OXoBRSAaYbL(context);
                        if (inputStreamM4382OXoBRSAaYbL == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m4383zyhKqkFVOX());
                        }
                        if (i < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m4360RSAaYb(BitmapFactory.decodeStream(inputStreamM4382OXoBRSAaYbL), false));
                        } else {
                            iconCreateWithBitmap = Api26Impl.m4391EcrQTnpuWeUzy(BitmapFactory.decodeStream(inputStreamM4382OXoBRSAaYbL));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f4968qkFVOXoBRSAaY;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f4965puWeUzyhK;
            if (mode != IconCompat.f4959YbLdHgwGPDjtfZsN) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Uri m4390oBRSAaY(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m4394RSAaYb(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e) {
                Log.e("IconCompat", "Unable to get icon uri", e);
                return null;
            } catch (NoSuchMethodException e2) {
                Log.e("IconCompat", "Unable to get icon uri", e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", "Unable to get icon uri", e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static String m4386ixm(Object obj) {
            String str = JmghxPSwNM.nOhAmuGyiVa;
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.m4393EcrQTnpuWeUzy(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e) {
                Log.e("IconCompat", str, e);
                return null;
            } catch (NoSuchMethodException e2) {
                Log.e("IconCompat", str, e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", str, e3);
                return null;
            }
        }
    }

    public static class Api26Impl {
        private Api26Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Icon m4391EcrQTnpuWeUzy(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Drawable m4392zyhKqkFVOX(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }
    }

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static String m4393EcrQTnpuWeUzy(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Uri m4394RSAaYb(Object obj) {
            return ((Icon) obj).getUri();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m4395ixm(Object obj) {
            return ((Icon) obj).getType();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m4396zyhKqkFVOX(Object obj) {
            return ((Icon) obj).getResId();
        }
    }

    public static class Api30Impl {
        private Api30Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Icon m4397zyhKqkFVOX(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconType {
    }

    public IconCompat() {
        this.f4966zyhKqkFVOX = -1;
        this.f4964ixm = null;
        this.f4961RSAaYb = null;
        this.f4969oBRSAaY = 0;
        this.f4967jtfZsNJMlC = 0;
        this.f4968qkFVOXoBRSAaY = null;
        this.f4965puWeUzyhK = f4959YbLdHgwGPDjtfZsN;
        this.f4963lCixm = null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static IconCompat m4359EcrQTnpuWeUzy(Icon icon) {
        return Api23Impl.m4387zyhKqkFVOX(icon);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Bitmap m4360RSAaYb(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static IconCompat m4361fZsNJMl(Context context, int i) {
        ObjectsCompat.m4735ixm(context);
        return m4366YbLdHgwGPDjtfZsN(context.getResources(), context.getPackageName(), i);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static IconCompat m4362lCixm(String str) {
        ObjectsCompat.m4735ixm(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f4960EcrQTnpuWeUzy = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Resources m4363RSAaYbLdHgwGP(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, Segment.SIZE);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static IconCompat m4364ixm(Icon icon) {
        if (Api23Impl.m4385RSAaYb(icon) == 2 && Api23Impl.m4384EcrQTnpuWeUzy(icon) == 0) {
            return null;
        }
        return Api23Impl.m4387zyhKqkFVOX(icon);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static IconCompat m4365puWeUzyhK(Uri uri) {
        ObjectsCompat.m4735ixm(uri);
        return m4362lCixm(uri.toString());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static IconCompat m4366YbLdHgwGPDjtfZsN(Resources resources, String str, int i) {
        ObjectsCompat.m4735ixm(str);
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f4969oBRSAaY = i;
        if (resources != null) {
            try {
                iconCompat.f4960EcrQTnpuWeUzy = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f4960EcrQTnpuWeUzy = str;
        }
        iconCompat.f4962fZsNJMl = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static IconCompat m4367jtfZsNJMlC(String str) {
        ObjectsCompat.m4735ixm(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f4960EcrQTnpuWeUzy = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static IconCompat m4368qkFVOXoBRSAaY(Bitmap bitmap) {
        ObjectsCompat.m4735ixm(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f4960EcrQTnpuWeUzy = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static IconCompat m4369oBRSAaY(Uri uri) {
        ObjectsCompat.m4735ixm(uri);
        return m4367jtfZsNJMlC(uri.toString());
    }

    public String toString() {
        if (this.f4966zyhKqkFVOX == -1) {
            return String.valueOf(this.f4960EcrQTnpuWeUzy);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m4370hKqkFVOX(this.f4966zyhKqkFVOX));
        switch (this.f4966zyhKqkFVOX) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f4960EcrQTnpuWeUzy).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f4960EcrQTnpuWeUzy).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f4962fZsNJMl);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m4376qkFVOXoB())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f4969oBRSAaY);
                if (this.f4967jtfZsNJMlC != 0) {
                    sb.append(" off=");
                    sb.append(this.f4967jtfZsNJMlC);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f4960EcrQTnpuWeUzy);
                break;
        }
        if (this.f4968qkFVOXoBRSAaY != null) {
            sb.append(" tint=");
            sb.append(this.f4968qkFVOXoBRSAaY);
        }
        if (this.f4965puWeUzyhK != f4959YbLdHgwGPDjtfZsN) {
            sb.append(" mode=");
            sb.append(this.f4965puWeUzyhK);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Bitmap m4371DjtfZs() {
        int i = this.f4966zyhKqkFVOX;
        if (i == -1) {
            Object obj = this.f4960EcrQTnpuWeUzy;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i == 1) {
            return (Bitmap) this.f4960EcrQTnpuWeUzy;
        }
        if (i == 5) {
            return m4360RSAaYb((Bitmap) this.f4960EcrQTnpuWeUzy, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m4372EcrQTnpuWeU() {
        int i = this.f4966zyhKqkFVOX;
        return i == -1 ? Api23Impl.m4385RSAaYb(this.f4960EcrQTnpuWeUzy) : i;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m4373lCixm(boolean z) {
        this.f4963lCixm = this.f4965puWeUzyhK.name();
        switch (this.f4966zyhKqkFVOX) {
            case -1:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f4961RSAaYb = (Parcelable) this.f4960EcrQTnpuWeUzy;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z) {
                    this.f4961RSAaYb = (Parcelable) this.f4960EcrQTnpuWeUzy;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f4960EcrQTnpuWeUzy;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f4964ixm = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f4964ixm = ((String) this.f4960EcrQTnpuWeUzy).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f4964ixm = (byte[]) this.f4960EcrQTnpuWeUzy;
                return;
            case 4:
            case 6:
                this.f4964ixm = this.f4960EcrQTnpuWeUzy.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Icon m4374sNJMlCixm() {
        return m4380AaYbLdHgwGPDjtfZ(null);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Drawable m4375DjtfZsNJMl(Context context) {
        m4378zyhKqkFVOX(context);
        return Api23Impl.m4388jtfZsNJMlC(m4380AaYbLdHgwGPDjtfZ(context), context);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m4376qkFVOXoB() {
        int i = this.f4966zyhKqkFVOX;
        if (i == -1) {
            return Api23Impl.m4384EcrQTnpuWeUzy(this.f4960EcrQTnpuWeUzy);
        }
        if (i == 2) {
            return this.f4969oBRSAaY;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m4377ixm() {
        this.f4965puWeUzyhK = PorterDuff.Mode.valueOf(this.f4963lCixm);
        switch (this.f4966zyhKqkFVOX) {
            case -1:
                Parcelable parcelable = this.f4961RSAaYb;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f4960EcrQTnpuWeUzy = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f4961RSAaYb;
                if (parcelable2 != null) {
                    this.f4960EcrQTnpuWeUzy = parcelable2;
                    return;
                }
                byte[] bArr = this.f4964ixm;
                this.f4960EcrQTnpuWeUzy = bArr;
                this.f4966zyhKqkFVOX = 3;
                this.f4969oBRSAaY = 0;
                this.f4967jtfZsNJMlC = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f4964ixm, Charset.forName("UTF-16"));
                this.f4960EcrQTnpuWeUzy = str;
                if (this.f4966zyhKqkFVOX == 2 && this.f4962fZsNJMl == null) {
                    this.f4962fZsNJMl = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f4960EcrQTnpuWeUzy = this.f4964ixm;
                return;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m4378zyhKqkFVOX(Context context) {
        Object obj;
        if (this.f4966zyhKqkFVOX != 2 || (obj = this.f4960EcrQTnpuWeUzy) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String strM4379zyhKq = m4379zyhKq();
            int identifier = m4363RSAaYbLdHgwGP(context, strM4379zyhKq).getIdentifier(str4, str3, str5);
            if (this.f4969oBRSAaY != identifier) {
                Log.i("IconCompat", "Id has changed for " + strM4379zyhKq + " " + str);
                this.f4969oBRSAaY = identifier;
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public String m4379zyhKq() {
        int i = this.f4966zyhKqkFVOX;
        if (i == -1) {
            return Api23Impl.m4386ixm(this.f4960EcrQTnpuWeUzy);
        }
        if (i == 2) {
            String str = this.f4962fZsNJMl;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f4960EcrQTnpuWeUzy).split(":", -1)[0] : this.f4962fZsNJMl;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public Icon m4380AaYbLdHgwGPDjtfZ(Context context) {
        return Api23Impl.m4389qkFVOXoBRSAaY(this, context);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Bundle m4381xm() {
        Bundle bundle = new Bundle();
        switch (this.f4966zyhKqkFVOX) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f4960EcrQTnpuWeUzy);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f4960EcrQTnpuWeUzy);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f4960EcrQTnpuWeUzy);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f4960EcrQTnpuWeUzy);
                break;
        }
        bundle.putInt("type", this.f4966zyhKqkFVOX);
        bundle.putInt("int1", this.f4969oBRSAaY);
        bundle.putInt("int2", this.f4967jtfZsNJMlC);
        bundle.putString("string1", this.f4962fZsNJMl);
        ColorStateList colorStateList = this.f4968qkFVOXoBRSAaY;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f4965puWeUzyhK;
        if (mode != f4959YbLdHgwGPDjtfZsN) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public InputStream m4382OXoBRSAaYbL(Context context) {
        Uri uriM4383zyhKqkFVOX = m4383zyhKqkFVOX();
        String scheme = uriM4383zyhKqkFVOX.getScheme();
        if (AppLovinEventTypes.USER_VIEWED_CONTENT.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM4383zyhKqkFVOX);
            } catch (Exception e) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM4383zyhKqkFVOX, e);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f4960EcrQTnpuWeUzy));
        } catch (FileNotFoundException e2) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM4383zyhKqkFVOX, e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Uri m4383zyhKqkFVOX() {
        int i = this.f4966zyhKqkFVOX;
        if (i == -1) {
            return Api23Impl.m4390oBRSAaY(this.f4960EcrQTnpuWeUzy);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f4960EcrQTnpuWeUzy);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static String m4370hKqkFVOX(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return xcsxTCsNzokgj.HtMnkgquxtOSKAQ;
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public IconCompat(int i) {
        this.f4964ixm = null;
        this.f4961RSAaYb = null;
        this.f4969oBRSAaY = 0;
        this.f4967jtfZsNJMlC = 0;
        this.f4968qkFVOXoBRSAaY = null;
        this.f4965puWeUzyhK = f4959YbLdHgwGPDjtfZsN;
        this.f4963lCixm = null;
        this.f4966zyhKqkFVOX = i;
    }
}
