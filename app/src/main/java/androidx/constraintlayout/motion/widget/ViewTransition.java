package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ViewTransition {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f3973EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f3974DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f3975RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f3976fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f3977EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f3978lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f3979DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Context f3980RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public String f3981qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f3982ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f3983puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f3984zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public String f3985YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f3986zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public KeyFrames f3987jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ConstraintSet.Constraint f3988qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f3989OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f3990zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f3991oBRSAaY;

    public static class Animate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f3994EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f3995DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public MotionController f3996RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Interpolator f3998lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f3999RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public long f4000qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f4001ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ViewTransitionController f4002puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f4003zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f4004YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4006jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4008oBRSAaY;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public KeyCache f4007qkFVOXoBRSAaY = new KeyCache();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f3997fZsNJMl = false;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Rect f4005zyhKq = new Rect();

        public Animate(ViewTransitionController viewTransitionController, MotionController motionController, int i, int i2, int i3, Interpolator interpolator, int i4, int i5) {
            this.f3999RSAaYbLdHgwGP = false;
            this.f4002puWeUzyhK = viewTransitionController;
            this.f3996RSAaYb = motionController;
            this.f4008oBRSAaY = i;
            this.f4006jtfZsNJMlC = i2;
            long jNanoTime = System.nanoTime();
            this.f4001ixm = jNanoTime;
            this.f4000qkFVOXoB = jNanoTime;
            this.f4002puWeUzyhK.m3250zyhKqkFVOX(this);
            this.f3998lCixm = interpolator;
            this.f4003zyhKqkFVOX = i4;
            this.f3994EcrQTnpuWeUzy = i5;
            if (i3 == 3) {
                this.f3999RSAaYbLdHgwGP = true;
            }
            this.f3995DjtfZs = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            m3244zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3241EcrQTnpuWeUzy() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.f4000qkFVOXoB;
            this.f4000qkFVOXoB = jNanoTime;
            float f = this.f4004YbLdHgwGPDjtfZsN + (((float) (j * 1.0E-6d)) * this.f3995DjtfZs);
            this.f4004YbLdHgwGPDjtfZsN = f;
            if (f >= 1.0f) {
                this.f4004YbLdHgwGPDjtfZsN = 1.0f;
            }
            Interpolator interpolator = this.f3998lCixm;
            float interpolation = interpolator == null ? this.f4004YbLdHgwGPDjtfZsN : interpolator.getInterpolation(this.f4004YbLdHgwGPDjtfZsN);
            MotionController motionController = this.f3996RSAaYb;
            boolean zM2990AaYbLdHgwGPDjtfZ = motionController.m2990AaYbLdHgwGPDjtfZ(motionController.f3681EcrQTnpuWeUzy, interpolation, jNanoTime, this.f4007qkFVOXoBRSAaY);
            if (this.f4004YbLdHgwGPDjtfZsN >= 1.0f) {
                if (this.f4003zyhKqkFVOX != -1) {
                    this.f3996RSAaYb.m2992xm().setTag(this.f4003zyhKqkFVOX, Long.valueOf(System.nanoTime()));
                }
                if (this.f3994EcrQTnpuWeUzy != -1) {
                    this.f3996RSAaYb.m2992xm().setTag(this.f3994EcrQTnpuWeUzy, null);
                }
                if (!this.f3999RSAaYbLdHgwGP) {
                    this.f4002puWeUzyhK.m3253oBRSAaY(this);
                }
            }
            if (this.f4004YbLdHgwGPDjtfZsN < 1.0f || zM2990AaYbLdHgwGPDjtfZ) {
                this.f4002puWeUzyhK.m3247RSAaYb();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m3242RSAaYb(int i, float f, float f2) {
            if (i == 1) {
                if (this.f3997fZsNJMl) {
                    return;
                }
                m3245oBRSAaY(true);
            } else {
                if (i != 2) {
                    return;
                }
                this.f3996RSAaYb.m2992xm().getHitRect(this.f4005zyhKq);
                if (this.f4005zyhKq.contains((int) f, (int) f2) || this.f3997fZsNJMl) {
                    return;
                }
                m3245oBRSAaY(true);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m3243ixm() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.f4000qkFVOXoB;
            this.f4000qkFVOXoB = jNanoTime;
            float f = this.f4004YbLdHgwGPDjtfZsN - (((float) (j * 1.0E-6d)) * this.f3995DjtfZs);
            this.f4004YbLdHgwGPDjtfZsN = f;
            if (f < 0.0f) {
                this.f4004YbLdHgwGPDjtfZsN = 0.0f;
            }
            Interpolator interpolator = this.f3998lCixm;
            float interpolation = interpolator == null ? this.f4004YbLdHgwGPDjtfZsN : interpolator.getInterpolation(this.f4004YbLdHgwGPDjtfZsN);
            MotionController motionController = this.f3996RSAaYb;
            boolean zM2990AaYbLdHgwGPDjtfZ = motionController.m2990AaYbLdHgwGPDjtfZ(motionController.f3681EcrQTnpuWeUzy, interpolation, jNanoTime, this.f4007qkFVOXoBRSAaY);
            if (this.f4004YbLdHgwGPDjtfZsN <= 0.0f) {
                if (this.f4003zyhKqkFVOX != -1) {
                    this.f3996RSAaYb.m2992xm().setTag(this.f4003zyhKqkFVOX, Long.valueOf(System.nanoTime()));
                }
                if (this.f3994EcrQTnpuWeUzy != -1) {
                    this.f3996RSAaYb.m2992xm().setTag(this.f3994EcrQTnpuWeUzy, null);
                }
                this.f4002puWeUzyhK.m3253oBRSAaY(this);
            }
            if (this.f4004YbLdHgwGPDjtfZsN > 0.0f || zM2990AaYbLdHgwGPDjtfZ) {
                this.f4002puWeUzyhK.m3247RSAaYb();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3244zyhKqkFVOX() {
            if (this.f3997fZsNJMl) {
                m3243ixm();
            } else {
                m3241EcrQTnpuWeUzy();
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m3245oBRSAaY(boolean z) {
            int i;
            this.f3997fZsNJMl = z;
            if (z && (i = this.f4006jtfZsNJMlC) != -1) {
                this.f3995DjtfZs = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.f4002puWeUzyhK.m3247RSAaYb();
            this.f4000qkFVOXoB = System.nanoTime();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m3232zyhKqkFVOX(ViewTransition viewTransition, View[] viewArr) {
        if (viewTransition.f3977EcrQTnpuWeU != -1) {
            for (View view : viewArr) {
                view.setTag(viewTransition.f3977EcrQTnpuWeU, Long.valueOf(System.nanoTime()));
            }
        }
        if (viewTransition.f3990zyhKqkFVOX != -1) {
            for (View view2 : viewArr) {
                view2.setTag(viewTransition.f3990zyhKqkFVOX, null);
            }
        }
    }

    public String toString() {
        return "ViewTransition(" + Debug.m2923ixm(this.f3980RSAaYbLdHgwGP, this.f3984zyhKqkFVOX) + ")";
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m3233EcrQTnpuWeUzy(ViewTransitionController viewTransitionController, MotionLayout motionLayout, View view) {
        MotionController motionController = new MotionController(view);
        motionController.m2972VOXoBRSAa(view);
        this.f3987jtfZsNJMlC.m2946zyhKqkFVOX(motionController);
        motionController.m2971EcrQTnpuWeU(motionLayout.getWidth(), motionLayout.getHeight(), this.f3983puWeUzyhK, System.nanoTime());
        new Animate(viewTransitionController, motionController, this.f3983puWeUzyhK, this.f3978lCixm, this.f3973EcrQTnpuWeUzy, m3238jtfZsNJMlC(motionLayout.getContext()), this.f3977EcrQTnpuWeU, this.f3990zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m3234RSAaYb(View view) {
        int i = this.f3989OXoBRSAaYbL;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.f3979DjtfZsNJMl;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m3235lCixm(MotionScene.Transition transition, View view) {
        int i = this.f3983puWeUzyhK;
        if (i != -1) {
            transition.m3198EcrQTnpuWeUz(i);
        }
        transition.m3203jtfZsNJMlC(this.f3975RSAaYb);
        transition.m3193RSAaY(this.f3974DjtfZs, this.f3981qkFVOXoB, this.f3986zyhKq);
        int id = view.getId();
        KeyFrames keyFrames = this.f3987jtfZsNJMlC;
        if (keyFrames != null) {
            ArrayList arrayListM2944RSAaYb = keyFrames.m2944RSAaYb(-1);
            KeyFrames keyFrames2 = new KeyFrames();
            int size = arrayListM2944RSAaYb.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM2944RSAaYb.get(i2);
                i2++;
                keyFrames2.m2945ixm(((Key) obj).clone().m2934puWeUzyhK(id));
            }
            transition.m3202OXoBRSAaYbL(keyFrames2);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m3236ixm(ViewTransitionController viewTransitionController, MotionLayout motionLayout, int i, ConstraintSet constraintSet, final View... viewArr) {
        if (this.f3982ixm) {
            return;
        }
        int i2 = this.f3991oBRSAaY;
        if (i2 == 2) {
            m3233EcrQTnpuWeUzy(viewTransitionController, motionLayout, viewArr[0]);
            return;
        }
        if (i2 == 1) {
            for (int i3 : motionLayout.getConstraintSetIds()) {
                if (i3 != i) {
                    ConstraintSet constraintSetM3046AaYbLdH = motionLayout.m3046AaYbLdH(i3);
                    for (View view : viewArr) {
                        ConstraintSet.Constraint constraintM3352lCixm = constraintSetM3046AaYbLdH.m3352lCixm(view.getId());
                        ConstraintSet.Constraint constraint = this.f3988qkFVOXoBRSAaY;
                        if (constraint != null) {
                            constraint.m3373RSAaYb(constraintM3352lCixm);
                            constraintM3352lCixm.f4295qkFVOXoBRSAaY.putAll(this.f3988qkFVOXoBRSAaY.f4295qkFVOXoBRSAaY);
                        }
                    }
                }
            }
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.m3356RSAaYbLdHgwGP(constraintSet);
        for (View view2 : viewArr) {
            ConstraintSet.Constraint constraintM3352lCixm2 = constraintSet2.m3352lCixm(view2.getId());
            ConstraintSet.Constraint constraint2 = this.f3988qkFVOXoBRSAaY;
            if (constraint2 != null) {
                constraint2.m3373RSAaYb(constraintM3352lCixm2);
                constraintM3352lCixm2.f4295qkFVOXoBRSAaY.putAll(this.f3988qkFVOXoBRSAaY.f4295qkFVOXoBRSAaY);
            }
        }
        motionLayout.m3043lCixm(i, constraintSet2);
        int i4 = R.id.view_transition;
        motionLayout.m3043lCixm(i4, constraintSet);
        motionLayout.m3068bLdHgwGPDjtfZs(i4, -1, -1);
        MotionScene.Transition transition = new MotionScene.Transition(-1, motionLayout.f3746LdHgwGPDjtfZ, i4, i);
        for (View view3 : viewArr) {
            m3235lCixm(transition, view3);
        }
        motionLayout.setTransition(transition);
        motionLayout.m3053hKqkFVO(new Runnable() { // from class: com.dev47apps.obsdroidcam.xq
            @Override // java.lang.Runnable
            public final void run() {
                ViewTransition.m3232zyhKqkFVOX(this.f20311hKqkFVOX, viewArr);
            }
        });
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m3237puWeUzyhK(int i) {
        int i2 = this.f3973EcrQTnpuWeUzy;
        if (i2 == 1) {
            return i == 0;
        }
        if (i2 == 2) {
            return i == 1;
        }
        return i2 == 3 && i == 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Interpolator m3238jtfZsNJMlC(Context context) {
        int i = this.f3974DjtfZs;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, this.f3986zyhKq);
        }
        if (i == -1) {
            final Easing easingM2434ixm = Easing.m2434ixm(this.f3981qkFVOXoB);
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.ViewTransition.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    return (float) easingM2434ixm.mo2436zyhKqkFVOX(f);
                }
            };
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m3239qkFVOXoBRSAaY(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f3976fZsNJMl == -1 && this.f3985YbLdHgwGPDjtfZsN == null) || !m3234RSAaYb(view)) {
            return false;
        }
        if (view.getId() == this.f3976fZsNJMl) {
            return true;
        }
        return this.f3985YbLdHgwGPDjtfZsN != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f4189) != null && str.matches(this.f3985YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m3240oBRSAaY() {
        return this.f3984zyhKqkFVOX;
    }
}
