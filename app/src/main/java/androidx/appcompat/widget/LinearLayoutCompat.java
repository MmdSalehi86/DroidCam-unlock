package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.media3.database.KFkI.NSeizlmZ;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.zyhKqkFV;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f1385lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int[] f1386EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f1387VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f1388RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f1389XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f1390zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f1391eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int[] f1392ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f1393OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Drawable f1394Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f1395EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f1396YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f1397LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f1398jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f1399hKqkFVOX;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1400EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1401RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f1402fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f1403lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1404ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f1405puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1406zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1407jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1408qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1409oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(LinearLayoutCompat linearLayoutCompat, PropertyReader propertyReader) {
            if (!this.f1406zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readBoolean(this.f1400EcrQTnpuWeUzy, linearLayoutCompat.m1300DjtfZsNJMl());
            propertyReader.readInt(this.f1404ixm, linearLayoutCompat.getBaselineAlignedChildIndex());
            propertyReader.readGravity(this.f1401RSAaYb, linearLayoutCompat.getGravity());
            propertyReader.readIntEnum(this.f1409oBRSAaY, linearLayoutCompat.getOrientation());
            propertyReader.readFloat(this.f1407jtfZsNJMlC, linearLayoutCompat.getWeightSum());
            propertyReader.readObject(this.f1408qkFVOXoBRSAaY, linearLayoutCompat.getDividerDrawable());
            propertyReader.readInt(this.f1405puWeUzyhK, linearLayoutCompat.getDividerPadding());
            propertyReader.readBoolean(this.f1403lCixm, linearLayoutCompat.m1302ixm());
            propertyReader.readIntFlag(this.f1402fZsNJMl, linearLayoutCompat.getShowDividers());
        }

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1400EcrQTnpuWeUzy = propertyMapper.mapBoolean("baselineAligned", R.attr.baselineAligned);
            this.f1404ixm = propertyMapper.mapInt(NSeizlmZ.EpRyQv, R.attr.baselineAlignedChildIndex);
            this.f1401RSAaYb = propertyMapper.mapGravity("gravity", R.attr.gravity);
            this.f1409oBRSAaY = propertyMapper.mapIntEnum("orientation", R.attr.orientation, new IntFunction<String>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.1
                @Override // java.util.function.IntFunction
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public String apply(int i) {
                    if (i != 0) {
                        return i != 1 ? String.valueOf(i) : "vertical";
                    }
                    return "horizontal";
                }
            });
            this.f1407jtfZsNJMlC = propertyMapper.mapFloat("weightSum", R.attr.weightSum);
            this.f1408qkFVOXoBRSAaY = propertyMapper.mapObject("divider", androidx.appcompat.R.attr.divider);
            this.f1405puWeUzyhK = propertyMapper.mapInt("dividerPadding", androidx.appcompat.R.attr.dividerPadding);
            this.f1403lCixm = propertyMapper.mapBoolean("measureWithLargestChild", androidx.appcompat.R.attr.measureWithLargestChild);
            this.f1402fZsNJMl = propertyMapper.mapIntFlag("showDividers", androidx.appcompat.R.attr.showDividers, new IntFunction<Set<String>>() { // from class: androidx.appcompat.widget.LinearLayoutCompat.InspectionCompanion.2
                @Override // java.util.function.IntFunction
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public Set apply(int i) {
                    HashSet hashSet = new HashSet();
                    if (i == 0) {
                        hashSet.add("none");
                    }
                    if (i == 1) {
                        hashSet.add("beginning");
                    }
                    if (i == 2) {
                        hashSet.add("middle");
                    }
                    if (i == 4) {
                        hashSet.add("end");
                    }
                    return hashSet;
                }
            });
            this.f1406zyhKqkFVOX = true;
        }
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OrientationMode {
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    private void m1294fZsNJMl(int i, int i2) {
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(i4);
            if (viewM1311zyhKqkFVOX.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i5 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = viewM1311zyhKqkFVOX.getMeasuredHeight();
                    i3 = i2;
                    measureChildWithMargins(viewM1311zyhKqkFVOX, iMakeMeasureSpec, 0, i3, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i5;
                } else {
                    i3 = i2;
                }
            } else {
                i3 = i2;
            }
            i4++;
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    private void m1295VOXoBRSAa(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f1395EcrQTnpuWeUz < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f1395EcrQTnpuWeUz;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1395EcrQTnpuWeUz == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f1387VOXoBRSAa;
        if (this.f1388RSAaY == 1 && (i = this.f1397LdHgwGPDjtfZsNJM & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1398jtfZsNJMlC) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1398jtfZsNJMlC;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1395EcrQTnpuWeUz;
    }

    public Drawable getDividerDrawable() {
        return this.f1394Cixm;
    }

    public int getDividerPadding() {
        return this.f1396YbLdHgw;
    }

    public int getDividerWidth() {
        return this.f1389XoBRSAaYbLdHgw;
    }

    public int getGravity() {
        return this.f1397LdHgwGPDjtfZsNJM;
    }

    public int getOrientation() {
        return this.f1388RSAaY;
    }

    public int getShowDividers() {
        return this.f1393OXoBRSAa;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1390zyhKqkFVO;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f1394Cixm == null) {
            return;
        }
        if (this.f1388RSAaY == 1) {
            m1307jtfZsNJMlC(canvas);
        } else {
            m1312oBRSAaY(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1388RSAaY == 1) {
            m1308xm(i, i2, i3, i4);
        } else {
            m1298lCixm(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1388RSAaY == 1) {
            m1303EcrQTnpuWeUz(i, i2);
        } else {
            m1306AaYbLdHgwGPDjtfZ(i, i2);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f1399hKqkFVOX = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f1395EcrQTnpuWeUz = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1394Cixm) {
            return;
        }
        this.f1394Cixm = drawable;
        if (drawable != null) {
            this.f1389XoBRSAaYbLdHgw = drawable.getIntrinsicWidth();
            this.f1391eUzyhK = drawable.getIntrinsicHeight();
        } else {
            this.f1389XoBRSAaYbLdHgw = 0;
            this.f1391eUzyhK = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f1396YbLdHgw = i;
    }

    public void setGravity(int i) {
        if (this.f1397LdHgwGPDjtfZsNJM != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1397LdHgwGPDjtfZsNJM = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f1397LdHgwGPDjtfZsNJM;
        if ((8388615 & i3) != i2) {
            this.f1397LdHgwGPDjtfZsNJM = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f1385lCixm = z;
    }

    public void setOrientation(int i) {
        if (this.f1388RSAaY != i) {
            this.f1388RSAaY = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f1393OXoBRSAa) {
            requestLayout();
        }
        this.f1393OXoBRSAa = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f1397LdHgwGPDjtfZsNJM;
        if ((i3 & 112) != i2) {
            this.f1397LdHgwGPDjtfZsNJM = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f1390zyhKqkFVO = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m1296EcrQTnpuWeU(View view) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m1297lCixm(int i, int i2) {
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(i4);
            if (viewM1311zyhKqkFVOX.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i5 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = viewM1311zyhKqkFVOX.getMeasuredWidth();
                    i3 = i2;
                    measureChildWithMargins(viewM1311zyhKqkFVOX, i3, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i5;
                } else {
                    i3 = i2;
                }
            } else {
                i3 = i2;
            }
            i4++;
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m1298lCixm(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        char c;
        char c2;
        int i7;
        int iM1305zyhKq;
        int i8;
        int baseline;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        int i12;
        boolean zM1630EcrQTnpuWeUzy = ViewUtils.m1630EcrQTnpuWeUzy(this);
        int paddingTop = getPaddingTop();
        int i13 = i4 - i2;
        int paddingBottom = i13 - getPaddingBottom();
        int paddingBottom2 = (i13 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.f1397LdHgwGPDjtfZsNJM;
        int i15 = i14 & 112;
        boolean z = this.f1399hKqkFVOX;
        int[] iArr = this.f1392ZsNJMlCixm;
        int[] iArr2 = this.f1386EcrQTnpuWeU;
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(8388615 & i14, getLayoutDirection());
        char c3 = 2;
        char c4 = 1;
        if (iM4834EcrQTnpuWeUzy != 1) {
            paddingLeft = iM4834EcrQTnpuWeUzy != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f1398jtfZsNJMlC;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.f1398jtfZsNJMlC) / 2);
        }
        if (zM1630EcrQTnpuWeUzy) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i16 = 0;
        while (i16 < virtualChildCount) {
            int i17 = i5 + (i6 * i16);
            int i18 = i16;
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(i17);
            if (viewM1311zyhKqkFVOX == null) {
                paddingLeft += m1313hKqkFVOX(i17);
                iM1305zyhKq = i18;
                i7 = paddingTop;
                c = c3;
                c2 = c4;
            } else {
                c = c3;
                c2 = c4;
                if (viewM1311zyhKqkFVOX.getVisibility() != 8) {
                    int measuredWidth = viewM1311zyhKqkFVOX.getMeasuredWidth();
                    int measuredHeight2 = viewM1311zyhKqkFVOX.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                    int i19 = paddingLeft;
                    if (z) {
                        i8 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) layoutParams).height != -1 ? viewM1311zyhKqkFVOX.getBaseline() : -1;
                        i9 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                        if (i9 < 0) {
                            i9 = i15;
                        }
                        i10 = i9 & 112;
                        i7 = paddingTop;
                        if (i10 != 16) {
                            if (i10 != 48) {
                                i11 = i7 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                                if (baseline != -1) {
                                    i11 += iArr[c2] - baseline;
                                }
                            } else if (i10 != 80) {
                                i11 = i7;
                            } else {
                                i11 = (paddingBottom - i8) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c] - (viewM1311zyhKqkFVOX.getMeasuredHeight() - baseline);
                                }
                            }
                            if (m1310OXoBRSAaYbL(i17)) {
                                i12 = i19 + this.f1389XoBRSAaYbLdHgw;
                            } else {
                                i12 = i19;
                            }
                            int i20 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + i12;
                            m1295VOXoBRSAa(viewM1311zyhKqkFVOX, m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX) + i20, i11, measuredWidth, i8);
                            int iM1296EcrQTnpuWeU = i20 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                            iM1305zyhKq = m1305zyhKq(viewM1311zyhKqkFVOX, i17) + i18;
                            paddingLeft = iM1296EcrQTnpuWeU;
                        } else {
                            i11 = i7 + ((paddingBottom2 - i8) / 2) + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        }
                        i11 -= measuredHeight;
                        if (m1310OXoBRSAaYbL(i17)) {
                            i12 = i19 + this.f1389XoBRSAaYbLdHgw;
                        } else {
                            i12 = i19;
                        }
                        int i21 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + i12;
                        m1295VOXoBRSAa(viewM1311zyhKqkFVOX, m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX) + i21, i11, measuredWidth, i8);
                        int iM1296EcrQTnpuWeU2 = i21 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                        iM1305zyhKq = m1305zyhKq(viewM1311zyhKqkFVOX, i17) + i18;
                        paddingLeft = iM1296EcrQTnpuWeU2;
                    } else {
                        i8 = measuredHeight2;
                    }
                    i9 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i9 < 0) {
                        i9 = i15;
                    }
                    i10 = i9 & 112;
                    i7 = paddingTop;
                    if (i10 != 16) {
                        if (i10 != 48) {
                            i11 = i7 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            if (baseline != -1) {
                                i11 += iArr[c2] - baseline;
                            }
                        } else if (i10 != 80) {
                            i11 = i7;
                        } else {
                            i11 = (paddingBottom - i8) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c] - (viewM1311zyhKqkFVOX.getMeasuredHeight() - baseline);
                            }
                        }
                        if (m1310OXoBRSAaYbL(i17)) {
                            i12 = i19 + this.f1389XoBRSAaYbLdHgw;
                        } else {
                            i12 = i19;
                        }
                        int i22 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + i12;
                        m1295VOXoBRSAa(viewM1311zyhKqkFVOX, m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX) + i22, i11, measuredWidth, i8);
                        int iM1296EcrQTnpuWeU3 = i22 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                        iM1305zyhKq = m1305zyhKq(viewM1311zyhKqkFVOX, i17) + i18;
                        paddingLeft = iM1296EcrQTnpuWeU3;
                    } else {
                        i11 = i7 + ((paddingBottom2 - i8) / 2) + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    i11 -= measuredHeight;
                    if (m1310OXoBRSAaYbL(i17)) {
                        i12 = i19 + this.f1389XoBRSAaYbLdHgw;
                    } else {
                        i12 = i19;
                    }
                    int i23 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + i12;
                    m1295VOXoBRSAa(viewM1311zyhKqkFVOX, m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX) + i23, i11, measuredWidth, i8);
                    int iM1296EcrQTnpuWeU4 = i23 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                    iM1305zyhKq = m1305zyhKq(viewM1311zyhKqkFVOX, i17) + i18;
                    paddingLeft = iM1296EcrQTnpuWeU4;
                } else {
                    i7 = paddingTop;
                    iM1305zyhKq = i18;
                }
            }
            i16 = iM1305zyhKq + 1;
            c3 = c;
            c4 = c2;
            paddingTop = i7;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m1299sNJMlCixm(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m1300DjtfZsNJMl() {
        return this.f1399hKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int m1301RSAaYbLdHgwGP(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m1302ixm() {
        return this.f1385lCixm;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m1303EcrQTnpuWeUz(int i, int i2) {
        int i3;
        int iMax;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View view;
        boolean z;
        int iMax2;
        boolean z2;
        int iMax3;
        int i13;
        this.f1398jtfZsNJMlC = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i14 = this.f1395EcrQTnpuWeUz;
        boolean z3 = this.f1385lCixm;
        int iM1305zyhKq = 0;
        int i15 = 0;
        int iMax4 = 0;
        int i16 = 0;
        int i17 = 0;
        int iMax5 = 0;
        boolean z4 = false;
        boolean z5 = false;
        float f = 0.0f;
        boolean z6 = true;
        while (true) {
            int i18 = 8;
            if (iM1305zyhKq >= virtualChildCount) {
                float f2 = f;
                int i19 = i15;
                int i20 = virtualChildCount;
                int i21 = mode2;
                boolean z7 = z3;
                int i22 = iMax4;
                int iMax6 = i16;
                int iCombineMeasuredStates = i17;
                if (this.f1398jtfZsNJMlC > 0) {
                    i3 = i20;
                    if (m1310OXoBRSAaYbL(i3)) {
                        this.f1398jtfZsNJMlC += this.f1391eUzyhK;
                    }
                } else {
                    i3 = i20;
                }
                int i23 = i21;
                if (z7 && (i23 == Integer.MIN_VALUE || i23 == 0)) {
                    this.f1398jtfZsNJMlC = 0;
                    int iM1305zyhKq2 = 0;
                    while (iM1305zyhKq2 < i3) {
                        View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(iM1305zyhKq2);
                        if (viewM1311zyhKqkFVOX == null) {
                            this.f1398jtfZsNJMlC += m1313hKqkFVOX(iM1305zyhKq2);
                        } else if (viewM1311zyhKqkFVOX.getVisibility() == i18) {
                            iM1305zyhKq2 += m1305zyhKq(viewM1311zyhKqkFVOX, iM1305zyhKq2);
                        } else {
                            LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                            int i24 = this.f1398jtfZsNJMlC;
                            this.f1398jtfZsNJMlC = Math.max(i24, i24 + i22 + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX));
                        }
                        iM1305zyhKq2++;
                        i18 = 8;
                    }
                }
                int paddingTop = this.f1398jtfZsNJMlC + getPaddingTop() + getPaddingBottom();
                this.f1398jtfZsNJMlC = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i25 = (16777215 & iResolveSizeAndState) - this.f1398jtfZsNJMlC;
                if (z4 || (i25 != 0 && f2 > 0.0f)) {
                    float f3 = this.f1390zyhKqkFVO;
                    if (f3 <= 0.0f) {
                        f3 = f2;
                    }
                    this.f1398jtfZsNJMlC = 0;
                    float f4 = f3;
                    int i26 = i25;
                    int i27 = 0;
                    while (i27 < i3) {
                        View viewM1311zyhKqkFVOX2 = m1311zyhKqkFVOX(i27);
                        if (viewM1311zyhKqkFVOX2.getVisibility() == 8) {
                            i23 = i23;
                            i27 = i27;
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) viewM1311zyhKqkFVOX2.getLayoutParams();
                            float f5 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                            if (f5 > 0.0f) {
                                int i28 = (int) ((i26 * f5) / f4);
                                f4 -= f5;
                                i26 -= i28;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin, ((LinearLayout.LayoutParams) layoutParams2).width);
                                if (((LinearLayout.LayoutParams) layoutParams2).height == 0) {
                                    i5 = 1073741824;
                                    if (i23 == 1073741824) {
                                        viewM1311zyhKqkFVOX2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i28 > 0 ? i28 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM1311zyhKqkFVOX2.getMeasuredState() & (-256));
                                } else {
                                    i5 = 1073741824;
                                }
                                int measuredHeight = viewM1311zyhKqkFVOX2.getMeasuredHeight() + i28;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewM1311zyhKqkFVOX2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i5));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM1311zyhKqkFVOX2.getMeasuredState() & (-256));
                            } else {
                                i23 = i23;
                            }
                            int i29 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                            int measuredWidth = viewM1311zyhKqkFVOX2.getMeasuredWidth() + i29;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i4 = -1;
                                if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                                    measuredWidth = i29;
                                }
                            } else {
                                i4 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z8 = z6 && ((LinearLayout.LayoutParams) layoutParams2).width == i4;
                            int i30 = this.f1398jtfZsNJMlC;
                            this.f1398jtfZsNJMlC = Math.max(i30, i30 + viewM1311zyhKqkFVOX2.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX2));
                            iMax5 = iMax7;
                            z6 = z8;
                        }
                        i27++;
                        i23 = i23;
                    }
                    this.f1398jtfZsNJMlC += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i19);
                    if (z7 && i23 != 1073741824) {
                        for (int i31 = 0; i31 < i3; i31++) {
                            View viewM1311zyhKqkFVOX3 = m1311zyhKqkFVOX(i31);
                            if (viewM1311zyhKqkFVOX3 != null && viewM1311zyhKqkFVOX3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewM1311zyhKqkFVOX3.getLayoutParams())).weight > 0.0f) {
                                viewM1311zyhKqkFVOX3.measure(View.MeasureSpec.makeMeasureSpec(viewM1311zyhKqkFVOX3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i22, 1073741824));
                            }
                        }
                    }
                }
                if (!z6 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z5) {
                    m1294fZsNJMl(i3, i2);
                    return;
                }
                return;
            }
            float f6 = f;
            View viewM1311zyhKqkFVOX4 = m1311zyhKqkFVOX(iM1305zyhKq);
            if (viewM1311zyhKqkFVOX4 == null) {
                this.f1398jtfZsNJMlC += m1313hKqkFVOX(iM1305zyhKq);
            } else {
                if (viewM1311zyhKqkFVOX4.getVisibility() == 8) {
                    iM1305zyhKq += m1305zyhKq(viewM1311zyhKqkFVOX4, iM1305zyhKq);
                } else {
                    if (m1310OXoBRSAaYbL(iM1305zyhKq)) {
                        this.f1398jtfZsNJMlC += this.f1391eUzyhK;
                    }
                    LayoutParams layoutParams3 = (LayoutParams) viewM1311zyhKqkFVOX4.getLayoutParams();
                    float f7 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    float f8 = f6 + f7;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == 0 && f7 > 0.0f) {
                        int i32 = this.f1398jtfZsNJMlC;
                        this.f1398jtfZsNJMlC = Math.max(i32, ((LinearLayout.LayoutParams) layoutParams3).topMargin + i32 + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                        iMax2 = i15;
                        i9 = virtualChildCount;
                        i10 = mode2;
                        z4 = true;
                        view = viewM1311zyhKqkFVOX4;
                        i12 = i16;
                        i11 = i17;
                        z = z3;
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams3).height != 0 || f7 <= 0.0f) {
                            i6 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                        } else {
                            ((LinearLayout.LayoutParams) layoutParams3).height = -2;
                            i6 = 0;
                        }
                        if (f8 == 0.0f) {
                            int i33 = i17;
                            i8 = this.f1398jtfZsNJMlC;
                            i7 = i33;
                        } else {
                            i7 = i17;
                            i8 = 0;
                        }
                        int i34 = iMax4;
                        i9 = virtualChildCount;
                        i10 = mode2;
                        i11 = i7;
                        i12 = i16;
                        view = viewM1311zyhKqkFVOX4;
                        z = z3;
                        iMax2 = i15;
                        m1299sNJMlCixm(view, iM1305zyhKq, i, 0, i2, i8);
                        if (i6 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) layoutParams3).height = i6;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i35 = this.f1398jtfZsNJMlC;
                        this.f1398jtfZsNJMlC = Math.max(i35, i35 + measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin + m1296EcrQTnpuWeU(view));
                        iMax4 = z ? Math.max(measuredHeight2, i34) : i34;
                    }
                    if (i14 >= 0 && i14 == iM1305zyhKq + 1) {
                        this.f1387VOXoBRSAa = this.f1398jtfZsNJMlC;
                    }
                    if (iM1305zyhKq < i14 && ((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) layoutParams3).width != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z5 = true;
                    }
                    int i36 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i36;
                    iMax3 = Math.max(i12, measuredWidth2);
                    int i37 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i11, view.getMeasuredState());
                    if (z6) {
                        i13 = iCombineMeasuredStates2;
                        z6 = ((LinearLayout.LayoutParams) layoutParams3).width == -1;
                        if (((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                            if (!z2) {
                                i36 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i36);
                        } else {
                            if (!z2) {
                                i36 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i36);
                        }
                        iM1305zyhKq += m1305zyhKq(view, iM1305zyhKq);
                        f = f8;
                        iMax4 = i37;
                        i17 = i13;
                    } else {
                        i13 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                        if (!z2) {
                            i36 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i36);
                    } else {
                        if (!z2) {
                            i36 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i36);
                    }
                    iM1305zyhKq += m1305zyhKq(view, iM1305zyhKq);
                    f = f8;
                    iMax4 = i37;
                    i17 = i13;
                }
                iM1305zyhKq++;
                i16 = iMax3;
                i15 = iMax2;
                z3 = z;
                mode2 = i10;
                virtualChildCount = i9;
            }
            iMax2 = i15;
            i9 = virtualChildCount;
            i10 = mode2;
            z = z3;
            f = f6;
            iMax3 = i16;
            iM1305zyhKq++;
            i16 = iMax3;
            i15 = iMax2;
            z3 = z;
            mode2 = i10;
            virtualChildCount = i9;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1304puWeUzyhK(Canvas canvas, int i) {
        this.f1394Cixm.setBounds(i, getPaddingTop() + this.f1396YbLdHgw, this.f1389XoBRSAaYbLdHgw + i, (getHeight() - getPaddingBottom()) - this.f1396YbLdHgw);
        this.f1394Cixm.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.f1388RSAaY;
        if (i == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m1305zyhKq(View view, int i) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0461  */
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m1306AaYbLdHgwGPDjtfZ(int i, int i2) {
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int iMax;
        int i9;
        int baseline;
        int i10;
        int i11;
        byte b;
        int i12;
        int i13;
        int i14;
        boolean z;
        View view;
        boolean z2;
        int baseline2;
        this.f1398jtfZsNJMlC = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.f1392ZsNJMlCixm == null || this.f1386EcrQTnpuWeU == null) {
            this.f1392ZsNJMlCixm = new int[4];
            this.f1386EcrQTnpuWeU = new int[4];
        }
        int[] iArr = this.f1392ZsNJMlCixm;
        int[] iArr2 = this.f1386EcrQTnpuWeU;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z3 = this.f1399hKqkFVOX;
        boolean z4 = this.f1385lCixm;
        int i15 = 1073741824;
        boolean z5 = mode == 1073741824;
        boolean z6 = z4;
        int iM1305zyhKq = 0;
        int i16 = 0;
        int iMax2 = 0;
        boolean z7 = false;
        int iCombineMeasuredStates = 0;
        boolean z8 = false;
        boolean z9 = true;
        float f2 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i3 = i16;
            if (iM1305zyhKq >= virtualChildCount) {
                break;
            }
            boolean z10 = z3;
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(iM1305zyhKq);
            if (viewM1311zyhKqkFVOX == null) {
                this.f1398jtfZsNJMlC += m1313hKqkFVOX(iM1305zyhKq);
            } else {
                if (viewM1311zyhKqkFVOX.getVisibility() == 8) {
                    iM1305zyhKq += m1305zyhKq(viewM1311zyhKqkFVOX, iM1305zyhKq);
                } else {
                    if (m1310OXoBRSAaYbL(iM1305zyhKq)) {
                        this.f1398jtfZsNJMlC += this.f1389XoBRSAaYbLdHgw;
                    }
                    LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                    float f3 = ((LinearLayout.LayoutParams) layoutParams).weight;
                    float f4 = f2 + f3;
                    if (mode == i15 && ((LinearLayout.LayoutParams) layoutParams).width == 0 && f3 > 0.0f) {
                        if (z5) {
                            this.f1398jtfZsNJMlC += ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        } else {
                            int i17 = this.f1398jtfZsNJMlC;
                            this.f1398jtfZsNJMlC = Math.max(i17, ((LinearLayout.LayoutParams) layoutParams).leftMargin + i17 + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                        }
                        if (z10) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewM1311zyhKqkFVOX.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z7 = true;
                        }
                        i13 = i3;
                        i14 = 1073741824;
                        z = z6;
                        view = viewM1311zyhKqkFVOX;
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams).width != 0 || f3 <= 0.0f) {
                            b = -2;
                            i12 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                        } else {
                            b = -2;
                            ((LinearLayout.LayoutParams) layoutParams).width = -2;
                            i12 = 0;
                        }
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr = iArr;
                        i13 = i3;
                        i14 = 1073741824;
                        z = z6;
                        iArr2 = iArr2;
                        int i18 = i12;
                        m1299sNJMlCixm(viewM1311zyhKqkFVOX, iM1305zyhKq, i, f4 == 0.0f ? this.f1398jtfZsNJMlC : 0, i2, 0);
                        view = viewM1311zyhKqkFVOX;
                        if (i18 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) layoutParams).width = i18;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z5) {
                            this.f1398jtfZsNJMlC += ((LinearLayout.LayoutParams) layoutParams).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + m1296EcrQTnpuWeU(view);
                        } else {
                            int i19 = this.f1398jtfZsNJMlC;
                            this.f1398jtfZsNJMlC = Math.max(i19, i19 + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin + m1296EcrQTnpuWeU(view));
                        }
                        if (z) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i14 || ((LinearLayout.LayoutParams) layoutParams).height != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z8 = true;
                    }
                    int i20 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i20;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z10 && (baseline2 = view.getBaseline()) != -1) {
                        int i21 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                        if (i21 < 0) {
                            i21 = this.f1397LdHgwGPDjtfZsNJM;
                        }
                        int i22 = (((i21 & 112) >> 4) & (-2)) >> 1;
                        iArr[i22] = Math.max(iArr[i22], baseline2);
                        iArr2[i22] = Math.max(iArr2[i22], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i13, measuredHeight);
                    z9 = z9 && ((LinearLayout.LayoutParams) layoutParams).height == -1;
                    if (((LinearLayout.LayoutParams) layoutParams).weight > 0.0f) {
                        if (!z2) {
                            i20 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i20);
                    } else {
                        if (z2 == 0) {
                            i20 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i20);
                    }
                    iM1305zyhKq += m1305zyhKq(view, iM1305zyhKq);
                    i16 = iMax5;
                    f2 = f4;
                }
                iM1305zyhKq++;
                z6 = z;
                iArr2 = iArr2;
                z3 = z10;
                mode = mode;
                iArr = iArr;
                virtualChildCount = virtualChildCount;
                i15 = 1073741824;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr = iArr;
            iArr2 = iArr2;
            i16 = i3;
            z = z6;
            iM1305zyhKq++;
            z6 = z;
            iArr2 = iArr2;
            z3 = z10;
            mode = mode;
            iArr = iArr;
            virtualChildCount = virtualChildCount;
            i15 = 1073741824;
        }
        boolean z11 = z3;
        int i23 = virtualChildCount;
        int i24 = mode;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i25 = iCombineMeasuredStates;
        boolean z12 = z6;
        if (this.f1398jtfZsNJMlC > 0) {
            i4 = i23;
            if (m1310OXoBRSAaYbL(i4)) {
                this.f1398jtfZsNJMlC += this.f1389XoBRSAaYbLdHgw;
            }
        } else {
            i4 = i23;
        }
        int i26 = iArr3[1];
        int iMax6 = (i26 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? i3 : Math.max(i3, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i26, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
        if (z12) {
            i5 = i24;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                this.f1398jtfZsNJMlC = 0;
                int iM1305zyhKq2 = 0;
                while (iM1305zyhKq2 < i4) {
                    View viewM1311zyhKqkFVOX2 = m1311zyhKqkFVOX(iM1305zyhKq2);
                    if (viewM1311zyhKqkFVOX2 == null) {
                        this.f1398jtfZsNJMlC += m1313hKqkFVOX(iM1305zyhKq2);
                    } else {
                        if (viewM1311zyhKqkFVOX2.getVisibility() == 8) {
                            iM1305zyhKq2 += m1305zyhKq(viewM1311zyhKqkFVOX2, iM1305zyhKq2);
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) viewM1311zyhKqkFVOX2.getLayoutParams();
                            if (z5) {
                                this.f1398jtfZsNJMlC += ((LinearLayout.LayoutParams) layoutParams2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX2);
                            } else {
                                f2 = f2;
                                int i27 = this.f1398jtfZsNJMlC;
                                this.f1398jtfZsNJMlC = Math.max(i27, i27 + iMax2 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX2));
                            }
                        }
                        iM1305zyhKq2++;
                        f2 = f2;
                        iMax6 = iMax6;
                    }
                    iM1305zyhKq2++;
                    f2 = f2;
                    iMax6 = iMax6;
                }
            }
            f = f2;
        } else {
            f = f2;
            i5 = i24;
        }
        int iMax7 = iMax6;
        int paddingLeft = this.f1398jtfZsNJMlC + getPaddingLeft() + getPaddingRight();
        this.f1398jtfZsNJMlC = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i28 = (16777215 & iResolveSizeAndState) - this.f1398jtfZsNJMlC;
        if (z7 || (i28 != 0 && f > 0.0f)) {
            float f5 = this.f1390zyhKqkFVO;
            if (f5 > 0.0f) {
                f = f5;
            }
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            this.f1398jtfZsNJMlC = 0;
            int iCombineMeasuredStates2 = i25;
            int iMax8 = -1;
            int i29 = 0;
            while (i29 < i4) {
                View viewM1311zyhKqkFVOX3 = m1311zyhKqkFVOX(i29);
                if (viewM1311zyhKqkFVOX3 == null || viewM1311zyhKqkFVOX3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) viewM1311zyhKqkFVOX3.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    if (f6 > 0.0f) {
                        int i30 = (int) ((i28 * f6) / f);
                        f -= f6;
                        i28 -= i30;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin, ((LinearLayout.LayoutParams) layoutParams3).height);
                        if (((LinearLayout.LayoutParams) layoutParams3).width == 0) {
                            i11 = 1073741824;
                            if (i5 == 1073741824) {
                                if (i30 <= 0) {
                                    i30 = 0;
                                }
                                viewM1311zyhKqkFVOX3.measure(View.MeasureSpec.makeMeasureSpec(i30, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM1311zyhKqkFVOX3.getMeasuredState() & (-16777216));
                        } else {
                            i11 = 1073741824;
                        }
                        int measuredWidth2 = viewM1311zyhKqkFVOX3.getMeasuredWidth() + i30;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewM1311zyhKqkFVOX3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i11), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM1311zyhKqkFVOX3.getMeasuredState() & (-16777216));
                    }
                    if (z5) {
                        this.f1398jtfZsNJMlC += viewM1311zyhKqkFVOX3.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX3);
                    } else {
                        int i31 = this.f1398jtfZsNJMlC;
                        this.f1398jtfZsNJMlC = Math.max(i31, viewM1311zyhKqkFVOX3.getMeasuredWidth() + i31 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX3));
                    }
                    boolean z13 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                    int i32 = ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin;
                    int measuredHeight2 = viewM1311zyhKqkFVOX3.getMeasuredHeight() + i32;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z13) {
                        i32 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax3, i32);
                    if (z9) {
                        i9 = -1;
                        boolean z14 = ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                        if (z11 && (baseline = viewM1311zyhKqkFVOX3.getBaseline()) != i9) {
                            i10 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                            if (i10 < 0) {
                                i10 = this.f1397LdHgwGPDjtfZsNJM;
                            }
                            int i33 = (((i10 & 112) >> 4) & (-2)) >> 1;
                            iArr3[i33] = Math.max(iArr3[i33], baseline);
                            iArr4[i33] = Math.max(iArr4[i33], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax9;
                        z9 = z14;
                    } else {
                        i9 = -1;
                    }
                    if (z11) {
                        i10 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                        if (i10 < 0) {
                            i10 = this.f1397LdHgwGPDjtfZsNJM;
                        }
                        int i34 = (((i10 & 112) >> 4) & (-2)) >> 1;
                        iArr3[i34] = Math.max(iArr3[i34], baseline);
                        iArr4[i34] = Math.max(iArr4[i34], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax9;
                    z9 = z14;
                }
                i29++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i6 = iResolveSizeAndState;
            i7 = -16777216;
            this.f1398jtfZsNJMlC += getPaddingLeft() + getPaddingRight();
            int i35 = iArr3[1];
            iMax7 = (i35 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i35, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
            i8 = iCombineMeasuredStates2;
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z12 && i5 != 1073741824) {
                for (int i36 = 0; i36 < i4; i36++) {
                    View viewM1311zyhKqkFVOX4 = m1311zyhKqkFVOX(i36);
                    if (viewM1311zyhKqkFVOX4 != null && viewM1311zyhKqkFVOX4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewM1311zyhKqkFVOX4.getLayoutParams())).weight > 0.0f) {
                        viewM1311zyhKqkFVOX4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewM1311zyhKqkFVOX4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = iResolveSizeAndState;
            i8 = i25;
            i7 = -16777216;
        }
        if (z9 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(i6 | (i8 & i7), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, i8 << 16));
        if (z8) {
            m1297lCixm(i4, i);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m1307jtfZsNJMlC(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(i);
            if (viewM1311zyhKqkFVOX != null && viewM1311zyhKqkFVOX.getVisibility() != 8 && m1310OXoBRSAaYbL(i)) {
                m1309qkFVOXoBRSAaY(canvas, (viewM1311zyhKqkFVOX.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams())).topMargin) - this.f1391eUzyhK);
            }
        }
        if (m1310OXoBRSAaYbL(virtualChildCount)) {
            View viewM1311zyhKqkFVOX2 = m1311zyhKqkFVOX(virtualChildCount - 1);
            m1309qkFVOXoBRSAaY(canvas, viewM1311zyhKqkFVOX2 == null ? (getHeight() - getPaddingBottom()) - this.f1391eUzyhK : viewM1311zyhKqkFVOX2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) viewM1311zyhKqkFVOX2.getLayoutParams())).bottomMargin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m1308xm(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int i7;
        int paddingLeft = getPaddingLeft();
        int i8 = i3 - i;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.f1397LdHgwGPDjtfZsNJM;
        int i10 = i9 & 112;
        int i11 = i9 & 8388615;
        if (i10 != 16) {
            paddingTop = i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f1398jtfZsNJMlC;
        } else {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.f1398jtfZsNJMlC) / 2);
        }
        int iM1305zyhKq = 0;
        while (iM1305zyhKq < virtualChildCount) {
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(iM1305zyhKq);
            if (viewM1311zyhKqkFVOX == null) {
                paddingTop += m1313hKqkFVOX(iM1305zyhKq);
            } else {
                if (viewM1311zyhKqkFVOX.getVisibility() != 8) {
                    int measuredWidth = viewM1311zyhKqkFVOX.getMeasuredWidth();
                    int measuredHeight = viewM1311zyhKqkFVOX.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                    int i12 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i12 < 0) {
                        i12 = i11;
                    }
                    int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i12, getLayoutDirection()) & 7;
                    if (iM4834EcrQTnpuWeUzy != 1) {
                        if (iM4834EcrQTnpuWeUzy != 5) {
                            i7 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        }
                        int i13 = i7;
                        if (m1310OXoBRSAaYbL(iM1305zyhKq)) {
                            paddingTop += this.f1391eUzyhK;
                        }
                        int i14 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        m1295VOXoBRSAa(viewM1311zyhKqkFVOX, i13, i14 + m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX), measuredWidth, measuredHeight);
                        paddingTop = i14 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                        iM1305zyhKq += m1305zyhKq(viewM1311zyhKqkFVOX, iM1305zyhKq);
                    } else {
                        i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    }
                    i7 = i5 - i6;
                    int i15 = i7;
                    if (m1310OXoBRSAaYbL(iM1305zyhKq)) {
                        paddingTop += this.f1391eUzyhK;
                    }
                    int i16 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    m1295VOXoBRSAa(viewM1311zyhKqkFVOX, i15, i16 + m1301RSAaYbLdHgwGP(viewM1311zyhKqkFVOX), measuredWidth, measuredHeight);
                    paddingTop = i16 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + m1296EcrQTnpuWeU(viewM1311zyhKqkFVOX);
                    iM1305zyhKq += m1305zyhKq(viewM1311zyhKqkFVOX, iM1305zyhKq);
                }
                iM1305zyhKq++;
            }
            iM1305zyhKq++;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1309qkFVOXoBRSAaY(Canvas canvas, int i) {
        this.f1394Cixm.setBounds(getPaddingLeft() + this.f1396YbLdHgw, i, (getWidth() - getPaddingRight()) - this.f1396YbLdHgw, this.f1391eUzyhK + i);
        this.f1394Cixm.draw(canvas);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m1310OXoBRSAaYbL(int i) {
        if (i == 0) {
            return (this.f1393OXoBRSAa & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f1393OXoBRSAa & 4) != 0;
        }
        if ((this.f1393OXoBRSAa & 2) != 0) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                if (getChildAt(i2).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public View m1311zyhKqkFVOX(int i) {
        return getChildAt(i);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m1312oBRSAaY(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zM1630EcrQTnpuWeUzy = ViewUtils.m1630EcrQTnpuWeUzy(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewM1311zyhKqkFVOX = m1311zyhKqkFVOX(i2);
            if (viewM1311zyhKqkFVOX != null && viewM1311zyhKqkFVOX.getVisibility() != 8 && m1310OXoBRSAaYbL(i2)) {
                LayoutParams layoutParams = (LayoutParams) viewM1311zyhKqkFVOX.getLayoutParams();
                m1304puWeUzyhK(canvas, zM1630EcrQTnpuWeUzy ? viewM1311zyhKqkFVOX.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin : (viewM1311zyhKqkFVOX.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.f1389XoBRSAaYbLdHgw);
            }
        }
        if (m1310OXoBRSAaYbL(virtualChildCount)) {
            View viewM1311zyhKqkFVOX2 = m1311zyhKqkFVOX(virtualChildCount - 1);
            if (viewM1311zyhKqkFVOX2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) viewM1311zyhKqkFVOX2.getLayoutParams();
                if (zM1630EcrQTnpuWeUzy) {
                    left = viewM1311zyhKqkFVOX2.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    i = this.f1389XoBRSAaYbLdHgw;
                    right = left - i;
                } else {
                    right = viewM1311zyhKqkFVOX2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            } else if (zM1630EcrQTnpuWeUzy) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.f1389XoBRSAaYbLdHgw;
                right = left - i;
            }
            m1304puWeUzyhK(canvas, right);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m1313hKqkFVOX(int i) {
        return 0;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1399hKqkFVOX = true;
        this.f1395EcrQTnpuWeUz = -1;
        this.f1387VOXoBRSAa = 0;
        this.f1397LdHgwGPDjtfZsNJM = 8388659;
        int[] iArr = androidx.appcompat.R.styleable.LinearLayoutCompat;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        ViewCompat.m4944Cixm(this, context, iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        int iM1535YbLdHgwGPDjtfZsN = tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(androidx.appcompat.R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (iM1535YbLdHgwGPDjtfZsN >= 0) {
            setOrientation(iM1535YbLdHgwGPDjtfZsN);
        }
        int iM1535YbLdHgwGPDjtfZsN2 = tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(androidx.appcompat.R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (iM1535YbLdHgwGPDjtfZsN2 >= 0) {
            setGravity(iM1535YbLdHgwGPDjtfZsN2);
        }
        boolean zM1534zyhKqkFVOX = tintTypedArrayM1521xm.m1534zyhKqkFVOX(androidx.appcompat.R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!zM1534zyhKqkFVOX) {
            setBaselineAligned(zM1534zyhKqkFVOX);
        }
        this.f1390zyhKqkFVO = tintTypedArrayM1521xm.m1527lCixm(androidx.appcompat.R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f1395EcrQTnpuWeUz = tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(androidx.appcompat.R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f1385lCixm = tintTypedArrayM1521xm.m1534zyhKqkFVOX(androidx.appcompat.R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(androidx.appcompat.R.styleable.LinearLayoutCompat_divider));
        this.f1393OXoBRSAa = tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(androidx.appcompat.R.styleable.LinearLayoutCompat_showDividers, 0);
        this.f1396YbLdHgw = tintTypedArrayM1521xm.m1538jtfZsNJMlC(androidx.appcompat.R.styleable.LinearLayoutCompat_dividerPadding, 0);
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
    }
}
