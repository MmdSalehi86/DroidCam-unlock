package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static TimeInterpolator f13921DjtfZsNJMl;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ArrayList f13928puWeUzyhK = new ArrayList();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ArrayList f13925lCixm = new ArrayList();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ArrayList f13923fZsNJMl = new ArrayList();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ArrayList f13929YbLdHgwGPDjtfZsN = new ArrayList();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public ArrayList f13922DjtfZs = new ArrayList();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ArrayList f13927qkFVOXoB = new ArrayList();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ArrayList f13930zyhKq = new ArrayList();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ArrayList f13926RSAaYbLdHgwGP = new ArrayList();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ArrayList f13924EcrQTnpuWeU = new ArrayList();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ArrayList f13932zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ArrayList f13931OXoBRSAaYbL = new ArrayList();

    public static class MoveInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13967EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13968RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13969ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public RecyclerView.ViewHolder f13970zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f13971oBRSAaY;

        public MoveInfo(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.f13970zyhKqkFVOX = viewHolder;
            this.f13967EcrQTnpuWeUzy = i;
            this.f13969ixm = i2;
            this.f13968RSAaYb = i3;
            this.f13971oBRSAaY = i4;
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m13852vIEcrQTnpuWeU(RecyclerView.ViewHolder viewHolder) {
        if (f13921DjtfZsNJMl == null) {
            f13921DjtfZsNJMl = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(f13921DjtfZsNJMl);
        mo13853fZsNJMl(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void mo13853fZsNJMl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.f13923fZsNJMl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((MoveInfo) this.f13923fZsNJMl.get(size)).f13970zyhKqkFVOX == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m14597lCixm(viewHolder);
                this.f13923fZsNJMl.remove(size);
            }
        }
        m13857LdHgwGPDjtfZ(this.f13929YbLdHgwGPDjtfZsN, viewHolder);
        if (this.f13928puWeUzyhK.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m14600EcrQTnpuWeU(viewHolder);
        }
        if (this.f13925lCixm.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m14601RSAaY(viewHolder);
        }
        for (int size2 = this.f13930zyhKq.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f13930zyhKq.get(size2);
            m13857LdHgwGPDjtfZ(arrayList, viewHolder);
            if (arrayList.isEmpty()) {
                this.f13930zyhKq.remove(size2);
            }
        }
        for (int size3 = this.f13927qkFVOXoB.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f13927qkFVOXoB.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((MoveInfo) arrayList2.get(size4)).f13970zyhKqkFVOX == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m14597lCixm(viewHolder);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f13927qkFVOXoB.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f13922DjtfZs.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f13922DjtfZs.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                m14601RSAaY(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.f13922DjtfZs.remove(size5);
                }
            }
        }
        this.f13932zyhKqkFVOX.remove(viewHolder);
        this.f13926RSAaYbLdHgwGP.remove(viewHolder);
        this.f13931OXoBRSAaYbL.remove(viewHolder);
        this.f13924EcrQTnpuWeU.remove(viewHolder);
        m13868Cixm();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean mo13854EcrQTnpuWeU() {
        return (this.f13925lCixm.isEmpty() && this.f13929YbLdHgwGPDjtfZsN.isEmpty() && this.f13923fZsNJMl.isEmpty() && this.f13928puWeUzyhK.isEmpty() && this.f13924EcrQTnpuWeU.isEmpty() && this.f13932zyhKqkFVOX.isEmpty() && this.f13926RSAaYbLdHgwGP.isEmpty() && this.f13931OXoBRSAaYbL.isEmpty() && this.f13927qkFVOXoB.isEmpty() && this.f13922DjtfZs.isEmpty() && this.f13930zyhKq.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m13855zyhKq(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f13926RSAaYbLdHgwGP.add(viewHolder);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m14363DjtfZs()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.m14601RSAaY(viewHolder);
                DefaultItemAnimator.this.f13926RSAaYbLdHgwGP.remove(viewHolder);
                DefaultItemAnimator.this.m13868Cixm();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m14610LdHgwGPDjtfZsNJM(viewHolder);
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean mo13856VOXoBRSAa(RecyclerView.ViewHolder viewHolder) {
        m13852vIEcrQTnpuWeU(viewHolder);
        this.f13928puWeUzyhK.add(viewHolder);
        return true;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m13857LdHgwGPDjtfZ(List list, RecyclerView.ViewHolder viewHolder) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = (ChangeInfo) list.get(size);
            if (m13861YbLdHgwG(changeInfo, viewHolder) && changeInfo.f13964zyhKqkFVOX == null && changeInfo.f13961EcrQTnpuWeUzy == null) {
                list.remove(changeInfo);
            }
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m13858x6428a58a(final RecyclerView.ViewHolder viewHolder) {
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f13932zyhKqkFVOX.add(viewHolder);
        viewPropertyAnimatorAnimate.setDuration(m14369RSAaYbLdHgwGP()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.m14600EcrQTnpuWeU(viewHolder);
                DefaultItemAnimator.this.f13932zyhKqkFVOX.remove(viewHolder);
                DefaultItemAnimator.this.m13868Cixm();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m14608Cixm(viewHolder);
            }
        }).start();
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m13859YbLdHgwGPDjtfZsN(final ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f13964zyhKqkFVOX;
        final View view = viewHolder == null ? null : viewHolder.itemView;
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f13961EcrQTnpuWeUzy;
        final View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(m14370qkFVOXoB());
            this.f13931OXoBRSAaYbL.add(changeInfo.f13964zyhKqkFVOX);
            duration.translationX(changeInfo.f13966oBRSAaY - changeInfo.f13963ixm);
            duration.translationY(changeInfo.f13965jtfZsNJMlC - changeInfo.f13962RSAaYb);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m14612jtfZsNJMlC(changeInfo.f13964zyhKqkFVOX, true);
                    DefaultItemAnimator.this.f13931OXoBRSAaYbL.remove(changeInfo.f13964zyhKqkFVOX);
                    DefaultItemAnimator.this.m13868Cixm();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m14603zyhKqkFVO(changeInfo.f13964zyhKqkFVOX, true);
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f13931OXoBRSAaYbL.add(changeInfo.f13961EcrQTnpuWeUzy);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m14370qkFVOXoB()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.m14612jtfZsNJMlC(changeInfo.f13961EcrQTnpuWeUzy, false);
                    DefaultItemAnimator.this.f13931OXoBRSAaYbL.remove(changeInfo.f13961EcrQTnpuWeUzy);
                    DefaultItemAnimator.this.m13868Cixm();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.m14603zyhKqkFVO(changeInfo.f13961EcrQTnpuWeUzy, false);
                }
            }).start();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean mo13860EcrQTnpuWeUz(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        m13852vIEcrQTnpuWeU(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m14597lCixm(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f13923fZsNJMl.add(new MoveInfo(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final boolean m13861YbLdHgwG(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (changeInfo.f13961EcrQTnpuWeUzy == viewHolder) {
            changeInfo.f13961EcrQTnpuWeUzy = null;
        } else {
            if (changeInfo.f13964zyhKqkFVOX != viewHolder) {
                return false;
            }
            changeInfo.f13964zyhKqkFVOX = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        m14612jtfZsNJMlC(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo13862YbLdHgwGPDjtfZsN() {
        int size = this.f13923fZsNJMl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = (MoveInfo) this.f13923fZsNJMl.get(size);
            View view = moveInfo.f13970zyhKqkFVOX.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m14597lCixm(moveInfo.f13970zyhKqkFVOX);
            this.f13923fZsNJMl.remove(size);
        }
        for (int size2 = this.f13928puWeUzyhK.size() - 1; size2 >= 0; size2--) {
            m14600EcrQTnpuWeU((RecyclerView.ViewHolder) this.f13928puWeUzyhK.get(size2));
            this.f13928puWeUzyhK.remove(size2);
        }
        int size3 = this.f13925lCixm.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.f13925lCixm.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            m14601RSAaY(viewHolder);
            this.f13925lCixm.remove(size3);
        }
        for (int size4 = this.f13929YbLdHgwGPDjtfZsN.size() - 1; size4 >= 0; size4--) {
            m13869tfZsNJMlCixm((ChangeInfo) this.f13929YbLdHgwGPDjtfZsN.get(size4));
        }
        this.f13929YbLdHgwGPDjtfZsN.clear();
        if (mo13854EcrQTnpuWeU()) {
            for (int size5 = this.f13927qkFVOXoB.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f13927qkFVOXoB.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = (MoveInfo) arrayList.get(size6);
                    View view2 = moveInfo2.f13970zyhKqkFVOX.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m14597lCixm(moveInfo2.f13970zyhKqkFVOX);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f13927qkFVOXoB.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f13922DjtfZs.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f13922DjtfZs.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) arrayList2.get(size8);
                    viewHolder2.itemView.setAlpha(1.0f);
                    m14601RSAaY(viewHolder2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f13922DjtfZs.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f13930zyhKq.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f13930zyhKq.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m13869tfZsNJMlCixm((ChangeInfo) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f13930zyhKq.remove(arrayList3);
                    }
                }
            }
            m13863ixm(this.f13932zyhKqkFVOX);
            m13863ixm(this.f13924EcrQTnpuWeU);
            m13863ixm(this.f13926RSAaYbLdHgwGP);
            m13863ixm(this.f13931OXoBRSAaYbL);
            m14365lCixm();
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m13863ixm(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.ViewHolder) list.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean mo13864AaYbLdHgwGPDjtfZ(RecyclerView.ViewHolder viewHolder) {
        m13852vIEcrQTnpuWeU(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.f13925lCixm.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo13865xm() {
        boolean zIsEmpty = this.f13928puWeUzyhK.isEmpty();
        boolean zIsEmpty2 = this.f13923fZsNJMl.isEmpty();
        boolean zIsEmpty3 = this.f13929YbLdHgwGPDjtfZsN.isEmpty();
        boolean zIsEmpty4 = this.f13925lCixm.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.f13928puWeUzyhK;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m13858x6428a58a((RecyclerView.ViewHolder) obj);
        }
        this.f13928puWeUzyhK.clear();
        if (!zIsEmpty2) {
            final ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f13923fZsNJMl);
            this.f13927qkFVOXoB.add(arrayList2);
            this.f13923fZsNJMl.clear();
            Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList3 = arrayList2;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        MoveInfo moveInfo = (MoveInfo) obj2;
                        DefaultItemAnimator.this.m13867Cixm(moveInfo.f13970zyhKqkFVOX, moveInfo.f13967EcrQTnpuWeUzy, moveInfo.f13969ixm, moveInfo.f13968RSAaYb, moveInfo.f13971oBRSAaY);
                    }
                    arrayList2.clear();
                    DefaultItemAnimator.this.f13927qkFVOXoB.remove(arrayList2);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                ViewCompat.m4938(((MoveInfo) arrayList2.get(0)).f13970zyhKqkFVOX.itemView, runnable, m14369RSAaYbLdHgwGP());
            }
        }
        if (!zIsEmpty3) {
            final ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f13929YbLdHgwGPDjtfZsN);
            this.f13930zyhKq.add(arrayList3);
            this.f13929YbLdHgwGPDjtfZsN.clear();
            Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList4 = arrayList3;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        DefaultItemAnimator.this.m13859YbLdHgwGPDjtfZsN((ChangeInfo) obj2);
                    }
                    arrayList3.clear();
                    DefaultItemAnimator.this.f13930zyhKq.remove(arrayList3);
                }
            };
            if (zIsEmpty) {
                runnable2.run();
            } else {
                ViewCompat.m4938(((ChangeInfo) arrayList3.get(0)).f13964zyhKqkFVOX.itemView, runnable2, m14369RSAaYbLdHgwGP());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        final ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.f13925lCixm);
        this.f13922DjtfZs.add(arrayList4);
        this.f13925lCixm.clear();
        Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList5 = arrayList4;
                int size2 = arrayList5.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    DefaultItemAnimator.this.m13855zyhKq((RecyclerView.ViewHolder) obj2);
                }
                arrayList4.clear();
                DefaultItemAnimator.this.f13922DjtfZs.remove(arrayList4);
            }
        };
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnable3.run();
        } else {
            ViewCompat.m4938(((RecyclerView.ViewHolder) arrayList4.get(0)).itemView, runnable3, (!zIsEmpty ? m14369RSAaYbLdHgwGP() : 0L) + Math.max(!zIsEmpty2 ? m14375zyhKq() : 0L, zIsEmpty3 ? 0L : m14370qkFVOXoB()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean mo13866qkFVOXoBRSAaY(RecyclerView.ViewHolder viewHolder, List list) {
        return !list.isEmpty() || super.mo13866qkFVOXoBRSAaY(viewHolder, list);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m13867Cixm(final RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        final View view = viewHolder.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f13924EcrQTnpuWeU.add(viewHolder);
        viewPropertyAnimatorAnimate.setDuration(m14375zyhKq()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.m14597lCixm(viewHolder);
                DefaultItemAnimator.this.f13924EcrQTnpuWeU.remove(viewHolder);
                DefaultItemAnimator.this.m13868Cixm();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.m14605ZsNJMlCixm(viewHolder);
            }
        }).start();
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m13868Cixm() {
        if (mo13854EcrQTnpuWeU()) {
            return;
        }
        m14365lCixm();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m13869tfZsNJMlCixm(ChangeInfo changeInfo) {
        RecyclerView.ViewHolder viewHolder = changeInfo.f13964zyhKqkFVOX;
        if (viewHolder != null) {
            m13861YbLdHgwG(changeInfo, viewHolder);
        }
        RecyclerView.ViewHolder viewHolder2 = changeInfo.f13961EcrQTnpuWeUzy;
        if (viewHolder2 != null) {
            m13861YbLdHgwG(changeInfo, viewHolder2);
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean mo13870hKqkFVOX(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return mo13860EcrQTnpuWeUz(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        m13852vIEcrQTnpuWeU(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            m13852vIEcrQTnpuWeU(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.f13929YbLdHgwGPDjtfZsN.add(new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    public static class ChangeInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView.ViewHolder f13961EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13962RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13963ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public RecyclerView.ViewHolder f13964zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f13965jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f13966oBRSAaY;

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.f13964zyhKqkFVOX = viewHolder;
            this.f13961EcrQTnpuWeUzy = viewHolder2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f13964zyhKqkFVOX + ", newHolder=" + this.f13961EcrQTnpuWeUzy + ", fromX=" + this.f13963ixm + ", fromY=" + this.f13962RSAaYb + ", toX=" + this.f13966oBRSAaY + ", toY=" + this.f13965jtfZsNJMlC + '}';
        }

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this(viewHolder, viewHolder2);
            this.f13963ixm = i;
            this.f13962RSAaYb = i2;
            this.f13966oBRSAaY = i3;
            this.f13965jtfZsNJMlC = i4;
        }
    }
}
