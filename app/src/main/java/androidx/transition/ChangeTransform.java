package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class ChangeTransform extends Transition {

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static final String[] f14832qkFVOXoB = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final Property f14830fZsNJMlCixm = new Property<PathAnimatorMatrix, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        @Override // android.util.Property
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, float[] fArr) {
            pathAnimatorMatrix.m15022RSAaYb(fArr);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public float[] get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }
    };

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static final Property f14833sNJMlC = new Property<PathAnimatorMatrix, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        @Override // android.util.Property
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, PointF pointF) {
            pathAnimatorMatrix.m15023ixm(pointF);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }
    };

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static final boolean f14831HgwGPDjtf = true;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f14834AaYbLdH = true;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f14836oBRSAaYb = true;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public Matrix f14835xm = new Matrix();

    public static class GhostListener extends TransitionListenerAdapter {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public GhostView f14837EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public View f14838zyhKqkFVOX;

        public GhostListener(View view, GhostView ghostView) {
            this.f14838zyhKqkFVOX = view;
            this.f14837EcrQTnpuWeUzy = ghostView;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14986EcrQTnpuWeUzy(Transition transition) {
            this.f14837EcrQTnpuWeUzy.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
            transition.mo15117Cixm(this);
            GhostViewUtils.m15063EcrQTnpuWeUzy(this.f14838zyhKqkFVOX);
            this.f14838zyhKqkFVOX.setTag(R.id.transition_transform, null);
            this.f14838zyhKqkFVOX.setTag(R.id.parent_matrix, null);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo14989puWeUzyhK(Transition transition) {
            this.f14837EcrQTnpuWeUzy.setVisibility(0);
        }
    }

    public static class Listener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Matrix f14839EcrQTnpuWeUzy = new Matrix();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f14840RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f14841ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Matrix f14842puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f14843zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Transforms f14844jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final PathAnimatorMatrix f14845qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final View f14846oBRSAaY;

        public Listener(View view, Transforms transforms, PathAnimatorMatrix pathAnimatorMatrix, Matrix matrix, boolean z, boolean z2) {
            this.f14841ixm = z;
            this.f14840RSAaYb = z2;
            this.f14846oBRSAaY = view;
            this.f14844jtfZsNJMlC = transforms;
            this.f14845qkFVOXoBRSAaY = pathAnimatorMatrix;
            this.f14842puWeUzyhK = matrix;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f14843zyhKqkFVOX = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f14843zyhKqkFVOX) {
                if (this.f14841ixm && this.f14840RSAaYb) {
                    m15020zyhKqkFVOX(this.f14842puWeUzyhK);
                } else {
                    this.f14846oBRSAaY.setTag(R.id.transition_transform, null);
                    this.f14846oBRSAaY.setTag(R.id.parent_matrix, null);
                }
            }
            ViewUtils.m15185RSAaYb(this.f14846oBRSAaY, null);
            this.f14844jtfZsNJMlC.m15025zyhKqkFVOX(this.f14846oBRSAaY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            m15020zyhKqkFVOX(this.f14845qkFVOXoBRSAaY.m15024zyhKqkFVOX());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.m15010HgwGPDjtf(this.f14846oBRSAaY);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m15020zyhKqkFVOX(Matrix matrix) {
            this.f14839EcrQTnpuWeUzy.set(matrix);
            this.f14846oBRSAaY.setTag(R.id.transition_transform, this.f14839EcrQTnpuWeUzy);
            this.f14844jtfZsNJMlC.m15025zyhKqkFVOX(this.f14846oBRSAaY);
        }
    }

    public static class PathAnimatorMatrix {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final View f14847EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f14848RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float[] f14849ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Matrix f14850zyhKqkFVOX = new Matrix();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f14851oBRSAaY;

        public PathAnimatorMatrix(View view, float[] fArr) {
            this.f14847EcrQTnpuWeUzy = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f14849ixm = fArr2;
            this.f14848RSAaYb = fArr2[2];
            this.f14851oBRSAaY = fArr2[5];
            m15021EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m15021EcrQTnpuWeUzy() {
            float[] fArr = this.f14849ixm;
            fArr[2] = this.f14848RSAaYb;
            fArr[5] = this.f14851oBRSAaY;
            this.f14850zyhKqkFVOX.setValues(fArr);
            ViewUtils.m15185RSAaYb(this.f14847EcrQTnpuWeUzy, this.f14850zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m15022RSAaYb(float[] fArr) {
            System.arraycopy(fArr, 0, this.f14849ixm, 0, fArr.length);
            m15021EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m15023ixm(PointF pointF) {
            this.f14848RSAaYb = pointF.x;
            this.f14851oBRSAaY = pointF.y;
            m15021EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Matrix m15024zyhKqkFVOX() {
            return this.f14850zyhKqkFVOX;
        }
    }

    public static class Transforms {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final float f14852EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final float f14853RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float f14854ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final float f14855puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final float f14856zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final float f14857jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final float f14858qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final float f14859oBRSAaY;

        public Transforms(View view) {
            this.f14856zyhKqkFVOX = view.getTranslationX();
            this.f14852EcrQTnpuWeUzy = view.getTranslationY();
            this.f14854ixm = ViewCompat.m4949EcrQTnpuWeU(view);
            this.f14853RSAaYb = view.getScaleX();
            this.f14859oBRSAaY = view.getScaleY();
            this.f14857jtfZsNJMlC = view.getRotationX();
            this.f14858qkFVOXoBRSAaY = view.getRotationY();
            this.f14855puWeUzyhK = view.getRotation();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Transforms)) {
                return false;
            }
            Transforms transforms = (Transforms) obj;
            return transforms.f14856zyhKqkFVOX == this.f14856zyhKqkFVOX && transforms.f14852EcrQTnpuWeUzy == this.f14852EcrQTnpuWeUzy && transforms.f14854ixm == this.f14854ixm && transforms.f14853RSAaYb == this.f14853RSAaYb && transforms.f14859oBRSAaY == this.f14859oBRSAaY && transforms.f14857jtfZsNJMlC == this.f14857jtfZsNJMlC && transforms.f14858qkFVOXoBRSAaY == this.f14858qkFVOXoBRSAaY && transforms.f14855puWeUzyhK == this.f14855puWeUzyhK;
        }

        public int hashCode() {
            float f = this.f14856zyhKqkFVOX;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f14852EcrQTnpuWeUzy;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f14854ixm;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f14853RSAaYb;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f14859oBRSAaY;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f14857jtfZsNJMlC;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f14858qkFVOXoBRSAaY;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f14855puWeUzyhK;
            return iFloatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m15025zyhKqkFVOX(View view) {
            ChangeTransform.m15009yhKqkFVOXoB(view, this.f14856zyhKqkFVOX, this.f14852EcrQTnpuWeUzy, this.f14854ixm, this.f14853RSAaYb, this.f14859oBRSAaY, this.f14857jtfZsNJMlC, this.f14858qkFVOXoBRSAaY, this.f14855puWeUzyhK);
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public static void m15009yhKqkFVOXoB(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.m4931yhKqkFVOXoB(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static void m15010HgwGPDjtf(View view) {
        m15009yhKqkFVOXoB(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m15011xm(TransitionValues transitionValues) {
        View view = transitionValues.f15023EcrQTnpuWeUzy;
        if (view.getVisibility() == 8) {
            return;
        }
        transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:parent", view.getParent());
        transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:transforms", new Transforms(view));
        Matrix matrix = view.getMatrix();
        transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f14836oBRSAaYb) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            ViewUtils.m15188puWeUzyhK(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:parentMatrix", matrix2);
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        m15011xm(transitionValues);
        if (f14831HgwGPDjtf) {
            return;
        }
        ((ViewGroup) transitionValues.f15023EcrQTnpuWeUzy.getParent()).startViewTransition(transitionValues.f15023EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final ObjectAnimator m15012fZsNJMlCixm(TransitionValues transitionValues, TransitionValues transitionValues2, boolean z) {
        Matrix matrix = (Matrix) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) transitionValues2.f15025zyhKqkFVOX.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = MatrixUtils.f14900zyhKqkFVOX;
        }
        if (matrix2 == null) {
            matrix2 = MatrixUtils.f14900zyhKqkFVOX;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        Transforms transforms = (Transforms) transitionValues2.f15025zyhKqkFVOX.get("android:changeTransform:transforms");
        View view = transitionValues2.f15023EcrQTnpuWeUzy;
        m15010HgwGPDjtf(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        PathAnimatorMatrix pathAnimatorMatrix = new PathAnimatorMatrix(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(pathAnimatorMatrix, PropertyValuesHolder.ofObject(f14830fZsNJMlCixm, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.m15074zyhKqkFVOX(f14833sNJMlC, m15143hKqkFVOX().mo14966zyhKqkFVOX(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        Listener listener = new Listener(view, transforms, pathAnimatorMatrix, matrix3, z, this.f14834AaYbLdH);
        objectAnimatorOfPropertyValuesHolder.addListener(listener);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(listener);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public Animator mo14972EcrQTnpuWeU(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null || !transitionValues.f15025zyhKqkFVOX.containsKey("android:changeTransform:parent") || !transitionValues2.f15025zyhKqkFVOX.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:parent");
        boolean z = this.f14836oBRSAaYb && !m15014sNJMlC(viewGroup2, (ViewGroup) transitionValues2.f15025zyhKqkFVOX.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            m15015oBRSAaYbLdHgwGPD(transitionValues, transitionValues2);
        }
        ObjectAnimator objectAnimatorM15012fZsNJMlCixm = m15012fZsNJMlCixm(transitionValues, transitionValues2, z);
        if (z && objectAnimatorM15012fZsNJMlCixm != null && this.f14834AaYbLdH) {
            m15013qkFVOXoB(viewGroup, transitionValues, transitionValues2);
            return objectAnimatorM15012fZsNJMlCixm;
        }
        if (!f14831HgwGPDjtf) {
            viewGroup2.endViewTransition(transitionValues.f15023EcrQTnpuWeUzy);
        }
        return objectAnimatorM15012fZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m15013qkFVOXoB(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view = transitionValues2.f15023EcrQTnpuWeUzy;
        Matrix matrix = new Matrix((Matrix) transitionValues2.f15025zyhKqkFVOX.get("android:changeTransform:parentMatrix"));
        ViewUtils.m15186lCixm(viewGroup, matrix);
        GhostView ghostViewM15064zyhKqkFVOX = GhostViewUtils.m15064zyhKqkFVOX(view, viewGroup, matrix);
        if (ghostViewM15064zyhKqkFVOX == null) {
            return;
        }
        ghostViewM15064zyhKqkFVOX.mo15042zyhKqkFVOX((ViewGroup) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:parent"), transitionValues.f15023EcrQTnpuWeUzy);
        Transition transition = this;
        while (true) {
            TransitionSet transitionSet = transition.f14972VOXoBRSAaYb;
            if (transitionSet == null) {
                break;
            } else {
                transition = transitionSet;
            }
        }
        transition.mo15125zyhKqkFVOX(new GhostListener(view, ghostViewM15064zyhKqkFVOX));
        if (f14831HgwGPDjtf) {
            View view2 = transitionValues.f15023EcrQTnpuWeUzy;
            if (view2 != transitionValues2.f15023EcrQTnpuWeUzy) {
                ViewUtils.m15190jtfZsNJMlC(view2, 0.0f);
            }
            ViewUtils.m15190jtfZsNJMlC(view, 1.0f);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public String[] mo14974YbLdHgw() {
        return f14832qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final boolean m15014sNJMlC(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!m15119sNJMlCixm(viewGroup) || !m15119sNJMlCixm(viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        TransitionValues transitionValuesM15112sNJMlCixm = m15112sNJMlCixm(viewGroup, true);
        return transitionValuesM15112sNJMlCixm != null && viewGroup2 == transitionValuesM15112sNJMlCixm.f15023EcrQTnpuWeUzy;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        m15011xm(transitionValues);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m15015oBRSAaYbLdHgwGPD(TransitionValues transitionValues, TransitionValues transitionValues2) {
        Matrix matrix = (Matrix) transitionValues2.f15025zyhKqkFVOX.get("android:changeTransform:parentMatrix");
        transitionValues2.f15023EcrQTnpuWeUzy.setTag(R.id.parent_matrix, matrix);
        Matrix matrix2 = this.f14835xm;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            transitionValues.f15025zyhKqkFVOX.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) transitionValues.f15025zyhKqkFVOX.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }
}
