package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f49019EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f49023ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ViewDragHelper f49025zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f49028oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f49020RSAaYb = 0.0f;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f49026jtfZsNJMlC = 2;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f49027qkFVOXoBRSAaY = 0.5f;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f49024puWeUzyhK = 0.0f;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float f49022lCixm = 0.5f;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ViewDragHelper.Callback f49021fZsNJMl = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements AccessibilityViewCommand {
        public EcrQTnpuWeUzy() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            if (!SwipeDismissBehavior.this.mo45754lCixm(view)) {
                return false;
            }
            boolean z = view.getLayoutDirection() == 1;
            int i = SwipeDismissBehavior.this.f49026jtfZsNJMlC;
            ViewCompat.m4964YbLdHgwGPDjtfZsN(view, (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final boolean f49031EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final View f49032hKqkFVOX;

        public ixm(View view, boolean z) {
            this.f49032hKqkFVOX = view;
            this.f49031EcrQTnpuWeUz = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper viewDragHelper = SwipeDismissBehavior.this.f49025zyhKqkFVOX;
            if (viewDragHelper != null && viewDragHelper.m5795qkFVOXoB(true)) {
                this.f49032hKqkFVOX.postOnAnimation(this);
            } else if (this.f49031EcrQTnpuWeUz) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f49033EcrQTnpuWeUzy = -1;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f49035zyhKqkFVOX;

        public zyhKqkFVOX() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo5815EcrQTnpuWeUzy(View view, int i, int i2) {
            return view.getTop();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo5816DjtfZs(View view, float f, float f2) {
            int i;
            boolean z;
            this.f49033EcrQTnpuWeUzy = -1;
            int width = view.getWidth();
            if (m45760zyhKq(view, f)) {
                if (f >= 0.0f) {
                    int left = view.getLeft();
                    int i2 = this.f49035zyhKqkFVOX;
                    if (left < i2) {
                        i = this.f49035zyhKqkFVOX - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.f49035zyhKqkFVOX - width;
                }
                z = true;
            } else {
                i = this.f49035zyhKqkFVOX;
                z = false;
            }
            if (SwipeDismissBehavior.this.f49025zyhKqkFVOX.m5800YbLdHgw(i, view.getTop())) {
                view.postOnAnimation(new ixm(view, z));
            } else if (z) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo5817RSAaYb(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo5818fZsNJMl(int i) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo5819lCixm(View view, int i) {
            this.f49033EcrQTnpuWeUzy = i;
            this.f49035zyhKqkFVOX = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f49023ixm = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f49023ixm = false;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public boolean mo5820qkFVOXoB(View view, int i) {
            int i2 = this.f49033EcrQTnpuWeUzy;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo45754lCixm(view);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo5823zyhKqkFVOX(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = view.getLayoutDirection() == 1;
            int i3 = SwipeDismissBehavior.this.f49026jtfZsNJMlC;
            if (i3 == 0) {
                if (z) {
                    width = this.f49035zyhKqkFVOX - view.getWidth();
                    width2 = this.f49035zyhKqkFVOX;
                } else {
                    width = this.f49035zyhKqkFVOX;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.f49035zyhKqkFVOX - view.getWidth();
                width2 = view.getWidth() + this.f49035zyhKqkFVOX;
            } else if (z) {
                width = this.f49035zyhKqkFVOX;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f49035zyhKqkFVOX - view.getWidth();
                width2 = this.f49035zyhKqkFVOX;
            }
            return SwipeDismissBehavior.m45750EcrQTnpuWeU(width, i, width2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo5824YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f49024puWeUzyhK;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f49022lCixm;
            float fAbs = Math.abs(i - this.f49035zyhKqkFVOX);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m45753ZsNJMlCixm(0.0f, 1.0f - SwipeDismissBehavior.m45751XoBRSAaYbLdHgw(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final boolean m45760zyhKq(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.f49035zyhKqkFVOX) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f49027qkFVOXoBRSAaY);
            }
            boolean z = view.getLayoutDirection() == 1;
            int i = SwipeDismissBehavior.this.f49026jtfZsNJMlC;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    return f < 0.0f;
                }
                return f > 0.0f;
            }
            if (i == 1) {
                if (z) {
                    return f > 0.0f;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int m45750EcrQTnpuWeU(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static float m45751XoBRSAaYbLdHgw(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static float m45753ZsNJMlCixm(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean zMo3449DjtfZs = super.mo3449DjtfZs(coordinatorLayout, view, i);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            m45755OXoBRS(view);
        }
        return zMo3449DjtfZs;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean mo45754lCixm(View view) {
        return true;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m45755OXoBRS(View view) {
        ViewCompat.m4966Cixm(view, 1048576);
        if (mo45754lCixm(view)) {
            ViewCompat.m4958SAaYbLdH(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5563hKqkFVOX, null, new EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m45756eUzyhK(float f) {
        this.f49022lCixm = m45753ZsNJMlCixm(0.0f, f, 1.0f);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m45757OXoBRSAa(float f) {
        this.f49024puWeUzyhK = m45753ZsNJMlCixm(0.0f, f, 1.0f);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m45758Cixm(ViewGroup viewGroup) {
        if (this.f49025zyhKqkFVOX == null) {
            this.f49025zyhKqkFVOX = this.f49028oBRSAaY ? ViewDragHelper.m5774zyhKq(viewGroup, this.f49020RSAaYb, this.f49021fZsNJMl) : ViewDragHelper.m5773RSAaYbLdHgwGP(viewGroup, this.f49021fZsNJMl);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m45759YbLdHgw(int i) {
        this.f49026jtfZsNJMlC = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM3433EcrQTnpuWeUz = this.f49019EcrQTnpuWeUzy;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM3433EcrQTnpuWeUz = coordinatorLayout.m3433EcrQTnpuWeUz(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f49019EcrQTnpuWeUzy = zM3433EcrQTnpuWeUz;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f49019EcrQTnpuWeUzy = false;
        }
        if (zM3433EcrQTnpuWeUz) {
            m45758Cixm(coordinatorLayout);
            if (!this.f49023ixm && this.f49025zyhKqkFVOX.m5782OXoBRS(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f49025zyhKqkFVOX == null) {
            return false;
        }
        if (this.f49023ixm && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f49025zyhKqkFVOX.m5777lCixm(motionEvent);
        return true;
    }
}
