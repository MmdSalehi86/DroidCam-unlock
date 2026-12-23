package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Drawable.Callback f15092lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Context f15093VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public android.animation.ArgbEvaluator f15094RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ArrayList f15095zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AnimatedVectorDrawableCompatState f15096EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public AnimatedVectorDrawableDelegateState f15097LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Animator.AnimatorListener f15098jtfZsNJMlC;

    public static class AnimatedVectorDrawableCompatState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public VectorDrawableCompat f15101EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ArrayList f15102RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public AnimatorSet f15103ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f15104zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ArrayMap f15105oBRSAaY;

        public AnimatedVectorDrawableCompatState(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Drawable.Callback callback, Resources resources) {
            if (animatedVectorDrawableCompatState != null) {
                this.f15104zyhKqkFVOX = animatedVectorDrawableCompatState.f15104zyhKqkFVOX;
                VectorDrawableCompat vectorDrawableCompat = animatedVectorDrawableCompatState.f15101EcrQTnpuWeUzy;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.f15101EcrQTnpuWeUzy = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f15101EcrQTnpuWeUzy = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    VectorDrawableCompat vectorDrawableCompat2 = (VectorDrawableCompat) this.f15101EcrQTnpuWeUzy.mutate();
                    this.f15101EcrQTnpuWeUzy = vectorDrawableCompat2;
                    vectorDrawableCompat2.setCallback(callback);
                    this.f15101EcrQTnpuWeUzy.setBounds(animatedVectorDrawableCompatState.f15101EcrQTnpuWeUzy.getBounds());
                    this.f15101EcrQTnpuWeUzy.m15270puWeUzyhK(false);
                }
                ArrayList arrayList = animatedVectorDrawableCompatState.f15102RSAaYb;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f15102RSAaYb = new ArrayList(size);
                    this.f15105oBRSAaY = new ArrayMap(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = (Animator) animatedVectorDrawableCompatState.f15102RSAaYb.get(i);
                        Animator animatorClone = animator.clone();
                        String str = (String) animatedVectorDrawableCompatState.f15105oBRSAaY.get(animator);
                        animatorClone.setTarget(this.f15101EcrQTnpuWeUzy.m15267RSAaYb(str));
                        this.f15102RSAaYb.add(animatorClone);
                        this.f15105oBRSAaY.put(animatorClone, str);
                    }
                    m15240zyhKqkFVOX();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15104zyhKqkFVOX;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m15240zyhKqkFVOX() {
            if (this.f15103ixm == null) {
                this.f15103ixm = new AnimatorSet();
            }
            this.f15103ixm.playTogether(this.f15102RSAaYb);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static AnimatedVectorDrawableCompat m15232EcrQTnpuWeUzy(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15233RSAaYb(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AnimationCallback animationCallback) {
        animatedVectorDrawable.registerAnimationCallback(animationCallback.m15231zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m15234puWeUzyhK(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AnimationCallback animationCallback) {
        return animatedVectorDrawable.unregisterAnimationCallback(animationCallback.m15231zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static AnimatedVectorDrawableCompat m15235zyhKqkFVOX(Context context, int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
            Drawable drawableM4179oBRSAaY = ResourcesCompat.m4179oBRSAaY(context.getResources(), i, context.getTheme());
            animatedVectorDrawableCompat.f15111hKqkFVOX = drawableM4179oBRSAaY;
            drawableM4179oBRSAaY.setCallback(animatedVectorDrawableCompat.f15092lCixm);
            animatedVectorDrawableCompat.f15097LdHgwGPDjtfZsNJM = new AnimatedVectorDrawableDelegateState(animatedVectorDrawableCompat.f15111hKqkFVOX.getConstantState());
            return animatedVectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m15232EcrQTnpuWeUzy(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("AnimatedVDCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("AnimatedVDCompat", "parser error", e2);
            return null;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4340zyhKqkFVOX(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            return DrawableCompat.m4330EcrQTnpuWeUzy(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.draw(canvas);
        if (this.f15096EcrQTnpuWeUz.f15103ixm.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4332RSAaYb(drawable) : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f15096EcrQTnpuWeUz.f15104zyhKqkFVOX;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4347oBRSAaY(drawable) : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15111hKqkFVOX == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new AnimatedVectorDrawableDelegateState(this.f15111hKqkFVOX.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getOpacity() : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4344qkFVOXoBRSAaY(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15089oBRSAaY);
                    int resourceId = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat vectorDrawableCompatM15263EcrQTnpuWeUzy = VectorDrawableCompat.m15263EcrQTnpuWeUzy(resources, resourceId, theme);
                        vectorDrawableCompatM15263EcrQTnpuWeUzy.m15270puWeUzyhK(false);
                        vectorDrawableCompatM15263EcrQTnpuWeUzy.setCallback(this.f15092lCixm);
                        VectorDrawableCompat vectorDrawableCompat = this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy;
                        if (vectorDrawableCompat != null) {
                            vectorDrawableCompat.setCallback(null);
                        }
                        this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy = vectorDrawableCompatM15263EcrQTnpuWeUzy;
                    }
                    typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f15087jtfZsNJMlC);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f15093VOXoBRSAa;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m15237jtfZsNJMlC(string, AnimatorInflaterCompat.m15247lCixm(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f15096EcrQTnpuWeUz.m15240zyhKqkFVOX();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4339puWeUzyhK(drawable) : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f15096EcrQTnpuWeUz.f15103ixm.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.isStateful() : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.setLevel(i) : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.setState(iArr) : this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4333fZsNJMl(drawable, z);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setAutoMirrored(z);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4342zyhKq(drawable, i);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4336RSAaYbLdHgwGP(drawable, colorStateList);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4334EcrQTnpuWeU(drawable, mode);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f15096EcrQTnpuWeUz.f15103ixm.isStarted()) {
                return;
            }
            this.f15096EcrQTnpuWeUz.f15103ixm.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f15096EcrQTnpuWeUz.f15103ixm.end();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m15236ixm(Animatable2Compat.AnimationCallback animationCallback) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            m15233RSAaYb((AnimatedVectorDrawable) drawable, animationCallback);
            return;
        }
        if (animationCallback == null) {
            return;
        }
        if (this.f15095zyhKqkFVO == null) {
            this.f15095zyhKqkFVO = new ArrayList();
        }
        if (this.f15095zyhKqkFVO.contains(animationCallback)) {
            return;
        }
        this.f15095zyhKqkFVO.add(animationCallback);
        if (this.f15098jtfZsNJMlC == null) {
            this.f15098jtfZsNJMlC = new AnimatorListenerAdapter() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f15095zyhKqkFVO);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i)).mo15229EcrQTnpuWeUzy(AnimatedVectorDrawableCompat.this);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f15095zyhKqkFVO);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i)).mo15230ixm(AnimatedVectorDrawableCompat.this);
                    }
                }
            };
        }
        this.f15096EcrQTnpuWeUz.f15103ixm.addListener(this.f15098jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m15237jtfZsNJMlC(String str, Animator animator) {
        animator.setTarget(this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.m15267RSAaYb(str));
        AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState = this.f15096EcrQTnpuWeUz;
        if (animatedVectorDrawableCompatState.f15102RSAaYb == null) {
            animatedVectorDrawableCompatState.f15102RSAaYb = new ArrayList();
            this.f15096EcrQTnpuWeUz.f15105oBRSAaY = new ArrayMap();
        }
        this.f15096EcrQTnpuWeUz.f15102RSAaYb.add(animator);
        this.f15096EcrQTnpuWeUz.f15105oBRSAaY.put(animator, str);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m15238qkFVOXoBRSAaY(Animatable2Compat.AnimationCallback animationCallback) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            m15234puWeUzyhK((AnimatedVectorDrawable) drawable, animationCallback);
        }
        ArrayList arrayList = this.f15095zyhKqkFVO;
        if (arrayList == null || animationCallback == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(animationCallback);
        if (this.f15095zyhKqkFVO.size() == 0) {
            m15239oBRSAaY();
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m15239oBRSAaY() {
        Animator.AnimatorListener animatorListener = this.f15098jtfZsNJMlC;
        if (animatorListener != null) {
            this.f15096EcrQTnpuWeUz.f15103ixm.removeListener(animatorListener);
            this.f15098jtfZsNJMlC = null;
        }
    }

    public AnimatedVectorDrawableCompat(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15096EcrQTnpuWeUz.f15101EcrQTnpuWeUzy.setColorFilter(colorFilter);
        }
    }

    public static class AnimatedVectorDrawableDelegateState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Drawable.ConstantState f15106zyhKqkFVOX;

        public AnimatedVectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f15106zyhKqkFVOX = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15106zyhKqkFVOX.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15106zyhKqkFVOX.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f15106zyhKqkFVOX.newDrawable();
            animatedVectorDrawableCompat.f15111hKqkFVOX = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f15092lCixm);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f15106zyhKqkFVOX.newDrawable(resources);
            animatedVectorDrawableCompat.f15111hKqkFVOX = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f15092lCixm);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f15106zyhKqkFVOX.newDrawable(resources, theme);
            animatedVectorDrawableCompat.f15111hKqkFVOX = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f15092lCixm);
            return animatedVectorDrawableCompat;
        }
    }

    public AnimatedVectorDrawableCompat(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Resources resources) {
        this.f15094RSAaY = null;
        this.f15098jtfZsNJMlC = null;
        this.f15095zyhKqkFVO = null;
        Drawable.Callback callback = new Drawable.Callback() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                AnimatedVectorDrawableCompat.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
            }
        };
        this.f15092lCixm = callback;
        this.f15093VOXoBRSAa = context;
        if (animatedVectorDrawableCompatState != null) {
            this.f15096EcrQTnpuWeUz = animatedVectorDrawableCompatState;
        } else {
            this.f15096EcrQTnpuWeUz = new AnimatedVectorDrawableCompatState(context, animatedVectorDrawableCompatState, callback, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
