package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ViewDragHelper {

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static final Interpolator f5713AaYbLdHgwGPDjtfZ = new Interpolator() { // from class: androidx.customview.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f5714EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public VelocityTracker f5715DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float[] f5716RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int[] f5717fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int f5718EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int[] f5719lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f5720lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Callback f5722DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f5723RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f5724qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public View f5725ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int[] f5727puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f5728zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f5729YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f5730zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float[] f5731jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final ViewGroup f5732xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float[] f5733qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public OverScroller f5734OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f5735zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float[] f5736oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f5726ixm = -1;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Runnable f5721sNJMlCixm = new Runnable() { // from class: androidx.customview.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m5790eUzyhK(0);
        }
    };

    public static abstract class Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int mo5815EcrQTnpuWeUzy(View view, int i, int i2) {
            return 0;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void mo5816DjtfZs(View view, float f, float f2) {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int mo5817RSAaYb(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void mo5818fZsNJMl(int i) {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void mo5819lCixm(View view, int i) {
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public abstract boolean mo5820qkFVOXoB(View view, int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m5821ixm(int i) {
            return i;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo5822puWeUzyhK(int i, int i2) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int mo5823zyhKqkFVOX(View view, int i, int i2) {
            return 0;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void mo5824YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4) {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo5825jtfZsNJMlC(int i, int i2) {
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean mo5826qkFVOXoBRSAaY(int i) {
            return false;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int mo5827oBRSAaY(View view) {
            return 0;
        }
    }

    public ViewDragHelper(Context context, ViewGroup viewGroup, Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (callback == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f5732xm = viewGroup;
        this.f5722DjtfZsNJMl = callback;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f5718EcrQTnpuWeU = i;
        this.f5723RSAaYbLdHgwGP = i;
        this.f5714EcrQTnpuWeUzy = viewConfiguration.getScaledTouchSlop();
        this.f5724qkFVOXoB = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f5730zyhKq = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5734OXoBRSAaYbL = new OverScroller(context, f5713AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static ViewDragHelper m5773RSAaYbLdHgwGP(ViewGroup viewGroup, Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static ViewDragHelper m5774zyhKq(ViewGroup viewGroup, float f, Callback callback) {
        ViewDragHelper viewDragHelperM5773RSAaYbLdHgwGP = m5773RSAaYbLdHgwGP(viewGroup, callback);
        viewDragHelperM5773RSAaYbLdHgwGP.f5714EcrQTnpuWeUzy = (int) (viewDragHelperM5773RSAaYbLdHgwGP.f5714EcrQTnpuWeUzy * (1.0f / f));
        return viewDragHelperM5773RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m5775EcrQTnpuWeUzy(View view, int i) {
        if (view.getParent() == this.f5732xm) {
            this.f5725ixm = view;
            this.f5726ixm = i;
            this.f5722DjtfZsNJMl.mo5819lCixm(view, i);
            m5790eUzyhK(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f5732xm + ")");
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m5776DjtfZs(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iM5801puWeUzyhK = m5801puWeUzyhK(i3, (int) this.f5730zyhKq, (int) this.f5724qkFVOXoB);
        int iM5801puWeUzyhK2 = m5801puWeUzyhK(i4, (int) this.f5730zyhKq, (int) this.f5724qkFVOXoB);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM5801puWeUzyhK);
        int iAbs4 = Math.abs(iM5801puWeUzyhK2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iM5801puWeUzyhK != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iM5801puWeUzyhK2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((m5803YbLdHgwGPDjtfZsN(i, iM5801puWeUzyhK, this.f5722DjtfZsNJMl.mo5817RSAaYb(view)) * f5) + (m5803YbLdHgwGPDjtfZsN(i2, iM5801puWeUzyhK2, this.f5722DjtfZsNJMl.mo5827oBRSAaY(view)) * (f3 / f4)));
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m5777lCixm(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m5802zyhKqkFVOX();
        }
        if (this.f5715DjtfZs == null) {
            this.f5715DjtfZs = VelocityTracker.obtain();
        }
        this.f5715DjtfZs.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM5797ixm = m5797ixm((int) x, (int) y);
            m5796Cixm(x, y, pointerId);
            m5812VOXoBRSAaYb(viewM5797ixm, pointerId);
            int i3 = this.f5727puWeUzyhK[pointerId];
            int i4 = this.f5735zyhKqkFVOX;
            if ((i3 & i4) != 0) {
                this.f5722DjtfZsNJMl.mo5822puWeUzyhK(i3 & i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f5728zyhKqkFVOX == 1) {
                m5791ZsNJMlCixm();
            }
            m5802zyhKqkFVOX();
            return;
        }
        if (actionMasked == 2) {
            if (this.f5728zyhKqkFVOX == 1) {
                if (m5813jtfZsNJMlC(this.f5726ixm)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f5726ixm);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f5731jtfZsNJMlC;
                    int i5 = this.f5726ixm;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.f5733qkFVOXoBRSAaY[i5]);
                    m5809OXoBRSAaYbL(this.f5725ixm.getLeft() + i6, this.f5725ixm.getTop() + i7, i6, i7);
                    m5787XoBRSAaYbLdHgw(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i2 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i2);
                if (m5813jtfZsNJMlC(pointerId2)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f5716RSAaYb[pointerId2];
                    float f2 = y3 - this.f5736oBRSAaY[pointerId2];
                    m5784EcrQTnpuWeU(f, f2, pointerId2);
                    if (this.f5728zyhKqkFVOX != 1) {
                        View viewM5797ixm2 = m5797ixm((int) x3, (int) y3);
                        if (m5806jtfZsNJMlC(viewM5797ixm2, f, f2) && m5812VOXoBRSAaYb(viewM5797ixm2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            m5787XoBRSAaYbLdHgw(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f5728zyhKqkFVOX == 1) {
                m5781EcrQTnpuWeU(0.0f, 0.0f);
            }
            m5802zyhKqkFVOX();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x4 = motionEvent.getX(actionIndex);
            float y4 = motionEvent.getY(actionIndex);
            m5796Cixm(x4, y4, pointerId3);
            if (this.f5728zyhKqkFVOX != 0) {
                if (m5786RSAaY((int) x4, (int) y4)) {
                    m5812VOXoBRSAaYb(this.f5725ixm, pointerId3);
                    return;
                }
                return;
            } else {
                m5812VOXoBRSAaYb(m5797ixm((int) x4, (int) y4), pointerId3);
                int i8 = this.f5727puWeUzyhK[pointerId3];
                int i9 = this.f5735zyhKqkFVOX;
                if ((i8 & i9) != 0) {
                    this.f5722DjtfZsNJMl.mo5822puWeUzyhK(i8 & i9, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f5728zyhKqkFVOX == 1 && pointerId4 == this.f5726ixm) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i2);
                if (pointerId5 != this.f5726ixm) {
                    View viewM5797ixm3 = m5797ixm((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                    View view = this.f5725ixm;
                    if (viewM5797ixm3 == view && m5812VOXoBRSAaYb(view, pointerId5)) {
                        i = this.f5726ixm;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                m5791ZsNJMlCixm();
            }
        }
        m5779fZsNJMl(pointerId4);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m5778RSAaYb(int i) {
        int length = this.f5716RSAaYb.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m5811oBRSAaY(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m5779fZsNJMl(int i) {
        if (this.f5716RSAaYb == null || !m5804LdHgwGPDjtfZsNJM(i)) {
            return;
        }
        this.f5716RSAaYb[i] = 0.0f;
        this.f5736oBRSAaY[i] = 0.0f;
        this.f5731jtfZsNJMlC[i] = 0.0f;
        this.f5733qkFVOXoBRSAaY[i] = 0.0f;
        this.f5727puWeUzyhK[i] = 0;
        this.f5719lCixm[i] = 0;
        this.f5717fZsNJMl[i] = 0;
        this.f5729YbLdHgwGPDjtfZsN = (~(1 << i)) & this.f5729YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean m5780xb13f1487(View view, int i, int i2) {
        this.f5725ixm = view;
        this.f5726ixm = -1;
        boolean zM5789lCixm = m5789lCixm(i, i2, 0, 0);
        if (!zM5789lCixm && this.f5728zyhKqkFVOX == 0 && this.f5725ixm != null) {
            this.f5725ixm = null;
        }
        return zM5789lCixm;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m5781EcrQTnpuWeU(float f, float f2) {
        this.f5720lCixm = true;
        this.f5722DjtfZsNJMl.mo5816DjtfZs(this.f5725ixm, f, f2);
        this.f5720lCixm = false;
        if (this.f5728zyhKqkFVOX == 1) {
            m5790eUzyhK(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean m5782OXoBRS(MotionEvent motionEvent) {
        View viewM5797ixm;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m5802zyhKqkFVOX();
        }
        if (this.f5715DjtfZs == null) {
            this.f5715DjtfZs = VelocityTracker.obtain();
        }
        this.f5715DjtfZs.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m5796Cixm(x, y, pointerId);
            View viewM5797ixm2 = m5797ixm((int) x, (int) y);
            if (viewM5797ixm2 == this.f5725ixm && this.f5728zyhKqkFVOX == 2) {
                m5812VOXoBRSAaYb(viewM5797ixm2, pointerId);
            }
            int i = this.f5727puWeUzyhK[pointerId];
            int i2 = this.f5735zyhKqkFVOX;
            if ((i & i2) != 0) {
                this.f5722DjtfZsNJMl.mo5822puWeUzyhK(i & i2, pointerId);
            }
        } else if (actionMasked == 1) {
            m5802zyhKqkFVOX();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m5802zyhKqkFVOX();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                m5796Cixm(x2, y2, pointerId2);
                int i3 = this.f5728zyhKqkFVOX;
                if (i3 == 0) {
                    int i4 = this.f5727puWeUzyhK[pointerId2];
                    int i5 = this.f5735zyhKqkFVOX;
                    if ((i4 & i5) != 0) {
                        this.f5722DjtfZsNJMl.mo5822puWeUzyhK(i4 & i5, pointerId2);
                    }
                } else if (i3 == 2 && (viewM5797ixm = m5797ixm((int) x2, (int) y2)) == this.f5725ixm) {
                    m5812VOXoBRSAaYb(viewM5797ixm, pointerId2);
                }
            } else if (actionMasked == 6) {
                m5779fZsNJMl(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f5716RSAaYb != null && this.f5736oBRSAaY != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i6 = 0; i6 < pointerCount; i6++) {
                int pointerId3 = motionEvent.getPointerId(i6);
                if (m5813jtfZsNJMlC(pointerId3)) {
                    float x3 = motionEvent.getX(i6);
                    float y3 = motionEvent.getY(i6);
                    float f = x3 - this.f5716RSAaYb[pointerId3];
                    float f2 = y3 - this.f5736oBRSAaY[pointerId3];
                    View viewM5797ixm3 = m5797ixm((int) x3, (int) y3);
                    boolean z = viewM5797ixm3 != null && m5806jtfZsNJMlC(viewM5797ixm3, f, f2);
                    if (!z) {
                        m5784EcrQTnpuWeU(f, f2, pointerId3);
                        if (this.f5728zyhKqkFVOX != 1) {
                            break;
                        }
                    } else {
                        int left = viewM5797ixm3.getLeft();
                        int i7 = (int) f;
                        int iMo5823zyhKqkFVOX = this.f5722DjtfZsNJMl.mo5823zyhKqkFVOX(viewM5797ixm3, left + i7, i7);
                        int top = viewM5797ixm3.getTop();
                        int i8 = (int) f2;
                        int iMo5815EcrQTnpuWeUzy = this.f5722DjtfZsNJMl.mo5815EcrQTnpuWeUzy(viewM5797ixm3, top + i8, i8);
                        int iMo5817RSAaYb = this.f5722DjtfZsNJMl.mo5817RSAaYb(viewM5797ixm3);
                        int iMo5827oBRSAaY = this.f5722DjtfZsNJMl.mo5827oBRSAaY(viewM5797ixm3);
                        if ((iMo5817RSAaYb == 0 || (iMo5817RSAaYb > 0 && iMo5823zyhKqkFVOX == left)) && (iMo5827oBRSAaY == 0 || (iMo5827oBRSAaY > 0 && iMo5815EcrQTnpuWeUzy == top))) {
                            break;
                        }
                        m5784EcrQTnpuWeU(f, f2, pointerId3);
                        if (this.f5728zyhKqkFVOX != 1 || (z && m5812VOXoBRSAaYb(viewM5797ixm3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m5787XoBRSAaYbLdHgw(motionEvent);
        }
        return this.f5728zyhKqkFVOX == 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m5783lCixm() {
        float[] fArr = this.f5716RSAaYb;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f5736oBRSAaY, 0.0f);
        Arrays.fill(this.f5731jtfZsNJMlC, 0.0f);
        Arrays.fill(this.f5733qkFVOXoBRSAaY, 0.0f);
        Arrays.fill(this.f5727puWeUzyhK, 0);
        Arrays.fill(this.f5719lCixm, 0);
        Arrays.fill(this.f5717fZsNJMl, 0);
        this.f5729YbLdHgwGPDjtfZsN = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m5784EcrQTnpuWeU(float f, float f2, int i) {
        boolean zM5798ixm = m5798ixm(f, f2, i, 1);
        ?? r0 = zM5798ixm;
        if (m5798ixm(f2, f, i, 4)) {
            r0 = (zM5798ixm ? 1 : 0) | 4;
        }
        ?? r1 = r0;
        if (m5798ixm(f, f2, i, 2)) {
            r1 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r2 = r1;
        if (m5798ixm(f2, f, i, 8)) {
            r2 = (r1 == true ? 1 : 0) | 8;
        }
        if (r2 != 0) {
            int[] iArr = this.f5719lCixm;
            iArr[i] = (iArr[i] | r2) == true ? 1 : 0;
            this.f5722DjtfZsNJMl.mo5825jtfZsNJMlC(r2, i);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int m5785VOXoBRSAa() {
        return this.f5728zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean m5786RSAaY(int i, int i2) {
        return m5788zyhKqkFVO(this.f5725ixm, i, i2);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m5787XoBRSAaYbLdHgw(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m5813jtfZsNJMlC(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5731jtfZsNJMlC[pointerId] = x;
                this.f5733qkFVOXoBRSAaY[pointerId] = y;
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m5788zyhKqkFVO(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m5789lCixm(int i, int i2, int i3, int i4) {
        int left = this.f5725ixm.getLeft();
        int top = this.f5725ixm.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f5734OXoBRSAaYbL.abortAnimation();
            m5790eUzyhK(0);
            return false;
        }
        this.f5734OXoBRSAaYbL.startScroll(left, top, i5, i6, m5776DjtfZs(this.f5725ixm, i5, i6, i3, i4));
        m5790eUzyhK(2);
        return true;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m5790eUzyhK(int i) {
        this.f5732xm.removeCallbacks(this.f5721sNJMlCixm);
        if (this.f5728zyhKqkFVOX != i) {
            this.f5728zyhKqkFVOX = i;
            this.f5722DjtfZsNJMl.mo5818fZsNJMl(i);
            if (this.f5728zyhKqkFVOX == 0) {
                this.f5725ixm = null;
            }
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m5791ZsNJMlCixm() {
        this.f5715DjtfZs.computeCurrentVelocity(1000, this.f5724qkFVOXoB);
        m5781EcrQTnpuWeU(m5808qkFVOXoBRSAaY(this.f5715DjtfZs.getXVelocity(this.f5726ixm), this.f5730zyhKq, this.f5724qkFVOXoB), m5808qkFVOXoBRSAaY(this.f5715DjtfZs.getYVelocity(this.f5726ixm), this.f5730zyhKq, this.f5724qkFVOXoB));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m5792sNJMlCixm() {
        return this.f5718EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m5793DjtfZsNJMl(int i) {
        float[] fArr = this.f5716RSAaYb;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f5736oBRSAaY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5731jtfZsNJMlC;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5733qkFVOXoBRSAaY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5727puWeUzyhK;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5719lCixm;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5717fZsNJMl;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5716RSAaYb = fArr2;
            this.f5736oBRSAaY = fArr3;
            this.f5731jtfZsNJMlC = fArr4;
            this.f5733qkFVOXoBRSAaY = fArr5;
            this.f5727puWeUzyhK = iArr;
            this.f5719lCixm = iArr2;
            this.f5717fZsNJMl = iArr3;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m5794OXoBRSAa(int i) {
        this.f5723RSAaYbLdHgwGP = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m5795qkFVOXoB(boolean z) {
        if (this.f5728zyhKqkFVOX == 2) {
            boolean zComputeScrollOffset = this.f5734OXoBRSAaYbL.computeScrollOffset();
            int currX = this.f5734OXoBRSAaYbL.getCurrX();
            int currY = this.f5734OXoBRSAaYbL.getCurrY();
            int left = currX - this.f5725ixm.getLeft();
            int top = currY - this.f5725ixm.getTop();
            if (left != 0) {
                ViewCompat.m4964YbLdHgwGPDjtfZsN(this.f5725ixm, left);
            }
            if (top != 0) {
                ViewCompat.m4998Cixm(this.f5725ixm, top);
            }
            if (left != 0 || top != 0) {
                this.f5722DjtfZsNJMl.mo5824YbLdHgwGPDjtfZsN(this.f5725ixm, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f5734OXoBRSAaYbL.getFinalX() && currY == this.f5734OXoBRSAaYbL.getFinalY()) {
                this.f5734OXoBRSAaYbL.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.f5732xm.post(this.f5721sNJMlCixm);
                } else {
                    m5790eUzyhK(0);
                }
            }
        }
        return this.f5728zyhKqkFVOX == 2;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m5796Cixm(float f, float f2, int i) {
        m5793DjtfZsNJMl(i);
        float[] fArr = this.f5716RSAaYb;
        this.f5731jtfZsNJMlC[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f5736oBRSAaY;
        this.f5733qkFVOXoBRSAaY[i] = f2;
        fArr2[i] = f2;
        this.f5727puWeUzyhK[i] = m5814hKqkFVOX((int) f, (int) f2);
        this.f5729YbLdHgwGPDjtfZsN |= 1 << i;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public View m5797ixm(int i, int i2) {
        for (int childCount = this.f5732xm.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f5732xm.getChildAt(this.f5722DjtfZsNJMl.m5821ixm(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m5798ixm(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.f5727puWeUzyhK[i] & i2) == i2 && (this.f5735zyhKqkFVOX & i2) != 0 && (this.f5717fZsNJMl[i] & i2) != i2 && (this.f5719lCixm[i] & i2) != i2) {
            int i3 = this.f5714EcrQTnpuWeUzy;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs < fAbs2 * 0.5f && this.f5722DjtfZsNJMl.mo5826qkFVOXoBRSAaY(i2)) {
                    int[] iArr = this.f5717fZsNJMl;
                    iArr[i] = iArr[i] | i2;
                    return false;
                }
                if ((this.f5719lCixm[i] & i2) == 0 && fAbs > this.f5714EcrQTnpuWeUzy) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int m5799EcrQTnpuWeUz() {
        return this.f5714EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean m5800YbLdHgw(int i, int i2) {
        if (this.f5720lCixm) {
            return m5789lCixm(i, i2, (int) this.f5715DjtfZs.getXVelocity(this.f5726ixm), (int) this.f5715DjtfZs.getYVelocity(this.f5726ixm));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m5801puWeUzyhK(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m5802zyhKqkFVOX() {
        this.f5726ixm = -1;
        m5783lCixm();
        VelocityTracker velocityTracker = this.f5715DjtfZs;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5715DjtfZs = null;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m5803YbLdHgwGPDjtfZsN(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5732xm.getWidth();
        float f = width / 2;
        float fM5810zyhKqkFVOX = f + (m5810zyhKqkFVOX(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM5810zyhKqkFVOX / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m5804LdHgwGPDjtfZsNJM(int i) {
        return ((1 << i) & this.f5729YbLdHgwGPDjtfZsN) != 0;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m5805AaYbLdHgwGPDjtfZ() {
        return this.f5723RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m5806jtfZsNJMlC(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f5722DjtfZsNJMl.mo5817RSAaYb(view) > 0;
        boolean z2 = this.f5722DjtfZsNJMl.mo5827oBRSAaY(view) > 0;
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i = this.f5714EcrQTnpuWeUzy;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.f5714EcrQTnpuWeUzy);
        }
        return z2 && Math.abs(f2) > ((float) this.f5714EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public View m5807xm() {
        return this.f5725ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final float m5808qkFVOXoBRSAaY(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f > 0.0f ? f3 : -f3;
        }
        return f;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m5809OXoBRSAaYbL(int i, int i2, int i3, int i4) {
        int left = this.f5725ixm.getLeft();
        int top = this.f5725ixm.getTop();
        if (i3 != 0) {
            i = this.f5722DjtfZsNJMl.mo5823zyhKqkFVOX(this.f5725ixm, i, i3);
            ViewCompat.m4964YbLdHgwGPDjtfZsN(this.f5725ixm, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f5722DjtfZsNJMl.mo5815EcrQTnpuWeUzy(this.f5725ixm, i2, i4);
            ViewCompat.m4998Cixm(this.f5725ixm, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f5722DjtfZsNJMl.mo5824YbLdHgwGPDjtfZsN(this.f5725ixm, i5, i6, i5 - left, i6 - top);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final float m5810zyhKqkFVOX(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m5811oBRSAaY(int i, int i2) {
        if (!m5804LdHgwGPDjtfZsNJM(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f5731jtfZsNJMlC[i2] - this.f5716RSAaYb[i2];
        float f2 = this.f5733qkFVOXoBRSAaY[i2] - this.f5736oBRSAaY[i2];
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i3 = this.f5714EcrQTnpuWeUzy;
            return f3 > ((float) (i3 * i3));
        }
        if (z) {
            return Math.abs(f) > ((float) this.f5714EcrQTnpuWeUzy);
        }
        return z2 && Math.abs(f2) > ((float) this.f5714EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean m5812VOXoBRSAaYb(View view, int i) {
        if (view == this.f5725ixm && this.f5726ixm == i) {
            return true;
        }
        if (view == null || !this.f5722DjtfZsNJMl.mo5820qkFVOXoB(view, i)) {
            return false;
        }
        this.f5726ixm = i;
        m5775EcrQTnpuWeUzy(view, i);
        return true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m5813jtfZsNJMlC(int i) {
        if (m5804LdHgwGPDjtfZsNJM(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m5814hKqkFVOX(int i, int i2) {
        int i3 = i < this.f5732xm.getLeft() + this.f5723RSAaYbLdHgwGP ? 1 : 0;
        if (i2 < this.f5732xm.getTop() + this.f5723RSAaYbLdHgwGP) {
            i3 |= 4;
        }
        if (i > this.f5732xm.getRight() - this.f5723RSAaYbLdHgwGP) {
            i3 |= 2;
        }
        return i2 > this.f5732xm.getBottom() - this.f5723RSAaYbLdHgwGP ? i3 | 8 : i3;
    }
}
