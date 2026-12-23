package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class FontRequestWorker {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final LruCache f5145zyhKqkFVOX = new LruCache(16);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final ExecutorService f5142EcrQTnpuWeUzy = RequestExecutor.m4649zyhKqkFVOX("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f5144ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final SimpleArrayMap f5143RSAaYb = new SimpleArrayMap();

    private FontRequestWorker() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m4625EcrQTnpuWeUzy(FontsContractCompat.FontFamilyResult fontFamilyResult) {
        int i = 1;
        if (fontFamilyResult.m4640ixm() != 0) {
            return fontFamilyResult.m4640ixm() != 1 ? -3 : -2;
        }
        FontsContractCompat.FontInfo[] fontInfoArrM4639EcrQTnpuWeUzy = fontFamilyResult.m4639EcrQTnpuWeUzy();
        if (fontInfoArrM4639EcrQTnpuWeUzy != null && fontInfoArrM4639EcrQTnpuWeUzy.length != 0) {
            i = 0;
            for (FontsContractCompat.FontInfo fontInfo : fontInfoArrM4639EcrQTnpuWeUzy) {
                int iM4642EcrQTnpuWeUzy = fontInfo.m4642EcrQTnpuWeUzy();
                if (iM4642EcrQTnpuWeUzy != 0) {
                    if (iM4642EcrQTnpuWeUzy < 0) {
                        return -3;
                    }
                    return iM4642EcrQTnpuWeUzy;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Typeface m4626RSAaYb(final Context context, final FontRequest fontRequest, final int i, Executor executor, final CallbackWithHandler callbackWithHandler) {
        final String strM4628zyhKqkFVOX = m4628zyhKqkFVOX(fontRequest, i);
        Typeface typeface = (Typeface) f5145zyhKqkFVOX.m2027ixm(strM4628zyhKqkFVOX);
        if (typeface != null) {
            callbackWithHandler.m4597EcrQTnpuWeUzy(new TypefaceResult(typeface));
            return typeface;
        }
        Consumer<TypefaceResult> consumer = new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.2
            @Override // androidx.core.util.Consumer
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void accept(TypefaceResult typefaceResult) {
                if (typefaceResult == null) {
                    typefaceResult = new TypefaceResult(-3);
                }
                callbackWithHandler.m4597EcrQTnpuWeUzy(typefaceResult);
            }
        };
        synchronized (f5144ixm) {
            try {
                SimpleArrayMap simpleArrayMap = f5143RSAaYb;
                ArrayList arrayList = (ArrayList) simpleArrayMap.get(strM4628zyhKqkFVOX);
                if (arrayList != null) {
                    arrayList.add(consumer);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(consumer);
                simpleArrayMap.put(strM4628zyhKqkFVOX, arrayList2);
                Callable<TypefaceResult> callable = new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.3
                    @Override // java.util.concurrent.Callable
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public TypefaceResult call() {
                        try {
                            return FontRequestWorker.m4627ixm(strM4628zyhKqkFVOX, context, fontRequest, i);
                        } catch (Throwable unused) {
                            return new TypefaceResult(-3);
                        }
                    }
                };
                if (executor == null) {
                    executor = f5142EcrQTnpuWeUzy;
                }
                RequestExecutor.m4647EcrQTnpuWeUzy(executor, callable, new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.4
                    @Override // androidx.core.util.Consumer
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public void accept(TypefaceResult typefaceResult) {
                        synchronized (FontRequestWorker.f5144ixm) {
                            try {
                                SimpleArrayMap simpleArrayMap2 = FontRequestWorker.f5143RSAaYb;
                                ArrayList arrayList3 = (ArrayList) simpleArrayMap2.get(strM4628zyhKqkFVOX);
                                if (arrayList3 == null) {
                                    return;
                                }
                                simpleArrayMap2.remove(strM4628zyhKqkFVOX);
                                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                    ((Consumer) arrayList3.get(i2)).accept(typefaceResult);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TypefaceResult m4627ixm(String str, Context context, FontRequest fontRequest, int i) {
        LruCache lruCache = f5145zyhKqkFVOX;
        Typeface typeface = (Typeface) lruCache.m2027ixm(str);
        if (typeface != null) {
            return new TypefaceResult(typeface);
        }
        try {
            FontsContractCompat.FontFamilyResult fontFamilyResultM4616oBRSAaY = FontProvider.m4616oBRSAaY(context, fontRequest, null);
            int iM4625EcrQTnpuWeUzy = m4625EcrQTnpuWeUzy(fontFamilyResultM4616oBRSAaY);
            if (iM4625EcrQTnpuWeUzy != 0) {
                return new TypefaceResult(iM4625EcrQTnpuWeUzy);
            }
            Typeface typefaceM4270EcrQTnpuWeUzy = TypefaceCompat.m4270EcrQTnpuWeUzy(context, null, fontFamilyResultM4616oBRSAaY.m4639EcrQTnpuWeUzy(), i);
            if (typefaceM4270EcrQTnpuWeUzy == null) {
                return new TypefaceResult(-3);
            }
            lruCache.m2025RSAaYb(str, typefaceM4270EcrQTnpuWeUzy);
            return new TypefaceResult(typefaceM4270EcrQTnpuWeUzy);
        } catch (PackageManager.NameNotFoundException unused) {
            return new TypefaceResult(-1);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m4628zyhKqkFVOX(FontRequest fontRequest, int i) {
        return fontRequest.m4619RSAaYb() + "-" + i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Typeface m4629oBRSAaY(final Context context, final FontRequest fontRequest, CallbackWithHandler callbackWithHandler, final int i, int i2) {
        final String strM4628zyhKqkFVOX = m4628zyhKqkFVOX(fontRequest, i);
        Typeface typeface = (Typeface) f5145zyhKqkFVOX.m2027ixm(strM4628zyhKqkFVOX);
        if (typeface != null) {
            callbackWithHandler.m4597EcrQTnpuWeUzy(new TypefaceResult(typeface));
            return typeface;
        }
        if (i2 == -1) {
            TypefaceResult typefaceResultM4627ixm = m4627ixm(strM4628zyhKqkFVOX, context, fontRequest, i);
            callbackWithHandler.m4597EcrQTnpuWeUzy(typefaceResultM4627ixm);
            return typefaceResultM4627ixm.f5157zyhKqkFVOX;
        }
        try {
            TypefaceResult typefaceResult = (TypefaceResult) RequestExecutor.m4648ixm(f5142EcrQTnpuWeUzy, new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.1
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public TypefaceResult call() {
                    return FontRequestWorker.m4627ixm(strM4628zyhKqkFVOX, context, fontRequest, i);
                }
            }, i2);
            callbackWithHandler.m4597EcrQTnpuWeUzy(typefaceResult);
            return typefaceResult.f5157zyhKqkFVOX;
        } catch (InterruptedException unused) {
            callbackWithHandler.m4597EcrQTnpuWeUzy(new TypefaceResult(-3));
            return null;
        }
    }

    public static final class TypefaceResult {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f5156EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Typeface f5157zyhKqkFVOX;

        public TypefaceResult(int i) {
            this.f5157zyhKqkFVOX = null;
            this.f5156EcrQTnpuWeUzy = i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m4634zyhKqkFVOX() {
            return this.f5156EcrQTnpuWeUzy == 0;
        }

        public TypefaceResult(Typeface typeface) {
            this.f5157zyhKqkFVOX = typeface;
            this.f5156EcrQTnpuWeUzy = 0;
        }
    }
}
