package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;

/* JADX INFO: loaded from: classes.dex */
class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static TooltipCompatHandler f1792XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static TooltipCompatHandler f1793Cixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public TooltipPopup f1794lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f1795EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f1796VOXoBRSAa;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f1798zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f1799ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final CharSequence f1800EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f1802jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final View f1803hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Runnable f1797RSAaY = new Runnable() { // from class: androidx.appcompat.widget.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
        @Override // java.lang.Runnable
        public final void run() {
            this.f1822hKqkFVOX.m1619puWeUzyhK(false);
        }
    };

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Runnable f1801LdHgwGPDjtfZsNJM = new Runnable() { // from class: androidx.appcompat.widget.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
        @Override // java.lang.Runnable
        public final void run() {
            this.f1821hKqkFVOX.m1616RSAaYb();
        }
    };

    public TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f1803hKqkFVOX = view;
        this.f1800EcrQTnpuWeUz = charSequence;
        this.f1796VOXoBRSAa = ViewConfigurationCompat.m5127qkFVOXoBRSAaY(ViewConfiguration.get(view.getContext()));
        m1618ixm();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m1613jtfZsNJMlC(TooltipCompatHandler tooltipCompatHandler) {
        TooltipCompatHandler tooltipCompatHandler2 = f1793Cixm;
        if (tooltipCompatHandler2 != null) {
            tooltipCompatHandler2.m1615EcrQTnpuWeUzy();
        }
        f1793Cixm = tooltipCompatHandler;
        if (tooltipCompatHandler != null) {
            tooltipCompatHandler.m1620oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m1614qkFVOXoBRSAaY(View view, CharSequence charSequence) {
        TooltipCompatHandler tooltipCompatHandler = f1793Cixm;
        if (tooltipCompatHandler != null && tooltipCompatHandler.f1803hKqkFVOX == view) {
            m1613jtfZsNJMlC(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new TooltipCompatHandler(view, charSequence);
            return;
        }
        TooltipCompatHandler tooltipCompatHandler2 = f1792XoBRSAaYbLdHgw;
        if (tooltipCompatHandler2 != null && tooltipCompatHandler2.f1803hKqkFVOX == view) {
            tooltipCompatHandler2.m1616RSAaYb();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1794lCixm != null && this.f1799ZsNJMlCixm) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1803hKqkFVOX.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m1618ixm();
                m1616RSAaYb();
            }
        } else if (this.f1803hKqkFVOX.isEnabled() && this.f1794lCixm == null && m1617lCixm(motionEvent)) {
            m1613jtfZsNJMlC(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1802jtfZsNJMlC = view.getWidth() / 2;
        this.f1798zyhKqkFVO = view.getHeight() / 2;
        m1619puWeUzyhK(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m1616RSAaYb();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m1615EcrQTnpuWeUzy() {
        this.f1803hKqkFVOX.removeCallbacks(this.f1797RSAaY);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m1616RSAaYb() {
        if (f1792XoBRSAaYbLdHgw == this) {
            f1792XoBRSAaYbLdHgw = null;
            TooltipPopup tooltipPopup = this.f1794lCixm;
            if (tooltipPopup != null) {
                tooltipPopup.m1623ixm();
                this.f1794lCixm = null;
                m1618ixm();
                this.f1803hKqkFVOX.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1793Cixm == this) {
            m1613jtfZsNJMlC(null);
        }
        this.f1803hKqkFVOX.removeCallbacks(this.f1801LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m1617lCixm(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.f1795EcrQTnpuWeU && Math.abs(x - this.f1802jtfZsNJMlC) <= this.f1796VOXoBRSAa && Math.abs(y - this.f1798zyhKqkFVO) <= this.f1796VOXoBRSAa) {
            return false;
        }
        this.f1802jtfZsNJMlC = x;
        this.f1798zyhKqkFVO = y;
        this.f1795EcrQTnpuWeU = false;
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m1618ixm() {
        this.f1795EcrQTnpuWeU = true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1619puWeUzyhK(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (this.f1803hKqkFVOX.isAttachedToWindow()) {
            m1613jtfZsNJMlC(null);
            TooltipCompatHandler tooltipCompatHandler = f1792XoBRSAaYbLdHgw;
            if (tooltipCompatHandler != null) {
                tooltipCompatHandler.m1616RSAaYb();
            }
            f1792XoBRSAaYbLdHgw = this;
            this.f1799ZsNJMlCixm = z;
            TooltipPopup tooltipPopup = new TooltipPopup(this.f1803hKqkFVOX.getContext());
            this.f1794lCixm = tooltipPopup;
            tooltipPopup.m1625oBRSAaY(this.f1803hKqkFVOX, this.f1802jtfZsNJMlC, this.f1798zyhKqkFVO, this.f1799ZsNJMlCixm, this.f1800EcrQTnpuWeUz);
            this.f1803hKqkFVOX.addOnAttachStateChangeListener(this);
            if (this.f1799ZsNJMlCixm) {
                j2 = 2500;
            } else {
                if ((ViewCompat.m4953XoBRSAaYbLdHgw(this.f1803hKqkFVOX) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.f1803hKqkFVOX.removeCallbacks(this.f1801LdHgwGPDjtfZsNJM);
            this.f1803hKqkFVOX.postDelayed(this.f1801LdHgwGPDjtfZsNJM, j2);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m1620oBRSAaY() {
        this.f1803hKqkFVOX.postDelayed(this.f1797RSAaY, ViewConfiguration.getLongPressTimeout());
    }
}
