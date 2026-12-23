package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintSet {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f4286zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final int[] f4282qkFVOXoBRSAaY = {0, 4, 8};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static SparseIntArray f4281puWeUzyhK = new SparseIntArray();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static SparseIntArray f4280lCixm = new SparseIntArray();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f4283EcrQTnpuWeUzy = "";

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f4285ixm = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public HashMap f4284RSAaYb = new HashMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f4288oBRSAaY = true;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public HashMap f4287jtfZsNJMlC = new HashMap();

    public static class Constraint {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f4289EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Delta f4292puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4293zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final PropertySet f4291ixm = new PropertySet();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Motion f4290RSAaYb = new Motion();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Layout f4296oBRSAaY = new Layout();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Transform f4294jtfZsNJMlC = new Transform();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public HashMap f4295qkFVOXoBRSAaY = new HashMap();

        public static class Delta {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int[] f4304zyhKqkFVOX = new int[10];

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int[] f4297EcrQTnpuWeUzy = new int[10];

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f4302ixm = 0;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int[] f4299RSAaYb = new int[10];

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public float[] f4308oBRSAaY = new float[10];

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public int f4306jtfZsNJMlC = 0;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public int[] f4307qkFVOXoBRSAaY = new int[5];

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public String[] f4303puWeUzyhK = new String[5];

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public int f4301lCixm = 0;

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public int[] f4300fZsNJMl = new int[4];

            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public boolean[] f4305YbLdHgwGPDjtfZsN = new boolean[4];

            /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
            public int f4298DjtfZs = 0;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void m3379EcrQTnpuWeUzy(int i, int i2) {
                int i3 = this.f4302ixm;
                int[] iArr = this.f4304zyhKqkFVOX;
                if (i3 >= iArr.length) {
                    this.f4304zyhKqkFVOX = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f4297EcrQTnpuWeUzy;
                    this.f4297EcrQTnpuWeUzy = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f4304zyhKqkFVOX;
                int i4 = this.f4302ixm;
                iArr3[i4] = i;
                int[] iArr4 = this.f4297EcrQTnpuWeUzy;
                this.f4302ixm = i4 + 1;
                iArr4[i4] = i2;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public void m3380RSAaYb(int i, boolean z) {
                int i2 = this.f4298DjtfZs;
                int[] iArr = this.f4300fZsNJMl;
                if (i2 >= iArr.length) {
                    this.f4300fZsNJMl = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f4305YbLdHgwGPDjtfZsN;
                    this.f4305YbLdHgwGPDjtfZsN = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f4300fZsNJMl;
                int i3 = this.f4298DjtfZs;
                iArr2[i3] = i;
                boolean[] zArr2 = this.f4305YbLdHgwGPDjtfZsN;
                this.f4298DjtfZs = i3 + 1;
                zArr2[i3] = z;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void m3381ixm(int i, String str) {
                int i2 = this.f4301lCixm;
                int[] iArr = this.f4307qkFVOXoBRSAaY;
                if (i2 >= iArr.length) {
                    this.f4307qkFVOXoBRSAaY = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f4303puWeUzyhK;
                    this.f4303puWeUzyhK = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f4307qkFVOXoBRSAaY;
                int i3 = this.f4301lCixm;
                iArr2[i3] = i;
                String[] strArr2 = this.f4303puWeUzyhK;
                this.f4301lCixm = i3 + 1;
                strArr2[i3] = str;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void m3382zyhKqkFVOX(int i, float f) {
                int i2 = this.f4306jtfZsNJMlC;
                int[] iArr = this.f4299RSAaYb;
                if (i2 >= iArr.length) {
                    this.f4299RSAaYb = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f4308oBRSAaY;
                    this.f4308oBRSAaY = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f4299RSAaYb;
                int i3 = this.f4306jtfZsNJMlC;
                iArr2[i3] = i;
                float[] fArr2 = this.f4308oBRSAaY;
                this.f4306jtfZsNJMlC = i3 + 1;
                fArr2[i3] = f;
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public void m3383oBRSAaY(Constraint constraint) {
                for (int i = 0; i < this.f4302ixm; i++) {
                    ConstraintSet.m3337OXoBRSAa(constraint, this.f4304zyhKqkFVOX[i], this.f4297EcrQTnpuWeUzy[i]);
                }
                for (int i2 = 0; i2 < this.f4306jtfZsNJMlC; i2++) {
                    ConstraintSet.m3336eUzyhK(constraint, this.f4299RSAaYb[i2], this.f4308oBRSAaY[i2]);
                }
                for (int i3 = 0; i3 < this.f4301lCixm; i3++) {
                    ConstraintSet.m3339YbLdHgw(constraint, this.f4307qkFVOXoBRSAaY[i3], this.f4303puWeUzyhK[i3]);
                }
                for (int i4 = 0; i4 < this.f4298DjtfZs; i4++) {
                    ConstraintSet.m3333OXoBRS(constraint, this.f4300fZsNJMl[i4], this.f4305YbLdHgwGPDjtfZsN[i4]);
                }
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m3373RSAaYb(Constraint constraint) {
            Delta delta = this.f4292puWeUzyhK;
            if (delta != null) {
                delta.m3383oBRSAaY(constraint);
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m3374lCixm(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m3375puWeUzyhK(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                Layout layout = this.f4296oBRSAaY;
                layout.f4334kFVOXoBRSAaY = 1;
                Barrier barrier = (Barrier) constraintHelper;
                layout.f4323Cixm = barrier.getType();
                this.f4296oBRSAaY.f4367JMlC = barrier.getReferencedIds();
                this.f4296oBRSAaY.f4312RSAaYbLdHg = barrier.getMargin();
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m3375puWeUzyhK(int i, Constraints.LayoutParams layoutParams) {
            m3377qkFVOXoBRSAaY(i, layoutParams);
            this.f4291ixm.f4394RSAaYb = layoutParams.f4415yhKqkFVOXoB;
            Transform transform = this.f4294jtfZsNJMlC;
            transform.f4399EcrQTnpuWeUzy = layoutParams.f4425bLdHgwGPDjtfZs;
            transform.f4405ixm = layoutParams.f4416LdHgwGPDj;
            transform.f4401RSAaYb = layoutParams.f4423HgwGPDjtfZsNJMl;
            transform.f4412oBRSAaY = layoutParams.f4422Cixm;
            transform.f4410jtfZsNJMlC = layoutParams.f4418puWeUzyh;
            transform.f4411qkFVOXoBRSAaY = layoutParams.f4417fZsNJMlCix;
            transform.f4406puWeUzyhK = layoutParams.f4419hKqkFVO;
            transform.f4402fZsNJMl = layoutParams.f4421EcrQTnpuWeUzyhK;
            transform.f4408YbLdHgwGPDjtfZsN = layoutParams.f4426x9b5a29ab;
            transform.f4400DjtfZs = layoutParams.f4420zyhKq;
            transform.f4409zyhKq = layoutParams.f4414yhKqkFVOX;
            transform.f4404qkFVOXoB = layoutParams.f4424Cixm;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Constraint clone() {
            Constraint constraint = new Constraint();
            constraint.f4296oBRSAaY.m3385zyhKqkFVOX(this.f4296oBRSAaY);
            constraint.f4290RSAaYb.m3387zyhKqkFVOX(this.f4290RSAaYb);
            constraint.f4291ixm.m3389zyhKqkFVOX(this.f4291ixm);
            constraint.f4294jtfZsNJMlC.m3391zyhKqkFVOX(this.f4294jtfZsNJMlC);
            constraint.f4293zyhKqkFVOX = this.f4293zyhKqkFVOX;
            constraint.f4292puWeUzyhK = this.f4292puWeUzyhK;
            return constraint;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m3377qkFVOXoBRSAaY(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f4293zyhKqkFVOX = i;
            Layout layout = this.f4296oBRSAaY;
            layout.f4325lCixm = layoutParams.f4188RSAaYb;
            layout.f4320fZsNJMl = layoutParams.f4244oBRSAaY;
            layout.f4357YbLdHgwGPDjtfZsN = layoutParams.f4238jtfZsNJMlC;
            layout.f4313DjtfZs = layoutParams.f4240qkFVOXoBRSAaY;
            layout.f4346qkFVOXoB = layoutParams.f4228puWeUzyhK;
            layout.f4361zyhKq = layoutParams.f4196lCixm;
            layout.f4344RSAaYbLdHgwGP = layoutParams.f4191fZsNJMl;
            layout.f4322EcrQTnpuWeU = layoutParams.f4231YbLdHgwGPDjtfZsN;
            layout.f4368zyhKqkFVOX = layoutParams.f4183DjtfZs;
            layout.f4366OXoBRSAaYbL = layoutParams.f4217qkFVOXoB;
            layout.f4340DjtfZsNJMl = layoutParams.f4236zyhKq;
            layout.f4349ixm = layoutParams.f4241OXoBRSAaYbL;
            layout.f4335lCixm = layoutParams.f4211DjtfZsNJMl;
            layout.f4364xm = layoutParams.f4222ixm;
            layout.f4339sNJMlCixm = layoutParams.f4206lCixm;
            layout.f4362AaYbLdHgwGPDjtfZ = layoutParams.f4186lCixm;
            layout.f4377hKqkFVOX = layoutParams.f4209ZsNJMlCixm;
            layout.f4351EcrQTnpuWeUz = layoutParams.f4199EcrQTnpuWeU;
            layout.f4329VOXoBRSAa = layoutParams.f4215RSAaYbLdHgwGP;
            layout.f4331RSAaY = layoutParams.f4193EcrQTnpuWeU;
            layout.f4358LdHgwGPDjtfZsNJM = layoutParams.f4243zyhKqkFVOX;
            layout.f4372jtfZsNJMlC = layoutParams.f4248Cixm;
            layout.f4333zyhKqkFVO = layoutParams.f4201LdHgwGPDjtfZ;
            layout.f4315lCixm = layoutParams.f4249tfZsNJMlCixm;
            layout.f4354puWeUzyhK = layoutParams.f4223ixm;
            layout.f4363jtfZsNJMlC = layoutParams.f4229zyhKqkFVOX;
            layout.f4365qkFVOXoBRSAaY = layoutParams.f4180EcrQTnpuWeUzy;
            layout.f4317RSAaYb = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            layout.f4369oBRSAaY = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            layout.f4338ZsNJMlCixm = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            layout.f4328EcrQTnpuWeU = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            layout.f4348Cixm = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            layout.f4332XoBRSAaYbLdHgw = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            layout.f4353YbLdHgw = layoutParams.f4233LdHgwGPDjtfZsNJM;
            layout.f4341x6428a58a = layoutParams.f4213OXoBRSAa;
            layout.f4360ixm = layoutParams.f4207eUzyhK;
            layout.f4330LdHgwGPDjtfZ = layoutParams.f4195OXoBRS;
            layout.f4373Cixm = layoutParams.f4227YbLdHgw;
            layout.f4376jtfZsNJMl = layoutParams.f4225YbLdHgwG;
            layout.f4319x30d4d93a = layoutParams.f4181vIEcrQTnpuWeU;
            layout.f4374tfZsNJMlCixm = layoutParams.f4192xb13f1487;
            layout.f4352YbLdHgwG = layoutParams.f4245VOXoBRSAaYb;
            layout.f4311vIEcrQTnpuWeU = layoutParams.f4214YbLdHgwGPDjtfZsN;
            layout.f4318 = layoutParams.f4246Cixm;
            layout.f4345Cixm = layoutParams.f4219sNJMlCixm;
            layout.f4359MlCixm = layoutParams.f4198zyhKq;
            layout.f4337SAaYbLdH = layoutParams.f4212x6428a58a;
            layout.f4356zyhK = layoutParams.f4235ixm;
            layout.f4314hKqkFVOXoB = layoutParams.f4189;
            layout.f4321xb13f1487 = layoutParams.f4210sNJMlCixm;
            layout.f4347sNJMlCixm = layoutParams.f4253hKqkFVOX;
            layout.f4324OXoBRS = layoutParams.f4239xm;
            layout.f4370VOXoBRSAaYb = layoutParams.f4237AaYbLdHgwGPDjtfZ;
            layout.f4343YbLdHgwGPDjtfZsN = layoutParams.f4224EcrQTnpuWeUz;
            layout.f4327zyhKq = layoutParams.f4200VOXoBRSAa;
            layout.f4371Cixm = layoutParams.f4202RSAaY;
            layout.f4375oBRSAaYb = layoutParams.f4216Cixm;
            layout.f4336eUzyhK = layoutParams.getMarginEnd();
            this.f4296oBRSAaY.f4342OXoBRSAa = layoutParams.getMarginStart();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m3378oBRSAaY(ConstraintLayout.LayoutParams layoutParams) {
            Layout layout = this.f4296oBRSAaY;
            layoutParams.f4188RSAaYb = layout.f4325lCixm;
            layoutParams.f4244oBRSAaY = layout.f4320fZsNJMl;
            layoutParams.f4238jtfZsNJMlC = layout.f4357YbLdHgwGPDjtfZsN;
            layoutParams.f4240qkFVOXoBRSAaY = layout.f4313DjtfZs;
            layoutParams.f4228puWeUzyhK = layout.f4346qkFVOXoB;
            layoutParams.f4196lCixm = layout.f4361zyhKq;
            layoutParams.f4191fZsNJMl = layout.f4344RSAaYbLdHgwGP;
            layoutParams.f4231YbLdHgwGPDjtfZsN = layout.f4322EcrQTnpuWeU;
            layoutParams.f4183DjtfZs = layout.f4368zyhKqkFVOX;
            layoutParams.f4217qkFVOXoB = layout.f4366OXoBRSAaYbL;
            layoutParams.f4236zyhKq = layout.f4340DjtfZsNJMl;
            layoutParams.f4241OXoBRSAaYbL = layout.f4349ixm;
            layoutParams.f4211DjtfZsNJMl = layout.f4335lCixm;
            layoutParams.f4222ixm = layout.f4364xm;
            layoutParams.f4206lCixm = layout.f4339sNJMlCixm;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = layout.f4338ZsNJMlCixm;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = layout.f4328EcrQTnpuWeU;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = layout.f4348Cixm;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = layout.f4332XoBRSAaYbLdHgw;
            layoutParams.f4224EcrQTnpuWeUz = layout.f4343YbLdHgwGPDjtfZsN;
            layoutParams.f4200VOXoBRSAa = layout.f4327zyhKq;
            layoutParams.f4210sNJMlCixm = layout.f4321xb13f1487;
            layoutParams.f4253hKqkFVOX = layout.f4347sNJMlCixm;
            layoutParams.f4186lCixm = layout.f4362AaYbLdHgwGPDjtfZ;
            layoutParams.f4209ZsNJMlCixm = layout.f4377hKqkFVOX;
            layoutParams.f4215RSAaYbLdHgwGP = layout.f4329VOXoBRSAa;
            layoutParams.f4193EcrQTnpuWeU = layout.f4331RSAaY;
            layoutParams.f4243zyhKqkFVOX = layout.f4358LdHgwGPDjtfZsNJM;
            layoutParams.f4199EcrQTnpuWeU = layout.f4351EcrQTnpuWeUz;
            layoutParams.f4248Cixm = layout.f4372jtfZsNJMlC;
            layoutParams.f4201LdHgwGPDjtfZ = layout.f4333zyhKqkFVO;
            layoutParams.f4213OXoBRSAa = layout.f4341x6428a58a;
            layoutParams.f4207eUzyhK = layout.f4360ixm;
            layoutParams.f4195OXoBRS = layout.f4330LdHgwGPDjtfZ;
            layoutParams.f4227YbLdHgw = layout.f4373Cixm;
            layoutParams.f4225YbLdHgwG = layout.f4376jtfZsNJMl;
            layoutParams.f4181vIEcrQTnpuWeU = layout.f4319x30d4d93a;
            layoutParams.f4192xb13f1487 = layout.f4374tfZsNJMlCixm;
            layoutParams.f4245VOXoBRSAaYb = layout.f4352YbLdHgwG;
            layoutParams.f4214YbLdHgwGPDjtfZsN = layout.f4311vIEcrQTnpuWeU;
            layoutParams.f4246Cixm = layout.f4318;
            layoutParams.f4219sNJMlCixm = layout.f4345Cixm;
            layoutParams.f4198zyhKq = layout.f4359MlCixm;
            layoutParams.f4212x6428a58a = layout.f4337SAaYbLdH;
            layoutParams.f4235ixm = layout.f4356zyhK;
            layoutParams.f4249tfZsNJMlCixm = layout.f4315lCixm;
            layoutParams.f4223ixm = layout.f4354puWeUzyhK;
            layoutParams.f4229zyhKqkFVOX = layout.f4363jtfZsNJMlC;
            layoutParams.f4180EcrQTnpuWeUzy = layout.f4365qkFVOXoBRSAaY;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = layout.f4317RSAaYb;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = layout.f4369oBRSAaY;
            String str = layout.f4314hKqkFVOXoB;
            if (str != null) {
                layoutParams.f4189 = str;
            }
            layoutParams.f4216Cixm = layout.f4375oBRSAaYb;
            layoutParams.setMarginStart(layout.f4342OXoBRSAa);
            layoutParams.setMarginEnd(this.f4296oBRSAaY.f4336eUzyhK);
            layoutParams.m3319ixm();
        }
    }

    public static class Layout {

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public static SparseIntArray f4309xm;

        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
        public String f4314hKqkFVOXoB;

        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
        public String f4316EcrQTnpuW;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f4317RSAaYb;

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public int[] f4367JMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4369oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f4355zyhKqkFVOX = false;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f4310EcrQTnpuWeUzy = false;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f4350ixm = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4363jtfZsNJMlC = -1;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f4365qkFVOXoBRSAaY = -1;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float f4354puWeUzyhK = -1.0f;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4325lCixm = -1;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f4320fZsNJMl = -1;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f4357YbLdHgwGPDjtfZsN = -1;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f4313DjtfZs = -1;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f4346qkFVOXoB = -1;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f4361zyhKq = -1;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f4344RSAaYbLdHgwGP = -1;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f4322EcrQTnpuWeU = -1;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f4368zyhKqkFVOX = -1;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f4366OXoBRSAaYbL = -1;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f4340DjtfZsNJMl = -1;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f4349ixm = -1;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f4335lCixm = -1;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int f4364xm = -1;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public int f4339sNJMlCixm = -1;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public float f4362AaYbLdHgwGPDjtfZ = 0.5f;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public float f4377hKqkFVOX = 0.5f;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public String f4351EcrQTnpuWeUz = null;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f4329VOXoBRSAa = -1;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f4331RSAaY = 0;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public float f4358LdHgwGPDjtfZsNJM = 0.0f;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f4372jtfZsNJMlC = -1;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public int f4333zyhKqkFVO = -1;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public int f4315lCixm = -1;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public int f4338ZsNJMlCixm = 0;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public int f4328EcrQTnpuWeU = 0;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public int f4348Cixm = 0;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public int f4332XoBRSAaYbLdHgw = 0;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public int f4336eUzyhK = 0;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public int f4342OXoBRSAa = 0;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public int f4353YbLdHgw = 0;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public int f4324OXoBRS = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public int f4321xb13f1487 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public int f4370VOXoBRSAaYb = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public int f4347sNJMlCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public int f4327zyhKq = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public int f4343YbLdHgwGPDjtfZsN = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public int f4371Cixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public float f4341x6428a58a = -1.0f;

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public float f4360ixm = -1.0f;

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public int f4373Cixm = 0;

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public int f4330LdHgwGPDjtfZ = 0;

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public int f4374tfZsNJMlCixm = 0;

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public int f4352YbLdHgwG = 0;

        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public int f4311vIEcrQTnpuWeU = -1;

        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
        public int f4318 = -1;

        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public int f4345Cixm = -1;

        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
        public int f4359MlCixm = -1;

        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
        public float f4337SAaYbLdH = 1.0f;

        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
        public float f4356zyhK = 1.0f;

        /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
        public int f4323Cixm = -1;

        /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
        public int f4312RSAaYbLdHg = 0;

        /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
        public int f4334kFVOXoBRSAaY = -1;

        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
        public boolean f4376jtfZsNJMl = false;

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public boolean f4319x30d4d93a = false;

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public boolean f4326AaYbLdH = true;

        /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
        public int f4375oBRSAaYb = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4309xm = sparseIntArray;
            sparseIntArray.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f4309xm.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f4309xm.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f4309xm.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            f4309xm.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            f4309xm.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f4309xm.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f4309xm.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f4309xm.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f4309xm.append(R.styleable.Layout_layout_editor_absoluteX, 6);
            f4309xm.append(R.styleable.Layout_layout_editor_absoluteY, 7);
            f4309xm.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
            f4309xm.append(R.styleable.Layout_layout_constraintGuide_end, 18);
            f4309xm.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
            f4309xm.append(R.styleable.Layout_android_orientation, 26);
            f4309xm.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            f4309xm.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            f4309xm.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f4309xm.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f4309xm.append(R.styleable.Layout_layout_goneMarginLeft, 13);
            f4309xm.append(R.styleable.Layout_layout_goneMarginTop, 16);
            f4309xm.append(R.styleable.Layout_layout_goneMarginRight, 14);
            f4309xm.append(R.styleable.Layout_layout_goneMarginBottom, 11);
            f4309xm.append(R.styleable.Layout_layout_goneMarginStart, 15);
            f4309xm.append(R.styleable.Layout_layout_goneMarginEnd, 12);
            f4309xm.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
            f4309xm.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            f4309xm.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f4309xm.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f4309xm.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            f4309xm.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
            f4309xm.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
            f4309xm.append(R.styleable.Layout_layout_constraintLeft_creator, 76);
            f4309xm.append(R.styleable.Layout_layout_constraintTop_creator, 76);
            f4309xm.append(R.styleable.Layout_layout_constraintRight_creator, 76);
            f4309xm.append(R.styleable.Layout_layout_constraintBottom_creator, 76);
            f4309xm.append(R.styleable.Layout_layout_constraintBaseline_creator, 76);
            f4309xm.append(R.styleable.Layout_android_layout_marginLeft, 23);
            f4309xm.append(R.styleable.Layout_android_layout_marginRight, 27);
            f4309xm.append(R.styleable.Layout_android_layout_marginStart, 30);
            f4309xm.append(R.styleable.Layout_android_layout_marginEnd, 8);
            f4309xm.append(R.styleable.Layout_android_layout_marginTop, 33);
            f4309xm.append(R.styleable.Layout_android_layout_marginBottom, 2);
            f4309xm.append(R.styleable.Layout_android_layout_width, 22);
            f4309xm.append(R.styleable.Layout_android_layout_height, 21);
            f4309xm.append(R.styleable.Layout_layout_constraintWidth, 41);
            f4309xm.append(R.styleable.Layout_layout_constraintHeight, 42);
            f4309xm.append(R.styleable.Layout_layout_constrainedWidth, 41);
            f4309xm.append(R.styleable.Layout_layout_constrainedHeight, 42);
            f4309xm.append(R.styleable.Layout_layout_wrapBehaviorInParent, 97);
            f4309xm.append(R.styleable.Layout_layout_constraintCircle, 61);
            f4309xm.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
            f4309xm.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
            f4309xm.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
            f4309xm.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
            f4309xm.append(R.styleable.Layout_chainUseRtl, 71);
            f4309xm.append(R.styleable.Layout_barrierDirection, 72);
            f4309xm.append(R.styleable.Layout_barrierMargin, 73);
            f4309xm.append(R.styleable.Layout_constraint_referenced_ids, 74);
            f4309xm.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3384EcrQTnpuWeUzy(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Layout);
            this.f4310EcrQTnpuWeUzy = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = f4309xm.get(index);
                if (i2 == 80) {
                    this.f4376jtfZsNJMl = typedArrayObtainStyledAttributes.getBoolean(index, this.f4376jtfZsNJMl);
                } else if (i2 == 81) {
                    this.f4319x30d4d93a = typedArrayObtainStyledAttributes.getBoolean(index, this.f4319x30d4d93a);
                } else if (i2 != 97) {
                    switch (i2) {
                        case 1:
                            this.f4368zyhKqkFVOX = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4368zyhKqkFVOX);
                            break;
                        case 2:
                            this.f4332XoBRSAaYbLdHgw = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4332XoBRSAaYbLdHgw);
                            break;
                        case 3:
                            this.f4322EcrQTnpuWeU = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4322EcrQTnpuWeU);
                            break;
                        case 4:
                            this.f4344RSAaYbLdHgwGP = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4344RSAaYbLdHgwGP);
                            break;
                        case 5:
                            this.f4351EcrQTnpuWeUz = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f4372jtfZsNJMlC = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4372jtfZsNJMlC);
                            break;
                        case 7:
                            this.f4333zyhKqkFVO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4333zyhKqkFVO);
                            break;
                        case 8:
                            this.f4336eUzyhK = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4336eUzyhK);
                            break;
                        case 9:
                            this.f4339sNJMlCixm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4339sNJMlCixm);
                            break;
                        case 10:
                            this.f4364xm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4364xm);
                            break;
                        case 11:
                            this.f4347sNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4347sNJMlCixm);
                            break;
                        case 12:
                            this.f4327zyhKq = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4327zyhKq);
                            break;
                        case 13:
                            this.f4324OXoBRS = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4324OXoBRS);
                            break;
                        case 14:
                            this.f4370VOXoBRSAaYb = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4370VOXoBRSAaYb);
                            break;
                        case 15:
                            this.f4343YbLdHgwGPDjtfZsN = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4343YbLdHgwGPDjtfZsN);
                            break;
                        case 16:
                            this.f4321xb13f1487 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4321xb13f1487);
                            break;
                        case 17:
                            this.f4363jtfZsNJMlC = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4363jtfZsNJMlC);
                            break;
                        case 18:
                            this.f4365qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4365qkFVOXoBRSAaY);
                            break;
                        case 19:
                            this.f4354puWeUzyhK = typedArrayObtainStyledAttributes.getFloat(index, this.f4354puWeUzyhK);
                            break;
                        case 20:
                            this.f4362AaYbLdHgwGPDjtfZ = typedArrayObtainStyledAttributes.getFloat(index, this.f4362AaYbLdHgwGPDjtfZ);
                            break;
                        case 21:
                            this.f4369oBRSAaY = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f4369oBRSAaY);
                            break;
                        case 22:
                            this.f4317RSAaYb = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f4317RSAaYb);
                            break;
                        case 23:
                            this.f4338ZsNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4338ZsNJMlCixm);
                            break;
                        case 24:
                            this.f4325lCixm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4325lCixm);
                            break;
                        case 25:
                            this.f4320fZsNJMl = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4320fZsNJMl);
                            break;
                        case 26:
                            this.f4315lCixm = typedArrayObtainStyledAttributes.getInt(index, this.f4315lCixm);
                            break;
                        case 27:
                            this.f4328EcrQTnpuWeU = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4328EcrQTnpuWeU);
                            break;
                        case 28:
                            this.f4357YbLdHgwGPDjtfZsN = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4357YbLdHgwGPDjtfZsN);
                            break;
                        case 29:
                            this.f4313DjtfZs = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4313DjtfZs);
                            break;
                        case 30:
                            this.f4342OXoBRSAa = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4342OXoBRSAa);
                            break;
                        case 31:
                            this.f4349ixm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4349ixm);
                            break;
                        case 32:
                            this.f4335lCixm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4335lCixm);
                            break;
                        case 33:
                            this.f4348Cixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4348Cixm);
                            break;
                        case 34:
                            this.f4361zyhKq = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4361zyhKq);
                            break;
                        case 35:
                            this.f4346qkFVOXoB = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4346qkFVOXoB);
                            break;
                        case 36:
                            this.f4377hKqkFVOX = typedArrayObtainStyledAttributes.getFloat(index, this.f4377hKqkFVOX);
                            break;
                        case 37:
                            this.f4360ixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4360ixm);
                            break;
                        case 38:
                            this.f4341x6428a58a = typedArrayObtainStyledAttributes.getFloat(index, this.f4341x6428a58a);
                            break;
                        case 39:
                            this.f4373Cixm = typedArrayObtainStyledAttributes.getInt(index, this.f4373Cixm);
                            break;
                        case 40:
                            this.f4330LdHgwGPDjtfZ = typedArrayObtainStyledAttributes.getInt(index, this.f4330LdHgwGPDjtfZ);
                            break;
                        case 41:
                            ConstraintSet.m3344jtfZsNJMlC(this, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 42:
                            ConstraintSet.m3344jtfZsNJMlC(this, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    this.f4374tfZsNJMlCixm = typedArrayObtainStyledAttributes.getInt(index, this.f4374tfZsNJMlCixm);
                                    break;
                                case 55:
                                    this.f4352YbLdHgwG = typedArrayObtainStyledAttributes.getInt(index, this.f4352YbLdHgwG);
                                    break;
                                case 56:
                                    this.f4311vIEcrQTnpuWeU = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4311vIEcrQTnpuWeU);
                                    break;
                                case 57:
                                    this.f4318 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4318);
                                    break;
                                case 58:
                                    this.f4345Cixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4345Cixm);
                                    break;
                                case 59:
                                    this.f4359MlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4359MlCixm);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.f4329VOXoBRSAa = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4329VOXoBRSAa);
                                            break;
                                        case 62:
                                            this.f4331RSAaY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4331RSAaY);
                                            break;
                                        case 63:
                                            this.f4358LdHgwGPDjtfZsNJM = typedArrayObtainStyledAttributes.getFloat(index, this.f4358LdHgwGPDjtfZsNJM);
                                            break;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.f4337SAaYbLdH = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f4356zyhK = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f4323Cixm = typedArrayObtainStyledAttributes.getInt(index, this.f4323Cixm);
                                                    break;
                                                case 73:
                                                    this.f4312RSAaYbLdHg = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4312RSAaYbLdHg);
                                                    break;
                                                case 74:
                                                    this.f4316EcrQTnpuW = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f4326AaYbLdH = typedArrayObtainStyledAttributes.getBoolean(index, this.f4326AaYbLdH);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4309xm.get(index));
                                                    break;
                                                case 77:
                                                    this.f4314hKqkFVOXoB = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 91:
                                                            this.f4366OXoBRSAaYbL = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4366OXoBRSAaYbL);
                                                            break;
                                                        case 92:
                                                            this.f4340DjtfZsNJMl = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4340DjtfZsNJMl);
                                                            break;
                                                        case 93:
                                                            this.f4353YbLdHgw = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4353YbLdHgw);
                                                            break;
                                                        case 94:
                                                            this.f4371Cixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4371Cixm);
                                                            break;
                                                        default:
                                                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4309xm.get(index));
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f4375oBRSAaYb = typedArrayObtainStyledAttributes.getInt(index, this.f4375oBRSAaYb);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3385zyhKqkFVOX(Layout layout) {
            this.f4355zyhKqkFVOX = layout.f4355zyhKqkFVOX;
            this.f4317RSAaYb = layout.f4317RSAaYb;
            this.f4310EcrQTnpuWeUzy = layout.f4310EcrQTnpuWeUzy;
            this.f4369oBRSAaY = layout.f4369oBRSAaY;
            this.f4363jtfZsNJMlC = layout.f4363jtfZsNJMlC;
            this.f4365qkFVOXoBRSAaY = layout.f4365qkFVOXoBRSAaY;
            this.f4354puWeUzyhK = layout.f4354puWeUzyhK;
            this.f4325lCixm = layout.f4325lCixm;
            this.f4320fZsNJMl = layout.f4320fZsNJMl;
            this.f4357YbLdHgwGPDjtfZsN = layout.f4357YbLdHgwGPDjtfZsN;
            this.f4313DjtfZs = layout.f4313DjtfZs;
            this.f4346qkFVOXoB = layout.f4346qkFVOXoB;
            this.f4361zyhKq = layout.f4361zyhKq;
            this.f4344RSAaYbLdHgwGP = layout.f4344RSAaYbLdHgwGP;
            this.f4322EcrQTnpuWeU = layout.f4322EcrQTnpuWeU;
            this.f4368zyhKqkFVOX = layout.f4368zyhKqkFVOX;
            this.f4366OXoBRSAaYbL = layout.f4366OXoBRSAaYbL;
            this.f4340DjtfZsNJMl = layout.f4340DjtfZsNJMl;
            this.f4349ixm = layout.f4349ixm;
            this.f4335lCixm = layout.f4335lCixm;
            this.f4364xm = layout.f4364xm;
            this.f4339sNJMlCixm = layout.f4339sNJMlCixm;
            this.f4362AaYbLdHgwGPDjtfZ = layout.f4362AaYbLdHgwGPDjtfZ;
            this.f4377hKqkFVOX = layout.f4377hKqkFVOX;
            this.f4351EcrQTnpuWeUz = layout.f4351EcrQTnpuWeUz;
            this.f4329VOXoBRSAa = layout.f4329VOXoBRSAa;
            this.f4331RSAaY = layout.f4331RSAaY;
            this.f4358LdHgwGPDjtfZsNJM = layout.f4358LdHgwGPDjtfZsNJM;
            this.f4372jtfZsNJMlC = layout.f4372jtfZsNJMlC;
            this.f4333zyhKqkFVO = layout.f4333zyhKqkFVO;
            this.f4315lCixm = layout.f4315lCixm;
            this.f4338ZsNJMlCixm = layout.f4338ZsNJMlCixm;
            this.f4328EcrQTnpuWeU = layout.f4328EcrQTnpuWeU;
            this.f4348Cixm = layout.f4348Cixm;
            this.f4332XoBRSAaYbLdHgw = layout.f4332XoBRSAaYbLdHgw;
            this.f4336eUzyhK = layout.f4336eUzyhK;
            this.f4342OXoBRSAa = layout.f4342OXoBRSAa;
            this.f4353YbLdHgw = layout.f4353YbLdHgw;
            this.f4324OXoBRS = layout.f4324OXoBRS;
            this.f4321xb13f1487 = layout.f4321xb13f1487;
            this.f4370VOXoBRSAaYb = layout.f4370VOXoBRSAaYb;
            this.f4347sNJMlCixm = layout.f4347sNJMlCixm;
            this.f4327zyhKq = layout.f4327zyhKq;
            this.f4343YbLdHgwGPDjtfZsN = layout.f4343YbLdHgwGPDjtfZsN;
            this.f4371Cixm = layout.f4371Cixm;
            this.f4341x6428a58a = layout.f4341x6428a58a;
            this.f4360ixm = layout.f4360ixm;
            this.f4373Cixm = layout.f4373Cixm;
            this.f4330LdHgwGPDjtfZ = layout.f4330LdHgwGPDjtfZ;
            this.f4374tfZsNJMlCixm = layout.f4374tfZsNJMlCixm;
            this.f4352YbLdHgwG = layout.f4352YbLdHgwG;
            this.f4311vIEcrQTnpuWeU = layout.f4311vIEcrQTnpuWeU;
            this.f4318 = layout.f4318;
            this.f4345Cixm = layout.f4345Cixm;
            this.f4359MlCixm = layout.f4359MlCixm;
            this.f4337SAaYbLdH = layout.f4337SAaYbLdH;
            this.f4356zyhK = layout.f4356zyhK;
            this.f4323Cixm = layout.f4323Cixm;
            this.f4312RSAaYbLdHg = layout.f4312RSAaYbLdHg;
            this.f4334kFVOXoBRSAaY = layout.f4334kFVOXoBRSAaY;
            this.f4314hKqkFVOXoB = layout.f4314hKqkFVOXoB;
            int[] iArr = layout.f4367JMlC;
            if (iArr != null) {
                this.f4367JMlC = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f4367JMlC = null;
            }
            this.f4316EcrQTnpuW = layout.f4316EcrQTnpuW;
            this.f4376jtfZsNJMl = layout.f4376jtfZsNJMl;
            this.f4319x30d4d93a = layout.f4319x30d4d93a;
            this.f4326AaYbLdH = layout.f4326AaYbLdH;
            this.f4375oBRSAaYb = layout.f4375oBRSAaYb;
        }
    }

    public static class Motion {

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static SparseIntArray f4378RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f4387zyhKqkFVOX = false;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4379EcrQTnpuWeUzy = -1;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f4385ixm = 0;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public String f4381RSAaYb = null;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4392oBRSAaY = -1;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4390jtfZsNJMlC = 0;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f4391qkFVOXoBRSAaY = Float.NaN;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f4386puWeUzyhK = -1;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float f4383lCixm = Float.NaN;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f4382fZsNJMl = Float.NaN;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f4388YbLdHgwGPDjtfZsN = -1;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public String f4380DjtfZs = null;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f4384qkFVOXoB = -3;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f4389zyhKq = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4378RSAaYbLdHgwGP = sparseIntArray;
            sparseIntArray.append(R.styleable.Motion_motionPathRotate, 1);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_pathMotionArc, 2);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_transitionEasing, 3);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_drawPath, 4);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_animateRelativeTo, 5);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_animateCircleAngleTo, 6);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_motionStagger, 7);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_quantizeMotionSteps, 8);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_quantizeMotionPhase, 9);
            f4378RSAaYbLdHgwGP.append(R.styleable.Motion_quantizeMotionInterpolator, 10);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3386EcrQTnpuWeUzy(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Motion);
            this.f4387zyhKqkFVOX = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (f4378RSAaYbLdHgwGP.get(index)) {
                    case 1:
                        this.f4383lCixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4383lCixm);
                        break;
                    case 2:
                        this.f4392oBRSAaY = typedArrayObtainStyledAttributes.getInt(index, this.f4392oBRSAaY);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f4381RSAaYb = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f4381RSAaYb = Easing.f2804ixm[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f4390jtfZsNJMlC = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f4379EcrQTnpuWeUzy = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4379EcrQTnpuWeUzy);
                        break;
                    case 6:
                        this.f4385ixm = typedArrayObtainStyledAttributes.getInteger(index, this.f4385ixm);
                        break;
                    case 7:
                        this.f4391qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getFloat(index, this.f4391qkFVOXoBRSAaY);
                        break;
                    case 8:
                        this.f4388YbLdHgwGPDjtfZsN = typedArrayObtainStyledAttributes.getInteger(index, this.f4388YbLdHgwGPDjtfZsN);
                        break;
                    case 9:
                        this.f4382fZsNJMl = typedArrayObtainStyledAttributes.getFloat(index, this.f4382fZsNJMl);
                        break;
                    case 10:
                        int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f4389zyhKq = resourceId;
                            if (resourceId != -1) {
                                this.f4384qkFVOXoB = -2;
                            }
                        } else if (i2 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f4380DjtfZs = string;
                            if (string.indexOf("/") > 0) {
                                this.f4389zyhKq = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f4384qkFVOXoB = -2;
                            } else {
                                this.f4384qkFVOXoB = -1;
                            }
                        } else {
                            this.f4384qkFVOXoB = typedArrayObtainStyledAttributes.getInteger(index, this.f4389zyhKq);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3387zyhKqkFVOX(Motion motion) {
            this.f4387zyhKqkFVOX = motion.f4387zyhKqkFVOX;
            this.f4379EcrQTnpuWeUzy = motion.f4379EcrQTnpuWeUzy;
            this.f4381RSAaYb = motion.f4381RSAaYb;
            this.f4392oBRSAaY = motion.f4392oBRSAaY;
            this.f4390jtfZsNJMlC = motion.f4390jtfZsNJMlC;
            this.f4383lCixm = motion.f4383lCixm;
            this.f4391qkFVOXoBRSAaY = motion.f4391qkFVOXoBRSAaY;
            this.f4386puWeUzyhK = motion.f4386puWeUzyhK;
        }
    }

    public static class PropertySet {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f4396zyhKqkFVOX = false;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4393EcrQTnpuWeUzy = 0;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f4395ixm = 0;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f4394RSAaYb = 1.0f;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f4397oBRSAaY = Float.NaN;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3388EcrQTnpuWeUzy(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PropertySet);
            this.f4396zyhKqkFVOX = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.PropertySet_android_alpha) {
                    this.f4394RSAaYb = typedArrayObtainStyledAttributes.getFloat(index, this.f4394RSAaYb);
                } else if (index == R.styleable.PropertySet_android_visibility) {
                    this.f4393EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getInt(index, this.f4393EcrQTnpuWeUzy);
                    this.f4393EcrQTnpuWeUzy = ConstraintSet.f4282qkFVOXoBRSAaY[this.f4393EcrQTnpuWeUzy];
                } else if (index == R.styleable.PropertySet_visibilityMode) {
                    this.f4395ixm = typedArrayObtainStyledAttributes.getInt(index, this.f4395ixm);
                } else if (index == R.styleable.PropertySet_motionProgress) {
                    this.f4397oBRSAaY = typedArrayObtainStyledAttributes.getFloat(index, this.f4397oBRSAaY);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3389zyhKqkFVOX(PropertySet propertySet) {
            this.f4396zyhKqkFVOX = propertySet.f4396zyhKqkFVOX;
            this.f4393EcrQTnpuWeUzy = propertySet.f4393EcrQTnpuWeUzy;
            this.f4394RSAaYb = propertySet.f4394RSAaYb;
            this.f4397oBRSAaY = propertySet.f4397oBRSAaY;
            this.f4395ixm = propertySet.f4395ixm;
        }
    }

    public static class Transform {

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static SparseIntArray f4398RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f4407zyhKqkFVOX = false;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f4399EcrQTnpuWeUzy = 0.0f;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f4405ixm = 0.0f;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f4401RSAaYb = 0.0f;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f4412oBRSAaY = 1.0f;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public float f4410jtfZsNJMlC = 1.0f;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f4411qkFVOXoBRSAaY = Float.NaN;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float f4406puWeUzyhK = Float.NaN;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4403lCixm = -1;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f4402fZsNJMl = 0.0f;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f4408YbLdHgwGPDjtfZsN = 0.0f;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f4400DjtfZs = 0.0f;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f4404qkFVOXoB = false;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public float f4409zyhKq = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4398RSAaYbLdHgwGP = sparseIntArray;
            sparseIntArray.append(R.styleable.Transform_android_rotation, 1);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_rotationX, 2);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_rotationY, 3);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_scaleX, 4);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_scaleY, 5);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_transformPivotX, 6);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_transformPivotY, 7);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_translationX, 8);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_translationY, 9);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_translationZ, 10);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_android_elevation, 11);
            f4398RSAaYbLdHgwGP.append(R.styleable.Transform_transformPivotTarget, 12);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3390EcrQTnpuWeUzy(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Transform);
            this.f4407zyhKqkFVOX = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (f4398RSAaYbLdHgwGP.get(index)) {
                    case 1:
                        this.f4399EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getFloat(index, this.f4399EcrQTnpuWeUzy);
                        break;
                    case 2:
                        this.f4405ixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4405ixm);
                        break;
                    case 3:
                        this.f4401RSAaYb = typedArrayObtainStyledAttributes.getFloat(index, this.f4401RSAaYb);
                        break;
                    case 4:
                        this.f4412oBRSAaY = typedArrayObtainStyledAttributes.getFloat(index, this.f4412oBRSAaY);
                        break;
                    case 5:
                        this.f4410jtfZsNJMlC = typedArrayObtainStyledAttributes.getFloat(index, this.f4410jtfZsNJMlC);
                        break;
                    case 6:
                        this.f4411qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getDimension(index, this.f4411qkFVOXoBRSAaY);
                        break;
                    case 7:
                        this.f4406puWeUzyhK = typedArrayObtainStyledAttributes.getDimension(index, this.f4406puWeUzyhK);
                        break;
                    case 8:
                        this.f4402fZsNJMl = typedArrayObtainStyledAttributes.getDimension(index, this.f4402fZsNJMl);
                        break;
                    case 9:
                        this.f4408YbLdHgwGPDjtfZsN = typedArrayObtainStyledAttributes.getDimension(index, this.f4408YbLdHgwGPDjtfZsN);
                        break;
                    case 10:
                        this.f4400DjtfZs = typedArrayObtainStyledAttributes.getDimension(index, this.f4400DjtfZs);
                        break;
                    case 11:
                        this.f4404qkFVOXoB = true;
                        this.f4409zyhKq = typedArrayObtainStyledAttributes.getDimension(index, this.f4409zyhKq);
                        break;
                    case 12:
                        this.f4403lCixm = ConstraintSet.m3341LdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes, index, this.f4403lCixm);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3391zyhKqkFVOX(Transform transform) {
            this.f4407zyhKqkFVOX = transform.f4407zyhKqkFVOX;
            this.f4399EcrQTnpuWeUzy = transform.f4399EcrQTnpuWeUzy;
            this.f4405ixm = transform.f4405ixm;
            this.f4401RSAaYb = transform.f4401RSAaYb;
            this.f4412oBRSAaY = transform.f4412oBRSAaY;
            this.f4410jtfZsNJMlC = transform.f4410jtfZsNJMlC;
            this.f4411qkFVOXoBRSAaY = transform.f4411qkFVOXoBRSAaY;
            this.f4406puWeUzyhK = transform.f4406puWeUzyhK;
            this.f4403lCixm = transform.f4403lCixm;
            this.f4402fZsNJMl = transform.f4402fZsNJMl;
            this.f4408YbLdHgwGPDjtfZsN = transform.f4408YbLdHgwGPDjtfZsN;
            this.f4400DjtfZs = transform.f4400DjtfZs;
            this.f4404qkFVOXoB = transform.f4404qkFVOXoB;
            this.f4409zyhKq = transform.f4409zyhKq;
        }
    }

    public class WriteJsonEngine {
    }

    public class WriteXmlEngine {
    }

    static {
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_orientation, 27);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginTop, 16);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginRight, 14);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginStart, 15);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintLeft_creator, 87);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintTop_creator, 87);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintRight_creator, 87);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBottom_creator, 87);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintBaseline_creator, 87);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginLeft, 24);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginRight, 28);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginStart, 31);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginEnd, 8);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginTop, 34);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_marginBottom, 2);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_width, 23);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_layout_height, 21);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintWidth, 95);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHeight, 96);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_visibility, 22);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_alpha, 43);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_elevation, 44);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_rotationX, 45);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_rotationY, 46);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_rotation, 60);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_scaleX, 47);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_scaleY, 48);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_transformPivotX, 49);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_transformPivotY, 50);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_translationX, 51);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_translationY, 52);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_translationZ, 53);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintCircle, 61);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
        f4281puWeUzyhK.append(R.styleable.Constraint_animateRelativeTo, 64);
        f4281puWeUzyhK.append(R.styleable.Constraint_transitionEasing, 65);
        f4281puWeUzyhK.append(R.styleable.Constraint_drawPath, 66);
        f4281puWeUzyhK.append(R.styleable.Constraint_transitionPathRotate, 67);
        f4281puWeUzyhK.append(R.styleable.Constraint_motionStagger, 79);
        f4281puWeUzyhK.append(R.styleable.Constraint_android_id, 38);
        f4281puWeUzyhK.append(R.styleable.Constraint_motionProgress, 68);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f4281puWeUzyhK.append(R.styleable.Constraint_chainUseRtl, 71);
        f4281puWeUzyhK.append(R.styleable.Constraint_barrierDirection, 72);
        f4281puWeUzyhK.append(R.styleable.Constraint_barrierMargin, 73);
        f4281puWeUzyhK.append(R.styleable.Constraint_constraint_referenced_ids, 74);
        f4281puWeUzyhK.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f4281puWeUzyhK.append(R.styleable.Constraint_pathMotionArc, 76);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constraintTag, 77);
        f4281puWeUzyhK.append(R.styleable.Constraint_visibilityMode, 78);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constrainedWidth, 80);
        f4281puWeUzyhK.append(R.styleable.Constraint_layout_constrainedHeight, 81);
        f4281puWeUzyhK.append(R.styleable.Constraint_polarRelativeTo, 82);
        f4281puWeUzyhK.append(R.styleable.Constraint_transformPivotTarget, 83);
        f4281puWeUzyhK.append(R.styleable.Constraint_quantizeMotionSteps, 84);
        f4281puWeUzyhK.append(R.styleable.Constraint_quantizeMotionPhase, 85);
        f4281puWeUzyhK.append(R.styleable.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = f4280lCixm;
        int i = R.styleable.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i, 6);
        f4280lCixm.append(i, 7);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_orientation, 27);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginRight, 28);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginStart, 31);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginTop, 34);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_width, 23);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_layout_height, 21);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintWidth, 95);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHeight, 96);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_visibility, 22);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_alpha, 43);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_elevation, 44);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_rotationX, 45);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_rotationY, 46);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_rotation, 60);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_scaleX, 47);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_scaleY, 48);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_transformPivotX, 49);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_transformPivotY, 50);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_translationX, 51);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_translationY, 52);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_translationZ, 53);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f4280lCixm.append(R.styleable.ConstraintOverride_animateRelativeTo, 64);
        f4280lCixm.append(R.styleable.ConstraintOverride_transitionEasing, 65);
        f4280lCixm.append(R.styleable.ConstraintOverride_drawPath, 66);
        f4280lCixm.append(R.styleable.ConstraintOverride_transitionPathRotate, 67);
        f4280lCixm.append(R.styleable.ConstraintOverride_motionStagger, 79);
        f4280lCixm.append(R.styleable.ConstraintOverride_android_id, 38);
        f4280lCixm.append(R.styleable.ConstraintOverride_motionTarget, 98);
        f4280lCixm.append(R.styleable.ConstraintOverride_motionProgress, 68);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f4280lCixm.append(R.styleable.ConstraintOverride_chainUseRtl, 71);
        f4280lCixm.append(R.styleable.ConstraintOverride_barrierDirection, 72);
        f4280lCixm.append(R.styleable.ConstraintOverride_barrierMargin, 73);
        f4280lCixm.append(R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f4280lCixm.append(R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f4280lCixm.append(R.styleable.ConstraintOverride_pathMotionArc, 76);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constraintTag, 77);
        f4280lCixm.append(R.styleable.ConstraintOverride_visibilityMode, 78);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f4280lCixm.append(R.styleable.ConstraintOverride_polarRelativeTo, 82);
        f4280lCixm.append(R.styleable.ConstraintOverride_transformPivotTarget, 83);
        f4280lCixm.append(R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f4280lCixm.append(R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f4280lCixm.append(R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f4280lCixm.append(R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static void m3331lCixm(ConstraintLayout.LayoutParams layoutParams, String str) {
        float fAbs = Float.NaN;
        int i = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i = 1;
                }
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            fAbs = i == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.f4199EcrQTnpuWeU = str;
        layoutParams.f4220Cixm = fAbs;
        layoutParams.f4203XoBRSAaYbLdHgw = i;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m3333OXoBRS(Constraint constraint, int i, boolean z) {
        if (i == 44) {
            constraint.f4294jtfZsNJMlC.f4404qkFVOXoB = z;
            return;
        }
        if (i == 75) {
            constraint.f4296oBRSAaY.f4326AaYbLdH = z;
            return;
        }
        if (i != 87) {
            if (i == 80) {
                constraint.f4296oBRSAaY.f4376jtfZsNJMl = z;
            } else if (i != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.f4296oBRSAaY.f4319x30d4d93a = z;
            }
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static void m3334EcrQTnpuWeU(Context context, Constraint constraint, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        Constraint.Delta delta = new Constraint.Delta();
        constraint.f4292puWeUzyhK = delta;
        constraint.f4290RSAaYb.f4387zyhKqkFVOX = false;
        constraint.f4296oBRSAaY.f4310EcrQTnpuWeUzy = false;
        constraint.f4291ixm.f4396zyhKqkFVOX = false;
        constraint.f4294jtfZsNJMlC.f4407zyhKqkFVOX = false;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            switch (f4280lCixm.get(index)) {
                case 2:
                    delta.m3379EcrQTnpuWeUzy(2, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4332XoBRSAaYbLdHgw));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4281puWeUzyhK.get(index));
                    break;
                case 5:
                    delta.m3381ixm(5, typedArray.getString(index));
                    break;
                case 6:
                    delta.m3379EcrQTnpuWeUzy(6, typedArray.getDimensionPixelOffset(index, constraint.f4296oBRSAaY.f4372jtfZsNJMlC));
                    break;
                case 7:
                    delta.m3379EcrQTnpuWeUzy(7, typedArray.getDimensionPixelOffset(index, constraint.f4296oBRSAaY.f4333zyhKqkFVO));
                    break;
                case 8:
                    delta.m3379EcrQTnpuWeUzy(8, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4336eUzyhK));
                    break;
                case 11:
                    delta.m3379EcrQTnpuWeUzy(11, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4347sNJMlCixm));
                    break;
                case 12:
                    delta.m3379EcrQTnpuWeUzy(12, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4327zyhKq));
                    break;
                case 13:
                    delta.m3379EcrQTnpuWeUzy(13, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4324OXoBRS));
                    break;
                case 14:
                    delta.m3379EcrQTnpuWeUzy(14, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4370VOXoBRSAaYb));
                    break;
                case 15:
                    delta.m3379EcrQTnpuWeUzy(15, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4343YbLdHgwGPDjtfZsN));
                    break;
                case 16:
                    delta.m3379EcrQTnpuWeUzy(16, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4321xb13f1487));
                    break;
                case 17:
                    delta.m3379EcrQTnpuWeUzy(17, typedArray.getDimensionPixelOffset(index, constraint.f4296oBRSAaY.f4363jtfZsNJMlC));
                    break;
                case 18:
                    delta.m3379EcrQTnpuWeUzy(18, typedArray.getDimensionPixelOffset(index, constraint.f4296oBRSAaY.f4365qkFVOXoBRSAaY));
                    break;
                case 19:
                    delta.m3382zyhKqkFVOX(19, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4354puWeUzyhK));
                    break;
                case 20:
                    delta.m3382zyhKqkFVOX(20, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4362AaYbLdHgwGPDjtfZ));
                    break;
                case 21:
                    delta.m3379EcrQTnpuWeUzy(21, typedArray.getLayoutDimension(index, constraint.f4296oBRSAaY.f4369oBRSAaY));
                    break;
                case 22:
                    delta.m3379EcrQTnpuWeUzy(22, f4282qkFVOXoBRSAaY[typedArray.getInt(index, constraint.f4291ixm.f4393EcrQTnpuWeUzy)]);
                    break;
                case 23:
                    delta.m3379EcrQTnpuWeUzy(23, typedArray.getLayoutDimension(index, constraint.f4296oBRSAaY.f4317RSAaYb));
                    break;
                case 24:
                    delta.m3379EcrQTnpuWeUzy(24, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4338ZsNJMlCixm));
                    break;
                case 27:
                    delta.m3379EcrQTnpuWeUzy(27, typedArray.getInt(index, constraint.f4296oBRSAaY.f4315lCixm));
                    break;
                case 28:
                    delta.m3379EcrQTnpuWeUzy(28, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4328EcrQTnpuWeU));
                    break;
                case 31:
                    delta.m3379EcrQTnpuWeUzy(31, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4342OXoBRSAa));
                    break;
                case 34:
                    delta.m3379EcrQTnpuWeUzy(34, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4348Cixm));
                    break;
                case 37:
                    delta.m3382zyhKqkFVOX(37, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4377hKqkFVOX));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, constraint.f4293zyhKqkFVOX);
                    constraint.f4293zyhKqkFVOX = resourceId;
                    delta.m3379EcrQTnpuWeUzy(38, resourceId);
                    break;
                case 39:
                    delta.m3382zyhKqkFVOX(39, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4360ixm));
                    break;
                case 40:
                    delta.m3382zyhKqkFVOX(40, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4341x6428a58a));
                    break;
                case 41:
                    delta.m3379EcrQTnpuWeUzy(41, typedArray.getInt(index, constraint.f4296oBRSAaY.f4373Cixm));
                    break;
                case 42:
                    delta.m3379EcrQTnpuWeUzy(42, typedArray.getInt(index, constraint.f4296oBRSAaY.f4330LdHgwGPDjtfZ));
                    break;
                case 43:
                    delta.m3382zyhKqkFVOX(43, typedArray.getFloat(index, constraint.f4291ixm.f4394RSAaYb));
                    break;
                case 44:
                    delta.m3380RSAaYb(44, true);
                    delta.m3382zyhKqkFVOX(44, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4409zyhKq));
                    break;
                case 45:
                    delta.m3382zyhKqkFVOX(45, typedArray.getFloat(index, constraint.f4294jtfZsNJMlC.f4405ixm));
                    break;
                case 46:
                    delta.m3382zyhKqkFVOX(46, typedArray.getFloat(index, constraint.f4294jtfZsNJMlC.f4401RSAaYb));
                    break;
                case 47:
                    delta.m3382zyhKqkFVOX(47, typedArray.getFloat(index, constraint.f4294jtfZsNJMlC.f4412oBRSAaY));
                    break;
                case 48:
                    delta.m3382zyhKqkFVOX(48, typedArray.getFloat(index, constraint.f4294jtfZsNJMlC.f4410jtfZsNJMlC));
                    break;
                case 49:
                    delta.m3382zyhKqkFVOX(49, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4411qkFVOXoBRSAaY));
                    break;
                case 50:
                    delta.m3382zyhKqkFVOX(50, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4406puWeUzyhK));
                    break;
                case 51:
                    delta.m3382zyhKqkFVOX(51, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4402fZsNJMl));
                    break;
                case 52:
                    delta.m3382zyhKqkFVOX(52, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4408YbLdHgwGPDjtfZsN));
                    break;
                case 53:
                    delta.m3382zyhKqkFVOX(53, typedArray.getDimension(index, constraint.f4294jtfZsNJMlC.f4400DjtfZs));
                    break;
                case 54:
                    delta.m3379EcrQTnpuWeUzy(54, typedArray.getInt(index, constraint.f4296oBRSAaY.f4374tfZsNJMlCixm));
                    break;
                case 55:
                    delta.m3379EcrQTnpuWeUzy(55, typedArray.getInt(index, constraint.f4296oBRSAaY.f4352YbLdHgwG));
                    break;
                case 56:
                    delta.m3379EcrQTnpuWeUzy(56, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4311vIEcrQTnpuWeU));
                    break;
                case 57:
                    delta.m3379EcrQTnpuWeUzy(57, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4318));
                    break;
                case 58:
                    delta.m3379EcrQTnpuWeUzy(58, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4345Cixm));
                    break;
                case 59:
                    delta.m3379EcrQTnpuWeUzy(59, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4359MlCixm));
                    break;
                case 60:
                    delta.m3382zyhKqkFVOX(60, typedArray.getFloat(index, constraint.f4294jtfZsNJMlC.f4399EcrQTnpuWeUzy));
                    break;
                case 62:
                    delta.m3379EcrQTnpuWeUzy(62, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4331RSAaY));
                    break;
                case 63:
                    delta.m3382zyhKqkFVOX(63, typedArray.getFloat(index, constraint.f4296oBRSAaY.f4358LdHgwGPDjtfZsNJM));
                    break;
                case 64:
                    delta.m3379EcrQTnpuWeUzy(64, m3341LdHgwGPDjtfZsNJM(typedArray, index, constraint.f4290RSAaYb.f4379EcrQTnpuWeUzy));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        delta.m3381ixm(65, typedArray.getString(index));
                    } else {
                        delta.m3381ixm(65, Easing.f2804ixm[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    delta.m3379EcrQTnpuWeUzy(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    delta.m3382zyhKqkFVOX(67, typedArray.getFloat(index, constraint.f4290RSAaYb.f4383lCixm));
                    break;
                case 68:
                    delta.m3382zyhKqkFVOX(68, typedArray.getFloat(index, constraint.f4291ixm.f4397oBRSAaY));
                    break;
                case 69:
                    delta.m3382zyhKqkFVOX(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    delta.m3382zyhKqkFVOX(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    delta.m3379EcrQTnpuWeUzy(72, typedArray.getInt(index, constraint.f4296oBRSAaY.f4323Cixm));
                    break;
                case 73:
                    delta.m3379EcrQTnpuWeUzy(73, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4312RSAaYbLdHg));
                    break;
                case 74:
                    delta.m3381ixm(74, typedArray.getString(index));
                    break;
                case 75:
                    delta.m3380RSAaYb(75, typedArray.getBoolean(index, constraint.f4296oBRSAaY.f4326AaYbLdH));
                    break;
                case 76:
                    delta.m3379EcrQTnpuWeUzy(76, typedArray.getInt(index, constraint.f4290RSAaYb.f4392oBRSAaY));
                    break;
                case 77:
                    delta.m3381ixm(77, typedArray.getString(index));
                    break;
                case 78:
                    delta.m3379EcrQTnpuWeUzy(78, typedArray.getInt(index, constraint.f4291ixm.f4395ixm));
                    break;
                case 79:
                    delta.m3382zyhKqkFVOX(79, typedArray.getFloat(index, constraint.f4290RSAaYb.f4391qkFVOXoBRSAaY));
                    break;
                case 80:
                    delta.m3380RSAaYb(80, typedArray.getBoolean(index, constraint.f4296oBRSAaY.f4376jtfZsNJMl));
                    break;
                case 81:
                    delta.m3380RSAaYb(81, typedArray.getBoolean(index, constraint.f4296oBRSAaY.f4319x30d4d93a));
                    break;
                case 82:
                    delta.m3379EcrQTnpuWeUzy(82, typedArray.getInteger(index, constraint.f4290RSAaYb.f4385ixm));
                    break;
                case 83:
                    delta.m3379EcrQTnpuWeUzy(83, m3341LdHgwGPDjtfZsNJM(typedArray, index, constraint.f4294jtfZsNJMlC.f4403lCixm));
                    break;
                case 84:
                    delta.m3379EcrQTnpuWeUzy(84, typedArray.getInteger(index, constraint.f4290RSAaYb.f4388YbLdHgwGPDjtfZsN));
                    break;
                case 85:
                    delta.m3382zyhKqkFVOX(85, typedArray.getFloat(index, constraint.f4290RSAaYb.f4382fZsNJMl));
                    break;
                case 86:
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        constraint.f4290RSAaYb.f4389zyhKq = typedArray.getResourceId(index, -1);
                        delta.m3379EcrQTnpuWeUzy(89, constraint.f4290RSAaYb.f4389zyhKq);
                        Motion motion = constraint.f4290RSAaYb;
                        if (motion.f4389zyhKq != -1) {
                            motion.f4384qkFVOXoB = -2;
                            delta.m3379EcrQTnpuWeUzy(88, -2);
                        }
                    } else if (i2 == 3) {
                        constraint.f4290RSAaYb.f4380DjtfZs = typedArray.getString(index);
                        delta.m3381ixm(90, constraint.f4290RSAaYb.f4380DjtfZs);
                        if (constraint.f4290RSAaYb.f4380DjtfZs.indexOf("/") > 0) {
                            constraint.f4290RSAaYb.f4389zyhKq = typedArray.getResourceId(index, -1);
                            delta.m3379EcrQTnpuWeUzy(89, constraint.f4290RSAaYb.f4389zyhKq);
                            constraint.f4290RSAaYb.f4384qkFVOXoB = -2;
                            delta.m3379EcrQTnpuWeUzy(88, -2);
                        } else {
                            constraint.f4290RSAaYb.f4384qkFVOXoB = -1;
                            delta.m3379EcrQTnpuWeUzy(88, -1);
                        }
                    } else {
                        Motion motion2 = constraint.f4290RSAaYb;
                        motion2.f4384qkFVOXoB = typedArray.getInteger(index, motion2.f4389zyhKq);
                        delta.m3379EcrQTnpuWeUzy(88, constraint.f4290RSAaYb.f4384qkFVOXoB);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4281puWeUzyhK.get(index));
                    break;
                case 93:
                    delta.m3379EcrQTnpuWeUzy(93, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4353YbLdHgw));
                    break;
                case 94:
                    delta.m3379EcrQTnpuWeUzy(94, typedArray.getDimensionPixelSize(index, constraint.f4296oBRSAaY.f4371Cixm));
                    break;
                case 95:
                    m3344jtfZsNJMlC(delta, typedArray, index, 0);
                    break;
                case 96:
                    m3344jtfZsNJMlC(delta, typedArray, index, 1);
                    break;
                case 97:
                    delta.m3379EcrQTnpuWeUzy(97, typedArray.getInt(index, constraint.f4296oBRSAaY.f4375oBRSAaYb));
                    break;
                case 98:
                    if (MotionLayout.f3723MlCixm) {
                        int resourceId2 = typedArray.getResourceId(index, constraint.f4293zyhKqkFVOX);
                        constraint.f4293zyhKqkFVOX = resourceId2;
                        if (resourceId2 == -1) {
                            constraint.f4289EcrQTnpuWeUzy = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        constraint.f4289EcrQTnpuWeUzy = typedArray.getString(index);
                    } else {
                        constraint.f4293zyhKqkFVOX = typedArray.getResourceId(index, constraint.f4293zyhKqkFVOX);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m3335zyhKqkFVO(Object obj, String str, int i) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    m3331lCixm(layoutParams, strTrim2);
                    return;
                }
                if (obj instanceof Layout) {
                    ((Layout) obj).f4351EcrQTnpuWeUz = strTrim2;
                    return;
                } else {
                    if (obj instanceof Constraint.Delta) {
                        ((Constraint.Delta) obj).m3381ixm(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.f4207eUzyhK = f;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.f4213OXoBRSAa = f;
                            return;
                        }
                    }
                    if (obj instanceof Layout) {
                        Layout layout = (Layout) obj;
                        if (i == 0) {
                            layout.f4317RSAaYb = 0;
                            layout.f4360ixm = f;
                            return;
                        } else {
                            layout.f4369oBRSAaY = 0;
                            layout.f4341x6428a58a = f;
                            return;
                        }
                    }
                    if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta = (Constraint.Delta) obj;
                        if (i == 0) {
                            delta.m3379EcrQTnpuWeUzy(23, 0);
                            delta.m3382zyhKqkFVOX(39, f);
                            return;
                        } else {
                            delta.m3379EcrQTnpuWeUzy(21, 0);
                            delta.m3382zyhKqkFVOX(40, f);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.f4212x6428a58a = fMax;
                            layoutParams3.f4192xb13f1487 = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.f4235ixm = fMax;
                            layoutParams3.f4245VOXoBRSAaYb = 2;
                            return;
                        }
                    }
                    if (obj instanceof Layout) {
                        Layout layout2 = (Layout) obj;
                        if (i == 0) {
                            layout2.f4317RSAaYb = 0;
                            layout2.f4337SAaYbLdH = fMax;
                            layout2.f4374tfZsNJMlCixm = 2;
                            return;
                        } else {
                            layout2.f4369oBRSAaY = 0;
                            layout2.f4356zyhK = fMax;
                            layout2.f4352YbLdHgwG = 2;
                            return;
                        }
                    }
                    if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta2 = (Constraint.Delta) obj;
                        if (i == 0) {
                            delta2.m3379EcrQTnpuWeUzy(23, 0);
                            delta2.m3379EcrQTnpuWeUzy(54, 2);
                        } else {
                            delta2.m3379EcrQTnpuWeUzy(21, 0);
                            delta2.m3379EcrQTnpuWeUzy(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static void m3336eUzyhK(Constraint constraint, int i, float f) {
        if (i == 19) {
            constraint.f4296oBRSAaY.f4354puWeUzyhK = f;
            return;
        }
        if (i == 20) {
            constraint.f4296oBRSAaY.f4362AaYbLdHgwGPDjtfZ = f;
            return;
        }
        if (i == 37) {
            constraint.f4296oBRSAaY.f4377hKqkFVOX = f;
            return;
        }
        if (i == 60) {
            constraint.f4294jtfZsNJMlC.f4399EcrQTnpuWeUzy = f;
            return;
        }
        if (i == 63) {
            constraint.f4296oBRSAaY.f4358LdHgwGPDjtfZsNJM = f;
            return;
        }
        if (i == 79) {
            constraint.f4290RSAaYb.f4391qkFVOXoBRSAaY = f;
            return;
        }
        if (i == 85) {
            constraint.f4290RSAaYb.f4382fZsNJMl = f;
            return;
        }
        if (i != 87) {
            if (i == 39) {
                constraint.f4296oBRSAaY.f4360ixm = f;
                return;
            }
            if (i == 40) {
                constraint.f4296oBRSAaY.f4341x6428a58a = f;
                return;
            }
            switch (i) {
                case 43:
                    constraint.f4291ixm.f4394RSAaYb = f;
                    break;
                case 44:
                    Transform transform = constraint.f4294jtfZsNJMlC;
                    transform.f4409zyhKq = f;
                    transform.f4404qkFVOXoB = true;
                    break;
                case 45:
                    constraint.f4294jtfZsNJMlC.f4405ixm = f;
                    break;
                case 46:
                    constraint.f4294jtfZsNJMlC.f4401RSAaYb = f;
                    break;
                case 47:
                    constraint.f4294jtfZsNJMlC.f4412oBRSAaY = f;
                    break;
                case 48:
                    constraint.f4294jtfZsNJMlC.f4410jtfZsNJMlC = f;
                    break;
                case 49:
                    constraint.f4294jtfZsNJMlC.f4411qkFVOXoBRSAaY = f;
                    break;
                case 50:
                    constraint.f4294jtfZsNJMlC.f4406puWeUzyhK = f;
                    break;
                case 51:
                    constraint.f4294jtfZsNJMlC.f4402fZsNJMl = f;
                    break;
                case 52:
                    constraint.f4294jtfZsNJMlC.f4408YbLdHgwGPDjtfZsN = f;
                    break;
                case 53:
                    constraint.f4294jtfZsNJMlC.f4400DjtfZs = f;
                    break;
                default:
                    switch (i) {
                        case 67:
                            constraint.f4290RSAaYb.f4383lCixm = f;
                            break;
                        case 68:
                            constraint.f4291ixm.f4397oBRSAaY = f;
                            break;
                        case 69:
                            constraint.f4296oBRSAaY.f4337SAaYbLdH = f;
                            break;
                        case 70:
                            constraint.f4296oBRSAaY.f4356zyhK = f;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static void m3337OXoBRSAa(Constraint constraint, int i, int i2) {
        if (i == 6) {
            constraint.f4296oBRSAaY.f4372jtfZsNJMlC = i2;
            return;
        }
        if (i == 7) {
            constraint.f4296oBRSAaY.f4333zyhKqkFVO = i2;
            return;
        }
        if (i == 8) {
            constraint.f4296oBRSAaY.f4336eUzyhK = i2;
            return;
        }
        if (i == 27) {
            constraint.f4296oBRSAaY.f4315lCixm = i2;
            return;
        }
        if (i == 28) {
            constraint.f4296oBRSAaY.f4328EcrQTnpuWeU = i2;
            return;
        }
        if (i == 41) {
            constraint.f4296oBRSAaY.f4373Cixm = i2;
            return;
        }
        if (i == 42) {
            constraint.f4296oBRSAaY.f4330LdHgwGPDjtfZ = i2;
            return;
        }
        if (i == 61) {
            constraint.f4296oBRSAaY.f4329VOXoBRSAa = i2;
            return;
        }
        if (i == 62) {
            constraint.f4296oBRSAaY.f4331RSAaY = i2;
            return;
        }
        if (i == 72) {
            constraint.f4296oBRSAaY.f4323Cixm = i2;
            return;
        }
        if (i == 73) {
            constraint.f4296oBRSAaY.f4312RSAaYbLdHg = i2;
            return;
        }
        switch (i) {
            case 2:
                constraint.f4296oBRSAaY.f4332XoBRSAaYbLdHgw = i2;
                break;
            case 11:
                constraint.f4296oBRSAaY.f4347sNJMlCixm = i2;
                break;
            case 12:
                constraint.f4296oBRSAaY.f4327zyhKq = i2;
                break;
            case 13:
                constraint.f4296oBRSAaY.f4324OXoBRS = i2;
                break;
            case 14:
                constraint.f4296oBRSAaY.f4370VOXoBRSAaYb = i2;
                break;
            case 15:
                constraint.f4296oBRSAaY.f4343YbLdHgwGPDjtfZsN = i2;
                break;
            case 16:
                constraint.f4296oBRSAaY.f4321xb13f1487 = i2;
                break;
            case 17:
                constraint.f4296oBRSAaY.f4363jtfZsNJMlC = i2;
                break;
            case 18:
                constraint.f4296oBRSAaY.f4365qkFVOXoBRSAaY = i2;
                break;
            case 31:
                constraint.f4296oBRSAaY.f4342OXoBRSAa = i2;
                break;
            case 34:
                constraint.f4296oBRSAaY.f4348Cixm = i2;
                break;
            case 38:
                constraint.f4293zyhKqkFVOX = i2;
                break;
            case 64:
                constraint.f4290RSAaYb.f4379EcrQTnpuWeUzy = i2;
                break;
            case 66:
                constraint.f4290RSAaYb.f4390jtfZsNJMlC = i2;
                break;
            case 76:
                constraint.f4290RSAaYb.f4392oBRSAaY = i2;
                break;
            case 78:
                constraint.f4291ixm.f4395ixm = i2;
                break;
            case 93:
                constraint.f4296oBRSAaY.f4353YbLdHgw = i2;
                break;
            case 94:
                constraint.f4296oBRSAaY.f4371Cixm = i2;
                break;
            case 97:
                constraint.f4296oBRSAaY.f4375oBRSAaYb = i2;
                break;
            default:
                switch (i) {
                    case 21:
                        constraint.f4296oBRSAaY.f4369oBRSAaY = i2;
                        break;
                    case 22:
                        constraint.f4291ixm.f4393EcrQTnpuWeUzy = i2;
                        break;
                    case 23:
                        constraint.f4296oBRSAaY.f4317RSAaYb = i2;
                        break;
                    case 24:
                        constraint.f4296oBRSAaY.f4338ZsNJMlCixm = i2;
                        break;
                    default:
                        switch (i) {
                            case 54:
                                constraint.f4296oBRSAaY.f4374tfZsNJMlCixm = i2;
                                break;
                            case 55:
                                constraint.f4296oBRSAaY.f4352YbLdHgwG = i2;
                                break;
                            case 56:
                                constraint.f4296oBRSAaY.f4311vIEcrQTnpuWeU = i2;
                                break;
                            case 57:
                                constraint.f4296oBRSAaY.f4318 = i2;
                                break;
                            case 58:
                                constraint.f4296oBRSAaY.f4345Cixm = i2;
                                break;
                            case 59:
                                constraint.f4296oBRSAaY.f4359MlCixm = i2;
                                break;
                            default:
                                switch (i) {
                                    case 82:
                                        constraint.f4290RSAaYb.f4385ixm = i2;
                                        break;
                                    case 83:
                                        constraint.f4294jtfZsNJMlC.f4403lCixm = i2;
                                        break;
                                    case 84:
                                        constraint.f4290RSAaYb.f4388YbLdHgwGPDjtfZsN = i2;
                                        break;
                                    default:
                                        switch (i) {
                                            case 87:
                                                break;
                                            case 88:
                                                constraint.f4290RSAaYb.f4384qkFVOXoB = i2;
                                                break;
                                            case 89:
                                                constraint.f4290RSAaYb.f4389zyhKq = i2;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", DkmxfR.YtjUMW);
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m3339YbLdHgw(Constraint constraint, int i, String str) {
        if (i == 5) {
            constraint.f4296oBRSAaY.f4351EcrQTnpuWeUz = str;
            return;
        }
        if (i == 65) {
            constraint.f4290RSAaYb.f4381RSAaYb = str;
            return;
        }
        if (i == 74) {
            constraint.f4296oBRSAaY.f4316EcrQTnpuW = str;
            return;
        }
        if (i == 77) {
            constraint.f4296oBRSAaY.f4314hKqkFVOXoB = str;
        } else if (i != 87) {
            if (i != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.f4290RSAaYb.f4380DjtfZs = str;
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m3341LdHgwGPDjtfZsNJM(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m3344jtfZsNJMlC(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        boolean z;
        Constraint.Delta delta;
        Layout layout;
        ConstraintLayout.LayoutParams layoutParams;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        if (i3 == 3) {
            m3335zyhKqkFVO(obj, typedArray.getString(i), i2);
            return;
        }
        int i4 = 0;
        if (i3 != 5) {
            dimensionPixelSize = typedArray.getInt(i, 0);
            if (dimensionPixelSize == -4) {
                z = true;
                i4 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z = false;
            }
            if (obj instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i4;
                    layoutParams.f4225YbLdHgwG = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = i4;
                    layoutParams.f4181vIEcrQTnpuWeU = z;
                    return;
                }
            }
            if (obj instanceof Layout) {
                layout = (Layout) obj;
                if (i2 == 0) {
                    layout.f4317RSAaYb = i4;
                    layout.f4376jtfZsNJMl = z;
                    return;
                } else {
                    layout.f4369oBRSAaY = i4;
                    layout.f4319x30d4d93a = z;
                    return;
                }
            }
            if (obj instanceof Constraint.Delta) {
                delta = (Constraint.Delta) obj;
                if (i2 == 0) {
                    delta.m3379EcrQTnpuWeUzy(23, i4);
                    delta.m3380RSAaYb(80, z);
                } else {
                    delta.m3379EcrQTnpuWeUzy(21, i4);
                    delta.m3380RSAaYb(81, z);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
        i4 = dimensionPixelSize;
        z = false;
        if (obj instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) obj;
            if (i2 == 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i4;
                layoutParams.f4225YbLdHgwG = z;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = i4;
                layoutParams.f4181vIEcrQTnpuWeU = z;
                return;
            }
        }
        if (obj instanceof Layout) {
            layout = (Layout) obj;
            if (i2 == 0) {
                layout.f4317RSAaYb = i4;
                layout.f4376jtfZsNJMl = z;
                return;
            } else {
                layout.f4369oBRSAaY = i4;
                layout.f4319x30d4d93a = z;
                return;
            }
        }
        if (obj instanceof Constraint.Delta) {
            delta = (Constraint.Delta) obj;
            if (i2 == 0) {
                delta.m3379EcrQTnpuWeUzy(23, i4);
                delta.m3380RSAaYb(80, z);
            } else {
                delta.m3379EcrQTnpuWeUzy(21, i4);
                delta.m3380RSAaYb(81, z);
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m3345DjtfZs(int i, ConstraintLayout.LayoutParams layoutParams) {
        Constraint constraint;
        if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(i)) || (constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(i))) == null) {
            return;
        }
        constraint.m3378oBRSAaY(layoutParams);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m3346fZsNJMl(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        Constraint constraint;
        int id = constraintHelper.getId();
        if (this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id))) != null && (constraintWidget instanceof HelperWidget)) {
            constraintHelper.mo2890EcrQTnpuWeU(constraint, (HelperWidget) constraintWidget, layoutParams, sparseArray);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m3347EcrQTnpuWeU(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f4287jtfZsNJMlC.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4288oBRSAaY && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                this.f4287jtfZsNJMlC.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id));
            if (constraint != null) {
                if (childAt instanceof ConstraintHelper) {
                    constraint.m3374lCixm((ConstraintHelper) childAt, id, layoutParams);
                }
                constraint.m3375puWeUzyhK(id, layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m3348lCixm(ConstraintLayout constraintLayout) {
        m3362YbLdHgwGPDjtfZsN(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m3349VOXoBRSAa(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    Constraint constraintM3355DjtfZsNJMl = m3355DjtfZsNJMl(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        constraintM3355DjtfZsNJMl.f4296oBRSAaY.f4355zyhKqkFVOX = true;
                    }
                    this.f4287jtfZsNJMlC.put(Integer.valueOf(constraintM3355DjtfZsNJMl.f4293zyhKqkFVOX), constraintM3355DjtfZsNJMl);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m3350RSAaY(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            Constraint constraintM3355DjtfZsNJMl = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (constraintM3355DjtfZsNJMl == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                constraintM3355DjtfZsNJMl.f4296oBRSAaY.m3384EcrQTnpuWeUzy(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (constraintM3355DjtfZsNJMl == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                constraintM3355DjtfZsNJMl.f4290RSAaYb.m3386EcrQTnpuWeUzy(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                constraintM3355DjtfZsNJMl = m3355DjtfZsNJMl(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (constraintM3355DjtfZsNJMl == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                constraintM3355DjtfZsNJMl.f4291ixm.m3388EcrQTnpuWeUzy(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (constraintM3355DjtfZsNJMl == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                constraintM3355DjtfZsNJMl.f4294jtfZsNJMlC.m3390EcrQTnpuWeUzy(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                constraintM3355DjtfZsNJMl = m3355DjtfZsNJMl(context, Xml.asAttributeSet(xmlPullParser), false);
                                Layout layout = constraintM3355DjtfZsNJMl.f4296oBRSAaY;
                                layout.f4355zyhKqkFVOX = true;
                                layout.f4310EcrQTnpuWeUzy = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                constraintM3355DjtfZsNJMl = m3355DjtfZsNJMl(context, Xml.asAttributeSet(xmlPullParser), false);
                                constraintM3355DjtfZsNJMl.f4296oBRSAaY.f4334kFVOXoBRSAaY = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                constraintM3355DjtfZsNJMl = m3355DjtfZsNJMl(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (constraintM3355DjtfZsNJMl == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    ConstraintAttribute.m3276lCixm(context, xmlPullParser, constraintM3355DjtfZsNJMl.f4295qkFVOXoBRSAaY);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f4287jtfZsNJMlC.put(Integer.valueOf(constraintM3355DjtfZsNJMl.f4293zyhKqkFVOX), constraintM3355DjtfZsNJMl);
                    constraintM3355DjtfZsNJMl = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m3351XoBRSAaYbLdHgw(ConstraintSet constraintSet) {
        for (Integer num : constraintSet.f4287jtfZsNJMlC.keySet()) {
            num.intValue();
            Constraint constraint = (Constraint) constraintSet.f4287jtfZsNJMlC.get(num);
            if (!this.f4287jtfZsNJMlC.containsKey(num)) {
                this.f4287jtfZsNJMlC.put(num, new Constraint());
            }
            Constraint constraint2 = (Constraint) this.f4287jtfZsNJMlC.get(num);
            if (constraint2 != null) {
                Layout layout = constraint2.f4296oBRSAaY;
                if (!layout.f4310EcrQTnpuWeUzy) {
                    layout.m3385zyhKqkFVOX(constraint.f4296oBRSAaY);
                }
                PropertySet propertySet = constraint2.f4291ixm;
                if (!propertySet.f4396zyhKqkFVOX) {
                    propertySet.m3389zyhKqkFVOX(constraint.f4291ixm);
                }
                Transform transform = constraint2.f4294jtfZsNJMlC;
                if (!transform.f4407zyhKqkFVOX) {
                    transform.m3391zyhKqkFVOX(constraint.f4294jtfZsNJMlC);
                }
                Motion motion = constraint2.f4290RSAaYb;
                if (!motion.f4387zyhKqkFVOX) {
                    motion.m3387zyhKqkFVOX(constraint.f4290RSAaYb);
                }
                for (String str : constraint.f4295qkFVOXoBRSAaY.keySet()) {
                    if (!constraint2.f4295qkFVOXoBRSAaY.containsKey(str)) {
                        constraint2.f4295qkFVOXoBRSAaY.put(str, (ConstraintAttribute) constraint.f4295qkFVOXoBRSAaY.get(str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Constraint m3352lCixm(int i) {
        if (this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(i))) {
            return (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(i));
        }
        return null;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m3353ZsNJMlCixm(Context context, Constraint constraint, TypedArray typedArray, boolean z) {
        if (z) {
            m3334EcrQTnpuWeU(context, constraint, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != R.styleable.Constraint_android_id && R.styleable.Constraint_android_layout_marginStart != index && R.styleable.Constraint_android_layout_marginEnd != index) {
                constraint.f4290RSAaYb.f4387zyhKqkFVOX = true;
                constraint.f4296oBRSAaY.f4310EcrQTnpuWeUzy = true;
                constraint.f4291ixm.f4396zyhKqkFVOX = true;
                constraint.f4294jtfZsNJMlC.f4407zyhKqkFVOX = true;
            }
            switch (f4281puWeUzyhK.get(index)) {
                case 1:
                    Layout layout = constraint.f4296oBRSAaY;
                    layout.f4368zyhKqkFVOX = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout.f4368zyhKqkFVOX);
                    break;
                case 2:
                    Layout layout2 = constraint.f4296oBRSAaY;
                    layout2.f4332XoBRSAaYbLdHgw = typedArray.getDimensionPixelSize(index, layout2.f4332XoBRSAaYbLdHgw);
                    break;
                case 3:
                    Layout layout3 = constraint.f4296oBRSAaY;
                    layout3.f4322EcrQTnpuWeU = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout3.f4322EcrQTnpuWeU);
                    break;
                case 4:
                    Layout layout4 = constraint.f4296oBRSAaY;
                    layout4.f4344RSAaYbLdHgwGP = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout4.f4344RSAaYbLdHgwGP);
                    break;
                case 5:
                    constraint.f4296oBRSAaY.f4351EcrQTnpuWeUz = typedArray.getString(index);
                    break;
                case 6:
                    Layout layout5 = constraint.f4296oBRSAaY;
                    layout5.f4372jtfZsNJMlC = typedArray.getDimensionPixelOffset(index, layout5.f4372jtfZsNJMlC);
                    break;
                case 7:
                    Layout layout6 = constraint.f4296oBRSAaY;
                    layout6.f4333zyhKqkFVO = typedArray.getDimensionPixelOffset(index, layout6.f4333zyhKqkFVO);
                    break;
                case 8:
                    Layout layout7 = constraint.f4296oBRSAaY;
                    layout7.f4336eUzyhK = typedArray.getDimensionPixelSize(index, layout7.f4336eUzyhK);
                    break;
                case 9:
                    Layout layout8 = constraint.f4296oBRSAaY;
                    layout8.f4339sNJMlCixm = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout8.f4339sNJMlCixm);
                    break;
                case 10:
                    Layout layout9 = constraint.f4296oBRSAaY;
                    layout9.f4364xm = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout9.f4364xm);
                    break;
                case 11:
                    Layout layout10 = constraint.f4296oBRSAaY;
                    layout10.f4347sNJMlCixm = typedArray.getDimensionPixelSize(index, layout10.f4347sNJMlCixm);
                    break;
                case 12:
                    Layout layout11 = constraint.f4296oBRSAaY;
                    layout11.f4327zyhKq = typedArray.getDimensionPixelSize(index, layout11.f4327zyhKq);
                    break;
                case 13:
                    Layout layout12 = constraint.f4296oBRSAaY;
                    layout12.f4324OXoBRS = typedArray.getDimensionPixelSize(index, layout12.f4324OXoBRS);
                    break;
                case 14:
                    Layout layout13 = constraint.f4296oBRSAaY;
                    layout13.f4370VOXoBRSAaYb = typedArray.getDimensionPixelSize(index, layout13.f4370VOXoBRSAaYb);
                    break;
                case 15:
                    Layout layout14 = constraint.f4296oBRSAaY;
                    layout14.f4343YbLdHgwGPDjtfZsN = typedArray.getDimensionPixelSize(index, layout14.f4343YbLdHgwGPDjtfZsN);
                    break;
                case 16:
                    Layout layout15 = constraint.f4296oBRSAaY;
                    layout15.f4321xb13f1487 = typedArray.getDimensionPixelSize(index, layout15.f4321xb13f1487);
                    break;
                case 17:
                    Layout layout16 = constraint.f4296oBRSAaY;
                    layout16.f4363jtfZsNJMlC = typedArray.getDimensionPixelOffset(index, layout16.f4363jtfZsNJMlC);
                    break;
                case 18:
                    Layout layout17 = constraint.f4296oBRSAaY;
                    layout17.f4365qkFVOXoBRSAaY = typedArray.getDimensionPixelOffset(index, layout17.f4365qkFVOXoBRSAaY);
                    break;
                case 19:
                    Layout layout18 = constraint.f4296oBRSAaY;
                    layout18.f4354puWeUzyhK = typedArray.getFloat(index, layout18.f4354puWeUzyhK);
                    break;
                case 20:
                    Layout layout19 = constraint.f4296oBRSAaY;
                    layout19.f4362AaYbLdHgwGPDjtfZ = typedArray.getFloat(index, layout19.f4362AaYbLdHgwGPDjtfZ);
                    break;
                case 21:
                    Layout layout20 = constraint.f4296oBRSAaY;
                    layout20.f4369oBRSAaY = typedArray.getLayoutDimension(index, layout20.f4369oBRSAaY);
                    break;
                case 22:
                    PropertySet propertySet = constraint.f4291ixm;
                    propertySet.f4393EcrQTnpuWeUzy = typedArray.getInt(index, propertySet.f4393EcrQTnpuWeUzy);
                    PropertySet propertySet2 = constraint.f4291ixm;
                    propertySet2.f4393EcrQTnpuWeUzy = f4282qkFVOXoBRSAaY[propertySet2.f4393EcrQTnpuWeUzy];
                    break;
                case 23:
                    Layout layout21 = constraint.f4296oBRSAaY;
                    layout21.f4317RSAaYb = typedArray.getLayoutDimension(index, layout21.f4317RSAaYb);
                    break;
                case 24:
                    Layout layout22 = constraint.f4296oBRSAaY;
                    layout22.f4338ZsNJMlCixm = typedArray.getDimensionPixelSize(index, layout22.f4338ZsNJMlCixm);
                    break;
                case 25:
                    Layout layout23 = constraint.f4296oBRSAaY;
                    layout23.f4325lCixm = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout23.f4325lCixm);
                    break;
                case 26:
                    Layout layout24 = constraint.f4296oBRSAaY;
                    layout24.f4320fZsNJMl = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout24.f4320fZsNJMl);
                    break;
                case 27:
                    Layout layout25 = constraint.f4296oBRSAaY;
                    layout25.f4315lCixm = typedArray.getInt(index, layout25.f4315lCixm);
                    break;
                case 28:
                    Layout layout26 = constraint.f4296oBRSAaY;
                    layout26.f4328EcrQTnpuWeU = typedArray.getDimensionPixelSize(index, layout26.f4328EcrQTnpuWeU);
                    break;
                case 29:
                    Layout layout27 = constraint.f4296oBRSAaY;
                    layout27.f4357YbLdHgwGPDjtfZsN = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout27.f4357YbLdHgwGPDjtfZsN);
                    break;
                case 30:
                    Layout layout28 = constraint.f4296oBRSAaY;
                    layout28.f4313DjtfZs = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout28.f4313DjtfZs);
                    break;
                case 31:
                    Layout layout29 = constraint.f4296oBRSAaY;
                    layout29.f4342OXoBRSAa = typedArray.getDimensionPixelSize(index, layout29.f4342OXoBRSAa);
                    break;
                case 32:
                    Layout layout30 = constraint.f4296oBRSAaY;
                    layout30.f4349ixm = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout30.f4349ixm);
                    break;
                case 33:
                    Layout layout31 = constraint.f4296oBRSAaY;
                    layout31.f4335lCixm = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout31.f4335lCixm);
                    break;
                case 34:
                    Layout layout32 = constraint.f4296oBRSAaY;
                    layout32.f4348Cixm = typedArray.getDimensionPixelSize(index, layout32.f4348Cixm);
                    break;
                case 35:
                    Layout layout33 = constraint.f4296oBRSAaY;
                    layout33.f4361zyhKq = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout33.f4361zyhKq);
                    break;
                case 36:
                    Layout layout34 = constraint.f4296oBRSAaY;
                    layout34.f4346qkFVOXoB = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout34.f4346qkFVOXoB);
                    break;
                case 37:
                    Layout layout35 = constraint.f4296oBRSAaY;
                    layout35.f4377hKqkFVOX = typedArray.getFloat(index, layout35.f4377hKqkFVOX);
                    break;
                case 38:
                    constraint.f4293zyhKqkFVOX = typedArray.getResourceId(index, constraint.f4293zyhKqkFVOX);
                    break;
                case 39:
                    Layout layout36 = constraint.f4296oBRSAaY;
                    layout36.f4360ixm = typedArray.getFloat(index, layout36.f4360ixm);
                    break;
                case 40:
                    Layout layout37 = constraint.f4296oBRSAaY;
                    layout37.f4341x6428a58a = typedArray.getFloat(index, layout37.f4341x6428a58a);
                    break;
                case 41:
                    Layout layout38 = constraint.f4296oBRSAaY;
                    layout38.f4373Cixm = typedArray.getInt(index, layout38.f4373Cixm);
                    break;
                case 42:
                    Layout layout39 = constraint.f4296oBRSAaY;
                    layout39.f4330LdHgwGPDjtfZ = typedArray.getInt(index, layout39.f4330LdHgwGPDjtfZ);
                    break;
                case 43:
                    PropertySet propertySet3 = constraint.f4291ixm;
                    propertySet3.f4394RSAaYb = typedArray.getFloat(index, propertySet3.f4394RSAaYb);
                    break;
                case 44:
                    Transform transform = constraint.f4294jtfZsNJMlC;
                    transform.f4404qkFVOXoB = true;
                    transform.f4409zyhKq = typedArray.getDimension(index, transform.f4409zyhKq);
                    break;
                case 45:
                    Transform transform2 = constraint.f4294jtfZsNJMlC;
                    transform2.f4405ixm = typedArray.getFloat(index, transform2.f4405ixm);
                    break;
                case 46:
                    Transform transform3 = constraint.f4294jtfZsNJMlC;
                    transform3.f4401RSAaYb = typedArray.getFloat(index, transform3.f4401RSAaYb);
                    break;
                case 47:
                    Transform transform4 = constraint.f4294jtfZsNJMlC;
                    transform4.f4412oBRSAaY = typedArray.getFloat(index, transform4.f4412oBRSAaY);
                    break;
                case 48:
                    Transform transform5 = constraint.f4294jtfZsNJMlC;
                    transform5.f4410jtfZsNJMlC = typedArray.getFloat(index, transform5.f4410jtfZsNJMlC);
                    break;
                case 49:
                    Transform transform6 = constraint.f4294jtfZsNJMlC;
                    transform6.f4411qkFVOXoBRSAaY = typedArray.getDimension(index, transform6.f4411qkFVOXoBRSAaY);
                    break;
                case 50:
                    Transform transform7 = constraint.f4294jtfZsNJMlC;
                    transform7.f4406puWeUzyhK = typedArray.getDimension(index, transform7.f4406puWeUzyhK);
                    break;
                case 51:
                    Transform transform8 = constraint.f4294jtfZsNJMlC;
                    transform8.f4402fZsNJMl = typedArray.getDimension(index, transform8.f4402fZsNJMl);
                    break;
                case 52:
                    Transform transform9 = constraint.f4294jtfZsNJMlC;
                    transform9.f4408YbLdHgwGPDjtfZsN = typedArray.getDimension(index, transform9.f4408YbLdHgwGPDjtfZsN);
                    break;
                case 53:
                    Transform transform10 = constraint.f4294jtfZsNJMlC;
                    transform10.f4400DjtfZs = typedArray.getDimension(index, transform10.f4400DjtfZs);
                    break;
                case 54:
                    Layout layout40 = constraint.f4296oBRSAaY;
                    layout40.f4374tfZsNJMlCixm = typedArray.getInt(index, layout40.f4374tfZsNJMlCixm);
                    break;
                case 55:
                    Layout layout41 = constraint.f4296oBRSAaY;
                    layout41.f4352YbLdHgwG = typedArray.getInt(index, layout41.f4352YbLdHgwG);
                    break;
                case 56:
                    Layout layout42 = constraint.f4296oBRSAaY;
                    layout42.f4311vIEcrQTnpuWeU = typedArray.getDimensionPixelSize(index, layout42.f4311vIEcrQTnpuWeU);
                    break;
                case 57:
                    Layout layout43 = constraint.f4296oBRSAaY;
                    layout43.f4318 = typedArray.getDimensionPixelSize(index, layout43.f4318);
                    break;
                case 58:
                    Layout layout44 = constraint.f4296oBRSAaY;
                    layout44.f4345Cixm = typedArray.getDimensionPixelSize(index, layout44.f4345Cixm);
                    break;
                case 59:
                    Layout layout45 = constraint.f4296oBRSAaY;
                    layout45.f4359MlCixm = typedArray.getDimensionPixelSize(index, layout45.f4359MlCixm);
                    break;
                case 60:
                    Transform transform11 = constraint.f4294jtfZsNJMlC;
                    transform11.f4399EcrQTnpuWeUzy = typedArray.getFloat(index, transform11.f4399EcrQTnpuWeUzy);
                    break;
                case 61:
                    Layout layout46 = constraint.f4296oBRSAaY;
                    layout46.f4329VOXoBRSAa = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout46.f4329VOXoBRSAa);
                    break;
                case 62:
                    Layout layout47 = constraint.f4296oBRSAaY;
                    layout47.f4331RSAaY = typedArray.getDimensionPixelSize(index, layout47.f4331RSAaY);
                    break;
                case 63:
                    Layout layout48 = constraint.f4296oBRSAaY;
                    layout48.f4358LdHgwGPDjtfZsNJM = typedArray.getFloat(index, layout48.f4358LdHgwGPDjtfZsNJM);
                    break;
                case 64:
                    Motion motion = constraint.f4290RSAaYb;
                    motion.f4379EcrQTnpuWeUzy = m3341LdHgwGPDjtfZsNJM(typedArray, index, motion.f4379EcrQTnpuWeUzy);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        constraint.f4290RSAaYb.f4381RSAaYb = typedArray.getString(index);
                    } else {
                        constraint.f4290RSAaYb.f4381RSAaYb = Easing.f2804ixm[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    constraint.f4290RSAaYb.f4390jtfZsNJMlC = typedArray.getInt(index, 0);
                    break;
                case 67:
                    Motion motion2 = constraint.f4290RSAaYb;
                    motion2.f4383lCixm = typedArray.getFloat(index, motion2.f4383lCixm);
                    break;
                case 68:
                    PropertySet propertySet4 = constraint.f4291ixm;
                    propertySet4.f4397oBRSAaY = typedArray.getFloat(index, propertySet4.f4397oBRSAaY);
                    break;
                case 69:
                    constraint.f4296oBRSAaY.f4337SAaYbLdH = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    constraint.f4296oBRSAaY.f4356zyhK = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    Layout layout49 = constraint.f4296oBRSAaY;
                    layout49.f4323Cixm = typedArray.getInt(index, layout49.f4323Cixm);
                    break;
                case 73:
                    Layout layout50 = constraint.f4296oBRSAaY;
                    layout50.f4312RSAaYbLdHg = typedArray.getDimensionPixelSize(index, layout50.f4312RSAaYbLdHg);
                    break;
                case 74:
                    constraint.f4296oBRSAaY.f4316EcrQTnpuW = typedArray.getString(index);
                    break;
                case 75:
                    Layout layout51 = constraint.f4296oBRSAaY;
                    layout51.f4326AaYbLdH = typedArray.getBoolean(index, layout51.f4326AaYbLdH);
                    break;
                case 76:
                    Motion motion3 = constraint.f4290RSAaYb;
                    motion3.f4392oBRSAaY = typedArray.getInt(index, motion3.f4392oBRSAaY);
                    break;
                case 77:
                    constraint.f4296oBRSAaY.f4314hKqkFVOXoB = typedArray.getString(index);
                    break;
                case 78:
                    PropertySet propertySet5 = constraint.f4291ixm;
                    propertySet5.f4395ixm = typedArray.getInt(index, propertySet5.f4395ixm);
                    break;
                case 79:
                    Motion motion4 = constraint.f4290RSAaYb;
                    motion4.f4391qkFVOXoBRSAaY = typedArray.getFloat(index, motion4.f4391qkFVOXoBRSAaY);
                    break;
                case 80:
                    Layout layout52 = constraint.f4296oBRSAaY;
                    layout52.f4376jtfZsNJMl = typedArray.getBoolean(index, layout52.f4376jtfZsNJMl);
                    break;
                case 81:
                    Layout layout53 = constraint.f4296oBRSAaY;
                    layout53.f4319x30d4d93a = typedArray.getBoolean(index, layout53.f4319x30d4d93a);
                    break;
                case 82:
                    Motion motion5 = constraint.f4290RSAaYb;
                    motion5.f4385ixm = typedArray.getInteger(index, motion5.f4385ixm);
                    break;
                case 83:
                    Transform transform12 = constraint.f4294jtfZsNJMlC;
                    transform12.f4403lCixm = m3341LdHgwGPDjtfZsNJM(typedArray, index, transform12.f4403lCixm);
                    break;
                case 84:
                    Motion motion6 = constraint.f4290RSAaYb;
                    motion6.f4388YbLdHgwGPDjtfZsN = typedArray.getInteger(index, motion6.f4388YbLdHgwGPDjtfZsN);
                    break;
                case 85:
                    Motion motion7 = constraint.f4290RSAaYb;
                    motion7.f4382fZsNJMl = typedArray.getFloat(index, motion7.f4382fZsNJMl);
                    break;
                case 86:
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        constraint.f4290RSAaYb.f4389zyhKq = typedArray.getResourceId(index, -1);
                        Motion motion8 = constraint.f4290RSAaYb;
                        if (motion8.f4389zyhKq != -1) {
                            motion8.f4384qkFVOXoB = -2;
                        }
                    } else if (i2 == 3) {
                        constraint.f4290RSAaYb.f4380DjtfZs = typedArray.getString(index);
                        if (constraint.f4290RSAaYb.f4380DjtfZs.indexOf("/") > 0) {
                            constraint.f4290RSAaYb.f4389zyhKq = typedArray.getResourceId(index, -1);
                            constraint.f4290RSAaYb.f4384qkFVOXoB = -2;
                        } else {
                            constraint.f4290RSAaYb.f4384qkFVOXoB = -1;
                        }
                    } else {
                        Motion motion9 = constraint.f4290RSAaYb;
                        motion9.f4384qkFVOXoB = typedArray.getInteger(index, motion9.f4389zyhKq);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4281puWeUzyhK.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4281puWeUzyhK.get(index));
                    break;
                case 91:
                    Layout layout54 = constraint.f4296oBRSAaY;
                    layout54.f4366OXoBRSAaYbL = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout54.f4366OXoBRSAaYbL);
                    break;
                case 92:
                    Layout layout55 = constraint.f4296oBRSAaY;
                    layout55.f4340DjtfZsNJMl = m3341LdHgwGPDjtfZsNJM(typedArray, index, layout55.f4340DjtfZsNJMl);
                    break;
                case 93:
                    Layout layout56 = constraint.f4296oBRSAaY;
                    layout56.f4353YbLdHgw = typedArray.getDimensionPixelSize(index, layout56.f4353YbLdHgw);
                    break;
                case 94:
                    Layout layout57 = constraint.f4296oBRSAaY;
                    layout57.f4371Cixm = typedArray.getDimensionPixelSize(index, layout57.f4371Cixm);
                    break;
                case 95:
                    m3344jtfZsNJMlC(constraint.f4296oBRSAaY, typedArray, index, 0);
                    break;
                case 96:
                    m3344jtfZsNJMlC(constraint.f4296oBRSAaY, typedArray, index, 1);
                    break;
                case 97:
                    Layout layout58 = constraint.f4296oBRSAaY;
                    layout58.f4375oBRSAaYb = typedArray.getInt(index, layout58.f4375oBRSAaYb);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Constraint m3354sNJMlCixm(int i) {
        return m3359ixm(i);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Constraint m3355DjtfZsNJMl(Context context, AttributeSet attributeSet, boolean z) {
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? R.styleable.ConstraintOverride : R.styleable.Constraint);
        m3353ZsNJMlCixm(context, constraint, typedArrayObtainStyledAttributes, z);
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m3356RSAaYbLdHgwGP(ConstraintSet constraintSet) {
        this.f4287jtfZsNJMlC.clear();
        for (Integer num : constraintSet.f4287jtfZsNJMlC.keySet()) {
            Constraint constraint = (Constraint) constraintSet.f4287jtfZsNJMlC.get(num);
            if (constraint != null) {
                this.f4287jtfZsNJMlC.put(num, constraint.clone());
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m3357qkFVOXoB(Context context, int i) {
        m3363zyhKq((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m3358Cixm(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4288oBRSAaY && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                this.f4287jtfZsNJMlC.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id));
            if (constraint != null) {
                if (!constraint.f4296oBRSAaY.f4310EcrQTnpuWeUzy) {
                    constraint.m3377qkFVOXoBRSAaY(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        constraint.f4296oBRSAaY.f4367JMlC = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            constraint.f4296oBRSAaY.f4326AaYbLdH = barrier.getAllowsGoneWidget();
                            constraint.f4296oBRSAaY.f4323Cixm = barrier.getType();
                            constraint.f4296oBRSAaY.f4312RSAaYbLdHg = barrier.getMargin();
                        }
                    }
                    constraint.f4296oBRSAaY.f4310EcrQTnpuWeUzy = true;
                }
                PropertySet propertySet = constraint.f4291ixm;
                if (!propertySet.f4396zyhKqkFVOX) {
                    propertySet.f4393EcrQTnpuWeUzy = childAt.getVisibility();
                    constraint.f4291ixm.f4394RSAaYb = childAt.getAlpha();
                    constraint.f4291ixm.f4396zyhKqkFVOX = true;
                }
                Transform transform = constraint.f4294jtfZsNJMlC;
                if (!transform.f4407zyhKqkFVOX) {
                    transform.f4407zyhKqkFVOX = true;
                    transform.f4399EcrQTnpuWeUzy = childAt.getRotation();
                    constraint.f4294jtfZsNJMlC.f4405ixm = childAt.getRotationX();
                    constraint.f4294jtfZsNJMlC.f4401RSAaYb = childAt.getRotationY();
                    constraint.f4294jtfZsNJMlC.f4412oBRSAaY = childAt.getScaleX();
                    constraint.f4294jtfZsNJMlC.f4410jtfZsNJMlC = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        Transform transform2 = constraint.f4294jtfZsNJMlC;
                        transform2.f4411qkFVOXoBRSAaY = pivotX;
                        transform2.f4406puWeUzyhK = pivotY;
                    }
                    constraint.f4294jtfZsNJMlC.f4402fZsNJMl = childAt.getTranslationX();
                    constraint.f4294jtfZsNJMlC.f4408YbLdHgwGPDjtfZsN = childAt.getTranslationY();
                    constraint.f4294jtfZsNJMlC.f4400DjtfZs = childAt.getTranslationZ();
                    Transform transform3 = constraint.f4294jtfZsNJMlC;
                    if (transform3.f4404qkFVOXoB) {
                        transform3.f4409zyhKq = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Constraint m3359ixm(int i) {
        if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(i))) {
            this.f4287jtfZsNJMlC.put(Integer.valueOf(i), new Constraint());
        }
        return (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int m3360EcrQTnpuWeUz(int i) {
        return m3359ixm(i).f4296oBRSAaY.f4317RSAaYb;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m3361puWeUzyhK(ConstraintSet constraintSet) {
        for (Constraint constraint : constraintSet.f4287jtfZsNJMlC.values()) {
            if (constraint.f4292puWeUzyhK != null) {
                if (constraint.f4289EcrQTnpuWeUzy != null) {
                    Iterator it = this.f4287jtfZsNJMlC.keySet().iterator();
                    while (it.hasNext()) {
                        Constraint constraintM3352lCixm = m3352lCixm(((Integer) it.next()).intValue());
                        String str = constraintM3352lCixm.f4296oBRSAaY.f4314hKqkFVOXoB;
                        if (str != null && constraint.f4289EcrQTnpuWeUzy.matches(str)) {
                            constraint.f4292puWeUzyhK.m3383oBRSAaY(constraintM3352lCixm);
                            constraintM3352lCixm.f4295qkFVOXoBRSAaY.putAll((HashMap) constraint.f4295qkFVOXoBRSAaY.clone());
                        }
                    }
                } else {
                    constraint.f4292puWeUzyhK.m3383oBRSAaY(m3352lCixm(constraint.f4293zyhKqkFVOX));
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m3362YbLdHgwGPDjtfZsN(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f4287jtfZsNJMlC.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.m2922RSAaYb(childAt));
            } else {
                if (this.f4288oBRSAaY && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        Constraint constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id));
                        if (constraint != null) {
                            if (childAt instanceof Barrier) {
                                constraint.f4296oBRSAaY.f4334kFVOXoBRSAaY = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(constraint.f4296oBRSAaY.f4323Cixm);
                                barrier.setMargin(constraint.f4296oBRSAaY.f4312RSAaYbLdHg);
                                barrier.setAllowsGoneWidget(constraint.f4296oBRSAaY.f4326AaYbLdH);
                                Layout layout = constraint.f4296oBRSAaY;
                                int[] iArr = layout.f4367JMlC;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = layout.f4316EcrQTnpuW;
                                    if (str != null) {
                                        layout.f4367JMlC = m3367OXoBRSAaYbL(barrier, str);
                                        barrier.setReferencedIds(constraint.f4296oBRSAaY.f4367JMlC);
                                    }
                                }
                            }
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                            layoutParams.m3319ixm();
                            constraint.m3378oBRSAaY(layoutParams);
                            if (z) {
                                ConstraintAttribute.m3275fZsNJMl(childAt, constraint.f4295qkFVOXoBRSAaY);
                            }
                            childAt.setLayoutParams(layoutParams);
                            PropertySet propertySet = constraint.f4291ixm;
                            if (propertySet.f4395ixm == 0) {
                                childAt.setVisibility(propertySet.f4393EcrQTnpuWeUzy);
                            }
                            childAt.setAlpha(constraint.f4291ixm.f4394RSAaYb);
                            childAt.setRotation(constraint.f4294jtfZsNJMlC.f4399EcrQTnpuWeUzy);
                            childAt.setRotationX(constraint.f4294jtfZsNJMlC.f4405ixm);
                            childAt.setRotationY(constraint.f4294jtfZsNJMlC.f4401RSAaYb);
                            childAt.setScaleX(constraint.f4294jtfZsNJMlC.f4412oBRSAaY);
                            childAt.setScaleY(constraint.f4294jtfZsNJMlC.f4410jtfZsNJMlC);
                            Transform transform = constraint.f4294jtfZsNJMlC;
                            if (transform.f4403lCixm != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(constraint.f4294jtfZsNJMlC.f4403lCixm);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(transform.f4411qkFVOXoBRSAaY)) {
                                    childAt.setPivotX(constraint.f4294jtfZsNJMlC.f4411qkFVOXoBRSAaY);
                                }
                                if (!Float.isNaN(constraint.f4294jtfZsNJMlC.f4406puWeUzyhK)) {
                                    childAt.setPivotY(constraint.f4294jtfZsNJMlC.f4406puWeUzyhK);
                                }
                            }
                            childAt.setTranslationX(constraint.f4294jtfZsNJMlC.f4402fZsNJMl);
                            childAt.setTranslationY(constraint.f4294jtfZsNJMlC.f4408YbLdHgwGPDjtfZsN);
                            childAt.setTranslationZ(constraint.f4294jtfZsNJMlC.f4400DjtfZs);
                            Transform transform2 = constraint.f4294jtfZsNJMlC;
                            if (transform2.f4404qkFVOXoB) {
                                childAt.setElevation(transform2.f4409zyhKq);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            Constraint constraint2 = (Constraint) this.f4287jtfZsNJMlC.get(num);
            if (constraint2 != null) {
                if (constraint2.f4296oBRSAaY.f4334kFVOXoBRSAaY == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    Layout layout2 = constraint2.f4296oBRSAaY;
                    int[] iArr2 = layout2.f4367JMlC;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = layout2.f4316EcrQTnpuW;
                        if (str2 != null) {
                            layout2.f4367JMlC = m3367OXoBRSAaYbL(barrier2, str2);
                            barrier2.setReferencedIds(constraint2.f4296oBRSAaY.f4367JMlC);
                        }
                    }
                    barrier2.setType(constraint2.f4296oBRSAaY.f4323Cixm);
                    barrier2.setMargin(constraint2.f4296oBRSAaY.f4312RSAaYbLdHg);
                    ConstraintLayout.LayoutParams layoutParamsM3316oBRSAaY = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m3289sNJMlCixm();
                    constraint2.m3378oBRSAaY(layoutParamsM3316oBRSAaY);
                    constraintLayout.addView(barrier2, layoutParamsM3316oBRSAaY);
                }
                if (constraint2.f4296oBRSAaY.f4355zyhKqkFVOX) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams layoutParamsM3316oBRSAaY2 = constraintLayout.generateDefaultLayoutParams();
                    constraint2.m3378oBRSAaY(layoutParamsM3316oBRSAaY2);
                    constraintLayout.addView(guideline, layoutParamsM3316oBRSAaY2);
                }
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = constraintLayout.getChildAt(i2);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo2893fZsNJMl(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m3363zyhKq(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f4287jtfZsNJMlC.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f4288oBRSAaY && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                this.f4287jtfZsNJMlC.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id));
            if (constraint != null) {
                constraint.f4295qkFVOXoBRSAaY = ConstraintAttribute.m3277ixm(this.f4284RSAaYb, childAt);
                constraint.m3377qkFVOXoBRSAaY(id, layoutParams);
                constraint.f4291ixm.f4393EcrQTnpuWeUzy = childAt.getVisibility();
                constraint.f4291ixm.f4394RSAaYb = childAt.getAlpha();
                constraint.f4294jtfZsNJMlC.f4399EcrQTnpuWeUzy = childAt.getRotation();
                constraint.f4294jtfZsNJMlC.f4405ixm = childAt.getRotationX();
                constraint.f4294jtfZsNJMlC.f4401RSAaYb = childAt.getRotationY();
                constraint.f4294jtfZsNJMlC.f4412oBRSAaY = childAt.getScaleX();
                constraint.f4294jtfZsNJMlC.f4410jtfZsNJMlC = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    Transform transform = constraint.f4294jtfZsNJMlC;
                    transform.f4411qkFVOXoBRSAaY = pivotX;
                    transform.f4406puWeUzyhK = pivotY;
                }
                constraint.f4294jtfZsNJMlC.f4402fZsNJMl = childAt.getTranslationX();
                constraint.f4294jtfZsNJMlC.f4408YbLdHgwGPDjtfZsN = childAt.getTranslationY();
                constraint.f4294jtfZsNJMlC.f4400DjtfZs = childAt.getTranslationZ();
                Transform transform2 = constraint.f4294jtfZsNJMlC;
                if (transform2.f4404qkFVOXoB) {
                    transform2.f4409zyhKq = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    constraint.f4296oBRSAaY.f4326AaYbLdH = barrier.getAllowsGoneWidget();
                    constraint.f4296oBRSAaY.f4367JMlC = barrier.getReferencedIds();
                    constraint.f4296oBRSAaY.f4323Cixm = barrier.getType();
                    constraint.f4296oBRSAaY.f4312RSAaYbLdHg = barrier.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m3364AaYbLdHgwGPDjtfZ(int i) {
        return m3359ixm(i).f4291ixm.f4393EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int m3365xm(int i) {
        return m3359ixm(i).f4296oBRSAaY.f4369oBRSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m3366qkFVOXoBRSAaY(ConstraintLayout constraintLayout) {
        Constraint constraint;
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.m2922RSAaYb(childAt));
            } else {
                if (this.f4288oBRSAaY && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f4287jtfZsNJMlC.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.f4287jtfZsNJMlC.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.m3275fZsNJMl(childAt, constraint.f4295qkFVOXoBRSAaY);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int[] m3367OXoBRSAaYbL(View view, String str) {
        int iIntValue;
        Object objM3313qkFVOXoBRSAaY;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM3313qkFVOXoBRSAaY = ((ConstraintLayout) view.getParent()).m3313qkFVOXoBRSAaY(0, strTrim)) != null && (objM3313qkFVOXoBRSAaY instanceof Integer)) {
                iIntValue = ((Integer) objM3313qkFVOXoBRSAaY).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m3368zyhKqkFVOX(int i, int i2, int i3, float f) {
        Layout layout = m3359ixm(i).f4296oBRSAaY;
        layout.f4329VOXoBRSAa = i2;
        layout.f4331RSAaY = i3;
        layout.f4358LdHgwGPDjtfZsNJM = f;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m3369hKqkFVOX(int i) {
        return m3359ixm(i).f4291ixm.f4395ixm;
    }
}
