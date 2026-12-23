package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import com.dev47apps.obsdroidcam.Dr;
import com.dev47apps.obsdroidcam.Er;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final WindowInsetsCompat f5468EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Impl f5469zyhKqkFVOX;

    public static class Api21ReflectionHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Field f5470EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static boolean f5471RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Field f5472ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Field f5473zyhKqkFVOX;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f5473zyhKqkFVOX = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f5470EcrQTnpuWeUzy = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f5472ixm = declaredField3;
                declaredField3.setAccessible(true);
                f5471RSAaYb = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        private Api21ReflectionHolder() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static WindowInsetsCompat m5246zyhKqkFVOX(View view) {
            if (f5471RSAaYb && view.isAttachedToWindow()) {
                try {
                    Object obj = f5473zyhKqkFVOX.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f5470EcrQTnpuWeUzy.get(obj);
                        Rect rect2 = (Rect) f5472ixm.get(obj);
                        if (rect != null && rect2 != null) {
                            WindowInsetsCompat windowInsetsCompatM5250zyhKqkFVOX = new Builder().m5249ixm(Insets.m4241ixm(rect)).m5248RSAaYb(Insets.m4241ixm(rect2)).m5250zyhKqkFVOX();
                            windowInsetsCompatM5250zyhKqkFVOX.m5233DjtfZsNJMl(windowInsetsCompatM5250zyhKqkFVOX);
                            windowInsetsCompatM5250zyhKqkFVOX.m5228RSAaYb(view.getRootView());
                            return windowInsetsCompatM5250zyhKqkFVOX;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    public static class BuilderImpl {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Insets[] f5475EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final WindowInsetsCompat f5476zyhKqkFVOX;

        public BuilderImpl() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public WindowInsetsCompat mo5251EcrQTnpuWeUzy() {
            m5255zyhKqkFVOX();
            return this.f5476zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo5252RSAaYb(Insets insets) {
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo5253ixm(int i, Insets insets) {
            if (this.f5475EcrQTnpuWeUzy == null) {
                this.f5475EcrQTnpuWeUzy = new Insets[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.f5475EcrQTnpuWeUzy[Type.m5286ixm(i2)] = insets;
                }
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo5254puWeUzyhK(Insets insets) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m5255zyhKqkFVOX() {
            Insets[] insetsArr = this.f5475EcrQTnpuWeUzy;
            if (insetsArr != null) {
                Insets insetsM5241jtfZsNJMlC = insetsArr[Type.m5286ixm(1)];
                Insets insetsM5241jtfZsNJMlC2 = this.f5475EcrQTnpuWeUzy[Type.m5286ixm(2)];
                if (insetsM5241jtfZsNJMlC2 == null) {
                    insetsM5241jtfZsNJMlC2 = this.f5476zyhKqkFVOX.m5241jtfZsNJMlC(2);
                }
                if (insetsM5241jtfZsNJMlC == null) {
                    insetsM5241jtfZsNJMlC = this.f5476zyhKqkFVOX.m5241jtfZsNJMlC(1);
                }
                mo5257qkFVOXoBRSAaY(Insets.m4242zyhKqkFVOX(insetsM5241jtfZsNJMlC, insetsM5241jtfZsNJMlC2));
                Insets insets = this.f5475EcrQTnpuWeUzy[Type.m5286ixm(16)];
                if (insets != null) {
                    mo5256jtfZsNJMlC(insets);
                }
                Insets insets2 = this.f5475EcrQTnpuWeUzy[Type.m5286ixm(32)];
                if (insets2 != null) {
                    mo5252RSAaYb(insets2);
                }
                Insets insets3 = this.f5475EcrQTnpuWeUzy[Type.m5286ixm(64)];
                if (insets3 != null) {
                    mo5254puWeUzyhK(insets3);
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo5256jtfZsNJMlC(Insets insets) {
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void mo5257qkFVOXoBRSAaY(Insets insets) {
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo5258oBRSAaY(Insets insets) {
        }

        public BuilderImpl(WindowInsetsCompat windowInsetsCompat) {
            this.f5476zyhKqkFVOX = windowInsetsCompat;
        }
    }

    public static class BuilderImpl20 extends BuilderImpl {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static boolean f5477puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static boolean f5478jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Constructor f5479qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Field f5480oBRSAaY;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Insets f5481RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public WindowInsets f5482ixm;

        public BuilderImpl20() {
            this.f5482ixm = m5259lCixm();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public WindowInsetsCompat mo5251EcrQTnpuWeUzy() {
            m5255zyhKqkFVOX();
            WindowInsetsCompat windowInsetsCompatM5225xm = WindowInsetsCompat.m5225xm(this.f5482ixm);
            windowInsetsCompatM5225xm.m5244zyhKqkFVOX(this.f5475EcrQTnpuWeUzy);
            windowInsetsCompatM5225xm.m5236ixm(this.f5481RSAaYb);
            return windowInsetsCompatM5225xm;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo5257qkFVOXoBRSAaY(Insets insets) {
            WindowInsets windowInsets = this.f5482ixm;
            if (windowInsets != null) {
                this.f5482ixm = windowInsets.replaceSystemWindowInsets(insets.f4910zyhKqkFVOX, insets.f4907EcrQTnpuWeUzy, insets.f4909ixm, insets.f4908RSAaYb);
            }
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo5258oBRSAaY(Insets insets) {
            this.f5481RSAaYb = insets;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        private static WindowInsets m5259lCixm() {
            if (!f5478jtfZsNJMlC) {
                try {
                    f5480oBRSAaY = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f5478jtfZsNJMlC = true;
            }
            Field field = f5480oBRSAaY;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
                }
            }
            if (!f5477puWeUzyhK) {
                try {
                    f5479qkFVOXoBRSAaY = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f5477puWeUzyhK = true;
            }
            Constructor constructor = f5479qkFVOXoBRSAaY;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", dlDaqGe.aNTtVqxDUMbP, e4);
                }
            }
            return null;
        }

        public BuilderImpl20(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f5482ixm = windowInsetsCompat.m5232lCixm();
        }
    }

    public static class BuilderImpl30 extends BuilderImpl29 {
        public BuilderImpl30() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo5253ixm(int i, Insets insets) {
            this.f5483ixm.setInsets(TypeImpl30.m5291zyhKqkFVOX(i), insets.m4243oBRSAaY());
        }

        public BuilderImpl30(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    public static class Impl {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final WindowInsetsCompat f5484EcrQTnpuWeUzy = new Builder().m5250zyhKqkFVOX().m5239zyhKqkFVOX().m5226EcrQTnpuWeUzy().m5237ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final WindowInsetsCompat f5485zyhKqkFVOX;

        public Impl(WindowInsetsCompat windowInsetsCompat) {
            this.f5485zyhKqkFVOX = windowInsetsCompat;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) obj;
            return mo5267RSAaYbLdHgwGP() == impl.mo5267RSAaYbLdHgwGP() && mo5273zyhKq() == impl.mo5273zyhKq() && ObjectsCompat.m4736zyhKqkFVOX(mo5272YbLdHgwGPDjtfZsN(), impl.mo5272YbLdHgwGPDjtfZsN()) && ObjectsCompat.m4736zyhKqkFVOX(mo5265lCixm(), impl.mo5265lCixm()) && ObjectsCompat.m4736zyhKqkFVOX(mo5274jtfZsNJMlC(), impl.mo5274jtfZsNJMlC());
        }

        public int hashCode() {
            return ObjectsCompat.m4733EcrQTnpuWeUzy(Boolean.valueOf(mo5267RSAaYbLdHgwGP()), Boolean.valueOf(mo5273zyhKq()), mo5272YbLdHgwGPDjtfZsN(), mo5265lCixm(), mo5274jtfZsNJMlC());
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public WindowInsetsCompat mo5260EcrQTnpuWeUzy() {
            return this.f5485zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Insets mo5261DjtfZs() {
            return mo5272YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo5262RSAaYb(View view) {
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Insets mo5263fZsNJMl() {
            return mo5272YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void mo5264EcrQTnpuWeU(Insets[] insetsArr) {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Insets mo5265lCixm() {
            return Insets.f4906oBRSAaY;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void mo5266DjtfZsNJMl(Insets insets) {
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean mo5267RSAaYbLdHgwGP() {
            return false;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public WindowInsetsCompat mo5268qkFVOXoB(int i, int i2, int i3, int i4) {
            return f5484EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public WindowInsetsCompat mo5269ixm() {
            return this.f5485zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Insets mo5270puWeUzyhK() {
            return mo5272YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WindowInsetsCompat mo5271zyhKqkFVOX() {
            return this.f5485zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Insets mo5272YbLdHgwGPDjtfZsN() {
            return Insets.f4906oBRSAaY;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean mo5273zyhKq() {
            return false;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public DisplayCutoutCompat mo5274jtfZsNJMlC() {
            return null;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Insets mo5275qkFVOXoBRSAaY(int i) {
            return Insets.f4906oBRSAaY;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void mo5276OXoBRSAaYbL(WindowInsetsCompat windowInsetsCompat) {
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo5277zyhKqkFVOX(Insets insets) {
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo5278oBRSAaY(WindowInsetsCompat windowInsetsCompat) {
        }
    }

    public static class Impl28 extends Impl21 {
        public Impl28(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl28)) {
                return false;
            }
            Impl28 impl28 = (Impl28) obj;
            return Objects.equals(this.f5492ixm, impl28.f5492ixm) && Objects.equals(this.f5494qkFVOXoBRSAaY, impl28.f5494qkFVOXoBRSAaY);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public int hashCode() {
            return this.f5492ixm.hashCode();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public WindowInsetsCompat mo5271zyhKqkFVOX() {
            return WindowInsetsCompat.m5225xm(this.f5492ixm.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public DisplayCutoutCompat mo5274jtfZsNJMlC() {
            return DisplayCutoutCompat.m4817oBRSAaY(this.f5492ixm.getDisplayCutout());
        }

        public Impl28(WindowInsetsCompat windowInsetsCompat, Impl28 impl28) {
            super(windowInsetsCompat, impl28);
        }
    }

    public static class Impl30 extends Impl29 {

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static final WindowInsetsCompat f5500zyhKqkFVOX = WindowInsetsCompat.m5225xm(WindowInsets.CONSUMED);

        public Impl30(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public final void mo5262RSAaYb(View view) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Insets mo5275qkFVOXoBRSAaY(int i) {
            return Insets.m4240RSAaYb(this.f5492ixm.getInsets(TypeImpl30.m5291zyhKqkFVOX(i)));
        }

        public Impl30(WindowInsetsCompat windowInsetsCompat, Impl30 impl30) {
            super(windowInsetsCompat, impl30);
        }
    }

    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        public @interface InsetsType {
        }

        private Type() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m5284EcrQTnpuWeUzy() {
            return 8;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static int m5285RSAaYb() {
            return 32;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m5286ixm(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m5287zyhKqkFVOX() {
            return 128;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static int m5288jtfZsNJMlC() {
            return 7;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static int m5289qkFVOXoBRSAaY() {
            return 16;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static int m5290oBRSAaY() {
            return 2;
        }
    }

    public static final class TypeImpl30 {
        private TypeImpl30() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m5291zyhKqkFVOX(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f5468EcrQTnpuWeUzy = Impl30.f5500zyhKqkFVOX;
        } else {
            f5468EcrQTnpuWeUzy = Impl.f5484EcrQTnpuWeUzy;
        }
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f5469zyhKqkFVOX = new Impl30(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f5469zyhKqkFVOX = new Impl29(this, windowInsets);
        } else if (i >= 28) {
            this.f5469zyhKqkFVOX = new Impl28(this, windowInsets);
        } else {
            this.f5469zyhKqkFVOX = new Impl21(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static WindowInsetsCompat m5223sNJMlCixm(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) Preconditions.m4747puWeUzyhK(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            windowInsetsCompat.m5233DjtfZsNJMl(ViewCompat.m4954zyhKqkFVO(view));
            windowInsetsCompat.m5228RSAaYb(view.getRootView());
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Insets m5224zyhKq(Insets insets, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, insets.f4910zyhKqkFVOX - i);
        int iMax2 = Math.max(0, insets.f4907EcrQTnpuWeUzy - i2);
        int iMax3 = Math.max(0, insets.f4909ixm - i3);
        int iMax4 = Math.max(0, insets.f4908RSAaYb - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? insets : Insets.m4239EcrQTnpuWeUzy(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static WindowInsetsCompat m5225xm(WindowInsets windowInsets) {
        return m5223sNJMlCixm(windowInsets, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return ObjectsCompat.m4736zyhKqkFVOX(this.f5469zyhKqkFVOX, ((WindowInsetsCompat) obj).f5469zyhKqkFVOX);
        }
        return false;
    }

    public int hashCode() {
        Impl impl = this.f5469zyhKqkFVOX;
        if (impl == null) {
            return 0;
        }
        return impl.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public WindowInsetsCompat m5226EcrQTnpuWeUzy() {
        return this.f5469zyhKqkFVOX.mo5260EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m5227DjtfZs() {
        return this.f5469zyhKqkFVOX.mo5272YbLdHgwGPDjtfZsN().f4907EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m5228RSAaYb(View view) {
        this.f5469zyhKqkFVOX.mo5262RSAaYb(view);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m5229fZsNJMl() {
        return this.f5469zyhKqkFVOX.mo5272YbLdHgwGPDjtfZsN().f4910zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public WindowInsetsCompat m5230EcrQTnpuWeU(int i, int i2, int i3, int i4) {
        return new Builder(this).m5248RSAaYb(Insets.m4239EcrQTnpuWeUzy(i, i2, i3, i4)).m5250zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m5231lCixm() {
        return this.f5469zyhKqkFVOX.mo5272YbLdHgwGPDjtfZsN().f4908RSAaYb;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public WindowInsets m5232lCixm() {
        Impl impl = this.f5469zyhKqkFVOX;
        if (impl instanceof Impl20) {
            return ((Impl20) impl).f5492ixm;
        }
        return null;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m5233DjtfZsNJMl(WindowInsetsCompat windowInsetsCompat) {
        this.f5469zyhKqkFVOX.mo5276OXoBRSAaYbL(windowInsetsCompat);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m5234RSAaYbLdHgwGP() {
        return this.f5469zyhKqkFVOX.mo5273zyhKq();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public WindowInsetsCompat m5235qkFVOXoB(int i, int i2, int i3, int i4) {
        return this.f5469zyhKqkFVOX.mo5268qkFVOXoB(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m5236ixm(Insets insets) {
        this.f5469zyhKqkFVOX.mo5266DjtfZsNJMl(insets);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public WindowInsetsCompat m5237ixm() {
        return this.f5469zyhKqkFVOX.mo5269ixm();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Insets m5238puWeUzyhK() {
        return this.f5469zyhKqkFVOX.mo5263fZsNJMl();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public WindowInsetsCompat m5239zyhKqkFVOX() {
        return this.f5469zyhKqkFVOX.mo5271zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m5240YbLdHgwGPDjtfZsN() {
        return this.f5469zyhKqkFVOX.mo5272YbLdHgwGPDjtfZsN().f4909ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Insets m5241jtfZsNJMlC(int i) {
        return this.f5469zyhKqkFVOX.mo5275qkFVOXoBRSAaY(i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Insets m5242qkFVOXoBRSAaY() {
        return this.f5469zyhKqkFVOX.mo5265lCixm();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m5243OXoBRSAaYbL(Insets insets) {
        this.f5469zyhKqkFVOX.mo5277zyhKqkFVOX(insets);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m5244zyhKqkFVOX(Insets[] insetsArr) {
        this.f5469zyhKqkFVOX.mo5264EcrQTnpuWeU(insetsArr);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DisplayCutoutCompat m5245oBRSAaY() {
        return this.f5469zyhKqkFVOX.mo5274jtfZsNJMlC();
    }

    public static class BuilderImpl29 extends BuilderImpl {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WindowInsets.Builder f5483ixm;

        public BuilderImpl29() {
            this.f5483ixm = Er.m17385zyhKqkFVOX();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public WindowInsetsCompat mo5251EcrQTnpuWeUzy() {
            m5255zyhKqkFVOX();
            WindowInsetsCompat windowInsetsCompatM5225xm = WindowInsetsCompat.m5225xm(this.f5483ixm.build());
            windowInsetsCompatM5225xm.m5244zyhKqkFVOX(this.f5475EcrQTnpuWeUzy);
            return windowInsetsCompatM5225xm;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo5252RSAaYb(Insets insets) {
            this.f5483ixm.setMandatorySystemGestureInsets(insets.m4243oBRSAaY());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo5254puWeUzyhK(Insets insets) {
            this.f5483ixm.setTappableElementInsets(insets.m4243oBRSAaY());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo5256jtfZsNJMlC(Insets insets) {
            this.f5483ixm.setSystemGestureInsets(insets.m4243oBRSAaY());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo5257qkFVOXoBRSAaY(Insets insets) {
            this.f5483ixm.setSystemWindowInsets(insets.m4243oBRSAaY());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo5258oBRSAaY(Insets insets) {
            this.f5483ixm.setStableInsets(insets.m4243oBRSAaY());
        }

        public BuilderImpl29(WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builderM17385zyhKqkFVOX;
            super(windowInsetsCompat);
            WindowInsets windowInsetsM5232lCixm = windowInsetsCompat.m5232lCixm();
            if (windowInsetsM5232lCixm != null) {
                builderM17385zyhKqkFVOX = Dr.m17266zyhKqkFVOX(windowInsetsM5232lCixm);
            } else {
                builderM17385zyhKqkFVOX = Er.m17385zyhKqkFVOX();
            }
            this.f5483ixm = builderM17385zyhKqkFVOX;
        }
    }

    public static class Impl21 extends Impl20 {

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Insets f5496qkFVOXoB;

        public Impl21(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f5496qkFVOXoB = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public WindowInsetsCompat mo5260EcrQTnpuWeUzy() {
            return WindowInsetsCompat.m5225xm(this.f5492ixm.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public final Insets mo5265lCixm() {
            if (this.f5496qkFVOXoB == null) {
                this.f5496qkFVOXoB = Insets.m4239EcrQTnpuWeUzy(this.f5492ixm.getStableInsetLeft(), this.f5492ixm.getStableInsetTop(), this.f5492ixm.getStableInsetRight(), this.f5492ixm.getStableInsetBottom());
            }
            return this.f5496qkFVOXoB;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public void mo5266DjtfZsNJMl(Insets insets) {
            this.f5496qkFVOXoB = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public WindowInsetsCompat mo5269ixm() {
            return WindowInsetsCompat.m5225xm(this.f5492ixm.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public boolean mo5273zyhKq() {
            return this.f5492ixm.isConsumed();
        }

        public Impl21(WindowInsetsCompat windowInsetsCompat, Impl21 impl21) {
            super(windowInsetsCompat, impl21);
            this.f5496qkFVOXoB = null;
            this.f5496qkFVOXoB = impl21.f5496qkFVOXoB;
        }
    }

    public static class Impl20 extends Impl {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static Field f5486DjtfZs = null;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static Class f5487fZsNJMl = null;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static Method f5488lCixm = null;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static boolean f5489puWeUzyhK = false;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static Field f5490YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Insets[] f5491RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WindowInsets f5492ixm;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public WindowInsetsCompat f5493jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Insets f5494qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Insets f5495oBRSAaY;

        public Impl20(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f5495oBRSAaY = null;
            this.f5492ixm = windowInsets;
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        private Insets m5279sNJMlCixm(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f5489puWeUzyhK) {
                m5281AaYbLdHgwGPDjtfZ();
            }
            Method method = f5488lCixm;
            if (method != null && f5487fZsNJMl != null && f5490YbLdHgwGPDjtfZsN != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f5490YbLdHgwGPDjtfZsN.get(f5486DjtfZs.get(objInvoke));
                    if (rect != null) {
                        return Insets.m4241ixm(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        private Insets m5280ixm(int i, boolean z) {
            Insets insetsM4242zyhKqkFVOX = Insets.f4906oBRSAaY;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    insetsM4242zyhKqkFVOX = Insets.m4242zyhKqkFVOX(insetsM4242zyhKqkFVOX, m5283lCixm(i2, z));
                }
            }
            return insetsM4242zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        private static void m5281AaYbLdHgwGPDjtfZ() {
            try {
                f5488lCixm = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f5487fZsNJMl = cls;
                f5490YbLdHgwGPDjtfZsN = cls.getDeclaredField("mVisibleInsets");
                f5486DjtfZs = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f5490YbLdHgwGPDjtfZsN.setAccessible(true);
                f5486DjtfZs.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            f5489puWeUzyhK = true;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        private Insets m5282xm() {
            WindowInsetsCompat windowInsetsCompat = this.f5493jtfZsNJMlC;
            return windowInsetsCompat != null ? windowInsetsCompat.m5242qkFVOXoBRSAaY() : Insets.f4906oBRSAaY;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f5494qkFVOXoBRSAaY, ((Impl20) obj).f5494qkFVOXoBRSAaY);
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo5262RSAaYb(View view) {
            Insets insetsM5279sNJMlCixm = m5279sNJMlCixm(view);
            if (insetsM5279sNJMlCixm == null) {
                insetsM5279sNJMlCixm = Insets.f4906oBRSAaY;
            }
            mo5277zyhKqkFVOX(insetsM5279sNJMlCixm);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public void mo5264EcrQTnpuWeU(Insets[] insetsArr) {
            this.f5491RSAaYb = insetsArr;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public Insets m5283lCixm(int i, boolean z) {
            Insets insetsM5242qkFVOXoBRSAaY;
            int i2;
            if (i == 1) {
                return z ? Insets.m4239EcrQTnpuWeUzy(0, Math.max(m5282xm().f4907EcrQTnpuWeUzy, mo5272YbLdHgwGPDjtfZsN().f4907EcrQTnpuWeUzy), 0, 0) : Insets.m4239EcrQTnpuWeUzy(0, mo5272YbLdHgwGPDjtfZsN().f4907EcrQTnpuWeUzy, 0, 0);
            }
            if (i == 2) {
                if (z) {
                    Insets insetsM5282xm = m5282xm();
                    Insets insetsMo5265lCixm = mo5265lCixm();
                    return Insets.m4239EcrQTnpuWeUzy(Math.max(insetsM5282xm.f4910zyhKqkFVOX, insetsMo5265lCixm.f4910zyhKqkFVOX), 0, Math.max(insetsM5282xm.f4909ixm, insetsMo5265lCixm.f4909ixm), Math.max(insetsM5282xm.f4908RSAaYb, insetsMo5265lCixm.f4908RSAaYb));
                }
                Insets insetsMo5272YbLdHgwGPDjtfZsN = mo5272YbLdHgwGPDjtfZsN();
                WindowInsetsCompat windowInsetsCompat = this.f5493jtfZsNJMlC;
                insetsM5242qkFVOXoBRSAaY = windowInsetsCompat != null ? windowInsetsCompat.m5242qkFVOXoBRSAaY() : null;
                int iMin = insetsMo5272YbLdHgwGPDjtfZsN.f4908RSAaYb;
                if (insetsM5242qkFVOXoBRSAaY != null) {
                    iMin = Math.min(iMin, insetsM5242qkFVOXoBRSAaY.f4908RSAaYb);
                }
                return Insets.m4239EcrQTnpuWeUzy(insetsMo5272YbLdHgwGPDjtfZsN.f4910zyhKqkFVOX, 0, insetsMo5272YbLdHgwGPDjtfZsN.f4909ixm, iMin);
            }
            if (i != 8) {
                if (i == 16) {
                    return mo5263fZsNJMl();
                }
                if (i == 32) {
                    return mo5270puWeUzyhK();
                }
                if (i == 64) {
                    return mo5261DjtfZs();
                }
                if (i != 128) {
                    return Insets.f4906oBRSAaY;
                }
                WindowInsetsCompat windowInsetsCompat2 = this.f5493jtfZsNJMlC;
                DisplayCutoutCompat displayCutoutCompatM5245oBRSAaY = windowInsetsCompat2 != null ? windowInsetsCompat2.m5245oBRSAaY() : mo5274jtfZsNJMlC();
                return displayCutoutCompatM5245oBRSAaY != null ? Insets.m4239EcrQTnpuWeUzy(displayCutoutCompatM5245oBRSAaY.m4818EcrQTnpuWeUzy(), displayCutoutCompatM5245oBRSAaY.m4819RSAaYb(), displayCutoutCompatM5245oBRSAaY.m4820ixm(), displayCutoutCompatM5245oBRSAaY.m4821zyhKqkFVOX()) : Insets.f4906oBRSAaY;
            }
            Insets[] insetsArr = this.f5491RSAaYb;
            insetsM5242qkFVOXoBRSAaY = insetsArr != null ? insetsArr[Type.m5286ixm(8)] : null;
            if (insetsM5242qkFVOXoBRSAaY != null) {
                return insetsM5242qkFVOXoBRSAaY;
            }
            Insets insetsMo5272YbLdHgwGPDjtfZsN2 = mo5272YbLdHgwGPDjtfZsN();
            Insets insetsM5282xm2 = m5282xm();
            int i3 = insetsMo5272YbLdHgwGPDjtfZsN2.f4908RSAaYb;
            if (i3 > insetsM5282xm2.f4908RSAaYb) {
                return Insets.m4239EcrQTnpuWeUzy(0, 0, 0, i3);
            }
            Insets insets = this.f5494qkFVOXoBRSAaY;
            return (insets == null || insets.equals(Insets.f4906oBRSAaY) || (i2 = this.f5494qkFVOXoBRSAaY.f4908RSAaYb) <= insetsM5282xm2.f4908RSAaYb) ? Insets.f4906oBRSAaY : Insets.m4239EcrQTnpuWeUzy(0, 0, 0, i2);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public boolean mo5267RSAaYbLdHgwGP() {
            return this.f5492ixm.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public WindowInsetsCompat mo5268qkFVOXoB(int i, int i2, int i3, int i4) {
            Builder builder = new Builder(WindowInsetsCompat.m5225xm(this.f5492ixm));
            builder.m5248RSAaYb(WindowInsetsCompat.m5224zyhKq(mo5272YbLdHgwGPDjtfZsN(), i, i2, i3, i4));
            builder.m5249ixm(WindowInsetsCompat.m5224zyhKq(mo5265lCixm(), i, i2, i3, i4));
            return builder.m5250zyhKqkFVOX();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public final Insets mo5272YbLdHgwGPDjtfZsN() {
            if (this.f5495oBRSAaY == null) {
                this.f5495oBRSAaY = Insets.m4239EcrQTnpuWeUzy(this.f5492ixm.getSystemWindowInsetLeft(), this.f5492ixm.getSystemWindowInsetTop(), this.f5492ixm.getSystemWindowInsetRight(), this.f5492ixm.getSystemWindowInsetBottom());
            }
            return this.f5495oBRSAaY;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Insets mo5275qkFVOXoBRSAaY(int i) {
            return m5280ixm(i, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public void mo5276OXoBRSAaYbL(WindowInsetsCompat windowInsetsCompat) {
            this.f5493jtfZsNJMlC = windowInsetsCompat;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo5277zyhKqkFVOX(Insets insets) {
            this.f5494qkFVOXoBRSAaY = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo5278oBRSAaY(WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.m5233DjtfZsNJMl(this.f5493jtfZsNJMlC);
            windowInsetsCompat.m5243OXoBRSAaYbL(this.f5494qkFVOXoBRSAaY);
        }

        public Impl20(WindowInsetsCompat windowInsetsCompat, Impl20 impl20) {
            this(windowInsetsCompat, new WindowInsets(impl20.f5492ixm));
        }
    }

    public static class Impl29 extends Impl28 {

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Insets f5497EcrQTnpuWeU;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Insets f5498RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Insets f5499zyhKq;

        public Impl29(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f5499zyhKq = null;
            this.f5498RSAaYbLdHgwGP = null;
            this.f5497EcrQTnpuWeU = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public Insets mo5261DjtfZs() {
            if (this.f5497EcrQTnpuWeU == null) {
                this.f5497EcrQTnpuWeU = Insets.m4240RSAaYb(this.f5492ixm.getTappableElementInsets());
            }
            return this.f5497EcrQTnpuWeU;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public Insets mo5263fZsNJMl() {
            if (this.f5499zyhKq == null) {
                this.f5499zyhKq = Insets.m4240RSAaYb(this.f5492ixm.getSystemGestureInsets());
            }
            return this.f5499zyhKq;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl21, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public void mo5266DjtfZsNJMl(Insets insets) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public WindowInsetsCompat mo5268qkFVOXoB(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.m5225xm(this.f5492ixm.inset(i, i2, i3, i4));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public Insets mo5270puWeUzyhK() {
            if (this.f5498RSAaYbLdHgwGP == null) {
                this.f5498RSAaYbLdHgwGP = Insets.m4240RSAaYb(this.f5492ixm.getMandatorySystemGestureInsets());
            }
            return this.f5498RSAaYbLdHgwGP;
        }

        public Impl29(WindowInsetsCompat windowInsetsCompat, Impl29 impl29) {
            super(windowInsetsCompat, impl29);
            this.f5499zyhKq = null;
            this.f5498RSAaYbLdHgwGP = null;
            this.f5497EcrQTnpuWeU = null;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final BuilderImpl f5474zyhKqkFVOX;

        public Builder() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f5474zyhKqkFVOX = new BuilderImpl30();
            } else if (i >= 29) {
                this.f5474zyhKqkFVOX = new BuilderImpl29();
            } else {
                this.f5474zyhKqkFVOX = new BuilderImpl20();
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m5247EcrQTnpuWeUzy(int i, Insets insets) {
            this.f5474zyhKqkFVOX.mo5253ixm(i, insets);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m5248RSAaYb(Insets insets) {
            this.f5474zyhKqkFVOX.mo5257qkFVOXoBRSAaY(insets);
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m5249ixm(Insets insets) {
            this.f5474zyhKqkFVOX.mo5258oBRSAaY(insets);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WindowInsetsCompat m5250zyhKqkFVOX() {
            return this.f5474zyhKqkFVOX.mo5251EcrQTnpuWeUzy();
        }

        public Builder(WindowInsetsCompat windowInsetsCompat) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f5474zyhKqkFVOX = new BuilderImpl30(windowInsetsCompat);
            } else if (i >= 29) {
                this.f5474zyhKqkFVOX = new BuilderImpl29(windowInsetsCompat);
            } else {
                this.f5474zyhKqkFVOX = new BuilderImpl20(windowInsetsCompat);
            }
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            Impl impl = windowInsetsCompat.f5469zyhKqkFVOX;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && (impl instanceof Impl30)) {
                this.f5469zyhKqkFVOX = new Impl30(this, (Impl30) impl);
            } else if (i >= 29 && (impl instanceof Impl29)) {
                this.f5469zyhKqkFVOX = new Impl29(this, (Impl29) impl);
            } else if (i >= 28 && (impl instanceof Impl28)) {
                this.f5469zyhKqkFVOX = new Impl28(this, (Impl28) impl);
            } else if (impl instanceof Impl21) {
                this.f5469zyhKqkFVOX = new Impl21(this, (Impl21) impl);
            } else if (impl instanceof Impl20) {
                this.f5469zyhKqkFVOX = new Impl20(this, (Impl20) impl);
            } else {
                this.f5469zyhKqkFVOX = new Impl(this);
            }
            impl.mo5278oBRSAaY(this);
            return;
        }
        this.f5469zyhKqkFVOX = new Impl(this);
    }
}
