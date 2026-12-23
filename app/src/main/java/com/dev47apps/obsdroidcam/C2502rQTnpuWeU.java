package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㷩rᰇîᨿQ㫬øᲛTᐃnᬒÌ㺼pᐸu㶪WㆉõⲮe㡿UሳÈဥÉ㐭Ú, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2502rQTnpuWeU extends EcrQTnpuWeUzyhKq implements crQTnpuWeUz, Lq, XoBRSAaYbLdHgwGPD {
    public volatile /* synthetic */ int _decisionAndIndex$volatile;
    public volatile /* synthetic */ Object _parentHandle$volatile;
    public volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final vIEcrQTn f23480RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f23481LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23479jtfZsNJMlC = AtomicIntegerFieldUpdater.newUpdater(C2502rQTnpuWeU.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23478zyhKqkFVO = AtomicReferenceFieldUpdater.newUpdater(C2502rQTnpuWeU.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23477lCixm = AtomicReferenceFieldUpdater.newUpdater(C2502rQTnpuWeU.class, Object.class, "_parentHandle$volatile");

    public C2502rQTnpuWeU(vIEcrQTn viecrqtn, int i) {
        super(i);
        this.f23480RSAaY = viecrqtn;
        this.f23481LdHgwGPDjtfZsNJM = viecrqtn.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = yhKqkFVOX.f20501zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static /* synthetic */ void m25883x6428a58a(C2502rQTnpuWeU c2502rQTnpuWeU, Object obj, int i, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            interfaceC2260KqkFVOXoBRSA = null;
        }
        c2502rQTnpuWeU.m25912Cixm(obj, i, interfaceC2260KqkFVOXoBRSA);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static final Ho m25884YbLdHgwGPDjtfZsN(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Throwable th, Object obj, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        interfaceC1907DjtfZs.invoke(th);
        return Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.XoBRSAaYbLdHgwGPD
    public XoBRSAaYbLdHgwGPD getCallerFrame() {
        vIEcrQTn viecrqtn = this.f23480RSAaY;
        if (viecrqtn instanceof XoBRSAaYbLdHgwGPD) {
            return (XoBRSAaYbLdHgwGPD) viecrqtn;
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public InterfaceC2263LdHgwGPDjt getContext() {
        return this.f23481LdHgwGPDjtfZsNJM;
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public void resumeWith(Object obj) {
        m25883x6428a58a(this, AbstractC2469KqkFVOX.m25862ixm(obj, this), this.f20662VOXoBRSAa, null, 4, null);
    }

    public String toString() {
        return mo21866OXoBRS() + '(' + hKqkFVO.m23259ixm(this.f23480RSAaY) + "){" + m25904LdHgwGPDjtfZsNJM() + "}@" + hKqkFVO.m23258EcrQTnpuWeUzy(this);
    }

    @Override // com.dev47apps.obsdroidcam.Lq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo18092EcrQTnpuWeUzy(AbstractC0802jh abstractC0802jh, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23479jtfZsNJMlC;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        m25900Cixm(abstractC0802jh);
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo19474RSAaYb() {
        return !(m25891RSAaY() instanceof InterfaceC0795ja);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m25886xb13f1487(Throwable th) {
        if (m25893lCixm(th)) {
            return;
        }
        m25901ixm(th);
        m25896sNJMlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public Object mo19476EcrQTnpuWeU(Object obj, Object obj2, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        return m25890LdHgwGPDjtfZ(obj, obj2, interfaceC2260KqkFVOXoBRSA);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public String mo21866OXoBRS() {
        return "CancellableContinuation";
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo19477lCixm(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        AaYbLdHgwGPDjtfZs.m24870ixm(this, new InterfaceC2068oBRSA.zyhKqkFVOX(interfaceC1907DjtfZs));
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m25887zyhKq(Object obj, final InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        m25912Cixm(obj, this.f20662VOXoBRSAa, interfaceC1907DjtfZs != null ? new InterfaceC2260KqkFVOXoBRSA() { // from class: com.dev47apps.obsdroidcam.㰀uⶓW㸿õ㖗eㄮUㅩÈᓯÉᒃÚ㻧zᛁûᡲyቴÅᢿÃ㭸ÄⲹïᜄÝᏖhᎬôᔋK㳁ÏᗘÂỢqᣊÍ㿛k㜉FኋV
            @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return C2502rQTnpuWeU.m25884YbLdHgwGPDjtfZsN(interfaceC1907DjtfZs, (Throwable) obj2, obj3, (InterfaceC2263LdHgwGPDjt) obj4);
            }
        } : null);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final InterfaceC0107 m25888EcrQTnpuWeU() {
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) getContext().get(InterfaceC0912m0.f19512zyhKq);
        if (interfaceC0912m0 == null) {
            return null;
        }
        InterfaceC0107 interfaceC0107M21627lCixm = AbstractC1317v0.m21627lCixm(interfaceC0912m0, false, new C1974KqkFVOX(this), 1, null);
        AbstractC1691zyhKq.m22949zyhKqkFVOX(f23477lCixm, this, null, interfaceC0107M21627lCixm);
        return interfaceC0107M21627lCixm;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object m25889VOXoBRSAa() {
        InterfaceC0912m0 interfaceC0912m0;
        boolean zM25897OXoBRSAa = m25897OXoBRSAa();
        if (m25914tfZsNJMlCixm()) {
            if (m25902EcrQTnpuWeUz() == null) {
                m25888EcrQTnpuWeU();
            }
            if (zM25897OXoBRSAa) {
                m25911VOXoBRSAaYb();
            }
            return P.m18390jtfZsNJMlC();
        }
        if (zM25897OXoBRSAa) {
            m25911VOXoBRSAaYb();
        }
        Object objM25891RSAaY = m25891RSAaY();
        if (objM25891RSAaY instanceof hKqkFVOXoBRS) {
            throw ((hKqkFVOXoBRS) objM25891RSAaY).f20783zyhKqkFVOX;
        }
        if (!AbstractC2105HgwGPDjtfZsNJMl.m24814EcrQTnpuWeUzy(this.f20662VOXoBRSAa) || (interfaceC0912m0 = (InterfaceC0912m0) getContext().get(InterfaceC0912m0.f19512zyhKq)) == null || interfaceC0912m0.mo20345ixm()) {
            return mo22325jtfZsNJMlC(objM25891RSAaY);
        }
        CancellationException cancellationExceptionMo20346EcrQTnpuWeUz = interfaceC0912m0.mo20346EcrQTnpuWeUz();
        mo22323zyhKqkFVOX(objM25891RSAaY, cancellationExceptionMo20346EcrQTnpuWeUz);
        throw cancellationExceptionMo20346EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final C0673gl m25890LdHgwGPDjtfZ(Object obj, Object obj2, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23478zyhKqkFVO;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC0795ja)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C0083) && obj4 != null && ((C0083) obj3).f22173RSAaYb == obj4) {
                    return AbstractC2019NJMlCixm.f22320zyhKqkFVOX;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA2 = interfaceC2260KqkFVOXoBRSA;
            if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj3, m25905ixm((InterfaceC0795ja) obj3, obj5, this.f20662VOXoBRSAa, interfaceC2260KqkFVOXoBRSA2, obj6))) {
                m25896sNJMlCixm();
                return AbstractC2019NJMlCixm.f22320zyhKqkFVOX;
            }
            obj = obj5;
            interfaceC2260KqkFVOXoBRSA = interfaceC2260KqkFVOXoBRSA2;
            obj2 = obj6;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Object m25891RSAaY() {
        return f23478zyhKqkFVO.get(this);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m25892XoBRSAaYbLdHgw(InterfaceC2068oBRSA interfaceC2068oBRSA) {
        m25900Cixm(interfaceC2068oBRSA);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m25893lCixm(Throwable th) {
        if (!m25897OXoBRSAa()) {
            return false;
        }
        vIEcrQTn viecrqtn = this.f23480RSAaY;
        N.m18267RSAaYb(viecrqtn, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1975gwGPDjtfZsNJM) viecrqtn).m24351ixm(th);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean m25894eUzyhK() {
        return m25891RSAaY() instanceof InterfaceC0795ja;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m25895ZsNJMlCixm() {
        InterfaceC0107 interfaceC0107M25888EcrQTnpuWeU = m25888EcrQTnpuWeU();
        if (interfaceC0107M25888EcrQTnpuWeU != null && mo19474RSAaYb()) {
            interfaceC0107M25888EcrQTnpuWeU.mo20411lCixm();
            f23477lCixm.set(this, C0707ha.f19116hKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m25896sNJMlCixm() {
        if (m25897OXoBRSAa()) {
            return;
        }
        m25908xm();
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo19478DjtfZsNJMl(Object obj) {
        m25907AaYbLdHgwGPDjtfZ(this.f20662VOXoBRSAa);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m25897OXoBRSAa() {
        if (!AbstractC2105HgwGPDjtfZsNJMl.m24816ixm(this.f20662VOXoBRSAa)) {
            return false;
        }
        vIEcrQTn viecrqtn = this.f23480RSAaY;
        N.m18267RSAaYb(viecrqtn, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C1975gwGPDjtfZsNJM) viecrqtn).m24354OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m25898RSAaYbLdHgwGP(InterfaceC2068oBRSA interfaceC2068oBRSA, Throwable th) {
        try {
            interfaceC2068oBRSA.mo24029zyhKqkFVOX(th);
        } catch (Throwable th2) {
            AbstractC1982Cixm.m24360zyhKqkFVOX(getContext(), new jtfZsNJMlCix("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo19479qkFVOXoB(Object obj, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        m25912Cixm(obj, this.f20662VOXoBRSAa, interfaceC2260KqkFVOXoBRSA);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m25899sNJMlCixm() {
        Object obj = f23478zyhKqkFVO.get(this);
        if ((obj instanceof C0083) && ((C0083) obj).f22173RSAaYb != null) {
            m25908xm();
            return false;
        }
        f23479jtfZsNJMlC.set(this, 536870911);
        f23478zyhKqkFVO.set(this, yhKqkFVOX.f20501zyhKqkFVOX);
        return true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m25900Cixm(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23478zyhKqkFVO;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof yhKqkFVOX) {
                if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC2068oBRSA) || (obj2 instanceof AbstractC0802jh)) {
                m25903YbLdHgw(obj, obj2);
            } else {
                if (obj2 instanceof hKqkFVOXoBRS) {
                    hKqkFVOXoBRS hkqkfvoxobrs = (hKqkFVOXoBRS) obj2;
                    if (!hkqkfvoxobrs.m22568ixm()) {
                        m25903YbLdHgw(obj, obj2);
                    }
                    if (obj2 instanceof vIEcrQTnpuWeUzy) {
                        Throwable th = hkqkfvoxobrs.f20783zyhKqkFVOX;
                        if (obj instanceof InterfaceC2068oBRSA) {
                            m25898RSAaYbLdHgwGP((InterfaceC2068oBRSA) obj, th);
                            return;
                        } else {
                            N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m25909OXoBRSAaYbL((AbstractC0802jh) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C0083) {
                    C0083 c0083 = (C0083) obj2;
                    if (c0083.f22172EcrQTnpuWeUzy != null) {
                        m25903YbLdHgw(obj, obj2);
                    }
                    if (obj instanceof AbstractC0802jh) {
                        return;
                    }
                    N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC2068oBRSA interfaceC2068oBRSA = (InterfaceC2068oBRSA) obj;
                    if (c0083.m24441ixm()) {
                        m25898RSAaYbLdHgwGP(interfaceC2068oBRSA, c0083.f22176oBRSAaY);
                        return;
                    } else {
                        if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, C0083.m24439EcrQTnpuWeUzy(c0083, null, interfaceC2068oBRSA, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof AbstractC0802jh) {
                        return;
                    }
                    N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, new C0083(obj2, (InterfaceC2068oBRSA) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m25901ixm(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23478zyhKqkFVO;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC0795ja)) {
                return false;
            }
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj, new vIEcrQTnpuWeUzy(this, th, (obj instanceof InterfaceC2068oBRSA) || (obj instanceof AbstractC0802jh))));
        InterfaceC0795ja interfaceC0795ja = (InterfaceC0795ja) obj;
        if (interfaceC0795ja instanceof InterfaceC2068oBRSA) {
            m25898RSAaYbLdHgwGP((InterfaceC2068oBRSA) obj, th);
        } else if (interfaceC0795ja instanceof AbstractC0802jh) {
            m25909OXoBRSAaYbL((AbstractC0802jh) obj, th);
        }
        m25896sNJMlCixm();
        m25907AaYbLdHgwGPDjtfZ(this.f20662VOXoBRSAa);
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhKq
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final vIEcrQTn mo22322ixm() {
        return this.f23480RSAaY;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC0107 m25902EcrQTnpuWeUz() {
        return (InterfaceC0107) f23477lCixm.get(this);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m25903YbLdHgw(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public Object mo19480puWeUzyhK(Throwable th) {
        return m25890LdHgwGPDjtfZ(new hKqkFVOXoBRS(th, false, 2, null), null, null);
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhKq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo22323zyhKqkFVOX(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23478zyhKqkFVO;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC0795ja) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof hKqkFVOXoBRS) {
                return;
            }
            if (obj2 instanceof C0083) {
                C0083 c0083 = (C0083) obj2;
                if (c0083.m24441ixm()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, C0083.m24439EcrQTnpuWeUzy(c0083, null, null, null, null, th3, 15, null))) {
                    c0083.m24440RSAaYb(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, new C0083(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhKq
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public Object mo22324YbLdHgwGPDjtfZsN() {
        return m25891RSAaY();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String m25904LdHgwGPDjtfZsNJM() {
        Object objM25891RSAaY = m25891RSAaY();
        if (objM25891RSAaY instanceof InterfaceC0795ja) {
            return "Active";
        }
        return objM25891RSAaY instanceof vIEcrQTnpuWeUzy ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final Object m25905ixm(InterfaceC0795ja interfaceC0795ja, Object obj, int i, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA, Object obj2) {
        if (obj instanceof hKqkFVOXoBRS) {
            return obj;
        }
        if ((AbstractC2105HgwGPDjtfZsNJMl.m24814EcrQTnpuWeUzy(i) || obj2 != null) && !(interfaceC2260KqkFVOXoBRSA == null && !(interfaceC0795ja instanceof InterfaceC2068oBRSA) && obj2 == null)) {
            return new C0083(obj, interfaceC0795ja instanceof InterfaceC2068oBRSA ? (InterfaceC2068oBRSA) interfaceC0795ja : null, interfaceC2260KqkFVOXoBRSA, obj2, null, 16, null);
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Void m25906zyhKq(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m25907AaYbLdHgwGPDjtfZ(int i) {
        if (m25913Cixm()) {
            return;
        }
        AbstractC2105HgwGPDjtfZsNJMl.m24817zyhKqkFVOX(this, i);
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhKq
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object mo22325jtfZsNJMlC(Object obj) {
        return obj instanceof C0083 ? ((C0083) obj).f22175zyhKqkFVOX : obj;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m25908xm() {
        InterfaceC0107 interfaceC0107M25902EcrQTnpuWeUz = m25902EcrQTnpuWeUz();
        if (interfaceC0107M25902EcrQTnpuWeUz == null) {
            return;
        }
        interfaceC0107M25902EcrQTnpuWeUz.mo20411lCixm();
        f23477lCixm.set(this, C0707ha.f19116hKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUz
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo19482qkFVOXoBRSAaY(AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH, Object obj) {
        vIEcrQTn viecrqtn = this.f23480RSAaY;
        C1975gwGPDjtfZsNJM c1975gwGPDjtfZsNJM = viecrqtn instanceof C1975gwGPDjtfZsNJM ? (C1975gwGPDjtfZsNJM) viecrqtn : null;
        m25883x6428a58a(this, obj, (c1975gwGPDjtfZsNJM != null ? c1975gwGPDjtfZsNJM.f22109RSAaY : null) == abstractC2035oBRSAaYbLdH ? 4 : this.f20662VOXoBRSAa, null, 4, null);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m25909OXoBRSAaYbL(AbstractC0802jh abstractC0802jh, Throwable th) {
        int i = f23479jtfZsNJMlC.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC0802jh.mo20584DjtfZsNJMl(i, th, getContext());
        } catch (Throwable th2) {
            AbstractC1982Cixm.m24360zyhKqkFVOX(getContext(), new jtfZsNJMlCix("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m25910zyhKqkFVOX(InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA, Throwable th, Object obj) {
        try {
            interfaceC2260KqkFVOXoBRSA.invoke(th, obj, getContext());
        } catch (Throwable th2) {
            AbstractC1982Cixm.m24360zyhKqkFVOX(getContext(), new jtfZsNJMlCix("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhKq
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Throwable mo22326oBRSAaY(Object obj) {
        Throwable thMo22326oBRSAaY = super.mo22326oBRSAaY(obj);
        if (thMo22326oBRSAaY != null) {
            return thMo22326oBRSAaY;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m25911VOXoBRSAaYb() {
        Throwable thM24353xm;
        vIEcrQTn viecrqtn = this.f23480RSAaY;
        C1975gwGPDjtfZsNJM c1975gwGPDjtfZsNJM = viecrqtn instanceof C1975gwGPDjtfZsNJM ? (C1975gwGPDjtfZsNJM) viecrqtn : null;
        if (c1975gwGPDjtfZsNJM == null || (thM24353xm = c1975gwGPDjtfZsNJM.m24353xm(this)) == null) {
            return;
        }
        m25908xm();
        m25901ixm(thM24353xm);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m25912Cixm(Object obj, int i, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23478zyhKqkFVO;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0795ja)) {
                Object obj3 = obj;
                InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA2 = interfaceC2260KqkFVOXoBRSA;
                if (obj2 instanceof vIEcrQTnpuWeUzy) {
                    vIEcrQTnpuWeUzy viecrqtnpuweuzy = (vIEcrQTnpuWeUzy) obj2;
                    if (viecrqtnpuweuzy.m22146oBRSAaY()) {
                        if (interfaceC2260KqkFVOXoBRSA2 != null) {
                            m25910zyhKqkFVOX(interfaceC2260KqkFVOXoBRSA2, viecrqtnpuweuzy.f20783zyhKqkFVOX, obj3);
                            return;
                        }
                        return;
                    }
                }
                m25906zyhKq(obj3);
                throw new C0691h2();
            }
            Object obj4 = obj;
            int i2 = i;
            InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA3 = interfaceC2260KqkFVOXoBRSA;
            if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f23478zyhKqkFVO, this, obj2, m25905ixm((InterfaceC0795ja) obj2, obj4, i2, interfaceC2260KqkFVOXoBRSA3, null))) {
                m25896sNJMlCixm();
                m25907AaYbLdHgwGPDjtfZ(i2);
                return;
            } else {
                obj = obj4;
                i = i2;
                interfaceC2260KqkFVOXoBRSA = interfaceC2260KqkFVOXoBRSA3;
            }
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m25913Cixm() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23479jtfZsNJMlC;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f23479jtfZsNJMlC.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final boolean m25914tfZsNJMlCixm() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23479jtfZsNJMlC;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f23479jtfZsNJMlC.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public Throwable mo21867hKqkFVOX(InterfaceC0912m0 interfaceC0912m0) {
        return interfaceC0912m0.mo20346EcrQTnpuWeUz();
    }
}
