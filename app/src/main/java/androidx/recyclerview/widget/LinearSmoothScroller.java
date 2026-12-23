package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class LinearSmoothScroller extends RecyclerView.SmoothScroller {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final DisplayMetrics f14177DjtfZs;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public PointF f14183YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f14184zyhKq;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final LinearInterpolator f14180lCixm = new LinearInterpolator();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final DecelerateInterpolator f14178fZsNJMl = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f14182qkFVOXoB = false;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f14181RSAaYbLdHgwGP = 0;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f14179EcrQTnpuWeU = 0;

    public LinearSmoothScroller(Context context) {
        this.f14177DjtfZs = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo14144DjtfZs(int i, int i2, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        if (m14561ixm() == 0) {
            m14567OXoBRSAaYbL();
            return;
        }
        this.f14181RSAaYbLdHgwGP = m14158hKqkFVOX(this.f14181RSAaYbLdHgwGP, i);
        int iM14158hKqkFVOX = m14158hKqkFVOX(this.f14179EcrQTnpuWeU, i2);
        this.f14179EcrQTnpuWeU = iM14158hKqkFVOX;
        if (this.f14181RSAaYbLdHgwGP == 0 && iM14158hKqkFVOX == 0) {
            m14154LdHgwGPDjtfZsNJM(action);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final float m14145VOXoBRSAa() {
        if (!this.f14182qkFVOXoB) {
            this.f14184zyhKq = mo14157xm(this.f14177DjtfZs);
            this.f14182qkFVOXoB = true;
        }
        return this.f14184zyhKq;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int m14146RSAaY() {
        PointF pointF = this.f14183YbLdHgwGPDjtfZsN;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int mo14147lCixm(View view, int i) {
        RecyclerView.LayoutManager layoutManagerM14569oBRSAaY = m14569oBRSAaY();
        if (layoutManagerM14569oBRSAaY == null || !layoutManagerM14569oBRSAaY.mo14115OXoBRSAaYbL()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m14149DjtfZsNJMl(layoutManagerM14569oBRSAaY.m14390vIEcrQTnpuWeU(view) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutManagerM14569oBRSAaY.m14437x6428a58a(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutManagerM14569oBRSAaY.m14397hKqkFVOXoB(), layoutManagerM14569oBRSAaY.m14442Cixm() - layoutManagerM14569oBRSAaY.m14425kFVOXoBRSAaY(), i);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m14148sNJMlCixm(int i) {
        return (int) Math.ceil(((double) mo14156AaYbLdHgwGPDjtfZ(i)) / 0.3356d);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int m14149DjtfZsNJMl(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo14150RSAaYbLdHgwGP(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        int iMo14152ixm = mo14152ixm(view, m14153EcrQTnpuWeUz());
        int iMo14147lCixm = mo14147lCixm(view, m14146RSAaY());
        int iM14148sNJMlCixm = m14148sNJMlCixm((int) Math.sqrt((iMo14152ixm * iMo14152ixm) + (iMo14147lCixm * iMo14147lCixm)));
        if (iM14148sNJMlCixm > 0) {
            action.m14571RSAaYb(-iMo14152ixm, -iMo14147lCixm, iM14148sNJMlCixm, this.f14178fZsNJMl);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo14151qkFVOXoB() {
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int mo14152ixm(View view, int i) {
        RecyclerView.LayoutManager layoutManagerM14569oBRSAaY = m14569oBRSAaY();
        if (layoutManagerM14569oBRSAaY == null || !layoutManagerM14569oBRSAaY.mo14118zyhKqkFVOX()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m14149DjtfZsNJMl(layoutManagerM14569oBRSAaY.m14476Cixm(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, layoutManagerM14569oBRSAaY.m14448YbLdHgwG(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, layoutManagerM14569oBRSAaY.m14469JMlC(), layoutManagerM14569oBRSAaY.m14457sNJMlC() - layoutManagerM14569oBRSAaY.m14400EcrQTnpuW(), i);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int m14153EcrQTnpuWeUz() {
        PointF pointF = this.f14183YbLdHgwGPDjtfZsN;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m14154LdHgwGPDjtfZsNJM(RecyclerView.SmoothScroller.Action action) {
        PointF pointFMo14563zyhKqkFVOX = mo14563zyhKqkFVOX(m14565jtfZsNJMlC());
        if (pointFMo14563zyhKqkFVOX == null || (pointFMo14563zyhKqkFVOX.x == 0.0f && pointFMo14563zyhKqkFVOX.y == 0.0f)) {
            action.m14570EcrQTnpuWeUzy(m14565jtfZsNJMlC());
            m14567OXoBRSAaYbL();
            return;
        }
        m14560lCixm(pointFMo14563zyhKqkFVOX);
        this.f14183YbLdHgwGPDjtfZsN = pointFMo14563zyhKqkFVOX;
        this.f14181RSAaYbLdHgwGP = (int) (pointFMo14563zyhKqkFVOX.x * 10000.0f);
        this.f14179EcrQTnpuWeU = (int) (pointFMo14563zyhKqkFVOX.y * 10000.0f);
        action.m14571RSAaYb((int) (this.f14181RSAaYbLdHgwGP * 1.2f), (int) (this.f14179EcrQTnpuWeU * 1.2f), (int) (mo14156AaYbLdHgwGPDjtfZ(10000) * 1.2f), this.f14180lCixm);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo14155zyhKq() {
        this.f14179EcrQTnpuWeU = 0;
        this.f14181RSAaYbLdHgwGP = 0;
        this.f14183YbLdHgwGPDjtfZsN = null;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int mo14156AaYbLdHgwGPDjtfZ(int i) {
        return (int) Math.ceil(Math.abs(i) * m14145VOXoBRSAa());
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public float mo14157xm(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m14158hKqkFVOX(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }
}
