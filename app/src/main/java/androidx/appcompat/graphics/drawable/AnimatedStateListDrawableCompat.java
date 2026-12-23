package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawableCompat implements TintAwareDrawable {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f530xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Transition f531OXoBRS;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f532sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public AnimatedStateListState f533YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f534VOXoBRSAaYb;

    public static class AnimatableTransition extends Transition {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Animatable f535zyhKqkFVOX;

        public AnimatableTransition(Animatable animatable) {
            super();
            this.f535zyhKqkFVOX = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo572RSAaYb() {
            this.f535zyhKqkFVOX.stop();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo573ixm() {
            this.f535zyhKqkFVOX.start();
        }
    }

    public static class AnimatedStateListState extends StateListDrawableCompat.StateListState {

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public LongSparseArray f536eUzyhK;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public SparseArrayCompat f537OXoBRSAa;

        public AnimatedStateListState(AnimatedStateListState animatedStateListState, AnimatedStateListDrawableCompat animatedStateListDrawableCompat, Resources resources) {
            super(animatedStateListState, animatedStateListDrawableCompat, resources);
            if (animatedStateListState != null) {
                this.f536eUzyhK = animatedStateListState.f536eUzyhK;
                this.f537OXoBRSAa = animatedStateListState.f537OXoBRSAa;
            } else {
                this.f536eUzyhK = new LongSparseArray();
                this.f537OXoBRSAa = new SparseArrayCompat();
            }
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public static long m574zyhKqkFVO(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public int m575lCixm(int i) {
            if (i < 0) {
                return 0;
            }
            return ((Integer) this.f537OXoBRSAa.m2220jtfZsNJMlC(i, 0)).intValue();
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public int m576EcrQTnpuWeU(int i, int i2) {
            return (int) ((Long) this.f536eUzyhK.m2021qkFVOXoBRSAaY(m574zyhKqkFVO(i, i2), -1L)).longValue();
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public boolean m577XoBRSAaYbLdHgw(int i, int i2) {
            return (((Long) this.f536eUzyhK.m2021qkFVOXoBRSAaY(m574zyhKqkFVO(i, i2), -1L)).longValue() & 8589934592L) != 0;
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public int m578ZsNJMlCixm(int[] iArr) {
            int iM630RSAaY = super.m630RSAaY(iArr);
            return iM630RSAaY >= 0 ? iM630RSAaY : super.m630RSAaY(StateSet.WILD_CARD);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void mo579DjtfZsNJMl() {
            this.f536eUzyhK = this.f536eUzyhK.clone();
            this.f537OXoBRSAa = this.f537OXoBRSAa.clone();
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public boolean m580Cixm(int i, int i2) {
            return (((Long) this.f536eUzyhK.m2021qkFVOXoBRSAaY(m574zyhKqkFVO(i, i2), -1L)).longValue() & 4294967296L) != 0;
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int m581LdHgwGPDjtfZsNJM(int[] iArr, Drawable drawable, int i) {
            int iM629VOXoBRSAa = super.m629VOXoBRSAa(iArr, drawable);
            this.f537OXoBRSAa.m2215lCixm(iM629VOXoBRSAa, Integer.valueOf(i));
            return iM629VOXoBRSAa;
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int m582jtfZsNJMlC(int i, int i2, Drawable drawable, boolean z) {
            int iM613zyhKqkFVOX = super.m613zyhKqkFVOX(drawable);
            long jM574zyhKqkFVO = m574zyhKqkFVO(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iM613zyhKqkFVOX;
            this.f536eUzyhK.m2018zyhKqkFVOX(jM574zyhKqkFVO, Long.valueOf(j2 | j));
            if (z) {
                this.f536eUzyhK.m2018zyhKqkFVOX(m574zyhKqkFVO(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iM613zyhKqkFVOX;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }
    }

    public static class AnimatedVectorDrawableTransition extends Transition {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AnimatedVectorDrawableCompat f538zyhKqkFVOX;

        public AnimatedVectorDrawableTransition(AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
            super();
            this.f538zyhKqkFVOX = animatedVectorDrawableCompat;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo572RSAaYb() {
            this.f538zyhKqkFVOX.stop();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo573ixm() {
            this.f538zyhKqkFVOX.start();
        }
    }

    public static class AnimationDrawableTransition extends Transition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f539EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ObjectAnimator f540zyhKqkFVOX;

        public AnimationDrawableTransition(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            FrameInterpolator frameInterpolator = new FrameInterpolator(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(frameInterpolator.m586zyhKqkFVOX());
            objectAnimatorOfInt.setInterpolator(frameInterpolator);
            this.f539EcrQTnpuWeUzy = z2;
            this.f540zyhKqkFVOX = objectAnimatorOfInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo583EcrQTnpuWeUzy() {
            this.f540zyhKqkFVOX.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo572RSAaYb() {
            this.f540zyhKqkFVOX.cancel();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo573ixm() {
            this.f540zyhKqkFVOX.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean mo584zyhKqkFVOX() {
            return this.f539EcrQTnpuWeUzy;
        }
    }

    public static class FrameInterpolator implements TimeInterpolator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f541EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f542ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int[] f543zyhKqkFVOX;

        public FrameInterpolator(AnimationDrawable animationDrawable, boolean z) {
            m585EcrQTnpuWeUzy(animationDrawable, z);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f542ixm) + 0.5f);
            int i2 = this.f541EcrQTnpuWeUzy;
            int[] iArr = this.f543zyhKqkFVOX;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f542ixm : 0.0f);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m585EcrQTnpuWeUzy(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f541EcrQTnpuWeUzy = numberOfFrames;
            int[] iArr = this.f543zyhKqkFVOX;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f543zyhKqkFVOX = new int[numberOfFrames];
            }
            int[] iArr2 = this.f543zyhKqkFVOX;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f542ixm = i;
            return i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m586zyhKqkFVOX() {
            return this.f542ixm;
        }
    }

    public static abstract class Transition {
        private Transition() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo583EcrQTnpuWeUzy() {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract void mo572RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public abstract void mo573ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo584zyhKqkFVOX() {
            return false;
        }
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    private void m560EcrQTnpuWeU() {
        onStateChange(getState());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static AnimatedStateListDrawableCompat m561qkFVOXoB(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat animatedStateListDrawableCompat = new AnimatedStateListDrawableCompat();
            animatedStateListDrawableCompat.m569zyhKq(context, resources, xmlPullParser, attributeSet, theme);
            return animatedStateListDrawableCompat;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        Transition transition = this.f531OXoBRS;
        if (transition != null) {
            transition.mo572RSAaYb();
            this.f531OXoBRS = null;
            m592qkFVOXoBRSAaY(this.f530xb13f1487);
            this.f530xb13f1487 = -1;
            this.f534VOXoBRSAaYb = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f532sNJMlCixm && super.mutate() == this) {
            this.f533YbLdHgw.mo579DjtfZsNJMl();
            this.f532sNJMlCixm = true;
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int iM578ZsNJMlCixm = this.f533YbLdHgw.m578ZsNJMlCixm(iArr);
        boolean z = iM578ZsNJMlCixm != m590ixm() && (m565DjtfZsNJMl(iM578ZsNJMlCixm) || m592qkFVOXoBRSAaY(iM578ZsNJMlCixm));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z : z;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Transition transition = this.f531OXoBRS;
        if (transition != null && (visible || z2)) {
            if (z) {
                transition.mo573ixm();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AnimatedStateListState mo562EcrQTnpuWeUzy() {
        return new AnimatedStateListState(this.f533YbLdHgw, this, null);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m565DjtfZsNJMl(int i) {
        int iM590ixm;
        int iM576EcrQTnpuWeU;
        Transition animatableTransition;
        Transition transition = this.f531OXoBRS;
        if (transition == null) {
            iM590ixm = m590ixm();
        } else {
            if (i == this.f530xb13f1487) {
                return true;
            }
            if (i == this.f534VOXoBRSAaYb && transition.mo584zyhKqkFVOX()) {
                transition.mo583EcrQTnpuWeUzy();
                this.f530xb13f1487 = this.f534VOXoBRSAaYb;
                this.f534VOXoBRSAaYb = i;
                return true;
            }
            iM590ixm = this.f530xb13f1487;
            transition.mo572RSAaYb();
        }
        this.f531OXoBRS = null;
        this.f534VOXoBRSAaYb = -1;
        this.f530xb13f1487 = -1;
        AnimatedStateListState animatedStateListState = this.f533YbLdHgw;
        int iM575lCixm = animatedStateListState.m575lCixm(iM590ixm);
        int iM575lCixm2 = animatedStateListState.m575lCixm(i);
        if (iM575lCixm2 == 0 || iM575lCixm == 0 || (iM576EcrQTnpuWeU = animatedStateListState.m576EcrQTnpuWeU(iM575lCixm, iM575lCixm2)) < 0) {
            return false;
        }
        boolean zM577XoBRSAaYbLdHgw = animatedStateListState.m577XoBRSAaYbLdHgw(iM575lCixm, iM575lCixm2);
        m592qkFVOXoBRSAaY(iM576EcrQTnpuWeU);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            animatableTransition = new AnimationDrawableTransition((AnimationDrawable) current, animatedStateListState.m580Cixm(iM575lCixm, iM575lCixm2), zM577XoBRSAaYbLdHgw);
        } else {
            if (!(current instanceof AnimatedVectorDrawableCompat)) {
                if (current instanceof Animatable) {
                    animatableTransition = new AnimatableTransition((Animatable) current);
                }
                return false;
            }
            animatableTransition = new AnimatedVectorDrawableTransition((AnimatedVectorDrawableCompat) current);
        }
        animatableTransition.mo573ixm();
        this.f531OXoBRS = animatableTransition;
        this.f534VOXoBRSAaYb = iM590ixm;
        this.f530xb13f1487 = i;
        return true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m566RSAaYbLdHgwGP(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m571zyhKqkFVOX(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m570OXoBRSAaYbL(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m567ixm(TypedArray typedArray) {
        AnimatedStateListState animatedStateListState = this.f533YbLdHgw;
        animatedStateListState.f561RSAaYb |= Compatibility.Api21Impl.m631EcrQTnpuWeUzy(typedArray);
        animatedStateListState.m623hKqkFVOX(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_variablePadding, animatedStateListState.f564lCixm));
        animatedStateListState.m605lCixm(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_constantSize, animatedStateListState.f559DjtfZs));
        animatedStateListState.m618xm(typedArray.getInt(R.styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, animatedStateListState.f566VOXoBRSAa));
        animatedStateListState.m606sNJMlCixm(typedArray.getInt(R.styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, animatedStateListState.f567RSAaY));
        setDither(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_dither, animatedStateListState.f584AaYbLdHgwGPDjtfZ));
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void mo568puWeUzyhK(DrawableContainerCompat.DrawableContainerState drawableContainerState) {
        super.mo568puWeUzyhK(drawableContainerState);
        if (drawableContainerState instanceof AnimatedStateListState) {
            this.f533YbLdHgw = (AnimatedStateListState) drawableContainerState;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m569zyhKq(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableCompat);
        setVisible(typedArrayM4202YbLdHgwGPDjtfZsN.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        m567ixm(typedArrayM4202YbLdHgwGPDjtfZsN);
        m589lCixm(resources);
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        m566RSAaYbLdHgwGP(context, resources, xmlPullParser, attributeSet, theme);
        m560EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m570OXoBRSAaYbL(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableTransition);
        int resourceId = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable drawableM1374fZsNJMl = resourceId3 > 0 ? ResourceManagerInternal.m1368puWeUzyhK().m1374fZsNJMl(context, resourceId3) : null;
        boolean z = typedArrayM4202YbLdHgwGPDjtfZsN.getBoolean(R.styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        if (drawableM1374fZsNJMl == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM1374fZsNJMl = xmlPullParser.getName().equals("animated-vector") ? AnimatedVectorDrawableCompat.m15232EcrQTnpuWeUzy(context, resources, xmlPullParser, attributeSet, theme) : Compatibility.Api21Impl.m633zyhKqkFVOX(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM1374fZsNJMl == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f533YbLdHgw.m582jtfZsNJMlC(resourceId, resourceId2, drawableM1374fZsNJMl, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int m571zyhKqkFVOX(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableItem);
        int resourceId = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(R.styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = typedArrayM4202YbLdHgwGPDjtfZsN.getResourceId(R.styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable drawableM1374fZsNJMl = resourceId2 > 0 ? ResourceManagerInternal.m1368puWeUzyhK().m1374fZsNJMl(context, resourceId2) : null;
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        int[] iArrM628YbLdHgwGPDjtfZsN = m628YbLdHgwGPDjtfZsN(attributeSet);
        if (drawableM1374fZsNJMl == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM1374fZsNJMl = xmlPullParser.getName().equals("vector") ? VectorDrawableCompat.m15264ixm(resources, xmlPullParser, attributeSet, theme) : Compatibility.Api21Impl.m633zyhKqkFVOX(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM1374fZsNJMl != null) {
            return this.f533YbLdHgw.m581LdHgwGPDjtfZsNJM(iArrM628YbLdHgwGPDjtfZsN, drawableM1374fZsNJMl, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    public AnimatedStateListDrawableCompat(AnimatedStateListState animatedStateListState, Resources resources) {
        super(null);
        this.f530xb13f1487 = -1;
        this.f534VOXoBRSAaYb = -1;
        mo568puWeUzyhK(new AnimatedStateListState(animatedStateListState, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
