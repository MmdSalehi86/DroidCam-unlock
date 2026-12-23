package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f1374lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f1375VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final View f1376RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f1377zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int[] f1378ZsNJMlCixm = new int[2];

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f1379EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Runnable f1380LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Runnable f1381jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final float f1382hKqkFVOX;

    public class DisallowIntercept implements Runnable {
        public DisallowIntercept() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f1376RSAaY.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class TriggerLongPress implements Runnable {
        public TriggerLongPress() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m1291jtfZsNJMlC();
        }
    }

    public ForwardingListener(View view) {
        this.f1376RSAaY = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1382hKqkFVOX = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1379EcrQTnpuWeUz = tapTimeout;
        this.f1375VOXoBRSAa = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m1287DjtfZs(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f1377zyhKqkFVO;
        if (z2) {
            z = m1292qkFVOXoBRSAaY(motionEvent) || !mo939RSAaYb();
        } else {
            z = m1288lCixm(motionEvent) && mo693ixm();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1376RSAaY.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1377zyhKqkFVO = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1377zyhKqkFVO = false;
        this.f1374lCixm = -1;
        Runnable runnable = this.f1380LdHgwGPDjtfZsNJM;
        if (runnable != null) {
            this.f1376RSAaY.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract ShowableListMenu mo692EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo939RSAaYb() {
        ShowableListMenu showableListMenuMo692EcrQTnpuWeUzy = mo692EcrQTnpuWeUzy();
        if (showableListMenuMo692EcrQTnpuWeUzy == null || !showableListMenuMo692EcrQTnpuWeUzy.mo727zyhKqkFVOX()) {
            return true;
        }
        showableListMenuMo692EcrQTnpuWeUzy.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m1288lCixm(MotionEvent motionEvent) {
        View view = this.f1376RSAaY;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1374lCixm = motionEvent.getPointerId(0);
            if (this.f1380LdHgwGPDjtfZsNJM == null) {
                this.f1380LdHgwGPDjtfZsNJM = new DisallowIntercept();
            }
            view.postDelayed(this.f1380LdHgwGPDjtfZsNJM, this.f1379EcrQTnpuWeUz);
            if (this.f1381jtfZsNJMlC == null) {
                this.f1381jtfZsNJMlC = new TriggerLongPress();
            }
            view.postDelayed(this.f1381jtfZsNJMlC, this.f1375VOXoBRSAa);
        } else if (actionMasked == 1) {
            m1290zyhKqkFVOX();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1374lCixm);
            if (iFindPointerIndex >= 0 && !m1287DjtfZs(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1382hKqkFVOX)) {
                m1290zyhKqkFVOX();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m1290zyhKqkFVOX();
        }
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m1289RSAaYbLdHgwGP(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1378ZsNJMlCixm;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo693ixm() {
        ShowableListMenu showableListMenuMo692EcrQTnpuWeUzy = mo692EcrQTnpuWeUzy();
        if (showableListMenuMo692EcrQTnpuWeUzy == null || showableListMenuMo692EcrQTnpuWeUzy.mo727zyhKqkFVOX()) {
            return true;
        }
        showableListMenuMo692EcrQTnpuWeUzy.show();
        return true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1290zyhKqkFVOX() {
        Runnable runnable = this.f1381jtfZsNJMlC;
        if (runnable != null) {
            this.f1376RSAaY.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1380LdHgwGPDjtfZsNJM;
        if (runnable2 != null) {
            this.f1376RSAaY.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m1291jtfZsNJMlC() {
        m1290zyhKqkFVOX();
        View view = this.f1376RSAaY;
        if (view.isEnabled() && !view.isLongClickable() && mo693ixm()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1377zyhKqkFVO = true;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m1292qkFVOXoBRSAaY(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f1376RSAaY;
        ShowableListMenu showableListMenuMo692EcrQTnpuWeUzy = mo692EcrQTnpuWeUzy();
        if (showableListMenuMo692EcrQTnpuWeUzy != null && showableListMenuMo692EcrQTnpuWeUzy.mo727zyhKqkFVOX() && (dropDownListView = (DropDownListView) showableListMenuMo692EcrQTnpuWeUzy.mo718lCixm()) != null && dropDownListView.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m1289RSAaYbLdHgwGP(view, motionEventObtainNoHistory);
            m1293zyhKqkFVOX(dropDownListView, motionEventObtainNoHistory);
            boolean zMo1276oBRSAaY = dropDownListView.mo1276oBRSAaY(motionEventObtainNoHistory, this.f1374lCixm);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo1276oBRSAaY && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m1293zyhKqkFVOX(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1378ZsNJMlCixm;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }
}
