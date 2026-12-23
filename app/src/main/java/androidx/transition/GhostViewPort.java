package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
class GhostViewPort extends ViewGroup implements GhostView {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final View f14892VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f14893RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public View f14894EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Matrix f14895LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ViewTreeObserver.OnPreDrawListener f14896jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ViewGroup f14897hKqkFVOX;

    public GhostViewPort(View view) {
        super(view.getContext());
        this.f14896jtfZsNJMlC = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.GhostViewPort.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                View view2;
                GhostViewPort.this.postInvalidateOnAnimation();
                GhostViewPort ghostViewPort = GhostViewPort.this;
                ViewGroup viewGroup = ghostViewPort.f14897hKqkFVOX;
                if (viewGroup == null || (view2 = ghostViewPort.f14894EcrQTnpuWeUz) == null) {
                    return true;
                }
                viewGroup.endViewTransition(view2);
                GhostViewPort.this.f14897hKqkFVOX.postInvalidateOnAnimation();
                GhostViewPort ghostViewPort2 = GhostViewPort.this;
                ghostViewPort2.f14897hKqkFVOX = null;
                ghostViewPort2.f14894EcrQTnpuWeUz = null;
                return true;
            }
        };
        this.f14892VOXoBRSAa = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static GhostViewPort m15056EcrQTnpuWeUzy(View view, ViewGroup viewGroup, Matrix matrix) {
        int i;
        GhostViewHolder ghostViewHolder;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        GhostViewHolder ghostViewHolderM15043EcrQTnpuWeUzy = GhostViewHolder.m15043EcrQTnpuWeUzy(viewGroup);
        GhostViewPort ghostViewPortM15061oBRSAaY = m15061oBRSAaY(view);
        if (ghostViewPortM15061oBRSAaY == null || (ghostViewHolder = (GhostViewHolder) ghostViewPortM15061oBRSAaY.getParent()) == ghostViewHolderM15043EcrQTnpuWeUzy) {
            i = 0;
        } else {
            i = ghostViewPortM15061oBRSAaY.f14893RSAaY;
            ghostViewHolder.removeView(ghostViewPortM15061oBRSAaY);
            ghostViewPortM15061oBRSAaY = null;
        }
        if (ghostViewPortM15061oBRSAaY == null) {
            if (matrix == null) {
                matrix = new Matrix();
                m15058ixm(view, viewGroup, matrix);
            }
            ghostViewPortM15061oBRSAaY = new GhostViewPort(view);
            ghostViewPortM15061oBRSAaY.m15062puWeUzyhK(matrix);
            if (ghostViewHolderM15043EcrQTnpuWeUzy == null) {
                ghostViewHolderM15043EcrQTnpuWeUzy = new GhostViewHolder(viewGroup);
            } else {
                ghostViewHolderM15043EcrQTnpuWeUzy.m15049qkFVOXoBRSAaY();
            }
            m15057RSAaYb(viewGroup, ghostViewHolderM15043EcrQTnpuWeUzy);
            m15057RSAaYb(viewGroup, ghostViewPortM15061oBRSAaY);
            ghostViewHolderM15043EcrQTnpuWeUzy.m15048zyhKqkFVOX(ghostViewPortM15061oBRSAaY);
            ghostViewPortM15061oBRSAaY.f14893RSAaY = i;
        } else if (matrix != null) {
            ghostViewPortM15061oBRSAaY.m15062puWeUzyhK(matrix);
        }
        ghostViewPortM15061oBRSAaY.f14893RSAaY++;
        return ghostViewPortM15061oBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15057RSAaYb(View view, View view2) {
        ViewUtils.m15192oBRSAaY(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m15058ixm(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        ViewUtils.m15188puWeUzyhK(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        ViewUtils.m15186lCixm(viewGroup, matrix);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m15059jtfZsNJMlC(View view) {
        GhostViewPort ghostViewPortM15061oBRSAaY = m15061oBRSAaY(view);
        if (ghostViewPortM15061oBRSAaY != null) {
            int i = ghostViewPortM15061oBRSAaY.f14893RSAaY - 1;
            ghostViewPortM15061oBRSAaY.f14893RSAaY = i;
            if (i <= 0) {
                ((GhostViewHolder) ghostViewPortM15061oBRSAaY.getParent()).removeView(ghostViewPortM15061oBRSAaY);
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m15060qkFVOXoBRSAaY(View view, GhostViewPort ghostViewPort) {
        view.setTag(R.id.ghost_view, ghostViewPort);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static GhostViewPort m15061oBRSAaY(View view) {
        return (GhostViewPort) view.getTag(R.id.ghost_view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15060qkFVOXoBRSAaY(this.f14892VOXoBRSAa, this);
        this.f14892VOXoBRSAa.getViewTreeObserver().addOnPreDrawListener(this.f14896jtfZsNJMlC);
        ViewUtils.m15191qkFVOXoBRSAaY(this.f14892VOXoBRSAa, 4);
        if (this.f14892VOXoBRSAa.getParent() != null) {
            ((View) this.f14892VOXoBRSAa.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f14892VOXoBRSAa.getViewTreeObserver().removeOnPreDrawListener(this.f14896jtfZsNJMlC);
        ViewUtils.m15191qkFVOXoBRSAaY(this.f14892VOXoBRSAa, 0);
        m15060qkFVOXoBRSAaY(this.f14892VOXoBRSAa, null);
        if (this.f14892VOXoBRSAa.getParent() != null) {
            ((View) this.f14892VOXoBRSAa.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        CanvasUtils.m14968zyhKqkFVOX(canvas, true);
        canvas.setMatrix(this.f14895LdHgwGPDjtfZsNJM);
        ViewUtils.m15191qkFVOXoBRSAaY(this.f14892VOXoBRSAa, 0);
        this.f14892VOXoBRSAa.invalidate();
        ViewUtils.m15191qkFVOXoBRSAaY(this.f14892VOXoBRSAa, 4);
        drawChild(canvas, this.f14892VOXoBRSAa, getDrawingTime());
        CanvasUtils.m14968zyhKqkFVOX(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (m15061oBRSAaY(this.f14892VOXoBRSAa) == this) {
            ViewUtils.m15191qkFVOXoBRSAaY(this.f14892VOXoBRSAa, i == 0 ? 4 : 0);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m15062puWeUzyhK(Matrix matrix) {
        this.f14895LdHgwGPDjtfZsNJM = matrix;
    }

    @Override // androidx.transition.GhostView
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15042zyhKqkFVOX(ViewGroup viewGroup, View view) {
        this.f14897hKqkFVOX = viewGroup;
        this.f14894EcrQTnpuWeUz = view;
    }
}
