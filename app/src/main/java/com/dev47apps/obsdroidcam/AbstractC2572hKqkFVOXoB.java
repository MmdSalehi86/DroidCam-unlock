package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽇Ã㺝Ä㴞ïỳÝᜧhⱦôⰐKℛÏ㶞ÂᒌqᇲÍ㻊kᖹFᏟV㯩çᥱOẻÕ㸲Ø㣥XᑵÞ㘹öᲧÒᖁäᙋo㒪B㣝í㾊ü㓒ÎばÔ㖢ý, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2572hKqkFVOXoB extends AbstractC1306uq {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Runnable f23560RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public VelocityTracker f23561fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f23562lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f23563puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f23564jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f23565qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public OverScroller f23566oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽇Ã㺝Ä㴞ïỳÝᜧhⱦôⰐKℛÏ㶞ÂᒌqᇲÍ㻊kᖹFᏟV㯩çᥱOẻÕ㸲Ø㣥XᑵÞ㘹öᲧÒᖁäᙋo㒪B㣝í㾊ü㓒ÎばÔ㖢ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final View f23568EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final CoordinatorLayout f23569hKqkFVOX;

        public zyhKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
            this.f23569hKqkFVOX = coordinatorLayout;
            this.f23568EcrQTnpuWeUz = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f23568EcrQTnpuWeUz == null || (overScroller = AbstractC2572hKqkFVOXoB.this.f23566oBRSAaY) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC2572hKqkFVOXoB.this.mo26048YbLdHgw(this.f23569hKqkFVOX, this.f23568EcrQTnpuWeUz);
                return;
            }
            AbstractC2572hKqkFVOXoB abstractC2572hKqkFVOXoB = AbstractC2572hKqkFVOXoB.this;
            abstractC2572hKqkFVOXoB.m26040xb13f1487(this.f23569hKqkFVOX, this.f23568EcrQTnpuWeUz, abstractC2572hKqkFVOXoB.f23566oBRSAaY.getCurrY());
            this.f23568EcrQTnpuWeUz.postOnAnimation(this);
        }
    }

    public AbstractC2572hKqkFVOXoB() {
        this.f23565qkFVOXoBRSAaY = -1;
        this.f23562lCixm = -1;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int m26040xb13f1487(CoordinatorLayout coordinatorLayout, View view, int i) {
        return mo26049VOXoBRSAaYb(coordinatorLayout, view, i, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final int m26041OXoBRS(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        return mo26049VOXoBRSAaYb(coordinatorLayout, view, mo26046OXoBRSAa() - i, i2, i3);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m26042EcrQTnpuWeU() {
        if (this.f23561fZsNJMl == null) {
            this.f23561fZsNJMl = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public abstract int mo26043XoBRSAaYbLdHgw(View view);

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public abstract int mo26044eUzyhK(View view);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public abstract boolean mo26045ZsNJMlCixm(View view);

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public abstract int mo26046OXoBRSAa();

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m26047Cixm(CoordinatorLayout coordinatorLayout, View view, int i, int i2, float f) {
        Runnable runnable = this.f23560RSAaYb;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f23560RSAaYb = null;
        }
        if (this.f23566oBRSAaY == null) {
            this.f23566oBRSAaY = new OverScroller(view.getContext());
        }
        this.f23566oBRSAaY.fling(0, mo21620zyhKqkFVO(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.f23566oBRSAaY.computeScrollOffset()) {
            mo26048YbLdHgw(coordinatorLayout, view);
            return false;
        }
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(coordinatorLayout, view);
        this.f23560RSAaYb = zyhkqkfvox;
        view.postOnAnimation(zyhkqkfvox);
        return true;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public abstract void mo26048YbLdHgw(CoordinatorLayout coordinatorLayout, View view);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f23562lCixm < 0) {
            this.f23562lCixm = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f23564jtfZsNJMlC) {
            int i = this.f23565qkFVOXoBRSAaY;
            if (i == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y - this.f23563puWeUzyhK) > this.f23562lCixm) {
                this.f23563puWeUzyhK = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f23565qkFVOXoBRSAaY = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = mo26045ZsNJMlCixm(view) && coordinatorLayout.m3433EcrQTnpuWeUz(view, x, y2);
            this.f23564jtfZsNJMlC = z;
            if (z) {
                this.f23563puWeUzyhK = y2;
                this.f23565qkFVOXoBRSAaY = motionEvent.getPointerId(0);
                m26042EcrQTnpuWeU();
                OverScroller overScroller = this.f23566oBRSAaY;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f23566oBRSAaY.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f23561fZsNJMl;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public abstract int mo26049VOXoBRSAaYb(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3);

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f23561fZsNJMl;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f23561fZsNJMl.computeCurrentVelocity(1000);
                m26047Cixm(coordinatorLayout, view, -mo26044eUzyhK(view), 0, this.f23561fZsNJMl.getYVelocity(this.f23565qkFVOXoBRSAaY));
                z = true;
            }
            this.f23564jtfZsNJMlC = false;
            this.f23565qkFVOXoBRSAaY = -1;
            velocityTracker = this.f23561fZsNJMl;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f23561fZsNJMl = null;
            }
            velocityTracker2 = this.f23561fZsNJMl;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f23564jtfZsNJMlC) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f23565qkFVOXoBRSAaY);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int i = this.f23563puWeUzyhK - y;
            this.f23563puWeUzyhK = y;
            m26041OXoBRS(coordinatorLayout, view, i, mo26043XoBRSAaYbLdHgw(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f23565qkFVOXoBRSAaY = motionEvent.getPointerId(i2);
                this.f23563puWeUzyhK = (int) (motionEvent.getY(i2) + 0.5f);
            }
        }
        z = false;
        velocityTracker2 = this.f23561fZsNJMl;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f23564jtfZsNJMlC || z;
        z = false;
        this.f23564jtfZsNJMlC = false;
        this.f23565qkFVOXoBRSAaY = -1;
        velocityTracker = this.f23561fZsNJMl;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f23561fZsNJMl = null;
        }
        velocityTracker2 = this.f23561fZsNJMl;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f23564jtfZsNJMlC) {
        }
    }

    public AbstractC2572hKqkFVOXoB(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23565qkFVOXoBRSAaY = -1;
        this.f23562lCixm = -1;
    }
}
