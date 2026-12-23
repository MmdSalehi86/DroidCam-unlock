package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes.dex */
class FastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f14003EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f14004DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Drawable f14005RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f14006fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float f14007EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f14008lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f14009VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Runnable f14010RSAaY;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public RecyclerView f14013DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f14014RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f14015qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final StateListDrawable f14017ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ValueAnimator f14018EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Drawable f14019puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f14020zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f14021YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final RecyclerView.OnScrollListener f14022LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f14023zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f14025jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final StateListDrawable f14027qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f14030oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final int[] f14002jtfZsNJMlC = {R.attr.state_pressed};

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final int[] f14001zyhKqkFVO = new int[0];

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f14029zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f14028OXoBRSAaYbL = 0;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f14016ixm = false;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f14011lCixm = false;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f14026xm = 0;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f14012sNJMlCixm = 0;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int[] f14024AaYbLdHgwGPDjtfZ = new int[2];

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int[] f14031hKqkFVOX = new int[2];

    public class AnimatorListener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f14035zyhKqkFVOX = false;

        public AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f14035zyhKqkFVOX = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f14035zyhKqkFVOX) {
                this.f14035zyhKqkFVOX = false;
                return;
            }
            if (((Float) FastScroller.this.f14018EcrQTnpuWeUz.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller fastScroller = FastScroller.this;
                fastScroller.f14009VOXoBRSAa = 0;
                fastScroller.m13903VOXoBRSAa(0);
            } else {
                FastScroller fastScroller2 = FastScroller.this;
                fastScroller2.f14009VOXoBRSAa = 2;
                fastScroller2.m13918AaYbLdHgwGPDjtfZ();
            }
        }
    }

    public class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        public AnimatorUpdater() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f14017ixm.setAlpha(iFloatValue);
            FastScroller.this.f14005RSAaYb.setAlpha(iFloatValue);
            FastScroller.this.m13918AaYbLdHgwGPDjtfZ();
        }
    }

    public FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14018EcrQTnpuWeUz = valueAnimatorOfFloat;
        this.f14009VOXoBRSAa = 0;
        this.f14010RSAaY = new Runnable() { // from class: androidx.recyclerview.widget.FastScroller.1
            @Override // java.lang.Runnable
            public void run() {
                FastScroller.this.m13908DjtfZsNJMl(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);
            }
        };
        this.f14022LdHgwGPDjtfZsNJM = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.FastScroller.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void mo13925EcrQTnpuWeUzy(RecyclerView recyclerView2, int i4, int i5) {
                FastScroller.this.m13923jtfZsNJMlC(recyclerView2.computeHorizontalScrollOffset(), recyclerView2.computeVerticalScrollOffset());
            }
        };
        this.f14017ixm = stateListDrawable;
        this.f14005RSAaYb = drawable;
        this.f14027qkFVOXoBRSAaY = stateListDrawable2;
        this.f14019puWeUzyhK = drawable2;
        this.f14030oBRSAaY = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f14025jtfZsNJMlC = Math.max(i, drawable.getIntrinsicWidth());
        this.f14008lCixm = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f14006fZsNJMl = Math.max(i, drawable2.getIntrinsicWidth());
        this.f14020zyhKqkFVOX = i2;
        this.f14003EcrQTnpuWeUzy = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new AnimatorListener());
        valueAnimatorOfFloat.addUpdateListener(new AnimatorUpdater());
        m13901DjtfZs(recyclerView);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m13901DjtfZs(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f14013DjtfZsNJMl;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m13917zyhKq();
        }
        this.f14013DjtfZsNJMl = recyclerView;
        if (recyclerView != null) {
            m13904RSAaY();
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m13902EcrQTnpuWeU(Canvas canvas) {
        int i = this.f14029zyhKqkFVOX;
        int i2 = this.f14030oBRSAaY;
        int i3 = i - i2;
        int i4 = this.f14004DjtfZs;
        int i5 = this.f14021YbLdHgwGPDjtfZsN;
        int i6 = i4 - (i5 / 2);
        this.f14017ixm.setBounds(0, 0, i2, i5);
        this.f14005RSAaYb.setBounds(0, 0, this.f14025jtfZsNJMlC, this.f14028OXoBRSAaYbL);
        if (!m13906lCixm()) {
            canvas.translate(i3, 0.0f);
            this.f14005RSAaYb.draw(canvas);
            canvas.translate(0.0f, i6);
            this.f14017ixm.draw(canvas);
            canvas.translate(-i3, -i6);
            return;
        }
        this.f14005RSAaYb.draw(canvas);
        canvas.translate(this.f14030oBRSAaY, i6);
        canvas.scale(-1.0f, 1.0f);
        this.f14017ixm.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f14030oBRSAaY, -i6);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m13903VOXoBRSAa(int i) {
        if (i == 2 && this.f14026xm != 2) {
            this.f14017ixm.setState(f14002jtfZsNJMlC);
            m13910qkFVOXoB();
        }
        if (i == 0) {
            m13918AaYbLdHgwGPDjtfZ();
        } else {
            m13916LdHgwGPDjtfZsNJM();
        }
        if (this.f14026xm == 2 && i != 2) {
            this.f14017ixm.setState(f14001zyhKqkFVO);
            m13924hKqkFVOX(1200);
        } else if (i == 1) {
            m13924hKqkFVOX(1500);
        }
        this.f14026xm = i;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m13904RSAaY() {
        this.f14013DjtfZsNJMl.m14303puWeUzyhK(this);
        this.f14013DjtfZsNJMl.m14244fZsNJMl(this);
        this.f14013DjtfZsNJMl.m14308YbLdHgwGPDjtfZsN(this.f14022LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m13905zyhKqkFVO(float f) {
        int[] iArrM13920OXoBRSAaYbL = m13920OXoBRSAaYbL();
        float fMax = Math.max(iArrM13920OXoBRSAaYbL[0], Math.min(iArrM13920OXoBRSAaYbL[1], f));
        if (Math.abs(this.f14004DjtfZs - fMax) < 2.0f) {
            return;
        }
        int iM13913EcrQTnpuWeUz = m13913EcrQTnpuWeUz(this.f14015qkFVOXoB, fMax, iArrM13920OXoBRSAaYbL, this.f14013DjtfZsNJMl.computeVerticalScrollRange(), this.f14013DjtfZsNJMl.computeVerticalScrollOffset(), this.f14028OXoBRSAaYbL);
        if (iM13913EcrQTnpuWeUz != 0) {
            this.f14013DjtfZsNJMl.scrollBy(0, iM13913EcrQTnpuWeUz);
        }
        this.f14015qkFVOXoB = fMax;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m13906lCixm() {
        return ViewCompat.m4974EcrQTnpuWeUz(this.f14013DjtfZsNJMl) == 1;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean m13907sNJMlCixm(float f, float f2) {
        if (m13906lCixm()) {
            if (f > this.f14030oBRSAaY) {
                return false;
            }
        } else if (f < this.f14029zyhKqkFVOX - this.f14030oBRSAaY) {
            return false;
        }
        int i = this.f14004DjtfZs;
        int i2 = this.f14021YbLdHgwGPDjtfZsN;
        return f2 >= ((float) (i - (i2 / 2))) && f2 <= ((float) (i + (i2 / 2)));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m13908DjtfZsNJMl(int i) {
        int i2 = this.f14009VOXoBRSAa;
        if (i2 == 1) {
            this.f14018EcrQTnpuWeUz.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f14009VOXoBRSAa = 3;
        ValueAnimator valueAnimator = this.f14018EcrQTnpuWeUz;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f14018EcrQTnpuWeUz.setDuration(i);
        this.f14018EcrQTnpuWeUz.start();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m13909RSAaYbLdHgwGP(Canvas canvas) {
        int i = this.f14028OXoBRSAaYbL;
        int i2 = this.f14008lCixm;
        int i3 = i - i2;
        int i4 = this.f14014RSAaYbLdHgwGP;
        int i5 = this.f14023zyhKq;
        int i6 = i4 - (i5 / 2);
        this.f14027qkFVOXoBRSAaY.setBounds(0, 0, i5, i2);
        this.f14019puWeUzyhK.setBounds(0, 0, this.f14029zyhKqkFVOX, this.f14006fZsNJMl);
        canvas.translate(0.0f, i3);
        this.f14019puWeUzyhK.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.f14027qkFVOXoBRSAaY.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m13910qkFVOXoB() {
        this.f14013DjtfZsNJMl.removeCallbacks(this.f14010RSAaY);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m13911ixm(float f) {
        int[] iArrM13921zyhKqkFVOX = m13921zyhKqkFVOX();
        float fMax = Math.max(iArrM13921zyhKqkFVOX[0], Math.min(iArrM13921zyhKqkFVOX[1], f));
        if (Math.abs(this.f14014RSAaYbLdHgwGP - fMax) < 2.0f) {
            return;
        }
        int iM13913EcrQTnpuWeUz = m13913EcrQTnpuWeUz(this.f14007EcrQTnpuWeU, fMax, iArrM13921zyhKqkFVOX, this.f14013DjtfZsNJMl.computeHorizontalScrollRange(), this.f14013DjtfZsNJMl.computeHorizontalScrollOffset(), this.f14029zyhKqkFVOX);
        if (iM13913EcrQTnpuWeUz != 0) {
            this.f14013DjtfZsNJMl.scrollBy(iM13913EcrQTnpuWeUz, 0);
        }
        this.f14007EcrQTnpuWeU = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo13912ixm(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f14026xm;
        if (i != 1) {
            return i == 2;
        }
        boolean zM13907sNJMlCixm = m13907sNJMlCixm(motionEvent.getX(), motionEvent.getY());
        boolean zM13919xm = m13919xm(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM13907sNJMlCixm && !zM13919xm)) {
            return false;
        }
        if (zM13919xm) {
            this.f14012sNJMlCixm = 1;
            this.f14007EcrQTnpuWeU = (int) motionEvent.getX();
        } else if (zM13907sNJMlCixm) {
            this.f14012sNJMlCixm = 2;
            this.f14015qkFVOXoB = (int) motionEvent.getY();
        }
        m13903VOXoBRSAa(2);
        return true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m13913EcrQTnpuWeUz(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo13914zyhKqkFVOX(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f14026xm == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM13907sNJMlCixm = m13907sNJMlCixm(motionEvent.getX(), motionEvent.getY());
            boolean zM13919xm = m13919xm(motionEvent.getX(), motionEvent.getY());
            if (zM13907sNJMlCixm || zM13919xm) {
                if (zM13919xm) {
                    this.f14012sNJMlCixm = 1;
                    this.f14007EcrQTnpuWeU = (int) motionEvent.getX();
                } else if (zM13907sNJMlCixm) {
                    this.f14012sNJMlCixm = 2;
                    this.f14015qkFVOXoB = (int) motionEvent.getY();
                }
                m13903VOXoBRSAa(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f14026xm == 2) {
            this.f14015qkFVOXoB = 0.0f;
            this.f14007EcrQTnpuWeU = 0.0f;
            m13903VOXoBRSAa(1);
            this.f14012sNJMlCixm = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f14026xm == 2) {
            m13916LdHgwGPDjtfZsNJM();
            if (this.f14012sNJMlCixm == 1) {
                m13911ixm(motionEvent.getX());
            }
            if (this.f14012sNJMlCixm == 2) {
                m13905zyhKqkFVO(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo13915YbLdHgwGPDjtfZsN(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.f14029zyhKqkFVOX != this.f14013DjtfZsNJMl.getWidth() || this.f14028OXoBRSAaYbL != this.f14013DjtfZsNJMl.getHeight()) {
            this.f14029zyhKqkFVOX = this.f14013DjtfZsNJMl.getWidth();
            this.f14028OXoBRSAaYbL = this.f14013DjtfZsNJMl.getHeight();
            m13903VOXoBRSAa(0);
        } else if (this.f14009VOXoBRSAa != 0) {
            if (this.f14016ixm) {
                m13902EcrQTnpuWeU(canvas);
            }
            if (this.f14011lCixm) {
                m13909RSAaYbLdHgwGP(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m13916LdHgwGPDjtfZsNJM() {
        int i = this.f14009VOXoBRSAa;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.f14018EcrQTnpuWeUz.cancel();
            }
        }
        this.f14009VOXoBRSAa = 1;
        ValueAnimator valueAnimator = this.f14018EcrQTnpuWeUz;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f14018EcrQTnpuWeUz.setDuration(500L);
        this.f14018EcrQTnpuWeUz.setStartDelay(0L);
        this.f14018EcrQTnpuWeUz.start();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m13917zyhKq() {
        this.f14013DjtfZsNJMl.m14264NJMlC(this);
        this.f14013DjtfZsNJMl.m14321sNJMlCixm(this);
        this.f14013DjtfZsNJMl.m14328DjtfZsNJ(this.f14022LdHgwGPDjtfZsNJM);
        m13910qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m13918AaYbLdHgwGPDjtfZ() {
        this.f14013DjtfZsNJMl.invalidate();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m13919xm(float f, float f2) {
        if (f2 < this.f14028OXoBRSAaYbL - this.f14008lCixm) {
            return false;
        }
        int i = this.f14014RSAaYbLdHgwGP;
        int i2 = this.f14023zyhKq;
        return f >= ((float) (i - (i2 / 2))) && f <= ((float) (i + (i2 / 2)));
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int[] m13920OXoBRSAaYbL() {
        int[] iArr = this.f14024AaYbLdHgwGPDjtfZ;
        int i = this.f14003EcrQTnpuWeUzy;
        iArr[0] = i;
        iArr[1] = this.f14028OXoBRSAaYbL - i;
        return iArr;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int[] m13921zyhKqkFVOX() {
        int[] iArr = this.f14031hKqkFVOX;
        int i = this.f14003EcrQTnpuWeUzy;
        iArr[0] = i;
        iArr[1] = this.f14029zyhKqkFVOX - i;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo13922oBRSAaY(boolean z) {
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m13923jtfZsNJMlC(int i, int i2) {
        int iComputeVerticalScrollRange = this.f14013DjtfZsNJMl.computeVerticalScrollRange();
        int i3 = this.f14028OXoBRSAaYbL;
        this.f14016ixm = iComputeVerticalScrollRange - i3 > 0 && i3 >= this.f14020zyhKqkFVOX;
        int iComputeHorizontalScrollRange = this.f14013DjtfZsNJMl.computeHorizontalScrollRange();
        int i4 = this.f14029zyhKqkFVOX;
        boolean z = iComputeHorizontalScrollRange - i4 > 0 && i4 >= this.f14020zyhKqkFVOX;
        this.f14011lCixm = z;
        boolean z2 = this.f14016ixm;
        if (!z2 && !z) {
            if (this.f14026xm != 0) {
                m13903VOXoBRSAa(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            this.f14004DjtfZs = (int) ((f * (i2 + (f / 2.0f))) / iComputeVerticalScrollRange);
            this.f14021YbLdHgwGPDjtfZsN = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (this.f14011lCixm) {
            float f2 = i4;
            this.f14014RSAaYbLdHgwGP = (int) ((f2 * (i + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f14023zyhKq = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = this.f14026xm;
        if (i5 == 0 || i5 == 1) {
            m13903VOXoBRSAa(1);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m13924hKqkFVOX(int i) {
        m13910qkFVOXoB();
        this.f14013DjtfZsNJMl.postDelayed(this.f14010RSAaY, i);
    }
}
