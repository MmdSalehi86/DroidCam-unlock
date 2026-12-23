package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0178Ae extends ConstraintLayout {

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final Runnable f16492LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public C1007o5 f16493YbLdHgwG;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f16494tfZsNJMlCixm;

    public AbstractC0178Ae(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(AbstractC1114qe.material_radial_view_group, this);
        setBackground(m16955LdHgwGPDjtfZsNJM());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.RadialViewGroup, i, 0);
        this.f16494tfZsNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.RadialViewGroup_materialCircleRadius, 0);
        this.f16492LdHgwGPDjtfZ = new Runnable() { // from class: com.dev47apps.obsdroidcam.ze
            @Override // java.lang.Runnable
            public final void run() {
                this.f20413hKqkFVOX.mo16951EcrQTnpuWeU();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m16949ZsNJMlCixm(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        m16954Cixm();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mo16951EcrQTnpuWeU();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m16954Cixm();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f16493YbLdHgwG.m20973Cixm(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void mo16950lCixm(int i) {
        this.f16494tfZsNJMlCixm = i;
        mo16951EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void mo16951EcrQTnpuWeU() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m3363zyhKq(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != AbstractC1024oe.circle_center && !m16949ZsNJMlCixm(childAt)) {
                int i2 = (Integer) childAt.getTag(AbstractC1024oe.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m16952RSAaY((List) entry.getValue(), constraintSet, m16956jtfZsNJMlC(((Integer) entry.getKey()).intValue()));
        }
        constraintSet.m3348lCixm(this);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m16952RSAaY(List list, ConstraintSet constraintSet, int i) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            constraintSet.m3368zyhKqkFVOX(((View) it.next()).getId(), AbstractC1024oe.circle_center, i, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int m16953zyhKqkFVO() {
        return this.f16494tfZsNJMlCixm;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m16954Cixm() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f16492LdHgwGPDjtfZ);
            handler.post(this.f16492LdHgwGPDjtfZ);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Drawable m16955LdHgwGPDjtfZsNJM() {
        C1007o5 c1007o5 = new C1007o5();
        this.f16493YbLdHgwG = c1007o5;
        c1007o5.m20980YbLdHgwG(new C0667gf(0.5f));
        this.f16493YbLdHgwG.m20973Cixm(ColorStateList.valueOf(-1));
        return this.f16493YbLdHgwG;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int m16956jtfZsNJMlC(int i) {
        return i == 2 ? Math.round(this.f16494tfZsNJMlCixm * 0.66f) : this.f16494tfZsNJMlCixm;
    }
}
