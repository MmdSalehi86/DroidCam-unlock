package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class F3 {
    public volatile /* synthetic */ Object _next$volatile = this;
    public volatile /* synthetic */ Object _prev$volatile = this;
    public volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16832hKqkFVOX = AtomicReferenceFieldUpdater.newUpdater(F3.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16831EcrQTnpuWeUz = AtomicReferenceFieldUpdater.newUpdater(F3.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16830VOXoBRSAa = AtomicReferenceFieldUpdater.newUpdater(F3.class, Object.class, "_removedRef$volatile");

    public String toString() {
        return new AbstractC0201Dd(this) { // from class: com.dev47apps.obsdroidcam.F3.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // com.dev47apps.obsdroidcam.P1
            public Object get() {
                return hKqkFVO.m23260zyhKqkFVOX(this.receiver);
            }
        } + '@' + hKqkFVO.m23258EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m17406EcrQTnpuWeUzy(F3 f3, int i) {
        F3 f3M17416zyhKq;
        do {
            f3M17416zyhKq = m17416zyhKq();
            if (f3M17416zyhKq instanceof C0468c3) {
                return (((C0468c3) f3M17416zyhKq).f18505RSAaY & i) == 0 && f3M17416zyhKq.m17406EcrQTnpuWeUzy(f3, i);
            }
        } while (!f3M17416zyhKq.m17408RSAaYb(f3, this));
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Object m17407DjtfZs() {
        return f16832hKqkFVOX.get(this);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m17408RSAaYb(F3 f3, F3 f4) {
        f16831EcrQTnpuWeUz.set(f3, this);
        f16832hKqkFVOX.set(f3, f4);
        if (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f16832hKqkFVOX, this, f4, f3)) {
            return false;
        }
        f3.m17415YbLdHgwGPDjtfZsN(f4);
        return true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final F3 m17409fZsNJMl(F3 f3) {
        while (f3.mo17308OXoBRSAaYbL()) {
            f3 = (F3) f16831EcrQTnpuWeUz.get(f3);
        }
        return f3;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final C0712hf m17410lCixm() {
        C0712hf c0712hf = (C0712hf) f16830VOXoBRSAa.get(this);
        if (c0712hf != null) {
            return c0712hf;
        }
        C0712hf c0712hf2 = new C0712hf(this);
        f16830VOXoBRSAa.set(this, c0712hf2);
        return c0712hf2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m17411DjtfZsNJMl() {
        return m17413ixm() == null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final F3 m17412qkFVOXoB() {
        F3 f3;
        Object objM17407DjtfZs = m17407DjtfZs();
        C0712hf c0712hf = objM17407DjtfZs instanceof C0712hf ? (C0712hf) objM17407DjtfZs : null;
        if (c0712hf != null && (f3 = c0712hf.f19132zyhKqkFVOX) != null) {
            return f3;
        }
        N.m18267RSAaYb(objM17407DjtfZs, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (F3) objM17407DjtfZs;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final F3 m17413ixm() {
        Object objM17407DjtfZs;
        F3 f3;
        do {
            objM17407DjtfZs = m17407DjtfZs();
            if (objM17407DjtfZs instanceof C0712hf) {
                return ((C0712hf) objM17407DjtfZs).f19132zyhKqkFVOX;
            }
            if (objM17407DjtfZs == this) {
                return (F3) objM17407DjtfZs;
            }
            N.m18267RSAaYb(objM17407DjtfZs, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            f3 = (F3) objM17407DjtfZs;
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f16832hKqkFVOX, this, objM17407DjtfZs, f3.m17410lCixm()));
        f3.m17414puWeUzyhK();
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final F3 m17414puWeUzyhK() {
        F3 f3;
        Object obj;
        while (true) {
            F3 f4 = (F3) f16831EcrQTnpuWeUz.get(this);
            f3 = f4;
            while (true) {
                F3 f5 = null;
                while (true) {
                    obj = f16832hKqkFVOX.get(f3);
                    if (obj == this) {
                        if (f4 != f3 && !AbstractC1691zyhKq.m22949zyhKqkFVOX(f16831EcrQTnpuWeUz, this, f4, f3)) {
                            break;
                        }
                        break;
                    }
                    if (mo17308OXoBRSAaYbL()) {
                        return null;
                    }
                    if (!(obj instanceof C0712hf)) {
                        N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        f5 = f3;
                        f3 = (F3) obj;
                    } else {
                        if (f5 != null) {
                            break;
                        }
                        f3 = (F3) f16831EcrQTnpuWeUz.get(f3);
                    }
                }
                if (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f16832hKqkFVOX, f5, f3, ((C0712hf) obj).f19132zyhKqkFVOX)) {
                    break;
                }
                f3 = f5;
            }
        }
        return f3;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m17415YbLdHgwGPDjtfZsN(F3 f3) {
        F3 f4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16831EcrQTnpuWeUz;
        do {
            f4 = (F3) atomicReferenceFieldUpdater.get(f3);
            if (m17407DjtfZs() != f3) {
                return;
            }
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f16831EcrQTnpuWeUz, f3, f4, this));
        if (mo17308OXoBRSAaYbL()) {
            f3.m17414puWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final F3 m17416zyhKq() {
        F3 f3M17414puWeUzyhK = m17414puWeUzyhK();
        return f3M17414puWeUzyhK == null ? m17409fZsNJMl((F3) f16831EcrQTnpuWeUz.get(this)) : f3M17414puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m17417jtfZsNJMlC(F3 f3) {
        f16831EcrQTnpuWeUz.set(f3, this);
        f16832hKqkFVOX.set(f3, this);
        while (m17407DjtfZs() == this) {
            if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f16832hKqkFVOX, this, this, f3)) {
                f3.m17415YbLdHgwGPDjtfZsN(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m17418qkFVOXoBRSAaY(int i) {
        m17406EcrQTnpuWeUzy(new C0468c3(i), i);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public boolean mo17308OXoBRSAaYbL() {
        return m17407DjtfZs() instanceof C0712hf;
    }
}
