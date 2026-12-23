package androidx.recyclerview.widget;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes.dex */
public abstract class SnapHelper extends RecyclerView.OnFlingListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Scroller f14420EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final RecyclerView.OnScrollListener f14421ixm = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.SnapHelper.1

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f14424zyhKqkFVOX = false;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13925EcrQTnpuWeUzy(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f14424zyhKqkFVOX = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14498zyhKqkFVOX(RecyclerView recyclerView, int i) {
            super.mo14498zyhKqkFVOX(recyclerView, i);
            if (i == 0 && this.f14424zyhKqkFVOX) {
                this.f14424zyhKqkFVOX = false;
                SnapHelper.this.m14614DjtfZs();
            }
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public RecyclerView f14422zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m14613EcrQTnpuWeUzy(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f14422zyhKqkFVOX;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m14619qkFVOXoBRSAaY();
        }
        this.f14422zyhKqkFVOX = recyclerView;
        if (recyclerView != null) {
            m14616fZsNJMl();
            this.f14420EcrQTnpuWeUzy = new Scroller(this.f14422zyhKqkFVOX.getContext(), new DecelerateInterpolator());
            m14614DjtfZs();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m14614DjtfZs() {
        RecyclerView.LayoutManager layoutManager;
        View viewMo14164puWeUzyhK;
        RecyclerView recyclerView = this.f14422zyhKqkFVOX;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo14164puWeUzyhK = mo14164puWeUzyhK(layoutManager)) == null) {
            return;
        }
        int[] iArrMo14163ixm = mo14163ixm(layoutManager, viewMo14164puWeUzyhK);
        int i = iArrMo14163ixm[0];
        if (i == 0 && iArrMo14163ixm[1] == 0) {
            return;
        }
        this.f14422zyhKqkFVOX.m14345ixm(i, iArrMo14163ixm[1]);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int[] m14615RSAaYb(int i, int i2) {
        this.f14420EcrQTnpuWeUzy.fling(0, 0, i, i2, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE);
        return new int[]{this.f14420EcrQTnpuWeUzy.getFinalX(), this.f14420EcrQTnpuWeUzy.getFinalY()};
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m14616fZsNJMl() {
        if (this.f14422zyhKqkFVOX.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f14422zyhKqkFVOX.m14308YbLdHgwGPDjtfZsN(this.f14421ixm);
        this.f14422zyhKqkFVOX.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract int mo14160lCixm(RecyclerView.LayoutManager layoutManager, int i, int i2);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract int[] mo14163ixm(RecyclerView.LayoutManager layoutManager, View view);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract View mo14164puWeUzyhK(RecyclerView.LayoutManager layoutManager);

    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo14497zyhKqkFVOX(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.f14422zyhKqkFVOX.getLayoutManager();
        if (layoutManager == null || this.f14422zyhKqkFVOX.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f14422zyhKqkFVOX.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m14617YbLdHgwGPDjtfZsN(layoutManager, i, i2);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m14617YbLdHgwGPDjtfZsN(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        RecyclerView.SmoothScroller smoothScrollerMo14218oBRSAaY;
        int iMo14160lCixm;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (smoothScrollerMo14218oBRSAaY = mo14218oBRSAaY(layoutManager)) == null || (iMo14160lCixm = mo14160lCixm(layoutManager, i, i2)) == -1) {
            return false;
        }
        smoothScrollerMo14218oBRSAaY.m14559EcrQTnpuWeU(iMo14160lCixm);
        layoutManager.m14477ZsNJMlCi(smoothScrollerMo14218oBRSAaY);
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public LinearSmoothScroller m14618jtfZsNJMlC(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.f14422zyhKqkFVOX.getContext()) { // from class: androidx.recyclerview.widget.SnapHelper.2
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
                public void mo14150RSAaYbLdHgwGP(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    SnapHelper snapHelper = SnapHelper.this;
                    RecyclerView recyclerView = snapHelper.f14422zyhKqkFVOX;
                    if (recyclerView == null) {
                        return;
                    }
                    int[] iArrMo14163ixm = snapHelper.mo14163ixm(recyclerView.getLayoutManager(), view);
                    int i = iArrMo14163ixm[0];
                    int i2 = iArrMo14163ixm[1];
                    int iM14148sNJMlCixm = m14148sNJMlCixm(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iM14148sNJMlCixm > 0) {
                        action.m14571RSAaYb(i, i2, iM14148sNJMlCixm, this.f14178fZsNJMl);
                    }
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
                public float mo14157xm(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m14619qkFVOXoBRSAaY() {
        this.f14422zyhKqkFVOX.m14328DjtfZsNJ(this.f14421ixm);
        this.f14422zyhKqkFVOX.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public RecyclerView.SmoothScroller mo14218oBRSAaY(RecyclerView.LayoutManager layoutManager) {
        return m14618jtfZsNJMlC(layoutManager);
    }
}
