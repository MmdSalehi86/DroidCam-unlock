package androidx.recyclerview.widget;

import android.view.ViewGroup;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.lang.ref.WeakReference;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ConcatAdapterController implements NestedAdapterWrapper.Callback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ViewTypeStorage f13912EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final IdentityHashMap f13913RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public List f13914ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConcatAdapter f13915zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public WrapperAndLocalPosition f13916jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public List f13917oBRSAaY;

    public static class WrapperAndLocalPosition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13918EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f13919ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public NestedAdapterWrapper f13920zyhKqkFVOX;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo13827EcrQTnpuWeUzy(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2, Object obj) {
        this.f13915zyhKqkFVOX.notifyItemRangeChanged(i + m13832lCixm(nestedAdapterWrapper), i2, obj);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m13828DjtfZs(int i) {
        WrapperAndLocalPosition wrapperAndLocalPositionM13830fZsNJMl = m13830fZsNJMl(i);
        int iM14183ixm = wrapperAndLocalPositionM13830fZsNJMl.f13920zyhKqkFVOX.m14183ixm(wrapperAndLocalPositionM13830fZsNJMl.f13918EcrQTnpuWeUzy);
        m13851hKqkFVOX(wrapperAndLocalPositionM13830fZsNJMl);
        return iM14183ixm;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo13829RSAaYb(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        int iM13832lCixm = m13832lCixm(nestedAdapterWrapper);
        this.f13915zyhKqkFVOX.notifyItemMoved(i + iM13832lCixm, i2 + iM13832lCixm);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final WrapperAndLocalPosition m13830fZsNJMl(int i) {
        WrapperAndLocalPosition wrapperAndLocalPosition = this.f13916jtfZsNJMlC;
        if (wrapperAndLocalPosition.f13919ixm) {
            wrapperAndLocalPosition = new WrapperAndLocalPosition();
        } else {
            wrapperAndLocalPosition.f13919ixm = true;
        }
        int iM14184zyhKqkFVOX = i;
        for (NestedAdapterWrapper nestedAdapterWrapper : this.f13917oBRSAaY) {
            if (nestedAdapterWrapper.m14184zyhKqkFVOX() > iM14184zyhKqkFVOX) {
                wrapperAndLocalPosition.f13920zyhKqkFVOX = nestedAdapterWrapper;
                wrapperAndLocalPosition.f13918EcrQTnpuWeUzy = iM14184zyhKqkFVOX;
                break;
            }
            iM14184zyhKqkFVOX -= nestedAdapterWrapper.m14184zyhKqkFVOX();
        }
        if (wrapperAndLocalPosition.f13920zyhKqkFVOX != null) {
            return wrapperAndLocalPosition;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m13831EcrQTnpuWeU(RecyclerView recyclerView) {
        Iterator it = this.f13914ixm.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m13832lCixm(NestedAdapterWrapper nestedAdapterWrapper) {
        NestedAdapterWrapper nestedAdapterWrapper2;
        Iterator it = this.f13917oBRSAaY.iterator();
        int iM14184zyhKqkFVOX = 0;
        while (it.hasNext() && (nestedAdapterWrapper2 = (NestedAdapterWrapper) it.next()) != nestedAdapterWrapper) {
            iM14184zyhKqkFVOX += nestedAdapterWrapper2.m14184zyhKqkFVOX();
        }
        return iM14184zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean m13833lCixm(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f13913RSAaYb.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            boolean zOnFailedToRecycleView = nestedAdapterWrapper.f14213ixm.onFailedToRecycleView(viewHolder);
            this.f13913RSAaYb.remove(viewHolder);
            return zOnFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m13834sNJMlCixm(RecyclerView.ViewHolder viewHolder) {
        m13836RSAaYbLdHgwGP(viewHolder).f14213ixm.onViewDetachedFromWindow(viewHolder);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public RecyclerView.ViewHolder m13835DjtfZsNJMl(ViewGroup viewGroup, int i) {
        return this.f13912EcrQTnpuWeUzy.mo14762zyhKqkFVOX(i).m14185oBRSAaY(viewGroup, i);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m13837qkFVOXoB(RecyclerView.Adapter adapter, RecyclerView.ViewHolder viewHolder, int i) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f13913RSAaYb.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            return -1;
        }
        int iM13832lCixm = i - m13832lCixm(nestedAdapterWrapper);
        int itemCount = nestedAdapterWrapper.f14213ixm.getItemCount();
        if (iM13832lCixm >= 0 && iM13832lCixm < itemCount) {
            return nestedAdapterWrapper.f14213ixm.findRelativeAdapterPositionIn(adapter, viewHolder, iM13832lCixm);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + iM13832lCixm + " which is out of bounds for the adapter with size " + itemCount + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + viewHolder + "adapter:" + adapter);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m13838ixm(RecyclerView recyclerView) {
        for (int size = this.f13914ixm.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) this.f13914ixm.get(size);
            if (weakReference.get() != null) {
                if (weakReference.get() == recyclerView) {
                    this.f13914ixm.remove(size);
                    break;
                }
            } else {
                this.f13914ixm.remove(size);
            }
        }
        Iterator it = this.f13917oBRSAaY.iterator();
        while (it.hasNext()) {
            ((NestedAdapterWrapper) it.next()).f14213ixm.onDetachedFromRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo13839ixm(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.f13915zyhKqkFVOX.notifyItemRangeInserted(i + m13832lCixm(nestedAdapterWrapper), i2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final RecyclerView.Adapter.StateRestorationPolicy m13840puWeUzyhK() {
        for (NestedAdapterWrapper nestedAdapterWrapper : this.f13917oBRSAaY) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = nestedAdapterWrapper.f14213ixm.getStateRestorationPolicy();
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy2 = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == stateRestorationPolicy2 || (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.f14318EcrQTnpuWeUz && nestedAdapterWrapper.m14184zyhKqkFVOX() == 0)) {
                return stateRestorationPolicy2;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo13841zyhKqkFVOX(NestedAdapterWrapper nestedAdapterWrapper) {
        m13847qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long m13842YbLdHgwGPDjtfZsN(int i) {
        WrapperAndLocalPosition wrapperAndLocalPositionM13830fZsNJMl = m13830fZsNJMl(i);
        long jM14181EcrQTnpuWeUzy = wrapperAndLocalPositionM13830fZsNJMl.f13920zyhKqkFVOX.m14181EcrQTnpuWeUzy(wrapperAndLocalPositionM13830fZsNJMl.f13918EcrQTnpuWeUzy);
        m13851hKqkFVOX(wrapperAndLocalPositionM13830fZsNJMl);
        return jM14181EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m13843zyhKq() {
        Iterator it = this.f13917oBRSAaY.iterator();
        int iM14184zyhKqkFVOX = 0;
        while (it.hasNext()) {
            iM14184zyhKqkFVOX += ((NestedAdapterWrapper) it.next()).m14184zyhKqkFVOX();
        }
        return iM14184zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m13844AaYbLdHgwGPDjtfZ(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f13913RSAaYb.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            nestedAdapterWrapper.f14213ixm.onViewRecycled(viewHolder);
            this.f13913RSAaYb.remove(viewHolder);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo13845jtfZsNJMlC(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2) {
        this.f13915zyhKqkFVOX.notifyItemRangeRemoved(i + m13832lCixm(nestedAdapterWrapper), i2);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m13846xm(RecyclerView.ViewHolder viewHolder) {
        m13836RSAaYbLdHgwGP(viewHolder).f14213ixm.onViewAttachedToWindow(viewHolder);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13847qkFVOXoBRSAaY() {
        RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyM13840puWeUzyhK = m13840puWeUzyhK();
        if (stateRestorationPolicyM13840puWeUzyhK != this.f13915zyhKqkFVOX.getStateRestorationPolicy()) {
            this.f13915zyhKqkFVOX.m13826ixm(stateRestorationPolicyM13840puWeUzyhK);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m13848OXoBRSAaYbL(RecyclerView.ViewHolder viewHolder, int i) {
        WrapperAndLocalPosition wrapperAndLocalPositionM13830fZsNJMl = m13830fZsNJMl(i);
        this.f13913RSAaYb.put(viewHolder, wrapperAndLocalPositionM13830fZsNJMl.f13920zyhKqkFVOX);
        wrapperAndLocalPositionM13830fZsNJMl.f13920zyhKqkFVOX.m14182RSAaYb(viewHolder, wrapperAndLocalPositionM13830fZsNJMl.f13918EcrQTnpuWeUzy);
        m13851hKqkFVOX(wrapperAndLocalPositionM13830fZsNJMl);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m13849zyhKqkFVOX(RecyclerView recyclerView) {
        if (m13831EcrQTnpuWeU(recyclerView)) {
            return;
        }
        this.f13914ixm.add(new WeakReference(recyclerView));
        Iterator it = this.f13917oBRSAaY.iterator();
        while (it.hasNext()) {
            ((NestedAdapterWrapper) it.next()).f14213ixm.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo13850oBRSAaY(NestedAdapterWrapper nestedAdapterWrapper) {
        this.f13915zyhKqkFVOX.notifyDataSetChanged();
        m13847qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m13851hKqkFVOX(WrapperAndLocalPosition wrapperAndLocalPosition) {
        wrapperAndLocalPosition.f13919ixm = false;
        wrapperAndLocalPosition.f13920zyhKqkFVOX = null;
        wrapperAndLocalPosition.f13918EcrQTnpuWeUzy = -1;
        this.f13916jtfZsNJMlC = wrapperAndLocalPosition;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final NestedAdapterWrapper m13836RSAaYbLdHgwGP(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f13913RSAaYb.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            return nestedAdapterWrapper;
        }
        throw new IllegalStateException(Rmgpdv.FdjiGrhANwsarer + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }
}
