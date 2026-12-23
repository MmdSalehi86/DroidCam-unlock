package com.dev47apps.obsdroidcam;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㼌Ù㠒s㬣NṐJ㱀À㙿ðᱜM㓌éẍú㦆lဢþᰆù㷀òⶔÿ㩅Cᬍµዡñዊåᚙiᑒx㳌m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2561sNJMlCixm extends AbstractC0802jh {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray f23551jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final eUzyh f23552oBRSAaY;

    public C2561sNJMlCixm(long j, C2561sNJMlCixm c2561sNJMlCixm, eUzyh euzyh, int i) {
        super(j, c2561sNJMlCixm, i);
        this.f23552oBRSAaY = euzyh;
        this.f23551jtfZsNJMlC = new AtomicReferenceArray(AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy * 2);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m26014lCixm(int i, Object obj) {
        m26020EcrQTnpuWeUz().set((i * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object m26015VOXoBRSAa(int i) {
        return m26020EcrQTnpuWeUz().get(i * 2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Object m26016RSAaY(int i) {
        return m26020EcrQTnpuWeUz().get((i * 2) + 1);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m26017zyhKqkFVO(int i, Object obj) {
        m26020EcrQTnpuWeUz().set(i * 2, obj);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m26018ZsNJMlCixm(int i, Object obj) {
        m26017zyhKqkFVO(i, obj);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m26019sNJMlCixm(int i) {
        m26017zyhKqkFVO(i, null);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0802jh
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo20584DjtfZsNJMl(int i, Throwable th, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs2;
        int i2 = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object objM26015VOXoBRSAa = m26015VOXoBRSAa(i);
        while (true) {
            Object objM26016RSAaY = m26016RSAaY(i);
            if ((objM26016RSAaY instanceof Lq) || (objM26016RSAaY instanceof Mq)) {
                if (m26023xm(i, objM26016RSAaY, z ? AbstractC1693oBRSAa.f21127fZsNJMl : AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN)) {
                    m26019sNJMlCixm(i);
                    m26021LdHgwGPDjtfZsNJM(i, !z);
                    if (!z || (interfaceC1907DjtfZs = m26025hKqkFVOX().f22364EcrQTnpuWeUz) == null) {
                        return;
                    }
                    AbstractC0440bb.m19707zyhKqkFVOX(interfaceC1907DjtfZs, objM26015VOXoBRSAa, interfaceC2263LdHgwGPDjt);
                    return;
                }
            } else {
                if (objM26016RSAaY == AbstractC1693oBRSAa.f21127fZsNJMl || objM26016RSAaY == AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) {
                    break;
                }
                if (objM26016RSAaY != AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY && objM26016RSAaY != AbstractC1693oBRSAa.f21138jtfZsNJMlC) {
                    if (objM26016RSAaY == AbstractC1693oBRSAa.f21129lCixm || objM26016RSAaY == AbstractC1693oBRSAa.f21126RSAaYb || objM26016RSAaY == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM26016RSAaY).toString());
                }
            }
        }
        m26019sNJMlCixm(i);
        if (!z || (interfaceC1907DjtfZs2 = m26025hKqkFVOX().f22364EcrQTnpuWeUz) == null) {
            return;
        }
        AbstractC0440bb.m19707zyhKqkFVOX(interfaceC1907DjtfZs2, objM26015VOXoBRSAa, interfaceC2263LdHgwGPDjt);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray m26020EcrQTnpuWeUz() {
        return this.f23551jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m26021LdHgwGPDjtfZsNJM(int i, boolean z) {
        if (z) {
            m26025hKqkFVOX().m24595OXoBRSAaYbLdHg((this.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) + ((long) i));
        }
        m20585ixm();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Object m26022AaYbLdHgwGPDjtfZ(int i, Object obj) {
        return m26020EcrQTnpuWeUz().getAndSet((i * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m26023xm(int i, Object obj, Object obj2) {
        return AbstractC2081kFVOXoB.m24705zyhKqkFVOX(m26020EcrQTnpuWeUz(), (i * 2) + 1, obj, obj2);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0802jh
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public int mo20587OXoBRSAaYbL() {
        return AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Object m26024jtfZsNJMlC(int i) {
        Object objM26015VOXoBRSAa = m26015VOXoBRSAa(i);
        m26019sNJMlCixm(i);
        return objM26015VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final eUzyh m26025hKqkFVOX() {
        eUzyh euzyh = this.f23552oBRSAaY;
        N.m18273ixm(euzyh);
        return euzyh;
    }
}
