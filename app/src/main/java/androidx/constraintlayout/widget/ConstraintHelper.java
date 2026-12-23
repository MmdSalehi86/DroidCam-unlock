package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public View[] f4145lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Context f4146VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Helper f4147RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String f4148zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public HashMap f4149ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f4150EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f4151LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f4152jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int[] f4153hKqkFVOX;

    public ConstraintHelper(Context context) {
        super(context);
        this.f4153hKqkFVOX = new int[32];
        this.f4151LdHgwGPDjtfZsNJM = false;
        this.f4145lCixm = null;
        this.f4149ZsNJMlCixm = new HashMap();
        this.f4146VOXoBRSAa = context;
        mo2887RSAaYbLdHgwGP(null);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f4153hKqkFVOX, this.f4150EcrQTnpuWeUz);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f4152jtfZsNJMlC;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f4148zyhKqkFVO;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f4151LdHgwGPDjtfZsNJM) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setIds(String str) {
        this.f4152jtfZsNJMlC = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f4150EcrQTnpuWeUz = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m3298oBRSAaY(str.substring(i));
                return;
            } else {
                m3298oBRSAaY(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f4148zyhKqkFVO = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f4150EcrQTnpuWeUz = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m3297qkFVOXoBRSAaY(str.substring(i));
                return;
            } else {
                m3297qkFVOXoBRSAaY(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f4152jtfZsNJMlC = null;
        this.f4150EcrQTnpuWeUz = 0;
        for (int i : iArr) {
            m3295jtfZsNJMlC(i);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f4152jtfZsNJMlC == null) {
            m3295jtfZsNJMlC(i);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m3286DjtfZs(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f4146VOXoBRSAa.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo2893fZsNJMl(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo2890EcrQTnpuWeU(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        ConstraintSet.Layout layout = constraint.f4296oBRSAaY;
        int[] iArr = layout.f4367JMlC;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = layout.f4316EcrQTnpuW;
            if (str != null && str.length() > 0) {
                ConstraintSet.Layout layout2 = constraint.f4296oBRSAaY;
                layout2.f4367JMlC = m3293YbLdHgwGPDjtfZsN(this, layout2.f4316EcrQTnpuW);
            }
        }
        helperWidget.mo2764zyhKqkFVOX();
        if (constraint.f4296oBRSAaY.f4367JMlC == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = constraint.f4296oBRSAaY.f4367JMlC;
            if (i >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr2[i]);
            if (constraintWidget != null) {
                helperWidget.mo2762EcrQTnpuWeUzy(constraintWidget);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m3287lCixm(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
            View viewM3303lCixm = constraintLayout.m3303lCixm(this.f4153hKqkFVOX[i]);
            if (viewM3303lCixm != null) {
                viewM3303lCixm.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM3303lCixm.setTranslationZ(viewM3303lCixm.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m3288lCixm(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray sparseArray) {
        helper.mo2764zyhKqkFVOX();
        for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
            helper.mo2762EcrQTnpuWeUzy((ConstraintWidget) sparseArray.get(this.f4153hKqkFVOX[i]));
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m3289sNJMlCixm() {
        if (this.f4147RSAaY == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f4218HgwGPDjtf = (ConstraintWidget) this.f4147RSAaY;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m3290DjtfZsNJMl(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo2887RSAaYbLdHgwGP(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f4152jtfZsNJMlC = string;
                    setIds(string);
                } else if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f4148zyhKqkFVO = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m3291qkFVOXoB(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM3286DjtfZs = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM3313qkFVOXoBRSAaY = constraintLayout.m3313qkFVOXoBRSAaY(0, str);
            if (objM3313qkFVOXoBRSAaY instanceof Integer) {
                iM3286DjtfZs = ((Integer) objM3313qkFVOXoBRSAaY).intValue();
            }
        }
        if (iM3286DjtfZs == 0 && constraintLayout != null) {
            iM3286DjtfZs = m3286DjtfZs(constraintLayout, str);
        }
        if (iM3286DjtfZs == 0) {
            try {
                iM3286DjtfZs = R.id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM3286DjtfZs == 0 ? this.f4146VOXoBRSAa.getResources().getIdentifier(str, "id", this.f4146VOXoBRSAa.getPackageName()) : iM3286DjtfZs;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo2894ixm(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m3292puWeUzyhK() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m3287lCixm((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int[] m3293YbLdHgwGPDjtfZsN(View view, String str) {
        String[] strArrSplit = str.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        for (String str2 : strArrSplit) {
            int iM3291qkFVOXoB = m3291qkFVOXoB(str2.trim());
            if (iM3291qkFVOXoB != 0) {
                iArr[i] = iM3291qkFVOXoB;
                i++;
            }
        }
        return i != strArrSplit.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public View[] m3294zyhKq(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f4145lCixm;
        if (viewArr == null || viewArr.length != this.f4150EcrQTnpuWeUz) {
            this.f4145lCixm = new View[this.f4150EcrQTnpuWeUz];
        }
        for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
            this.f4145lCixm[i] = constraintLayout.m3303lCixm(this.f4153hKqkFVOX[i]);
        }
        return this.f4145lCixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m3295jtfZsNJMlC(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.f4150EcrQTnpuWeUz + 1;
        int[] iArr = this.f4153hKqkFVOX;
        if (i2 > iArr.length) {
            this.f4153hKqkFVOX = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f4153hKqkFVOX;
        int i3 = this.f4150EcrQTnpuWeUz;
        iArr2[i3] = i;
        this.f4150EcrQTnpuWeUz = i3 + 1;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m3296xm(ConstraintLayout constraintLayout) {
        String str;
        int iM3286DjtfZs;
        if (isInEditMode()) {
            setIds(this.f4152jtfZsNJMlC);
        }
        Helper helper = this.f4147RSAaY;
        if (helper == null) {
            return;
        }
        helper.mo2764zyhKqkFVOX();
        for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
            int i2 = this.f4153hKqkFVOX[i];
            View viewM3303lCixm = constraintLayout.m3303lCixm(i2);
            if (viewM3303lCixm == null && (iM3286DjtfZs = m3286DjtfZs(constraintLayout, (str = (String) this.f4149ZsNJMlCixm.get(Integer.valueOf(i2))))) != 0) {
                this.f4153hKqkFVOX[i] = iM3286DjtfZs;
                this.f4149ZsNJMlCixm.put(Integer.valueOf(iM3286DjtfZs), str);
                viewM3303lCixm = constraintLayout.m3303lCixm(iM3286DjtfZs);
            }
            if (viewM3303lCixm != null) {
                this.f4147RSAaY.mo2762EcrQTnpuWeUzy(constraintLayout.m3302EcrQTnpuWeU(viewM3303lCixm));
            }
        }
        this.f4147RSAaY.mo2763ixm(constraintLayout.f4160VOXoBRSAa);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m3297qkFVOXoBRSAaY(String str) {
        if (str == null || str.length() == 0 || this.f4146VOXoBRSAa == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).f4189)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m3295jtfZsNJMlC(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo2897OXoBRSAaYbL(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo2892zyhKqkFVOX(ConstraintWidget constraintWidget, boolean z) {
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m3298oBRSAaY(String str) {
        if (str == null || str.length() == 0 || this.f4146VOXoBRSAa == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM3291qkFVOXoB = m3291qkFVOXoB(strTrim);
        if (iM3291qkFVOXoB != 0) {
            this.f4149ZsNJMlCixm.put(Integer.valueOf(iM3291qkFVOXoB), strTrim);
            m3295jtfZsNJMlC(iM3291qkFVOXoB);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4153hKqkFVOX = new int[32];
        this.f4151LdHgwGPDjtfZsNJM = false;
        this.f4145lCixm = null;
        this.f4149ZsNJMlCixm = new HashMap();
        this.f4146VOXoBRSAa = context;
        mo2887RSAaYbLdHgwGP(attributeSet);
    }
}
