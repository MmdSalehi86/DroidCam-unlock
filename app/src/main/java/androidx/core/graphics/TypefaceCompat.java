package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes.dex */
public class TypefaceCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final LruCache f4923EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final TypefaceCompatBaseImpl f4924zyhKqkFVOX;

    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ResourcesCompat.FontCallback f4925zyhKqkFVOX;

        public ResourcesCallbackAdapter(ResourcesCompat.FontCallback fontCallback) {
            this.f4925zyhKqkFVOX = fontCallback;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo4277EcrQTnpuWeUzy(Typeface typeface) {
            ResourcesCompat.FontCallback fontCallback = this.f4925zyhKqkFVOX;
            if (fontCallback != null) {
                fontCallback.mo1162qkFVOXoBRSAaY(typeface);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo4278zyhKqkFVOX(int i) {
            ResourcesCompat.FontCallback fontCallback = this.f4925zyhKqkFVOX;
            if (fontCallback != null) {
                fontCallback.mo1161jtfZsNJMlC(i);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f4924zyhKqkFVOX = new TypefaceCompatApi29Impl();
        } else if (i >= 28) {
            f4924zyhKqkFVOX = new TypefaceCompatApi28Impl();
        } else if (i >= 26) {
            f4924zyhKqkFVOX = new TypefaceCompatApi26Impl();
        } else if (i < 24 || !TypefaceCompatApi24Impl.m4287qkFVOXoB()) {
            f4924zyhKqkFVOX = new TypefaceCompatApi21Impl();
        } else {
            f4924zyhKqkFVOX = new TypefaceCompatApi24Impl();
        }
        f4923EcrQTnpuWeUzy = new LruCache(16);
    }

    private TypefaceCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Typeface m4270EcrQTnpuWeUzy(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        return f4924zyhKqkFVOX.mo4285ixm(context, cancellationSignal, fontInfoArr, i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Typeface m4271RSAaYb(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceMo4303oBRSAaY = f4924zyhKqkFVOX.mo4303oBRSAaY(context, resources, i, str, i3);
        if (typefaceMo4303oBRSAaY != null) {
            f4923EcrQTnpuWeUzy.m2025RSAaYb(m4276oBRSAaY(resources, i, str, i2, i3), typefaceMo4303oBRSAaY);
        }
        return typefaceMo4303oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Typeface m4272ixm(Context context, FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, Resources resources, int i, String str, int i2, int i3, ResourcesCompat.FontCallback fontCallback, Handler handler, boolean z) {
        Typeface typefaceMo4283EcrQTnpuWeUzy;
        if (familyResourceEntry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerResourceEntry = (FontResourcesParserCompat.ProviderResourceEntry) familyResourceEntry;
            Typeface typefaceM4275qkFVOXoBRSAaY = m4275qkFVOXoBRSAaY(providerResourceEntry.m4157ixm());
            if (typefaceM4275qkFVOXoBRSAaY != null) {
                if (fontCallback != null) {
                    fontCallback.m4188RSAaYb(typefaceM4275qkFVOXoBRSAaY, handler);
                }
                return typefaceM4275qkFVOXoBRSAaY;
            }
            typefaceMo4283EcrQTnpuWeUzy = FontsContractCompat.m4636ixm(context, providerResourceEntry.m4155EcrQTnpuWeUzy(), i3, !z ? fontCallback != null : providerResourceEntry.m4158zyhKqkFVOX() != 0, z ? providerResourceEntry.m4156RSAaYb() : -1, ResourcesCompat.FontCallback.m4187oBRSAaY(handler), new ResourcesCallbackAdapter(fontCallback));
        } else {
            typefaceMo4283EcrQTnpuWeUzy = f4924zyhKqkFVOX.mo4283EcrQTnpuWeUzy(context, (FontResourcesParserCompat.FontFamilyFilesResourceEntry) familyResourceEntry, resources, i3);
            if (fontCallback != null) {
                if (typefaceMo4283EcrQTnpuWeUzy != null) {
                    fontCallback.m4188RSAaYb(typefaceMo4283EcrQTnpuWeUzy, handler);
                } else {
                    fontCallback.m4189ixm(-3, handler);
                }
            }
        }
        if (typefaceMo4283EcrQTnpuWeUzy != null) {
            f4923EcrQTnpuWeUzy.m2025RSAaYb(m4276oBRSAaY(resources, i, str, i2, i3), typefaceMo4283EcrQTnpuWeUzy);
        }
        return typefaceMo4283EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Typeface m4273zyhKqkFVOX(Context context, Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Typeface m4274jtfZsNJMlC(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) f4923EcrQTnpuWeUzy.m2027ixm(m4276oBRSAaY(resources, i, str, i2, i3));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Typeface m4275qkFVOXoBRSAaY(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m4276oBRSAaY(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
