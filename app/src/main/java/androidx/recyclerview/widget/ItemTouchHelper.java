package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float[] f14067EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f14068DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f14069RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float f14070fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public List f14071EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float f14072lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Rect f14073VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f14074RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public List f14075lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public RecyclerView.ChildDrawingOrderCallback f14076sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Runnable f14077DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f14078RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public Callback f14079qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public VelocityTracker f14080ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public RecyclerView.ViewHolder f14081ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public GestureDetectorCompat f14082EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f14083puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f14084zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f14085YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f14086zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public View f14087AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f14088jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public List f14089xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f14090qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public RecyclerView f14091OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f14092zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float f14093oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f14094hKqkFVOX;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ ItemTouchHelper f14095hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            ItemTouchHelper itemTouchHelper = this.f14095hKqkFVOX;
            if (itemTouchHelper.f14081ixm == null || !itemTouchHelper.m14014LdHgwGPDjtfZsNJM()) {
                return;
            }
            ItemTouchHelper itemTouchHelper2 = this.f14095hKqkFVOX;
            RecyclerView.ViewHolder viewHolder = itemTouchHelper2.f14081ixm;
            if (viewHolder != null) {
                itemTouchHelper2.m14016AaYbLdHgwGPDjtfZ(viewHolder);
            }
            ItemTouchHelper itemTouchHelper3 = this.f14095hKqkFVOX;
            itemTouchHelper3.f14091OXoBRSAaYbL.removeCallbacks(itemTouchHelper3.f14077DjtfZsNJMl);
            ViewCompat.m4928vIEcrQTnpuWeU(this.f14095hKqkFVOX.f14091OXoBRSAaYbL, this);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$2, reason: invalid class name */
    public class AnonymousClass2 implements RecyclerView.OnItemTouchListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ItemTouchHelper f14096zyhKqkFVOX;

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo13912ixm(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            RecoverAnimation recoverAnimationM14019zyhKqkFVOX;
            this.f14096zyhKqkFVOX.f14082EcrQTnpuWeUz.m4833zyhKqkFVOX(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f14096zyhKqkFVOX.f14068DjtfZs = motionEvent.getPointerId(0);
                this.f14096zyhKqkFVOX.f14069RSAaYb = motionEvent.getX();
                this.f14096zyhKqkFVOX.f14093oBRSAaY = motionEvent.getY();
                this.f14096zyhKqkFVOX.m14021hKqkFVOX();
                ItemTouchHelper itemTouchHelper = this.f14096zyhKqkFVOX;
                if (itemTouchHelper.f14081ixm == null && (recoverAnimationM14019zyhKqkFVOX = itemTouchHelper.m14019zyhKqkFVOX(motionEvent)) != null) {
                    ItemTouchHelper itemTouchHelper2 = this.f14096zyhKqkFVOX;
                    itemTouchHelper2.f14069RSAaYb -= recoverAnimationM14019zyhKqkFVOX.f14112fZsNJMl;
                    itemTouchHelper2.f14093oBRSAaY -= recoverAnimationM14019zyhKqkFVOX.f14118YbLdHgwGPDjtfZsN;
                    itemTouchHelper2.m14004EcrQTnpuWeU(recoverAnimationM14019zyhKqkFVOX.f14122oBRSAaY, true);
                    if (this.f14096zyhKqkFVOX.f14084zyhKqkFVOX.remove(recoverAnimationM14019zyhKqkFVOX.f14122oBRSAaY.itemView)) {
                        ItemTouchHelper itemTouchHelper3 = this.f14096zyhKqkFVOX;
                        itemTouchHelper3.f14079qkFVOXoB.m14038ixm(itemTouchHelper3.f14091OXoBRSAaYbL, recoverAnimationM14019zyhKqkFVOX.f14122oBRSAaY);
                    }
                    this.f14096zyhKqkFVOX.m14020jtfZsNJMlC(recoverAnimationM14019zyhKqkFVOX.f14122oBRSAaY, recoverAnimationM14019zyhKqkFVOX.f14120jtfZsNJMlC);
                    ItemTouchHelper itemTouchHelper4 = this.f14096zyhKqkFVOX;
                    itemTouchHelper4.m14002lCixm(motionEvent, itemTouchHelper4.f14078RSAaYbLdHgwGP, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper itemTouchHelper5 = this.f14096zyhKqkFVOX;
                itemTouchHelper5.f14068DjtfZs = -1;
                itemTouchHelper5.m14020jtfZsNJMlC(null, 0);
            } else {
                int i = this.f14096zyhKqkFVOX.f14068DjtfZs;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    this.f14096zyhKqkFVOX.m14015zyhKq(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = this.f14096zyhKqkFVOX.f14080ixm;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return this.f14096zyhKqkFVOX.f14081ixm != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13914zyhKqkFVOX(RecyclerView recyclerView, MotionEvent motionEvent) {
            this.f14096zyhKqkFVOX.f14082EcrQTnpuWeUz.m4833zyhKqkFVOX(motionEvent);
            VelocityTracker velocityTracker = this.f14096zyhKqkFVOX.f14080ixm;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (this.f14096zyhKqkFVOX.f14068DjtfZs == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f14096zyhKqkFVOX.f14068DjtfZs);
            if (iFindPointerIndex >= 0) {
                this.f14096zyhKqkFVOX.m14015zyhKq(actionMasked, motionEvent, iFindPointerIndex);
            }
            ItemTouchHelper itemTouchHelper = this.f14096zyhKqkFVOX;
            RecyclerView.ViewHolder viewHolder = itemTouchHelper.f14081ixm;
            if (viewHolder == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        itemTouchHelper.m14002lCixm(motionEvent, itemTouchHelper.f14078RSAaYbLdHgwGP, iFindPointerIndex);
                        this.f14096zyhKqkFVOX.m14016AaYbLdHgwGPDjtfZ(viewHolder);
                        ItemTouchHelper itemTouchHelper2 = this.f14096zyhKqkFVOX;
                        itemTouchHelper2.f14091OXoBRSAaYbL.removeCallbacks(itemTouchHelper2.f14077DjtfZsNJMl);
                        this.f14096zyhKqkFVOX.f14077DjtfZsNJMl.run();
                        this.f14096zyhKqkFVOX.f14091OXoBRSAaYbL.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    ItemTouchHelper itemTouchHelper3 = this.f14096zyhKqkFVOX;
                    if (pointerId == itemTouchHelper3.f14068DjtfZs) {
                        itemTouchHelper3.f14068DjtfZs = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        ItemTouchHelper itemTouchHelper4 = this.f14096zyhKqkFVOX;
                        itemTouchHelper4.m14002lCixm(motionEvent, itemTouchHelper4.f14078RSAaYbLdHgwGP, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = itemTouchHelper.f14080ixm;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            this.f14096zyhKqkFVOX.m14020jtfZsNJMlC(null, 0);
            this.f14096zyhKqkFVOX.f14068DjtfZs = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo13922oBRSAaY(boolean z) {
            if (z) {
                this.f14096zyhKqkFVOX.m14020jtfZsNJMlC(null, 0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$5, reason: invalid class name */
    public class AnonymousClass5 implements RecyclerView.ChildDrawingOrderCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ItemTouchHelper f14103zyhKqkFVOX;

        @Override // androidx.recyclerview.widget.RecyclerView.ChildDrawingOrderCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int mo14022zyhKqkFVOX(int i, int i2) {
            ItemTouchHelper itemTouchHelper = this.f14103zyhKqkFVOX;
            View view = itemTouchHelper.f14087AaYbLdHgwGPDjtfZ;
            if (view != null) {
                int iIndexOfChild = itemTouchHelper.f14094hKqkFVOX;
                if (iIndexOfChild == -1) {
                    iIndexOfChild = itemTouchHelper.f14091OXoBRSAaYbL.indexOfChild(view);
                    this.f14103zyhKqkFVOX.f14094hKqkFVOX = iIndexOfChild;
                }
                if (i2 == i - 1) {
                    return iIndexOfChild;
                }
                if (i2 >= iIndexOfChild) {
                    return i2 + 1;
                }
            }
            return i2;
        }
    }

    public static abstract class Callback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final Interpolator f14104EcrQTnpuWeUzy = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        };

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Interpolator f14105ixm = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14106zyhKqkFVOX = -1;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public static int m14023DjtfZsNJMl(int i, int i2) {
            return i2 << (i * 8);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public static int m14024ixm(int i, int i2) {
            return m14023DjtfZsNJMl(2, i) | m14023DjtfZsNJMl(1, i2) | m14023DjtfZsNJMl(0, i2 | i);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static int m14025oBRSAaY(int i, int i2) {
            int i3;
            int i4 = i & 789516;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & 789516) << 2;
            }
            return i5 | i3;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView.ViewHolder m14026EcrQTnpuWeUzy(RecyclerView.ViewHolder viewHolder, List list, int i, int i2) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = viewHolder.itemView.getWidth() + i;
            int height = i2 + viewHolder.itemView.getHeight();
            int left2 = i - viewHolder.itemView.getLeft();
            int top2 = i2 - viewHolder.itemView.getTop();
            int size = list.size();
            RecyclerView.ViewHolder viewHolder2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) list.get(i4);
                if (left2 > 0 && (right = viewHolder3.itemView.getRight() - width) < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs4;
                }
                if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs3;
                }
                if (top2 < 0 && (top = viewHolder3.itemView.getTop() - i2) > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs2;
                }
                if (top2 > 0 && (bottom = viewHolder3.itemView.getBottom() - height) < 0 && viewHolder3.itemView.getBottom() > viewHolder.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs;
                }
            }
            return viewHolder2;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float m14027DjtfZs(float f) {
            return f;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m14028RSAaYb(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float m14029fZsNJMl(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int m14030EcrQTnpuWeU(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            int iSignum = (int) (((int) (((int) Math.signum(i2)) * m14031lCixm(recyclerView) * f14105ixm.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)))) * f14104EcrQTnpuWeUzy.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i2 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m14031lCixm(RecyclerView recyclerView) {
            if (this.f14106zyhKqkFVOX == -1) {
                this.f14106zyhKqkFVOX = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f14106zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void m14032VOXoBRSAa(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder != null) {
                ItemTouchUIUtilImpl.f14126zyhKqkFVOX.mo14059EcrQTnpuWeUzy(viewHolder.itemView);
            }
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public abstract void m14033RSAaY(RecyclerView.ViewHolder viewHolder, int i);

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m14034lCixm(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f14126zyhKqkFVOX.mo14060RSAaYb(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void m14035sNJMlCixm(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) list.get(i2);
                recoverAnimation.m14055oBRSAaY();
                int iSave = canvas.save();
                m14034lCixm(canvas, recyclerView, recoverAnimation.f14122oBRSAaY, recoverAnimation.f14112fZsNJMl, recoverAnimation.f14118YbLdHgwGPDjtfZsN, recoverAnimation.f14120jtfZsNJMlC, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                m14034lCixm(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean m14036RSAaYbLdHgwGP(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return (m14045jtfZsNJMlC(recyclerView, viewHolder) & 16711680) != 0;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public float m14037qkFVOXoB(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14038ixm(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            ItemTouchUIUtilImpl.f14126zyhKqkFVOX.mo14062zyhKqkFVOX(viewHolder.itemView);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public void m14039EcrQTnpuWeUz(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).mo14058RSAaYb(viewHolder.itemView, viewHolder2.itemView, i3, i4);
                return;
            }
            if (layoutManager.mo14118zyhKqkFVOX()) {
                if (layoutManager.m14476Cixm(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m14332bLdHgwGPDjt(i2);
                }
                if (layoutManager.m14448YbLdHgwG(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m14332bLdHgwGPDjt(i2);
                }
            }
            if (layoutManager.mo14115OXoBRSAaYbL()) {
                if (layoutManager.m14390vIEcrQTnpuWeU(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.m14332bLdHgwGPDjt(i2);
                }
                if (layoutManager.m14437x6428a58a(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.m14332bLdHgwGPDjt(i2);
                }
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int m14040puWeUzyhK() {
            return 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m14041zyhKqkFVOX(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            return true;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public abstract int mo14042YbLdHgwGPDjtfZsN(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public float m14043zyhKq(float f) {
            return f;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public void m14044AaYbLdHgwGPDjtfZ(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) list.get(i2);
                int iSave = canvas.save();
                m14046xm(canvas, recyclerView, recoverAnimation.f14122oBRSAaY, recoverAnimation.f14112fZsNJMl, recoverAnimation.f14118YbLdHgwGPDjtfZsN, recoverAnimation.f14120jtfZsNJMlC, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                m14046xm(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                RecoverAnimation recoverAnimation2 = (RecoverAnimation) list.get(i3);
                boolean z2 = recoverAnimation2.f14114qkFVOXoB;
                if (z2 && !recoverAnimation2.f14113lCixm) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int m14045jtfZsNJMlC(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return m14028RSAaYb(mo14042YbLdHgwGPDjtfZsN(recyclerView, viewHolder), ViewCompat.m4974EcrQTnpuWeUz(recyclerView));
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m14046xm(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f14126zyhKqkFVOX.mo14061ixm(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public long m14047qkFVOXoBRSAaY(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            return i == 8 ? itemAnimator.m14375zyhKq() : itemAnimator.m14369RSAaYbLdHgwGP();
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean m14048OXoBRSAaYbL() {
            return true;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public boolean m14049zyhKqkFVOX() {
            return true;
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public abstract boolean m14050hKqkFVOX(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);
    }

    public class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ ItemTouchHelper f14107EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f14108hKqkFVOX;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewM14018OXoBRSAaYbL;
            RecyclerView.ViewHolder viewHolderM14305zyhK;
            if (!this.f14108hKqkFVOX || (viewM14018OXoBRSAaYbL = this.f14107EcrQTnpuWeUz.m14018OXoBRSAaYbL(motionEvent)) == null || (viewHolderM14305zyhK = this.f14107EcrQTnpuWeUz.f14091OXoBRSAaYbL.m14305zyhK(viewM14018OXoBRSAaYbL)) == null) {
                return;
            }
            ItemTouchHelper itemTouchHelper = this.f14107EcrQTnpuWeUz;
            if (itemTouchHelper.f14079qkFVOXoB.m14036RSAaYbLdHgwGP(itemTouchHelper.f14091OXoBRSAaYbL, viewHolderM14305zyhK)) {
                int pointerId = motionEvent.getPointerId(0);
                int i = this.f14107EcrQTnpuWeUz.f14068DjtfZs;
                if (pointerId == i) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    ItemTouchHelper itemTouchHelper2 = this.f14107EcrQTnpuWeUz;
                    itemTouchHelper2.f14069RSAaYb = x;
                    itemTouchHelper2.f14093oBRSAaY = y;
                    itemTouchHelper2.f14072lCixm = 0.0f;
                    itemTouchHelper2.f14083puWeUzyhK = 0.0f;
                    if (itemTouchHelper2.f14079qkFVOXoB.m14048OXoBRSAaYbL()) {
                        this.f14107EcrQTnpuWeUz.m14020jtfZsNJMlC(viewHolderM14305zyhK, 2);
                    }
                }
            }
        }
    }

    public static class RecoverAnimation implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final float f14109EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final float f14111RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f14112fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f14113lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float f14115ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f14116puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final float f14117zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f14118YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public float f14119zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f14120jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final ValueAnimator f14121qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final RecyclerView.ViewHolder f14122oBRSAaY;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f14110DjtfZs = false;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f14114qkFVOXoB = false;

        public RecoverAnimation(RecyclerView.ViewHolder viewHolder, int i, int i2, float f, float f2, float f3, float f4) {
            this.f14120jtfZsNJMlC = i2;
            this.f14116puWeUzyhK = i;
            this.f14122oBRSAaY = viewHolder;
            this.f14117zyhKqkFVOX = f;
            this.f14109EcrQTnpuWeUzy = f2;
            this.f14115ixm = f3;
            this.f14111RSAaYb = f4;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f14121qkFVOXoBRSAaY = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RecoverAnimation.this.m14053ixm(valueAnimator.getAnimatedFraction());
                }
            });
            valueAnimatorOfFloat.setTarget(viewHolder.itemView);
            valueAnimatorOfFloat.addListener(this);
            m14053ixm(0.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m14053ixm(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f14114qkFVOXoB) {
                this.f14122oBRSAaY.setIsRecyclable(true);
            }
            this.f14114qkFVOXoB = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14051EcrQTnpuWeUzy(long j) {
            this.f14121qkFVOXoBRSAaY.setDuration(j);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14052RSAaYb() {
            this.f14122oBRSAaY.setIsRecyclable(false);
            this.f14121qkFVOXoBRSAaY.start();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14053ixm(float f) {
            this.f14119zyhKq = f;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14054zyhKqkFVOX() {
            this.f14121qkFVOXoBRSAaY.cancel();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14055oBRSAaY() {
            float f = this.f14117zyhKqkFVOX;
            float f2 = this.f14115ixm;
            if (f == f2) {
                this.f14112fZsNJMl = this.f14122oBRSAaY.itemView.getTranslationX();
            } else {
                this.f14112fZsNJMl = f + (this.f14119zyhKq * (f2 - f));
            }
            float f3 = this.f14109EcrQTnpuWeUzy;
            float f4 = this.f14111RSAaYb;
            if (f3 == f4) {
                this.f14118YbLdHgwGPDjtfZsN = this.f14122oBRSAaY.itemView.getTranslationY();
            } else {
                this.f14118YbLdHgwGPDjtfZsN = f3 + (this.f14119zyhKq * (f4 - f3));
            }
        }
    }

    public static abstract class SimpleCallback extends Callback {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14124RSAaYb;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14125oBRSAaY;

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public int mo14042YbLdHgwGPDjtfZsN(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return Callback.m14024ixm(m14056LdHgwGPDjtfZsNJM(recyclerView, viewHolder), m14057jtfZsNJMlC(recyclerView, viewHolder));
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int m14056LdHgwGPDjtfZsNJM(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.f14125oBRSAaY;
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int m14057jtfZsNJMlC(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.f14124RSAaYb;
        }
    }

    public interface ViewDropHandler {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        void mo14058RSAaYb(View view, View view2, int i, int i2);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static boolean m13999sNJMlCixm(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo14000EcrQTnpuWeUzy(View view) {
        m14006RSAaY(view);
        RecyclerView.ViewHolder viewHolderM14305zyhK = this.f14091OXoBRSAaYbL.m14305zyhK(view);
        if (viewHolderM14305zyhK == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolder = this.f14081ixm;
        if (viewHolder != null && viewHolderM14305zyhK == viewHolder) {
            m14020jtfZsNJMlC(null, 0);
            return;
        }
        m14004EcrQTnpuWeU(viewHolderM14305zyhK, false);
        if (this.f14084zyhKqkFVOX.remove(viewHolderM14305zyhK.itemView)) {
            this.f14079qkFVOXoB.m14038ixm(this.f14091OXoBRSAaYbL, viewHolderM14305zyhK);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m14001DjtfZs() {
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m14002lCixm(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.f14069RSAaYb;
        this.f14083puWeUzyhK = f;
        this.f14072lCixm = y - this.f14093oBRSAaY;
        if ((i & 4) == 0) {
            this.f14083puWeUzyhK = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.f14083puWeUzyhK = Math.min(0.0f, this.f14083puWeUzyhK);
        }
        if ((i & 1) == 0) {
            this.f14072lCixm = Math.max(0.0f, this.f14072lCixm);
        }
        if ((i & 2) == 0) {
            this.f14072lCixm = Math.min(0.0f, this.f14072lCixm);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo14003RSAaYb(View view) {
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m14004EcrQTnpuWeU(RecyclerView.ViewHolder viewHolder, boolean z) {
        for (int size = this.f14071EcrQTnpuWeU.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f14071EcrQTnpuWeU.get(size);
            if (recoverAnimation.f14122oBRSAaY == viewHolder) {
                recoverAnimation.f14110DjtfZs |= z;
                if (!recoverAnimation.f14114qkFVOXoB) {
                    recoverAnimation.m14054zyhKqkFVOX();
                }
                this.f14071EcrQTnpuWeU.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo13898lCixm(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        this.f14094hKqkFVOX = -1;
        if (this.f14081ixm != null) {
            m14008lCixm(this.f14067EcrQTnpuWeUzy);
            float[] fArr = this.f14067EcrQTnpuWeUzy;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f14079qkFVOXoB.m14035sNJMlCixm(canvas, recyclerView, this.f14081ixm, this.f14071EcrQTnpuWeU, this.f14086zyhKq, f, f2);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m14005VOXoBRSAa() {
        VelocityTracker velocityTracker = this.f14080ixm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14080ixm = null;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m14006RSAaY(View view) {
        if (view == this.f14087AaYbLdHgwGPDjtfZ) {
            this.f14087AaYbLdHgwGPDjtfZ = null;
            if (this.f14076sNJMlCixm != null) {
                this.f14091OXoBRSAaYbL.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int m14007zyhKqkFVO(RecyclerView.ViewHolder viewHolder) {
        if (this.f14086zyhKq == 2) {
            return 0;
        }
        int iMo14042YbLdHgwGPDjtfZsN = this.f14079qkFVOXoB.mo14042YbLdHgwGPDjtfZsN(this.f14091OXoBRSAaYbL, viewHolder);
        int iM14028RSAaYb = (this.f14079qkFVOXoB.m14028RSAaYb(iMo14042YbLdHgwGPDjtfZsN, ViewCompat.m4974EcrQTnpuWeUz(this.f14091OXoBRSAaYbL)) & 65280) >> 8;
        if (iM14028RSAaYb == 0) {
            return 0;
        }
        int i = (iMo14042YbLdHgwGPDjtfZsN & 65280) >> 8;
        if (Math.abs(this.f14083puWeUzyhK) > Math.abs(this.f14072lCixm)) {
            int iM14011qkFVOXoB = m14011qkFVOXoB(viewHolder, iM14028RSAaYb);
            if (iM14011qkFVOXoB > 0) {
                return (i & iM14011qkFVOXoB) == 0 ? Callback.m14025oBRSAaY(iM14011qkFVOXoB, ViewCompat.m4974EcrQTnpuWeUz(this.f14091OXoBRSAaYbL)) : iM14011qkFVOXoB;
            }
            int iM14010RSAaYbLdHgwGP = m14010RSAaYbLdHgwGP(viewHolder, iM14028RSAaYb);
            if (iM14010RSAaYbLdHgwGP > 0) {
                return iM14010RSAaYbLdHgwGP;
            }
        } else {
            int iM14010RSAaYbLdHgwGP2 = m14010RSAaYbLdHgwGP(viewHolder, iM14028RSAaYb);
            if (iM14010RSAaYbLdHgwGP2 > 0) {
                return iM14010RSAaYbLdHgwGP2;
            }
            int iM14011qkFVOXoB2 = m14011qkFVOXoB(viewHolder, iM14028RSAaYb);
            if (iM14011qkFVOXoB2 > 0) {
                return (i & iM14011qkFVOXoB2) == 0 ? Callback.m14025oBRSAaY(iM14011qkFVOXoB2, ViewCompat.m4974EcrQTnpuWeUz(this.f14091OXoBRSAaYbL)) : iM14011qkFVOXoB2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m14008lCixm(float[] fArr) {
        if ((this.f14078RSAaYbLdHgwGP & 12) != 0) {
            fArr[0] = (this.f14070fZsNJMl + this.f14083puWeUzyhK) - this.f14081ixm.itemView.getLeft();
        } else {
            fArr[0] = this.f14081ixm.itemView.getTranslationX();
        }
        if ((this.f14078RSAaYbLdHgwGP & 3) != 0) {
            fArr[1] = (this.f14085YbLdHgwGPDjtfZsN + this.f14072lCixm) - this.f14081ixm.itemView.getTop();
        } else {
            fArr[1] = this.f14081ixm.itemView.getTranslationY();
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final List m14009DjtfZsNJMl(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.ViewHolder viewHolder2 = viewHolder;
        List list = this.f14075lCixm;
        if (list == null) {
            this.f14075lCixm = new ArrayList();
            this.f14089xm = new ArrayList();
        } else {
            list.clear();
            this.f14089xm.clear();
        }
        int iM14040puWeUzyhK = this.f14079qkFVOXoB.m14040puWeUzyhK();
        int iRound = Math.round(this.f14070fZsNJMl + this.f14083puWeUzyhK) - iM14040puWeUzyhK;
        int iRound2 = Math.round(this.f14085YbLdHgwGPDjtfZsN + this.f14072lCixm) - iM14040puWeUzyhK;
        int i = iM14040puWeUzyhK * 2;
        int width = viewHolder2.itemView.getWidth() + iRound + i;
        int height = viewHolder2.itemView.getHeight() + iRound2 + i;
        int i2 = (iRound + width) / 2;
        int i3 = (iRound2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.f14091OXoBRSAaYbL.getLayoutManager();
        int iM14473VOXoBRSAaYb = layoutManager.m14473VOXoBRSAaYb();
        int i4 = 0;
        while (i4 < iM14473VOXoBRSAaYb) {
            View viewM14405xb13f1487 = layoutManager.m14405xb13f1487(i4);
            if (viewM14405xb13f1487 != viewHolder2.itemView && viewM14405xb13f1487.getBottom() >= iRound2 && viewM14405xb13f1487.getTop() <= height && viewM14405xb13f1487.getRight() >= iRound && viewM14405xb13f1487.getLeft() <= width) {
                RecyclerView.ViewHolder viewHolderM14305zyhK = this.f14091OXoBRSAaYbL.m14305zyhK(viewM14405xb13f1487);
                if (this.f14079qkFVOXoB.m14041zyhKqkFVOX(this.f14091OXoBRSAaYbL, this.f14081ixm, viewHolderM14305zyhK)) {
                    int iAbs = Math.abs(i2 - ((viewM14405xb13f1487.getLeft() + viewM14405xb13f1487.getRight()) / 2));
                    int iAbs2 = Math.abs(i3 - ((viewM14405xb13f1487.getTop() + viewM14405xb13f1487.getBottom()) / 2));
                    int i5 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.f14075lCixm.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > ((Integer) this.f14089xm.get(i7)).intValue(); i7++) {
                        i6++;
                    }
                    this.f14075lCixm.add(i6, viewHolderM14305zyhK);
                    this.f14089xm.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            viewHolder2 = viewHolder;
        }
        return this.f14075lCixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m14010RSAaYbLdHgwGP(RecyclerView.ViewHolder viewHolder, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.f14072lCixm > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f14080ixm;
        if (velocityTracker != null && this.f14068DjtfZs > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f14079qkFVOXoB.m14043zyhKq(this.f14090qkFVOXoBRSAaY));
            float xVelocity = this.f14080ixm.getXVelocity(this.f14068DjtfZs);
            float yVelocity = this.f14080ixm.getYVelocity(this.f14068DjtfZs);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.f14079qkFVOXoB.m14027DjtfZs(this.f14088jtfZsNJMlC) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.f14091OXoBRSAaYbL.getHeight() * this.f14079qkFVOXoB.m14037qkFVOXoB(viewHolder);
        if ((i & i2) == 0 || Math.abs(this.f14072lCixm) <= height) {
            return 0;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m14011qkFVOXoB(RecyclerView.ViewHolder viewHolder, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.f14083puWeUzyhK > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f14080ixm;
        if (velocityTracker != null && this.f14068DjtfZs > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f14079qkFVOXoB.m14043zyhKq(this.f14090qkFVOXoBRSAaY));
            float xVelocity = this.f14080ixm.getXVelocity(this.f14068DjtfZs);
            float yVelocity = this.f14080ixm.getYVelocity(this.f14068DjtfZs);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.f14079qkFVOXoB.m14027DjtfZs(this.f14088jtfZsNJMlC) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.f14091OXoBRSAaYbL.getWidth() * this.f14079qkFVOXoB.m14037qkFVOXoB(viewHolder);
        if ((i & i2) == 0 || Math.abs(this.f14083puWeUzyhK) <= width) {
            return 0;
        }
        return i2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final RecyclerView.ViewHolder m14012ixm(MotionEvent motionEvent) {
        View viewM14018OXoBRSAaYbL;
        RecyclerView.LayoutManager layoutManager = this.f14091OXoBRSAaYbL.getLayoutManager();
        int i = this.f14068DjtfZs;
        if (i == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        float x = motionEvent.getX(iFindPointerIndex) - this.f14069RSAaYb;
        float y = motionEvent.getY(iFindPointerIndex) - this.f14093oBRSAaY;
        float fAbs = Math.abs(x);
        float fAbs2 = Math.abs(y);
        int i2 = this.f14092zyhKqkFVOX;
        if (fAbs < i2 && fAbs2 < i2) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.mo14118zyhKqkFVOX()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.mo14115OXoBRSAaYbL()) && (viewM14018OXoBRSAaYbL = m14018OXoBRSAaYbL(motionEvent)) != null) {
            return this.f14091OXoBRSAaYbL.m14305zyhK(viewM14018OXoBRSAaYbL);
        }
        return null;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m14013EcrQTnpuWeUz(final RecoverAnimation recoverAnimation, final int i) {
        this.f14091OXoBRSAaYbL.post(new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.4
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = ItemTouchHelper.this.f14091OXoBRSAaYbL;
                if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                RecoverAnimation recoverAnimation2 = recoverAnimation;
                if (recoverAnimation2.f14110DjtfZs || recoverAnimation2.f14122oBRSAaY.getAbsoluteAdapterPosition() == -1) {
                    return;
                }
                RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.f14091OXoBRSAaYbL.getItemAnimator();
                if ((itemAnimator == null || !itemAnimator.m14378zyhKqkFVOX(null)) && !ItemTouchHelper.this.m14017xm()) {
                    ItemTouchHelper.this.f14079qkFVOXoB.m14033RSAaY(recoverAnimation.f14122oBRSAaY, i);
                } else {
                    ItemTouchHelper.this.f14091OXoBRSAaYbL.post(this);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo13915YbLdHgwGPDjtfZsN(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        if (this.f14081ixm != null) {
            m14008lCixm(this.f14067EcrQTnpuWeUzy);
            float[] fArr = this.f14067EcrQTnpuWeUzy;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f14079qkFVOXoB.m14044AaYbLdHgwGPDjtfZ(canvas, recyclerView, this.f14081ixm, this.f14071EcrQTnpuWeU, this.f14086zyhKq, f, f2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m14014LdHgwGPDjtfZsNJM() {
        int iM14030EcrQTnpuWeU;
        int iM14030EcrQTnpuWeU2;
        if (this.f14081ixm == null) {
            this.f14074RSAaY = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f14074RSAaY;
        long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
        RecyclerView.LayoutManager layoutManager = this.f14091OXoBRSAaYbL.getLayoutManager();
        if (this.f14073VOXoBRSAa == null) {
            this.f14073VOXoBRSAa = new Rect();
        }
        layoutManager.m14406EcrQTnpuWeU(this.f14081ixm.itemView, this.f14073VOXoBRSAa);
        if (layoutManager.mo14118zyhKqkFVOX()) {
            int i = (int) (this.f14070fZsNJMl + this.f14083puWeUzyhK);
            int paddingLeft = (i - this.f14073VOXoBRSAa.left) - this.f14091OXoBRSAaYbL.getPaddingLeft();
            float f = this.f14083puWeUzyhK;
            if ((f >= 0.0f || paddingLeft >= 0) && (f <= 0.0f || (paddingLeft = ((i + this.f14081ixm.itemView.getWidth()) + this.f14073VOXoBRSAa.right) - (this.f14091OXoBRSAaYbL.getWidth() - this.f14091OXoBRSAaYbL.getPaddingRight())) <= 0)) {
                iM14030EcrQTnpuWeU = 0;
            } else {
                iM14030EcrQTnpuWeU = paddingLeft;
            }
        } else {
            iM14030EcrQTnpuWeU = 0;
        }
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            int i2 = (int) (this.f14085YbLdHgwGPDjtfZsN + this.f14072lCixm);
            iM14030EcrQTnpuWeU2 = (i2 - this.f14073VOXoBRSAa.top) - this.f14091OXoBRSAaYbL.getPaddingTop();
            float f2 = this.f14072lCixm;
            if ((f2 >= 0.0f || iM14030EcrQTnpuWeU2 >= 0) && (f2 <= 0.0f || (iM14030EcrQTnpuWeU2 = ((i2 + this.f14081ixm.itemView.getHeight()) + this.f14073VOXoBRSAa.bottom) - (this.f14091OXoBRSAaYbL.getHeight() - this.f14091OXoBRSAaYbL.getPaddingBottom())) <= 0)) {
                iM14030EcrQTnpuWeU2 = 0;
            }
        } else {
            iM14030EcrQTnpuWeU2 = 0;
        }
        if (iM14030EcrQTnpuWeU != 0) {
            iM14030EcrQTnpuWeU = this.f14079qkFVOXoB.m14030EcrQTnpuWeU(this.f14091OXoBRSAaYbL, this.f14081ixm.itemView.getWidth(), iM14030EcrQTnpuWeU, this.f14091OXoBRSAaYbL.getWidth(), j2);
        }
        int i3 = iM14030EcrQTnpuWeU;
        if (iM14030EcrQTnpuWeU2 != 0) {
            iM14030EcrQTnpuWeU2 = this.f14079qkFVOXoB.m14030EcrQTnpuWeU(this.f14091OXoBRSAaYbL, this.f14081ixm.itemView.getHeight(), iM14030EcrQTnpuWeU2, this.f14091OXoBRSAaYbL.getHeight(), j2);
        }
        if (i3 == 0 && iM14030EcrQTnpuWeU2 == 0) {
            this.f14074RSAaY = Long.MIN_VALUE;
            return false;
        }
        if (this.f14074RSAaY == Long.MIN_VALUE) {
            this.f14074RSAaY = jCurrentTimeMillis;
        }
        this.f14091OXoBRSAaYbL.scrollBy(i3, iM14030EcrQTnpuWeU2);
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m14015zyhKq(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.ViewHolder viewHolderM14012ixm;
        int iM14045jtfZsNJMlC;
        if (this.f14081ixm != null || i != 2 || this.f14086zyhKq == 2 || !this.f14079qkFVOXoB.m14049zyhKqkFVOX() || this.f14091OXoBRSAaYbL.getScrollState() == 1 || (viewHolderM14012ixm = m14012ixm(motionEvent)) == null || (iM14045jtfZsNJMlC = (this.f14079qkFVOXoB.m14045jtfZsNJMlC(this.f14091OXoBRSAaYbL, viewHolderM14012ixm) & 65280) >> 8) == 0) {
            return;
        }
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.f14069RSAaYb;
        float f2 = y - this.f14093oBRSAaY;
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        int i3 = this.f14092zyhKqkFVOX;
        if (fAbs >= i3 || fAbs2 >= i3) {
            if (fAbs > fAbs2) {
                if (f < 0.0f && (iM14045jtfZsNJMlC & 4) == 0) {
                    return;
                }
                if (f > 0.0f && (iM14045jtfZsNJMlC & 8) == 0) {
                    return;
                }
            } else {
                if (f2 < 0.0f && (iM14045jtfZsNJMlC & 1) == 0) {
                    return;
                }
                if (f2 > 0.0f && (iM14045jtfZsNJMlC & 2) == 0) {
                    return;
                }
            }
            this.f14072lCixm = 0.0f;
            this.f14083puWeUzyhK = 0.0f;
            this.f14068DjtfZs = motionEvent.getPointerId(0);
            m14020jtfZsNJMlC(viewHolderM14012ixm, 1);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m14016AaYbLdHgwGPDjtfZ(RecyclerView.ViewHolder viewHolder) {
        if (!this.f14091OXoBRSAaYbL.isLayoutRequested() && this.f14086zyhKq == 2) {
            float fM14029fZsNJMl = this.f14079qkFVOXoB.m14029fZsNJMl(viewHolder);
            int i = (int) (this.f14070fZsNJMl + this.f14083puWeUzyhK);
            int i2 = (int) (this.f14085YbLdHgwGPDjtfZsN + this.f14072lCixm);
            if (Math.abs(i2 - viewHolder.itemView.getTop()) >= viewHolder.itemView.getHeight() * fM14029fZsNJMl || Math.abs(i - viewHolder.itemView.getLeft()) >= viewHolder.itemView.getWidth() * fM14029fZsNJMl) {
                List listM14009DjtfZsNJMl = m14009DjtfZsNJMl(viewHolder);
                if (listM14009DjtfZsNJMl.size() == 0) {
                    return;
                }
                RecyclerView.ViewHolder viewHolderM14026EcrQTnpuWeUzy = this.f14079qkFVOXoB.m14026EcrQTnpuWeUzy(viewHolder, listM14009DjtfZsNJMl, i, i2);
                if (viewHolderM14026EcrQTnpuWeUzy == null) {
                    this.f14075lCixm.clear();
                    this.f14089xm.clear();
                    return;
                }
                int absoluteAdapterPosition = viewHolderM14026EcrQTnpuWeUzy.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = viewHolder.getAbsoluteAdapterPosition();
                if (this.f14079qkFVOXoB.m14050hKqkFVOX(this.f14091OXoBRSAaYbL, viewHolder, viewHolderM14026EcrQTnpuWeUzy)) {
                    this.f14079qkFVOXoB.m14039EcrQTnpuWeUz(this.f14091OXoBRSAaYbL, viewHolder, absoluteAdapterPosition2, viewHolderM14026EcrQTnpuWeUzy, absoluteAdapterPosition, i, i2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m14017xm() {
        int size = this.f14071EcrQTnpuWeU.size();
        for (int i = 0; i < size; i++) {
            if (!((RecoverAnimation) this.f14071EcrQTnpuWeU.get(i)).f14114qkFVOXoB) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo13900qkFVOXoBRSAaY(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public View m14018OXoBRSAaYbL(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this.f14081ixm;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (m13999sNJMlCixm(view, x, y, this.f14070fZsNJMl + this.f14083puWeUzyhK, this.f14085YbLdHgwGPDjtfZsN + this.f14072lCixm)) {
                return view;
            }
        }
        for (int size = this.f14071EcrQTnpuWeU.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f14071EcrQTnpuWeU.get(size);
            View view2 = recoverAnimation.f14122oBRSAaY.itemView;
            if (m13999sNJMlCixm(view2, x, y, recoverAnimation.f14112fZsNJMl, recoverAnimation.f14118YbLdHgwGPDjtfZsN)) {
                return view2;
            }
        }
        return this.f14091OXoBRSAaYbL.m14254zyhKq(x, y);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public RecoverAnimation m14019zyhKqkFVOX(MotionEvent motionEvent) {
        if (this.f14071EcrQTnpuWeU.isEmpty()) {
            return null;
        }
        View viewM14018OXoBRSAaYbL = m14018OXoBRSAaYbL(motionEvent);
        for (int size = this.f14071EcrQTnpuWeU.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f14071EcrQTnpuWeU.get(size);
            if (recoverAnimation.f14122oBRSAaY.itemView == viewM14018OXoBRSAaYbL) {
                return recoverAnimation;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m14020jtfZsNJMlC(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        float fSignum;
        float fSignum2;
        if (viewHolder == this.f14081ixm && i == this.f14086zyhKq) {
            return;
        }
        this.f14074RSAaY = Long.MIN_VALUE;
        int i2 = this.f14086zyhKq;
        m14004EcrQTnpuWeU(viewHolder, true);
        this.f14086zyhKq = i;
        if (i == 2) {
            if (viewHolder == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f14087AaYbLdHgwGPDjtfZ = viewHolder.itemView;
            m14001DjtfZs();
        }
        int i3 = (1 << ((i * 8) + 8)) - 1;
        final RecyclerView.ViewHolder viewHolder2 = this.f14081ixm;
        boolean z2 = false;
        if (viewHolder2 != null) {
            if (viewHolder2.itemView.getParent() != null) {
                final int iM14007zyhKqkFVO = i2 == 2 ? 0 : m14007zyhKqkFVO(viewHolder2);
                m14005VOXoBRSAa();
                int i4 = 4;
                if (iM14007zyhKqkFVO == 1 || iM14007zyhKqkFVO == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f14072lCixm) * this.f14091OXoBRSAaYbL.getHeight();
                } else if (iM14007zyhKqkFVO == 4 || iM14007zyhKqkFVO == 8 || iM14007zyhKqkFVO == 16 || iM14007zyhKqkFVO == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.f14083puWeUzyhK) * this.f14091OXoBRSAaYbL.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i2 == 2) {
                    i4 = 8;
                } else if (iM14007zyhKqkFVO > 0) {
                    i4 = 2;
                }
                m14008lCixm(this.f14067EcrQTnpuWeUzy);
                float[] fArr = this.f14067EcrQTnpuWeUzy;
                float f = fArr[0];
                float f2 = fArr[1];
                z = false;
                RecoverAnimation recoverAnimation = new RecoverAnimation(viewHolder2, i4, i2, f, f2, fSignum, fSignum2) { // from class: androidx.recyclerview.widget.ItemTouchHelper.3
                    @Override // androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (this.f14110DjtfZs) {
                            return;
                        }
                        if (iM14007zyhKqkFVO <= 0) {
                            ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                            itemTouchHelper.f14079qkFVOXoB.m14038ixm(itemTouchHelper.f14091OXoBRSAaYbL, viewHolder2);
                        } else {
                            ItemTouchHelper.this.f14084zyhKqkFVOX.add(viewHolder2.itemView);
                            this.f14113lCixm = true;
                            int i5 = iM14007zyhKqkFVO;
                            if (i5 > 0) {
                                ItemTouchHelper.this.m14013EcrQTnpuWeUz(this, i5);
                            }
                        }
                        ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                        View view = itemTouchHelper2.f14087AaYbLdHgwGPDjtfZ;
                        View view2 = viewHolder2.itemView;
                        if (view == view2) {
                            itemTouchHelper2.m14006RSAaY(view2);
                        }
                    }
                };
                recoverAnimation.m14051EcrQTnpuWeUzy(this.f14079qkFVOXoB.m14047qkFVOXoBRSAaY(this.f14091OXoBRSAaYbL, i4, fSignum - f, fSignum2 - f2));
                this.f14071EcrQTnpuWeU.add(recoverAnimation);
                recoverAnimation.m14052RSAaYb();
                z2 = true;
            } else {
                z = false;
                m14006RSAaY(viewHolder2.itemView);
                this.f14079qkFVOXoB.m14038ixm(this.f14091OXoBRSAaYbL, viewHolder2);
                z2 = false;
            }
            this.f14081ixm = null;
        } else {
            z = false;
        }
        if (viewHolder != null) {
            this.f14078RSAaYbLdHgwGP = (this.f14079qkFVOXoB.m14045jtfZsNJMlC(this.f14091OXoBRSAaYbL, viewHolder) & i3) >> (this.f14086zyhKq * 8);
            this.f14070fZsNJMl = viewHolder.itemView.getLeft();
            this.f14085YbLdHgwGPDjtfZsN = viewHolder.itemView.getTop();
            this.f14081ixm = viewHolder;
            if (i == 2) {
                viewHolder.itemView.performHapticFeedback(z ? 1 : 0);
            }
        }
        ViewParent parent = this.f14091OXoBRSAaYbL.getParent();
        if (parent != null) {
            if (this.f14081ixm != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.f14091OXoBRSAaYbL.getLayoutManager().m14466vIEcr();
        }
        this.f14079qkFVOXoB.m14032VOXoBRSAa(this.f14081ixm, this.f14086zyhKq);
        this.f14091OXoBRSAaYbL.invalidate();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m14021hKqkFVOX() {
        VelocityTracker velocityTracker = this.f14080ixm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f14080ixm = VelocityTracker.obtain();
    }
}
