package com.dev47apps.obsdroidcam;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ヺõᙧe㫞U㽤ÈⁱÉ㠮Úⴝzᩔû㔃y㝟Å㭉ÃឨÄᩈïフÝ㽧hべô, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class eUzyh implements InterfaceC2373wGPDjtfZ {
    public volatile /* synthetic */ Object _closeCause$volatile;
    public volatile /* synthetic */ long bufferEnd$volatile;
    public volatile /* synthetic */ Object bufferEndSegment$volatile;
    public volatile /* synthetic */ Object closeHandler$volatile;
    public volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public volatile /* synthetic */ Object receiveSegment$volatile;
    public volatile /* synthetic */ long receivers$volatile;
    public volatile /* synthetic */ Object sendSegment$volatile;
    public volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final InterfaceC2260KqkFVOXoBRSA f22363VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f22364EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f22365hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22356RSAaY = AtomicLongFieldUpdater.newUpdater(eUzyh.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22361LdHgwGPDjtfZsNJM = AtomicLongFieldUpdater.newUpdater(eUzyh.class, "receivers$volatile");

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22362jtfZsNJMlC = AtomicLongFieldUpdater.newUpdater(eUzyh.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22358zyhKqkFVO = AtomicLongFieldUpdater.newUpdater(eUzyh.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22354lCixm = AtomicReferenceFieldUpdater.newUpdater(eUzyh.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22359ZsNJMlCixm = AtomicReferenceFieldUpdater.newUpdater(eUzyh.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22355EcrQTnpuWeU = AtomicReferenceFieldUpdater.newUpdater(eUzyh.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22360Cixm = AtomicReferenceFieldUpdater.newUpdater(eUzyh.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22357XoBRSAaYbLdHgw = AtomicReferenceFieldUpdater.newUpdater(eUzyh.class, Object.class, "closeHandler$volatile");

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ヺõᙧe㫞U㽤ÈⁱÉ㠮Úⴝzᩔû㔃y㝟Å㭉ÃឨÄᩈïフÝ㽧hべô$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public /* synthetic */ class EcrQTnpuWeUzy extends AbstractC1662ZsNJMlC implements InterfaceC2260KqkFVOXoBRSA {
        public EcrQTnpuWeUzy(Object obj) {
            super(3, obj, eUzyh.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InvocationTargetException {
            m24600lCixm((Throwable) obj, obj2, (InterfaceC2263LdHgwGPDjt) obj3);
            return Ho.f16996zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m24600lCixm(Throwable th, Object obj, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
            ((eUzyh) this.receiver).m24587Cixm(th, obj, interfaceC2263LdHgwGPDjt);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ヺõᙧe㫞U㽤ÈⁱÉ㠮Úⴝzᩔû㔃y㝟Å㭉ÃឨÄᩈïフÝ㽧hべô$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public final class zyhKqkFVOX implements InterfaceC2417RSAaY, Lq {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public C2502rQTnpuWeU f22367EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Object f22368hKqkFVOX = AbstractC1693oBRSAa.f21128EcrQTnpuWeU;

        public zyhKqkFVOX() {
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2417RSAaY
        public Object next() throws Throwable {
            Object obj = this.f22368hKqkFVOX;
            if (obj == AbstractC1693oBRSAa.f21128EcrQTnpuWeU) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f22368hKqkFVOX = AbstractC1693oBRSAa.f21128EcrQTnpuWeU;
            if (obj != AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                return obj;
            }
            throw Wj.m19287zyhKqkFVOX(eUzyh.this.m24593tfZsNJMlCixm());
        }

        @Override // com.dev47apps.obsdroidcam.Lq
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo18092EcrQTnpuWeUzy(AbstractC0802jh abstractC0802jh, int i) {
            C2502rQTnpuWeU c2502rQTnpuWeU = this.f22367EcrQTnpuWeUz;
            if (c2502rQTnpuWeU != null) {
                c2502rQTnpuWeU.mo18092EcrQTnpuWeUzy(abstractC0802jh, i);
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m24604fZsNJMl() {
            C2502rQTnpuWeU c2502rQTnpuWeU = this.f22367EcrQTnpuWeUz;
            N.m18273ixm(c2502rQTnpuWeU);
            this.f22367EcrQTnpuWeUz = null;
            this.f22368hKqkFVOX = AbstractC1693oBRSAa.m22976EcrQTnpuWeUz();
            Throwable thM24581ixm = eUzyh.this.m24581ixm();
            if (thM24581ixm == null) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(Boolean.FALSE));
            } else {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(thM24581ixm)));
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m24605lCixm(Object obj) {
            C2502rQTnpuWeU c2502rQTnpuWeU = this.f22367EcrQTnpuWeUz;
            N.m18273ixm(c2502rQTnpuWeU);
            this.f22367EcrQTnpuWeUz = null;
            this.f22368hKqkFVOX = obj;
            Boolean bool = Boolean.TRUE;
            eUzyh euzyh = eUzyh.this;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = euzyh.f22364EcrQTnpuWeUz;
            return AbstractC1693oBRSAa.m22968RSAaY(c2502rQTnpuWeU, bool, interfaceC1907DjtfZs != null ? euzyh.m24580LdHgwGPDjtfZsNJM(interfaceC1907DjtfZs, obj) : null);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m24606puWeUzyhK() {
            C2502rQTnpuWeU c2502rQTnpuWeU = this.f22367EcrQTnpuWeUz;
            N.m18273ixm(c2502rQTnpuWeU);
            this.f22367EcrQTnpuWeUz = null;
            this.f22368hKqkFVOX = AbstractC1693oBRSAa.m22976EcrQTnpuWeUz();
            Throwable thM24581ixm = eUzyh.this.m24581ixm();
            if (thM24581ixm == null) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(Boolean.FALSE));
            } else {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(thM24581ixm)));
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2417RSAaY
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object mo24607zyhKqkFVOX(vIEcrQTn viecrqtn) throws Throwable {
            C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm;
            boolean zM24609qkFVOXoBRSAaY = true;
            if (this.f22368hKqkFVOX == AbstractC1693oBRSAa.f21128EcrQTnpuWeU || this.f22368hKqkFVOX == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                eUzyh euzyh = eUzyh.this;
                C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) eUzyh.m24525YbLdHgwG().get(euzyh);
                while (!euzyh.m24547x30d4d93a()) {
                    long andIncrement = eUzyh.m24502vIEcrQTnpuWeU().getAndIncrement(euzyh);
                    int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
                    long j = andIncrement / ((long) i);
                    int i2 = (int) (andIncrement % ((long) i));
                    if (c2561sNJMlCixm.f19289ixm != j) {
                        c2561sNJMlCixmM24570sNJMlCixm = euzyh.m24570sNJMlCixm(j, c2561sNJMlCixm);
                        if (c2561sNJMlCixmM24570sNJMlCixm == null) {
                            continue;
                        }
                    } else {
                        c2561sNJMlCixmM24570sNJMlCixm = c2561sNJMlCixm;
                    }
                    Object objM24537GPDjtfZsNJMl = euzyh.m24537GPDjtfZsNJMl(c2561sNJMlCixmM24570sNJMlCixm, i2, andIncrement, null);
                    if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                        if (andIncrement < euzyh.m24576zyhK()) {
                            c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                        }
                        c2561sNJMlCixm = c2561sNJMlCixmM24570sNJMlCixm;
                    } else {
                        if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21137zyhKq) {
                            return m24608jtfZsNJMlC(c2561sNJMlCixmM24570sNJMlCixm, i2, andIncrement, viecrqtn);
                        }
                        c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                        this.f22368hKqkFVOX = objM24537GPDjtfZsNJMl;
                    }
                }
                zM24609qkFVOXoBRSAaY = m24609qkFVOXoBRSAaY();
            }
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(zM24609qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Object m24608jtfZsNJMlC(C2561sNJMlCixm c2561sNJMlCixm, int i, long j, vIEcrQTn viecrqtn) throws Throwable {
            Boolean boolM25400zyhKqkFVOX;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs;
            C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm;
            eUzyh euzyh = eUzyh.this;
            C2502rQTnpuWeU c2502rQTnpuWeUM24869EcrQTnpuWeUzy = AaYbLdHgwGPDjtfZs.m24869EcrQTnpuWeUzy(O.m18337ixm(viecrqtn));
            try {
                this.f22367EcrQTnpuWeUz = c2502rQTnpuWeUM24869EcrQTnpuWeUzy;
                try {
                    Object objM24537GPDjtfZsNJMl = euzyh.m24537GPDjtfZsNJMl(c2561sNJMlCixm, i, j, this);
                    if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                        euzyh.m24575EcrQTnpuWeUzyhK(this, c2561sNJMlCixm, i);
                    } else {
                        InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSAM24580LdHgwGPDjtfZsNJM = null;
                        if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                            if (j < euzyh.m24576zyhK()) {
                                c2561sNJMlCixm.m25954ixm();
                            }
                            C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) eUzyh.m24525YbLdHgwG().get(euzyh);
                            while (true) {
                                if (euzyh.m24547x30d4d93a()) {
                                    m24606puWeUzyhK();
                                } else {
                                    long andIncrement = eUzyh.m24502vIEcrQTnpuWeU().getAndIncrement(euzyh);
                                    int i2 = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
                                    long j2 = andIncrement / ((long) i2);
                                    int i3 = (int) (andIncrement % ((long) i2));
                                    if (c2561sNJMlCixm2.f19289ixm != j2) {
                                        c2561sNJMlCixmM24570sNJMlCixm = euzyh.m24570sNJMlCixm(j2, c2561sNJMlCixm2);
                                        if (c2561sNJMlCixmM24570sNJMlCixm == null) {
                                        }
                                    } else {
                                        c2561sNJMlCixmM24570sNJMlCixm = c2561sNJMlCixm2;
                                    }
                                    objM24537GPDjtfZsNJMl = euzyh.m24537GPDjtfZsNJMl(c2561sNJMlCixmM24570sNJMlCixm, i3, andIncrement, this);
                                    if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                                        euzyh.m24575EcrQTnpuWeUzyhK(this, c2561sNJMlCixmM24570sNJMlCixm, i3);
                                    } else if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                                        if (andIncrement < euzyh.m24576zyhK()) {
                                            c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                                        }
                                        c2561sNJMlCixm2 = c2561sNJMlCixmM24570sNJMlCixm;
                                    } else {
                                        if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21137zyhKq) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                                        this.f22368hKqkFVOX = objM24537GPDjtfZsNJMl;
                                        this.f22367EcrQTnpuWeUz = null;
                                        boolM25400zyhKqkFVOX = AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
                                        interfaceC1907DjtfZs = euzyh.f22364EcrQTnpuWeUz;
                                        if (interfaceC1907DjtfZs != null) {
                                            interfaceC2260KqkFVOXoBRSAM24580LdHgwGPDjtfZsNJM = euzyh.m24580LdHgwGPDjtfZsNJM(interfaceC1907DjtfZs, objM24537GPDjtfZsNJMl);
                                        }
                                        c2502rQTnpuWeUM24869EcrQTnpuWeUzy.mo19479qkFVOXoB(boolM25400zyhKqkFVOX, interfaceC2260KqkFVOXoBRSAM24580LdHgwGPDjtfZsNJM);
                                    }
                                }
                            }
                        } else {
                            c2561sNJMlCixm.m25954ixm();
                            this.f22368hKqkFVOX = objM24537GPDjtfZsNJMl;
                            this.f22367EcrQTnpuWeUz = null;
                            boolM25400zyhKqkFVOX = AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
                            interfaceC1907DjtfZs = euzyh.f22364EcrQTnpuWeUz;
                            if (interfaceC1907DjtfZs != null) {
                                interfaceC2260KqkFVOXoBRSAM24580LdHgwGPDjtfZsNJM = euzyh.m24580LdHgwGPDjtfZsNJM(interfaceC1907DjtfZs, objM24537GPDjtfZsNJMl);
                            }
                            c2502rQTnpuWeUM24869EcrQTnpuWeUzy.mo19479qkFVOXoB(boolM25400zyhKqkFVOX, interfaceC2260KqkFVOXoBRSAM24580LdHgwGPDjtfZsNJM);
                        }
                    }
                    Object objM25889VOXoBRSAa = c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25889VOXoBRSAa();
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
                    }
                    return objM25889VOXoBRSAa;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25911VOXoBRSAaYb();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean m24609qkFVOXoBRSAaY() throws Throwable {
            this.f22368hKqkFVOX = AbstractC1693oBRSAa.m22976EcrQTnpuWeUz();
            Throwable thM24581ixm = eUzyh.this.m24581ixm();
            if (thM24581ixm == null) {
                return false;
            }
            throw Wj.m19287zyhKqkFVOX(thM24581ixm);
        }
    }

    public eUzyh(int i, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        this.f22365hKqkFVOX = i;
        this.f22364EcrQTnpuWeUz = interfaceC1907DjtfZs;
        if (i < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = AbstractC1693oBRSAa.m22967VOXoBRSAa(i);
        this.completedExpandBuffersAndPauseFlag$volatile = m24591Cixm();
        C2561sNJMlCixm c2561sNJMlCixm = new C2561sNJMlCixm(0L, null, this, 3);
        this.sendSegment$volatile = c2561sNJMlCixm;
        this.receiveSegment$volatile = c2561sNJMlCixm;
        if (m24573qkFVOXoB()) {
            c2561sNJMlCixm = AbstractC1693oBRSAa.f21135zyhKqkFVOX;
            N.m18267RSAaYb(c2561sNJMlCixm, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c2561sNJMlCixm;
        this.f22363VOXoBRSAa = interfaceC1907DjtfZs != null ? new InterfaceC2260KqkFVOXoBRSA() { // from class: com.dev47apps.obsdroidcam.㒄dㅑHኞìᬎg㩧w㛸á㵳GṂPẼDぱj㶹ÇᚫtṆâ㵅Û㟣f㛁ÁỰàᧉZ㵹èⰆÙⶕsᦝNᕀJᮞÀ
            @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                eUzyh euzyh = this.f22476hKqkFVOX;
                AbstractC2092ixm.m24710zyhKqkFVOX(obj);
                return eUzyh.m24509fZsNJMlCix(euzyh, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = AbstractC1693oBRSAa.f21130DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater m24502vIEcrQTnpuWeU() {
        return f22361LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static final InterfaceC2260KqkFVOXoBRSA m24509fZsNJMlCix(final eUzyh euzyh, final InterfaceC0982nh interfaceC0982nh, Object obj, final Object obj2) {
        return new InterfaceC2260KqkFVOXoBRSA(obj2, euzyh, interfaceC0982nh) { // from class: com.dev47apps.obsdroidcam.㝝H㲷ìῳgῠwᆈáⷜG㩕PᝐDṏjឦÇ㿁t㲖â㕖Ûᦊf〩Á㱵à㳑Z㢴èᇂÙᔾsᕨN㾴J㲩À㨐ð㳴Mẃéეú㧓lᵆþ

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ eUzyh f22930EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ Object f22931hKqkFVOX;

            @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return eUzyh.m24515hKqkFVO(this.f22931hKqkFVOX, this.f22930EcrQTnpuWeUz, null, (Throwable) obj3, obj4, (InterfaceC2263LdHgwGPDjt) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Ho m24512zyhKqkFVO(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Object obj, Throwable th, Object obj2, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
        AbstractC0440bb.m19707zyhKqkFVOX(interfaceC1907DjtfZs, obj, interfaceC2263LdHgwGPDjt);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static final Ho m24515hKqkFVO(Object obj, eUzyh euzyh, InterfaceC0982nh interfaceC0982nh, Throwable th, Object obj2, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
        if (obj != AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
            AbstractC0440bb.m19707zyhKqkFVOX(euzyh.f22364EcrQTnpuWeUz, obj, interfaceC0982nh.getContext());
        }
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public static /* synthetic */ Object m24517zyhKq(eUzyh euzyh, vIEcrQTn viecrqtn) throws Throwable {
        C2561sNJMlCixm c2561sNJMlCixm;
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) m24525YbLdHgwG().get(euzyh);
        while (!euzyh.m24547x30d4d93a()) {
            long andIncrement = m24502vIEcrQTnpuWeU().getAndIncrement(euzyh);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j = andIncrement / ((long) i);
            int i2 = (int) (andIncrement % ((long) i));
            if (c2561sNJMlCixm2.f19289ixm != j) {
                C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm = euzyh.m24570sNJMlCixm(j, c2561sNJMlCixm2);
                if (c2561sNJMlCixmM24570sNJMlCixm == null) {
                    continue;
                } else {
                    c2561sNJMlCixm = c2561sNJMlCixmM24570sNJMlCixm;
                }
            } else {
                c2561sNJMlCixm = c2561sNJMlCixm2;
            }
            eUzyh euzyh2 = euzyh;
            Object objM24537GPDjtfZsNJMl = euzyh2.m24537GPDjtfZsNJMl(c2561sNJMlCixm, i2, andIncrement, null);
            if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                throw new IllegalStateException("unexpected");
            }
            if (objM24537GPDjtfZsNJMl != AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21137zyhKq) {
                    return euzyh2.m24556JMlC(c2561sNJMlCixm, i2, andIncrement, viecrqtn);
                }
                c2561sNJMlCixm.m25954ixm();
                return objM24537GPDjtfZsNJMl;
            }
            if (andIncrement < euzyh2.m24576zyhK()) {
                c2561sNJMlCixm.m25954ixm();
            }
            euzyh = euzyh2;
            c2561sNJMlCixm2 = c2561sNJMlCixm;
        }
        throw Wj.m19287zyhKqkFVOX(euzyh.m24593tfZsNJMlCixm());
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m24525YbLdHgwG() {
        return f22359ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public static /* synthetic */ Object m24527EcrQTnpuWeUzy(eUzyh euzyh, Object obj, vIEcrQTn viecrqtn) throws IllegalAccessException, InvocationTargetException {
        C2561sNJMlCixm c2561sNJMlCixm;
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) f22354lCixm.get(euzyh);
        while (true) {
            long andIncrement = f22356RSAaY.getAndIncrement(euzyh);
            long j = andIncrement & 1152921504606846975L;
            boolean zM24597oBRSAaYb = euzyh.m24597oBRSAaYb(andIncrement);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j2 = j / ((long) i);
            int i2 = (int) (j % ((long) i));
            if (c2561sNJMlCixm2.f19289ixm != j2) {
                C2561sNJMlCixm c2561sNJMlCixmM24554zyhKq = euzyh.m24554zyhKq(j2, c2561sNJMlCixm2);
                if (c2561sNJMlCixmM24554zyhKq != null) {
                    c2561sNJMlCixm = c2561sNJMlCixmM24554zyhKq;
                } else if (zM24597oBRSAaYb) {
                    Object objM24550LdHgwGPDj = euzyh.m24550LdHgwGPDj(obj, viecrqtn);
                    if (objM24550LdHgwGPDj != P.m18390jtfZsNJMlC()) {
                        break;
                    }
                    return objM24550LdHgwGPDj;
                }
            } else {
                c2561sNJMlCixm = c2561sNJMlCixm2;
            }
            eUzyh euzyh2 = euzyh;
            Object obj2 = obj;
            int iM24559NJMlC = euzyh2.m24559NJMlC(c2561sNJMlCixm, i2, obj2, j, null, zM24597oBRSAaYb);
            if (iM24559NJMlC == 0) {
                c2561sNJMlCixm.m25954ixm();
                break;
            }
            if (iM24559NJMlC != 1) {
                if (iM24559NJMlC == 2) {
                    if (!zM24597oBRSAaYb) {
                        break;
                    }
                    c2561sNJMlCixm.m20585ixm();
                    Object objM24550LdHgwGPDj2 = euzyh2.m24550LdHgwGPDj(obj2, viecrqtn);
                    if (objM24550LdHgwGPDj2 != P.m18390jtfZsNJMlC()) {
                        break;
                    }
                    return objM24550LdHgwGPDj2;
                }
                if (iM24559NJMlC == 3) {
                    Object objM24552kFVOXoB = euzyh2.m24552kFVOXoB(c2561sNJMlCixm, i2, obj2, j, viecrqtn);
                    if (objM24552kFVOXoB != P.m18390jtfZsNJMlC()) {
                        break;
                    }
                    return objM24552kFVOXoB;
                }
                if (iM24559NJMlC == 4) {
                    if (j < euzyh2.m24546()) {
                        c2561sNJMlCixm.m25954ixm();
                    }
                    Object objM24550LdHgwGPDj3 = euzyh2.m24550LdHgwGPDj(obj2, viecrqtn);
                    if (objM24550LdHgwGPDj3 != P.m18390jtfZsNJMlC()) {
                        break;
                    }
                    return objM24550LdHgwGPDj3;
                }
                if (iM24559NJMlC == 5) {
                    c2561sNJMlCixm.m25954ixm();
                }
                euzyh = euzyh2;
                c2561sNJMlCixm2 = c2561sNJMlCixm;
                obj = obj2;
            } else {
                break;
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static /* synthetic */ void m24534JMlC(eUzyh euzyh, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i & 1) != 0) {
            j = 1;
        }
        euzyh.m24561kFVOXoBRSAaY(j);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0337Ue
    public InterfaceC2417RSAaY iterator() {
        return new zyhKqkFVOX();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i = (int) (f22356RSAaY.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f22365hKqkFVOX + ',');
        sb.append("data=[");
        int i2 = 0;
        boolean z = true;
        List listM24806qkFVOXoB = AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(f22359ZsNJMlCixm.get(this), f22354lCixm.get(this), f22355EcrQTnpuWeU.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM24806qkFVOXoB) {
            if (((C2561sNJMlCixm) obj) != AbstractC1693oBRSAa.f21135zyhKqkFVOX) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((C2561sNJMlCixm) next).f19289ixm;
            do {
                Object next2 = it.next();
                long j2 = ((C2561sNJMlCixm) next2).f19289ixm;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) next;
        long jM24546 = m24546();
        long jM24576zyhK = m24576zyhK();
        loop2: while (true) {
            int i3 = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            int i4 = i2;
            while (i4 < i3) {
                long j3 = (c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) + ((long) i4);
                if (j3 >= jM24576zyhK && j3 >= jM24546) {
                    break loop2;
                }
                Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i4);
                Object objM26015VOXoBRSAa = c2561sNJMlCixm.m26015VOXoBRSAa(i4);
                boolean z2 = z;
                if (objM26016RSAaY instanceof crQTnpuWeUz) {
                    string = (j3 >= jM24546 || j3 < jM24576zyhK) ? (j3 >= jM24576zyhK || j3 < jM24546) ? "cont" : "send" : "receive";
                } else if (objM26016RSAaY instanceof Mq) {
                    string = "EB(" + objM26016RSAaY + ')';
                } else if (N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21138jtfZsNJMlC) || N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY)) {
                    string = "resuming_sender";
                } else {
                    if (objM26016RSAaY != null && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21142oBRSAaY) && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21129lCixm) && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21134puWeUzyhK) && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.f21127fZsNJMl) && !N.m18265EcrQTnpuWeUzy(objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                        string = objM26016RSAaY.toString();
                    }
                    i4++;
                    z = z2;
                }
                if (objM26015VOXoBRSAa != null) {
                    sb.append('(' + string + ',' + objM26015VOXoBRSAa + "),");
                } else {
                    sb.append(string + ',');
                }
                i4++;
                z = z2;
            }
            boolean z3 = z;
            c2561sNJMlCixm = (C2561sNJMlCixm) c2561sNJMlCixm.m25957jtfZsNJMlC();
            if (c2561sNJMlCixm == null) {
                break;
            }
            z = z3;
            i2 = 0;
        }
        if (Rk.m18716GPDjtfZsNJMl(sb) == ',') {
            N.m18281oBRSAaY(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final Object m24537GPDjtfZsNJMl(C2561sNJMlCixm c2561sNJMlCixm, int i, long j, Object obj) {
        Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
        if (objM26016RSAaY == null) {
            if (j >= (f22356RSAaY.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC1693oBRSAa.f21137zyhKq;
                }
                if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, obj)) {
                    m24549xb13f1487();
                    return AbstractC1693oBRSAa.f21132qkFVOXoB;
                }
            }
        } else if (objM26016RSAaY == AbstractC1693oBRSAa.f21126RSAaYb && c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21129lCixm)) {
            m24549xb13f1487();
            return c2561sNJMlCixm.m26024jtfZsNJMlC(i);
        }
        return m24541sNJMl(c2561sNJMlCixm, i, j, obj);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1207sh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Object mo21367EcrQTnpuWeUzy(Object obj, vIEcrQTn viecrqtn) {
        return m24527EcrQTnpuWeUzy(this, obj, viecrqtn);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m24538yhKqkFVOX() {
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final boolean m24539RSAaYbLdHg() {
        while (true) {
            C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm = (C2561sNJMlCixm) f22359ZsNJMlCixm.get(this);
            long jM24546 = m24546();
            if (m24576zyhK() <= jM24546) {
                return false;
            }
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j = jM24546 / ((long) i);
            if (c2561sNJMlCixmM24570sNJMlCixm.f19289ixm == j || (c2561sNJMlCixmM24570sNJMlCixm = m24570sNJMlCixm(j, c2561sNJMlCixmM24570sNJMlCixm)) != null) {
                c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                if (m24542hKqkFVOXoB(c2561sNJMlCixmM24570sNJMlCixm, (int) (jM24546 % ((long) i)), jM24546)) {
                    return true;
                }
                f22361LdHgwGPDjtfZsNJM.compareAndSet(this, jM24546, 1 + jM24546);
            } else if (((C2561sNJMlCixm) f22359ZsNJMlCixm.get(this)).f19289ixm < j) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m24540yhKqkFVOXoB(long j, C2561sNJMlCixm c2561sNJMlCixm) {
        C2561sNJMlCixm c2561sNJMlCixm2;
        C2561sNJMlCixm c2561sNJMlCixm3;
        while (c2561sNJMlCixm.f19289ixm < j && (c2561sNJMlCixm3 = (C2561sNJMlCixm) c2561sNJMlCixm.m25957jtfZsNJMlC()) != null) {
            c2561sNJMlCixm = c2561sNJMlCixm3;
        }
        while (true) {
            if (!c2561sNJMlCixm.mo20586YbLdHgwGPDjtfZsN() || (c2561sNJMlCixm2 = (C2561sNJMlCixm) c2561sNJMlCixm.m25957jtfZsNJMlC()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22355EcrQTnpuWeU;
                while (true) {
                    AbstractC0802jh abstractC0802jh = (AbstractC0802jh) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0802jh.f19289ixm >= c2561sNJMlCixm.f19289ixm) {
                        return;
                    }
                    if (!c2561sNJMlCixm.m20583lCixm()) {
                        break;
                    }
                    if (AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater, this, abstractC0802jh, c2561sNJMlCixm)) {
                        if (abstractC0802jh.m20582EcrQTnpuWeU()) {
                            abstractC0802jh.m25956zyhKq();
                            return;
                        }
                        return;
                    } else if (c2561sNJMlCixm.m20582EcrQTnpuWeU()) {
                        c2561sNJMlCixm.m25956zyhKq();
                    }
                }
            } else {
                c2561sNJMlCixm = c2561sNJMlCixm2;
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1207sh
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo21368DjtfZs(Throwable th) {
        return m24558XoBRSAaYbLdHgw(th, false);
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final Object m24541sNJMl(C2561sNJMlCixm c2561sNJMlCixm, int i, long j, Object obj) {
        while (true) {
            Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
            if (objM26016RSAaY == null || objM26016RSAaY == AbstractC1693oBRSAa.f21142oBRSAaY) {
                if (j < (f22356RSAaY.get(this) & 1152921504606846975L)) {
                    if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21134puWeUzyhK)) {
                        m24549xb13f1487();
                        return AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC1693oBRSAa.f21137zyhKq;
                    }
                    if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, obj)) {
                        m24549xb13f1487();
                        return AbstractC1693oBRSAa.f21132qkFVOXoB;
                    }
                }
            } else {
                if (objM26016RSAaY != AbstractC1693oBRSAa.f21126RSAaYb) {
                    if (objM26016RSAaY != AbstractC1693oBRSAa.f21127fZsNJMl && objM26016RSAaY != AbstractC1693oBRSAa.f21134puWeUzyhK) {
                        if (objM26016RSAaY == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                            m24549xb13f1487();
                            return AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP;
                        }
                        if (objM26016RSAaY != AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY && c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21138jtfZsNJMlC)) {
                            boolean z = objM26016RSAaY instanceof Mq;
                            if (z) {
                                objM26016RSAaY = ((Mq) objM26016RSAaY).f17359zyhKqkFVOX;
                            }
                            if (m24565XoBRSAaYbLdH(objM26016RSAaY, c2561sNJMlCixm, i)) {
                                c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21129lCixm);
                                m24549xb13f1487();
                                return c2561sNJMlCixm.m26024jtfZsNJMlC(i);
                            }
                            c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21127fZsNJMl);
                            c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, false);
                            if (z) {
                                m24549xb13f1487();
                            }
                            return AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP;
                        }
                    }
                    return AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP;
                }
                if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21129lCixm)) {
                    m24549xb13f1487();
                    return c2561sNJMlCixm.m26024jtfZsNJMlC(i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m24542hKqkFVOXoB(C2561sNJMlCixm c2561sNJMlCixm, int i, long j) {
        Object objM26016RSAaY;
        do {
            objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
            if (objM26016RSAaY != null && objM26016RSAaY != AbstractC1693oBRSAa.f21142oBRSAaY) {
                if (objM26016RSAaY == AbstractC1693oBRSAa.f21126RSAaYb) {
                    return true;
                }
                if (objM26016RSAaY == AbstractC1693oBRSAa.f21127fZsNJMl || objM26016RSAaY == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz() || objM26016RSAaY == AbstractC1693oBRSAa.f21129lCixm || objM26016RSAaY == AbstractC1693oBRSAa.f21134puWeUzyhK) {
                    return false;
                }
                if (objM26016RSAaY == AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY) {
                    return true;
                }
                return objM26016RSAaY != AbstractC1693oBRSAa.f21138jtfZsNJMlC && j == m24546();
            }
        } while (!c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21134puWeUzyhK));
        m24549xb13f1487();
        return false;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final long m24543fZsNJMlCixm(C2561sNJMlCixm c2561sNJMlCixm) {
        do {
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            while (true) {
                i--;
                if (-1 < i) {
                    long j = (c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) + ((long) i);
                    if (j >= m24546()) {
                        while (true) {
                            Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
                            if (objM26016RSAaY != null && objM26016RSAaY != AbstractC1693oBRSAa.f21142oBRSAaY) {
                                if (objM26016RSAaY != AbstractC1693oBRSAa.f21126RSAaYb) {
                                    break;
                                }
                                return j;
                            }
                            if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                                c2561sNJMlCixm.m20585ixm();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            c2561sNJMlCixm = (C2561sNJMlCixm) c2561sNJMlCixm.m25955puWeUzyhK();
        } while (c2561sNJMlCixm != null);
        return -1L;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m24544lCixm(long j) {
        return j < m24591Cixm() || j < m24546() + ((long) this.f22365hKqkFVOX);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m24545EcrQTnpuW() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22357XoBRSAaYbLdHgw;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater, this, obj, obj == null ? AbstractC1693oBRSAa.f21141zyhKqkFVOX : AbstractC1693oBRSAa.f21140OXoBRSAaYbL));
        if (obj == null) {
            return;
        }
        ((InterfaceC1907DjtfZs) obj).invoke(m24581ixm());
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final long m24546() {
        return f22361LdHgwGPDjtfZsNJM.get(this);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean m24547x30d4d93a() {
        return m24553AaYbLdH(f22356RSAaY.get(this));
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m24548lCixm(Lq lq) {
        m24594fZsNJMl(lq, false);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m24549xb13f1487() {
        if (m24573qkFVOXoB()) {
            return;
        }
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) f22355EcrQTnpuWeU.get(this);
        while (true) {
            long andIncrement = f22362jtfZsNJMlC.getAndIncrement(this);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j = andIncrement / ((long) i);
            if (m24576zyhK() <= andIncrement) {
                if (c2561sNJMlCixm.f19289ixm < j && c2561sNJMlCixm.m25957jtfZsNJMlC() != null) {
                    m24540yhKqkFVOXoB(j, c2561sNJMlCixm);
                }
                m24534JMlC(this, 0L, 1, null);
                return;
            }
            if (c2561sNJMlCixm.f19289ixm != j) {
                C2561sNJMlCixm c2561sNJMlCixmM24590VOXoBRSAaYb = m24590VOXoBRSAaYb(j, c2561sNJMlCixm, andIncrement);
                if (c2561sNJMlCixmM24590VOXoBRSAaYb == null) {
                    continue;
                } else {
                    c2561sNJMlCixm = c2561sNJMlCixmM24590VOXoBRSAaYb;
                }
            }
            if (m24567RSAaYbLdHgwGPDjt(c2561sNJMlCixm, (int) (andIncrement % ((long) i)), andIncrement)) {
                m24534JMlC(this, 0L, 1, null);
                return;
            }
            m24534JMlC(this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final Object m24550LdHgwGPDj(Object obj, vIEcrQTn viecrqtn) throws IllegalAccessException, InvocationTargetException {
        C1484yo c1484yoM19706ixm;
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
        if (interfaceC1907DjtfZs == null || (c1484yoM19706ixm = AbstractC0440bb.m19706ixm(interfaceC1907DjtfZs, obj, null, 2, null)) == null) {
            Throwable thM24568Cixm = m24568Cixm();
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(thM24568Cixm)));
        } else {
            AbstractC2015x88314b18.m24459zyhKqkFVOX(c1484yoM19706ixm, m24568Cixm());
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(c1484yoM19706ixm)));
        }
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m24551OXoBRS(long j) {
        C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm;
        C1484yo c1484yoM19706ixm;
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) f22359ZsNJMlCixm.get(this);
        while (true) {
            long j2 = f22361LdHgwGPDjtfZsNJM.get(this);
            if (j < Math.max(((long) this.f22365hKqkFVOX) + j2, m24591Cixm())) {
                return;
            }
            if (f22361LdHgwGPDjtfZsNJM.compareAndSet(this, j2, 1 + j2)) {
                int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
                long j3 = j2 / ((long) i);
                int i2 = (int) (j2 % ((long) i));
                if (c2561sNJMlCixm.f19289ixm != j3) {
                    c2561sNJMlCixmM24570sNJMlCixm = m24570sNJMlCixm(j3, c2561sNJMlCixm);
                    if (c2561sNJMlCixmM24570sNJMlCixm == null) {
                        continue;
                    }
                } else {
                    c2561sNJMlCixmM24570sNJMlCixm = c2561sNJMlCixm;
                }
                Object objM24537GPDjtfZsNJMl = m24537GPDjtfZsNJMl(c2561sNJMlCixmM24570sNJMlCixm, i2, j2, null);
                if (objM24537GPDjtfZsNJMl != AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                    c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                    InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
                    if (interfaceC1907DjtfZs != null && (c1484yoM19706ixm = AbstractC0440bb.m19706ixm(interfaceC1907DjtfZs, objM24537GPDjtfZsNJMl, null, 2, null)) != null) {
                        throw c1484yoM19706ixm;
                    }
                } else if (j2 < m24576zyhK()) {
                    c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                }
                c2561sNJMlCixm = c2561sNJMlCixmM24570sNJMlCixm;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final Object m24552kFVOXoB(C2561sNJMlCixm c2561sNJMlCixm, int i, Object obj, long j, vIEcrQTn viecrqtn) {
        Ho ho;
        Object objM25889VOXoBRSAa;
        C2561sNJMlCixm c2561sNJMlCixmM24554zyhKq;
        C2502rQTnpuWeU c2502rQTnpuWeUM24869EcrQTnpuWeUzy = AaYbLdHgwGPDjtfZs.m24869EcrQTnpuWeUzy(O.m18337ixm(viecrqtn));
        try {
            int iM24559NJMlC = m24559NJMlC(c2561sNJMlCixm, i, obj, j, c2502rQTnpuWeUM24869EcrQTnpuWeUzy, false);
            if (iM24559NJMlC == 0) {
                c2561sNJMlCixm.m25954ixm();
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                if (iM24559NJMlC != 1) {
                    if (iM24559NJMlC != 2) {
                        if (iM24559NJMlC != 4) {
                            String str = "unexpected";
                            if (iM24559NJMlC != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            c2561sNJMlCixm.m25954ixm();
                            C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) f22354lCixm.get(this);
                            while (true) {
                                long andIncrement = f22356RSAaY.getAndIncrement(this);
                                long j2 = 1152921504606846975L & andIncrement;
                                boolean zM24597oBRSAaYb = m24597oBRSAaYb(andIncrement);
                                int i2 = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
                                long j3 = j2 / ((long) i2);
                                int i3 = (int) (j2 % ((long) i2));
                                str = str;
                                if (c2561sNJMlCixm2.f19289ixm != j3) {
                                    c2561sNJMlCixmM24554zyhKq = m24554zyhKq(j3, c2561sNJMlCixm2);
                                    if (c2561sNJMlCixmM24554zyhKq == null) {
                                        if (zM24597oBRSAaYb) {
                                        }
                                    }
                                } else {
                                    c2561sNJMlCixmM24554zyhKq = c2561sNJMlCixm2;
                                }
                                int iM24559NJMlC2 = m24559NJMlC(c2561sNJMlCixmM24554zyhKq, i3, obj, j2, c2502rQTnpuWeUM24869EcrQTnpuWeUzy, zM24597oBRSAaYb);
                                if (iM24559NJMlC2 == 0) {
                                    c2561sNJMlCixmM24554zyhKq.m25954ixm();
                                    C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                                    ho = Ho.f16996zyhKqkFVOX;
                                } else if (iM24559NJMlC2 == 1) {
                                    C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                                    ho = Ho.f16996zyhKqkFVOX;
                                } else if (iM24559NJMlC2 == 2) {
                                    if (!zM24597oBRSAaYb) {
                                        C2502rQTnpuWeU c2502rQTnpuWeU = AbstractC0361Ya.m19411zyhKqkFVOX(c2502rQTnpuWeUM24869EcrQTnpuWeUzy) ? c2502rQTnpuWeUM24869EcrQTnpuWeUzy : null;
                                        if (c2502rQTnpuWeU == null) {
                                            break;
                                        }
                                        m24599x9b5a29ab(c2502rQTnpuWeU, c2561sNJMlCixmM24554zyhKq, i3);
                                        break;
                                    }
                                    c2561sNJMlCixmM24554zyhKq.m20585ixm();
                                } else {
                                    if (iM24559NJMlC2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iM24559NJMlC2 != 4) {
                                        if (iM24559NJMlC2 == 5) {
                                            c2561sNJMlCixmM24554zyhKq.m25954ixm();
                                        }
                                        c2561sNJMlCixm2 = c2561sNJMlCixmM24554zyhKq;
                                    } else if (j2 < m24546()) {
                                        c2561sNJMlCixmM24554zyhKq.m25954ixm();
                                    }
                                }
                            }
                        } else if (j < m24546()) {
                            c2561sNJMlCixm.m25954ixm();
                        }
                        m24584HgwGPDjtfZsNJMl(obj, c2502rQTnpuWeUM24869EcrQTnpuWeUzy);
                        break;
                    } else {
                        m24599x9b5a29ab(c2502rQTnpuWeUM24869EcrQTnpuWeUzy, c2561sNJMlCixm, i);
                    }
                    objM25889VOXoBRSAa = c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25889VOXoBRSAa();
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
                    }
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        return objM25889VOXoBRSAa;
                    }
                    return Ho.f16996zyhKqkFVOX;
                }
                C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
                ho = Ho.f16996zyhKqkFVOX;
            }
            c2502rQTnpuWeUM24869EcrQTnpuWeUzy.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(ho));
            objM25889VOXoBRSAa = c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25889VOXoBRSAa();
            if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
            }
            if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                return objM25889VOXoBRSAa;
            }
            return Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25911VOXoBRSAaYb();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m24553AaYbLdH(long j) {
        return m24598jtfZsNJMl(j, true);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final C2561sNJMlCixm m24554zyhKq(long j, C2561sNJMlCixm c2561sNJMlCixm) {
        Object objM23332ixm;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22354lCixm;
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) AbstractC1693oBRSAa.m22989hKqkFVOX();
        loop0: while (true) {
            objM23332ixm = AbstractC0071.m23332ixm(c2561sNJMlCixm, j, interfaceC1999vIEcrQ);
            if (!AbstractC0847kh.m20644ixm(objM23332ixm)) {
                AbstractC0802jh abstractC0802jhM20643EcrQTnpuWeUzy = AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
                while (true) {
                    AbstractC0802jh abstractC0802jh = (AbstractC0802jh) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0802jh.f19289ixm >= abstractC0802jhM20643EcrQTnpuWeUzy.f19289ixm) {
                        break loop0;
                    }
                    if (!abstractC0802jhM20643EcrQTnpuWeUzy.m20583lCixm()) {
                        break;
                    }
                    if (AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater, this, abstractC0802jh, abstractC0802jhM20643EcrQTnpuWeUzy)) {
                        if (!abstractC0802jh.m20582EcrQTnpuWeU()) {
                            break loop0;
                        }
                        abstractC0802jh.m25956zyhKq();
                        break loop0;
                    }
                    if (abstractC0802jhM20643EcrQTnpuWeUzy.m20582EcrQTnpuWeU()) {
                        abstractC0802jhM20643EcrQTnpuWeUzy.m25956zyhKq();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0847kh.m20644ixm(objM23332ixm)) {
            m24574YbLdHgw();
            if (c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy) < m24546()) {
                c2561sNJMlCixm.m25954ixm();
            }
            return null;
        }
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
        long j2 = c2561sNJMlCixm2.f19289ixm;
        if (j2 <= j) {
            return c2561sNJMlCixm2;
        }
        int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
        m24586sNJMlCi(j2 * ((long) i));
        if (c2561sNJMlCixm2.f19289ixm * ((long) i) < m24546()) {
            c2561sNJMlCixm2.m25954ixm();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m24555EcrQTnpuWeU(C2561sNJMlCixm c2561sNJMlCixm, long j) {
        Object objM20442EcrQTnpuWeUzy = AbstractC0733i.m20442EcrQTnpuWeUzy(null, 1, null);
        loop0: while (c2561sNJMlCixm != null) {
            for (int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy - 1; -1 < i; i--) {
                if ((c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) + ((long) i) < j) {
                    break loop0;
                }
                while (true) {
                    Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
                    if (objM26016RSAaY != null && objM26016RSAaY != AbstractC1693oBRSAa.f21142oBRSAaY) {
                        if (!(objM26016RSAaY instanceof Mq)) {
                            if (!(objM26016RSAaY instanceof Lq)) {
                                break;
                            }
                            if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                                objM20442EcrQTnpuWeUzy = AbstractC0733i.m20443ixm(objM20442EcrQTnpuWeUzy, objM26016RSAaY);
                                c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, true);
                                break;
                            }
                        } else {
                            if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                                objM20442EcrQTnpuWeUzy = AbstractC0733i.m20443ixm(objM20442EcrQTnpuWeUzy, ((Mq) objM26016RSAaY).f17359zyhKqkFVOX);
                                c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, true);
                                break;
                            }
                        }
                    } else {
                        if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                            c2561sNJMlCixm.m20585ixm();
                            break;
                        }
                    }
                }
            }
            c2561sNJMlCixm = (C2561sNJMlCixm) c2561sNJMlCixm.m25955puWeUzyhK();
        }
        if (objM20442EcrQTnpuWeUzy != null) {
            if (!(objM20442EcrQTnpuWeUzy instanceof ArrayList)) {
                m24560tfZsNJ((Lq) objM20442EcrQTnpuWeUzy);
                return;
            }
            N.m18267RSAaYb(objM20442EcrQTnpuWeUzy, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM20442EcrQTnpuWeUzy;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m24560tfZsNJ((Lq) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final Object m24556JMlC(C2561sNJMlCixm c2561sNJMlCixm, int i, long j, vIEcrQTn viecrqtn) {
        C2561sNJMlCixm c2561sNJMlCixm2;
        C2502rQTnpuWeU c2502rQTnpuWeUM24869EcrQTnpuWeUzy = AaYbLdHgwGPDjtfZs.m24869EcrQTnpuWeUzy(O.m18337ixm(viecrqtn));
        try {
            Object objM24537GPDjtfZsNJMl = m24537GPDjtfZsNJMl(c2561sNJMlCixm, i, j, c2502rQTnpuWeUM24869EcrQTnpuWeUzy);
            if (objM24537GPDjtfZsNJMl != AbstractC1693oBRSAa.f21132qkFVOXoB) {
                J1 j1M24592jtfZsNJMlC = null;
                j1M24592jtfZsNJMlC = null;
                if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                    if (j < m24576zyhK()) {
                        c2561sNJMlCixm.m25954ixm();
                    }
                    C2561sNJMlCixm c2561sNJMlCixm3 = (C2561sNJMlCixm) m24525YbLdHgwG().get(this);
                    while (true) {
                        if (m24547x30d4d93a()) {
                            m24589bLdHgwGPDjtfZs(c2502rQTnpuWeUM24869EcrQTnpuWeUzy);
                            break;
                        }
                        long andIncrement = m24502vIEcrQTnpuWeU().getAndIncrement(this);
                        int i2 = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
                        long j2 = andIncrement / ((long) i2);
                        int i3 = (int) (andIncrement % ((long) i2));
                        if (c2561sNJMlCixm3.f19289ixm != j2) {
                            C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm = m24570sNJMlCixm(j2, c2561sNJMlCixm3);
                            if (c2561sNJMlCixmM24570sNJMlCixm != null) {
                                c2561sNJMlCixm2 = c2561sNJMlCixmM24570sNJMlCixm;
                            }
                        } else {
                            c2561sNJMlCixm2 = c2561sNJMlCixm3;
                        }
                        objM24537GPDjtfZsNJMl = m24537GPDjtfZsNJMl(c2561sNJMlCixm2, i3, andIncrement, c2502rQTnpuWeUM24869EcrQTnpuWeUzy);
                        C2561sNJMlCixm c2561sNJMlCixm4 = c2561sNJMlCixm2;
                        if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                            C2502rQTnpuWeU c2502rQTnpuWeU = AbstractC0361Ya.m19411zyhKqkFVOX(c2502rQTnpuWeUM24869EcrQTnpuWeUzy) ? c2502rQTnpuWeUM24869EcrQTnpuWeUzy : null;
                            if (c2502rQTnpuWeU == null) {
                                break;
                            }
                            m24575EcrQTnpuWeUzyhK(c2502rQTnpuWeU, c2561sNJMlCixm4, i3);
                            break;
                        }
                        if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                            if (andIncrement < m24576zyhK()) {
                                c2561sNJMlCixm4.m25954ixm();
                            }
                            c2561sNJMlCixm3 = c2561sNJMlCixm4;
                        } else {
                            if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21137zyhKq) {
                                throw new IllegalStateException("unexpected");
                            }
                            c2561sNJMlCixm4.m25954ixm();
                            InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
                            if (interfaceC1907DjtfZs != null) {
                                j1M24592jtfZsNJMlC = m24592jtfZsNJMlC(interfaceC1907DjtfZs);
                            }
                        }
                    }
                } else {
                    c2561sNJMlCixm.m25954ixm();
                    InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = this.f22364EcrQTnpuWeUz;
                    if (interfaceC1907DjtfZs2 != null) {
                        j1M24592jtfZsNJMlC = m24592jtfZsNJMlC(interfaceC1907DjtfZs2);
                    }
                }
                c2502rQTnpuWeUM24869EcrQTnpuWeUzy.mo19479qkFVOXoB(objM24537GPDjtfZsNJMl, (InterfaceC2260KqkFVOXoBRSA) j1M24592jtfZsNJMlC);
                break;
            }
            m24575EcrQTnpuWeUzyhK(c2502rQTnpuWeUM24869EcrQTnpuWeUzy, c2561sNJMlCixm, i);
            Object objM25889VOXoBRSAa = c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25889VOXoBRSAa();
            if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
            }
            return objM25889VOXoBRSAa;
        } catch (Throwable th) {
            c2502rQTnpuWeUM24869EcrQTnpuWeUzy.m25911VOXoBRSAaYb();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m24557puWeUzyh() {
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean m24558XoBRSAaYbLdHgw(Throwable th, boolean z) {
        if (z) {
            m24579sNJMlC();
        }
        boolean zM22949zyhKqkFVOX = AbstractC1691zyhKq.m22949zyhKqkFVOX(f22360Cixm, this, AbstractC1693oBRSAa.f21130DjtfZsNJMl, th);
        if (z) {
            m24569HgwGPDjtf();
        } else {
            m24596oBRSAaYbLdHgwGPD();
        }
        m24574YbLdHgw();
        m24538yhKqkFVOX();
        if (zM22949zyhKqkFVOX) {
            m24545EcrQTnpuW();
        }
        return zM22949zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final int m24559NJMlC(C2561sNJMlCixm c2561sNJMlCixm, int i, Object obj, long j, Object obj2, boolean z) {
        c2561sNJMlCixm.m26018ZsNJMlCixm(i, obj);
        if (z) {
            return m24585sNJMlCixm(c2561sNJMlCixm, i, obj, j, obj2, z);
        }
        Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
        if (objM26016RSAaY == null) {
            if (m24544lCixm(j)) {
                if (c2561sNJMlCixm.m26023xm(i, null, AbstractC1693oBRSAa.f21126RSAaYb)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c2561sNJMlCixm.m26023xm(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM26016RSAaY instanceof Lq) {
            c2561sNJMlCixm.m26019sNJMlCixm(i);
            if (m24577npuWeUzy(objM26016RSAaY, obj)) {
                c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21129lCixm);
                m24582Cixm();
                return 0;
            }
            if (c2561sNJMlCixm.m26022AaYbLdHgwGPDjtfZ(i, AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) == AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) {
                return 5;
            }
            c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, true);
            return 5;
        }
        return m24585sNJMlCixm(c2561sNJMlCixm, i, obj, j, obj2, z);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m24560tfZsNJ(Lq lq) {
        m24594fZsNJMl(lq, true);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m24561kFVOXoBRSAaY(long j) {
        if ((f22358zyhKqkFVO.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((f22358zyhKqkFVO.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m24562eUzyhK(long j) throws IllegalAccessException, InvocationTargetException {
        m24578qkFVOXoBRSAaY(m24566OXoBRSAa(j));
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final boolean m24563TnpuWeUzyhK(long j) {
        if (m24597oBRSAaYb(j)) {
            return false;
        }
        return !m24544lCixm(j & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean m24564ZsNJMlCixm(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return m24558XoBRSAaYbLdHgw(th, true);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final boolean m24565XoBRSAaYbLdH(Object obj, C2561sNJMlCixm c2561sNJMlCixm, int i) {
        if (obj instanceof crQTnpuWeUz) {
            N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC1693oBRSAa.m22980LdHgwGPDjtfZsNJM((crQTnpuWeUz) obj, Ho.f16996zyhKqkFVOX, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final C2561sNJMlCixm m24566OXoBRSAa(long j) {
        C2561sNJMlCixm c2561sNJMlCixmM24571Cixm = m24571Cixm();
        if (mo23663xm()) {
            long jM24543fZsNJMlCixm = m24543fZsNJMlCixm(c2561sNJMlCixmM24571Cixm);
            if (jM24543fZsNJMlCixm != -1) {
                m24551OXoBRS(jM24543fZsNJMlCixm);
            }
        }
        m24555EcrQTnpuWeU(c2561sNJMlCixmM24571Cixm, j);
        return c2561sNJMlCixmM24571Cixm;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final boolean m24567RSAaYbLdHgwGPDjt(C2561sNJMlCixm c2561sNJMlCixm, int i, long j) {
        Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
        if (!(objM26016RSAaY instanceof Lq) || j < f22361LdHgwGPDjtfZsNJM.get(this) || !c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY)) {
            return m24583(c2561sNJMlCixm, i, j);
        }
        if (m24565XoBRSAaYbLdH(objM26016RSAaY, c2561sNJMlCixm, i)) {
            c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21126RSAaYb);
            return true;
        }
        c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21127fZsNJMl);
        c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, false);
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0337Ue
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public Object mo19049RSAaYbLdHgwGP(vIEcrQTn viecrqtn) {
        return m24517zyhKq(this, viecrqtn);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final Throwable m24568Cixm() {
        Throwable thM24581ixm = m24581ixm();
        return thM24581ixm == null ? new C1823SAaYbLdH("Channel was closed") : thM24581ixm;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m24569HgwGPDjtf() {
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22356RSAaY;
        do {
            j = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, AbstractC1693oBRSAa.m22970sNJMlCixm(1152921504606846975L & j, 3)));
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final C2561sNJMlCixm m24570sNJMlCixm(long j, C2561sNJMlCixm c2561sNJMlCixm) {
        Object objM23332ixm;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22359ZsNJMlCixm;
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) AbstractC1693oBRSAa.m22989hKqkFVOX();
        loop0: while (true) {
            objM23332ixm = AbstractC0071.m23332ixm(c2561sNJMlCixm, j, interfaceC1999vIEcrQ);
            if (!AbstractC0847kh.m20644ixm(objM23332ixm)) {
                AbstractC0802jh abstractC0802jhM20643EcrQTnpuWeUzy = AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
                while (true) {
                    AbstractC0802jh abstractC0802jh = (AbstractC0802jh) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0802jh.f19289ixm >= abstractC0802jhM20643EcrQTnpuWeUzy.f19289ixm) {
                        break loop0;
                    }
                    if (!abstractC0802jhM20643EcrQTnpuWeUzy.m20583lCixm()) {
                        break;
                    }
                    if (AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater, this, abstractC0802jh, abstractC0802jhM20643EcrQTnpuWeUzy)) {
                        if (!abstractC0802jh.m20582EcrQTnpuWeU()) {
                            break loop0;
                        }
                        abstractC0802jh.m25956zyhKq();
                        break loop0;
                    }
                    if (abstractC0802jhM20643EcrQTnpuWeUzy.m20582EcrQTnpuWeU()) {
                        abstractC0802jhM20643EcrQTnpuWeUzy.m25956zyhKq();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0847kh.m20644ixm(objM23332ixm)) {
            m24574YbLdHgw();
            if (c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy) < m24576zyhK()) {
                c2561sNJMlCixm.m25954ixm();
            }
            return null;
        }
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
        if (!m24573qkFVOXoB() && j <= m24591Cixm() / ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f22355EcrQTnpuWeU;
            while (true) {
                AbstractC0802jh abstractC0802jh2 = (AbstractC0802jh) atomicReferenceFieldUpdater2.get(this);
                if (abstractC0802jh2.f19289ixm >= c2561sNJMlCixm2.f19289ixm || !c2561sNJMlCixm2.m20583lCixm()) {
                    break;
                }
                if (AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater2, this, abstractC0802jh2, c2561sNJMlCixm2)) {
                    if (!abstractC0802jh2.m20582EcrQTnpuWeU()) {
                        break;
                    }
                    abstractC0802jh2.m25956zyhKq();
                    break;
                }
                if (c2561sNJMlCixm2.m20582EcrQTnpuWeU()) {
                    c2561sNJMlCixm2.m25956zyhKq();
                }
            }
        }
        long j2 = c2561sNJMlCixm2.f19289ixm;
        if (j2 <= j) {
            return c2561sNJMlCixm2;
        }
        int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
        m24588DjtfZsNJ(j2 * ((long) i));
        if (c2561sNJMlCixm2.f19289ixm * ((long) i) < m24576zyhK()) {
            c2561sNJMlCixm2.m25954ixm();
        }
        return null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final C2561sNJMlCixm m24571Cixm() {
        Object obj = f22355EcrQTnpuWeU.get(this);
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) f22354lCixm.get(this);
        if (c2561sNJMlCixm.f19289ixm > ((C2561sNJMlCixm) obj).f19289ixm) {
            obj = c2561sNJMlCixm;
        }
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) f22359ZsNJMlCixm.get(this);
        if (c2561sNJMlCixm2.f19289ixm > ((C2561sNJMlCixm) obj).f19289ixm) {
            obj = c2561sNJMlCixm2;
        }
        return (C2561sNJMlCixm) AbstractC0071.m23331EcrQTnpuWeUzy((AbstractC2516EcrQTnpuWeUzy) obj);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ */
    public boolean mo23663xm() {
        return false;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final Object m24572qkFVOXoBRSAaY(Object obj) {
        C2561sNJMlCixm c2561sNJMlCixmM24554zyhKq;
        Object obj2 = AbstractC1693oBRSAa.f21126RSAaYb;
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) f22354lCixm.get(this);
        while (true) {
            long andIncrement = f22356RSAaY.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zM24597oBRSAaYb = m24597oBRSAaYb(andIncrement);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j2 = j / ((long) i);
            int i2 = (int) (j % ((long) i));
            if (c2561sNJMlCixm.f19289ixm != j2) {
                c2561sNJMlCixmM24554zyhKq = m24554zyhKq(j2, c2561sNJMlCixm);
                if (c2561sNJMlCixmM24554zyhKq == null) {
                    if (zM24597oBRSAaYb) {
                        return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
                    }
                }
            } else {
                c2561sNJMlCixmM24554zyhKq = c2561sNJMlCixm;
            }
            Object obj3 = obj;
            int iM24559NJMlC = m24559NJMlC(c2561sNJMlCixmM24554zyhKq, i2, obj3, j, obj2, zM24597oBRSAaYb);
            c2561sNJMlCixm = c2561sNJMlCixmM24554zyhKq;
            if (iM24559NJMlC == 0) {
                c2561sNJMlCixm.m25954ixm();
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(Ho.f16996zyhKqkFVOX);
            }
            if (iM24559NJMlC == 1) {
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(Ho.f16996zyhKqkFVOX);
            }
            if (iM24559NJMlC == 2) {
                if (zM24597oBRSAaYb) {
                    c2561sNJMlCixm.m20585ixm();
                    return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
                }
                Lq lq = obj2 instanceof Lq ? (Lq) obj2 : null;
                if (lq != null) {
                    m24599x9b5a29ab(lq, c2561sNJMlCixm, i2);
                }
                m24551OXoBRS((c2561sNJMlCixm.f19289ixm * ((long) i)) + ((long) i2));
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(Ho.f16996zyhKqkFVOX);
            }
            if (iM24559NJMlC == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM24559NJMlC == 4) {
                if (j < m24546()) {
                    c2561sNJMlCixm.m25954ixm();
                }
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
            }
            if (iM24559NJMlC == 5) {
                c2561sNJMlCixm.m25954ixm();
            }
            obj = obj3;
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final boolean m24573qkFVOXoB() {
        long jM24591Cixm = m24591Cixm();
        return jM24591Cixm == 0 || jM24591Cixm == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m24574YbLdHgw() {
        mo21370OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m24575EcrQTnpuWeUzyhK(Lq lq, C2561sNJMlCixm c2561sNJMlCixm, int i) {
        m24557puWeUzyh();
        lq.mo18092EcrQTnpuWeUzy(c2561sNJMlCixm, i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1207sh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo21369zyhKqkFVOX(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f22357XoBRSAaYbLdHgw, this, null, interfaceC1907DjtfZs)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22357XoBRSAaYbLdHgw;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != AbstractC1693oBRSAa.f21141zyhKqkFVOX) {
                if (obj == AbstractC1693oBRSAa.f21140OXoBRSAaYbL) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f22357XoBRSAaYbLdHgw, this, AbstractC1693oBRSAa.f21141zyhKqkFVOX, AbstractC1693oBRSAa.f21140OXoBRSAaYbL));
        interfaceC1907DjtfZs.invoke(m24581ixm());
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final long m24576zyhK() {
        return f22356RSAaY.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final boolean m24577npuWeUzy(Object obj, Object obj2) {
        if (obj instanceof zyhKqkFVOX) {
            N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((zyhKqkFVOX) obj).m24605lCixm(obj2);
        }
        if (obj instanceof crQTnpuWeUz) {
            N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            crQTnpuWeUz crqtnpuweuz = (crQTnpuWeUz) obj;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
            return AbstractC1693oBRSAa.m22968RSAaY(crqtnpuweuz, obj2, (InterfaceC2260KqkFVOXoBRSA) (interfaceC1907DjtfZs != null ? m24592jtfZsNJMlC(interfaceC1907DjtfZs) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m24578qkFVOXoBRSAaY(C2561sNJMlCixm c2561sNJMlCixm) throws IllegalAccessException, InvocationTargetException {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
        C1484yo c1484yoM19705EcrQTnpuWeUzy = null;
        Object objM20442EcrQTnpuWeUzy = AbstractC0733i.m20442EcrQTnpuWeUzy(null, 1, null);
        loop0: do {
            for (int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy - 1; -1 < i; i--) {
                long j = (c2561sNJMlCixm.f19289ixm * ((long) AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy)) + ((long) i);
                while (true) {
                    Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
                    if (objM26016RSAaY == AbstractC1693oBRSAa.f21129lCixm) {
                        break loop0;
                    }
                    if (objM26016RSAaY != AbstractC1693oBRSAa.f21126RSAaYb) {
                        if (objM26016RSAaY != AbstractC1693oBRSAa.f21142oBRSAaY && objM26016RSAaY != null) {
                            if (!(objM26016RSAaY instanceof Lq) && !(objM26016RSAaY instanceof Mq)) {
                                if (objM26016RSAaY != AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY && objM26016RSAaY != AbstractC1693oBRSAa.f21138jtfZsNJMlC) {
                                    if (objM26016RSAaY != AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j < m24546()) {
                                    break loop0;
                                }
                                Lq lq = objM26016RSAaY instanceof Mq ? ((Mq) objM26016RSAaY).f17359zyhKqkFVOX : (Lq) objM26016RSAaY;
                                if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                                    if (interfaceC1907DjtfZs != null) {
                                        c1484yoM19705EcrQTnpuWeUzy = AbstractC0440bb.m19705EcrQTnpuWeUzy(interfaceC1907DjtfZs, c2561sNJMlCixm.m26015VOXoBRSAa(i), c1484yoM19705EcrQTnpuWeUzy);
                                    }
                                    objM20442EcrQTnpuWeUzy = AbstractC0733i.m20443ixm(objM20442EcrQTnpuWeUzy, lq);
                                    c2561sNJMlCixm.m26019sNJMlCixm(i);
                                    c2561sNJMlCixm.m20585ixm();
                                    break;
                                }
                            }
                        } else {
                            if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                                c2561sNJMlCixm.m20585ixm();
                                break;
                            }
                        }
                    } else {
                        if (j < m24546()) {
                            break loop0;
                        }
                        if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.m22976EcrQTnpuWeUz())) {
                            if (interfaceC1907DjtfZs != null) {
                                c1484yoM19705EcrQTnpuWeUzy = AbstractC0440bb.m19705EcrQTnpuWeUzy(interfaceC1907DjtfZs, c2561sNJMlCixm.m26015VOXoBRSAa(i), c1484yoM19705EcrQTnpuWeUzy);
                            }
                            c2561sNJMlCixm.m26019sNJMlCixm(i);
                            c2561sNJMlCixm.m20585ixm();
                            break;
                        }
                    }
                }
            }
            c2561sNJMlCixm = (C2561sNJMlCixm) c2561sNJMlCixm.m25955puWeUzyhK();
        } while (c2561sNJMlCixm != null);
        if (objM20442EcrQTnpuWeUzy != null) {
            if (objM20442EcrQTnpuWeUzy instanceof ArrayList) {
                N.m18267RSAaYb(objM20442EcrQTnpuWeUzy, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM20442EcrQTnpuWeUzy;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m24548lCixm((Lq) arrayList.get(size));
                }
            } else {
                m24548lCixm((Lq) objM20442EcrQTnpuWeUzy);
            }
        }
        if (c1484yoM19705EcrQTnpuWeUzy != null) {
            throw c1484yoM19705EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m24579sNJMlC() {
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22356RSAaY;
        do {
            j = atomicLongFieldUpdater.get(this);
            if (((int) (j >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, AbstractC1693oBRSAa.m22970sNJMlCixm(1152921504606846975L & j, 1)));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final InterfaceC2260KqkFVOXoBRSA m24580LdHgwGPDjtfZsNJM(final InterfaceC1907DjtfZs interfaceC1907DjtfZs, final Object obj) {
        return new InterfaceC2260KqkFVOXoBRSA() { // from class: com.dev47apps.obsdroidcam.ᡊöỌÒᢣä㢿oḃB㙫íョü㷵Î㶉ÔᖞýၛRᰌSᠥA㳒Ñ㞛a㧤êㄍãⷝæ㝳YᐴÐỀbὰÓᙠLᱱdኡH㗄ìጒg
            @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return eUzyh.m24512zyhKqkFVO(interfaceC1907DjtfZs, obj, (Throwable) obj2, obj3, (InterfaceC2263LdHgwGPDjt) obj4);
            }
        };
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final Throwable m24581ixm() {
        return (Throwable) f22360Cixm.get(this);
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public void m24582Cixm() {
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final boolean m24583(C2561sNJMlCixm c2561sNJMlCixm, int i, long j) {
        while (true) {
            Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
            if (objM26016RSAaY instanceof Lq) {
                if (j < f22361LdHgwGPDjtfZsNJM.get(this)) {
                    if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, new Mq((Lq) objM26016RSAaY))) {
                        return true;
                    }
                } else if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21139qkFVOXoBRSAaY)) {
                    if (m24565XoBRSAaYbLdH(objM26016RSAaY, c2561sNJMlCixm, i)) {
                        c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21126RSAaYb);
                        return true;
                    }
                    c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21127fZsNJMl);
                    c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, false);
                    return false;
                }
            } else {
                if (objM26016RSAaY == AbstractC1693oBRSAa.f21127fZsNJMl) {
                    return false;
                }
                if (objM26016RSAaY == null) {
                    if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21142oBRSAaY)) {
                        return true;
                    }
                } else {
                    if (objM26016RSAaY == AbstractC1693oBRSAa.f21126RSAaYb || objM26016RSAaY == AbstractC1693oBRSAa.f21134puWeUzyhK || objM26016RSAaY == AbstractC1693oBRSAa.f21129lCixm || objM26016RSAaY == AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN || objM26016RSAaY == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                        return true;
                    }
                    if (objM26016RSAaY != AbstractC1693oBRSAa.f21138jtfZsNJMlC) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM26016RSAaY).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m24584HgwGPDjtfZsNJMl(Object obj, crQTnpuWeUz crqtnpuweuz) throws IllegalAccessException, InvocationTargetException {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
        if (interfaceC1907DjtfZs != null) {
            AbstractC0440bb.m19707zyhKqkFVOX(interfaceC1907DjtfZs, obj, crqtnpuweuz.getContext());
        }
        Throwable thM24568Cixm = m24568Cixm();
        C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
        crqtnpuweuz.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(thM24568Cixm)));
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final int m24585sNJMlCixm(C2561sNJMlCixm c2561sNJMlCixm, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objM26016RSAaY = c2561sNJMlCixm.m26016RSAaY(i);
            if (objM26016RSAaY == null) {
                if (!m24544lCixm(j) || z) {
                    if (z) {
                        if (c2561sNJMlCixm.m26023xm(i, null, AbstractC1693oBRSAa.f21127fZsNJMl)) {
                            c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c2561sNJMlCixm.m26023xm(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c2561sNJMlCixm.m26023xm(i, null, AbstractC1693oBRSAa.f21126RSAaYb)) {
                    return 1;
                }
            } else {
                if (objM26016RSAaY != AbstractC1693oBRSAa.f21142oBRSAaY) {
                    if (objM26016RSAaY == AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) {
                        c2561sNJMlCixm.m26019sNJMlCixm(i);
                        return 5;
                    }
                    if (objM26016RSAaY == AbstractC1693oBRSAa.f21134puWeUzyhK) {
                        c2561sNJMlCixm.m26019sNJMlCixm(i);
                        return 5;
                    }
                    if (objM26016RSAaY == AbstractC1693oBRSAa.m22976EcrQTnpuWeUz()) {
                        c2561sNJMlCixm.m26019sNJMlCixm(i);
                        m24574YbLdHgw();
                        return 4;
                    }
                    c2561sNJMlCixm.m26019sNJMlCixm(i);
                    if (objM26016RSAaY instanceof Mq) {
                        objM26016RSAaY = ((Mq) objM26016RSAaY).f17359zyhKqkFVOX;
                    }
                    if (m24577npuWeUzy(objM26016RSAaY, obj)) {
                        c2561sNJMlCixm.m26014lCixm(i, AbstractC1693oBRSAa.f21129lCixm);
                        m24582Cixm();
                        return 0;
                    }
                    if (c2561sNJMlCixm.m26022AaYbLdHgwGPDjtfZ(i, AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) != AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN) {
                        c2561sNJMlCixm.m26021LdHgwGPDjtfZsNJM(i, true);
                    }
                    return 5;
                }
                if (c2561sNJMlCixm.m26023xm(i, objM26016RSAaY, AbstractC1693oBRSAa.f21126RSAaYb)) {
                    return 1;
                }
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0337Ue
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object mo19050jtfZsNJMlC() {
        C2561sNJMlCixm c2561sNJMlCixmM24570sNJMlCixm;
        long j = f22361LdHgwGPDjtfZsNJM.get(this);
        long j2 = f22356RSAaY.get(this);
        if (m24553AaYbLdH(j2)) {
            return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24581ixm());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25941EcrQTnpuWeUzy();
        }
        Object obj = AbstractC1693oBRSAa.f21136YbLdHgwGPDjtfZsN;
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) m24525YbLdHgwG().get(this);
        while (!m24547x30d4d93a()) {
            long andIncrement = m24502vIEcrQTnpuWeU().getAndIncrement(this);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j3 = andIncrement / ((long) i);
            int i2 = (int) (andIncrement % ((long) i));
            if (c2561sNJMlCixm.f19289ixm != j3) {
                c2561sNJMlCixmM24570sNJMlCixm = m24570sNJMlCixm(j3, c2561sNJMlCixm);
                if (c2561sNJMlCixmM24570sNJMlCixm == null) {
                    continue;
                }
            } else {
                c2561sNJMlCixmM24570sNJMlCixm = c2561sNJMlCixm;
            }
            Object objM24537GPDjtfZsNJMl = m24537GPDjtfZsNJMl(c2561sNJMlCixmM24570sNJMlCixm, i2, andIncrement, obj);
            if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21132qkFVOXoB) {
                Lq lq = obj instanceof Lq ? (Lq) obj : null;
                if (lq != null) {
                    m24575EcrQTnpuWeUzyhK(lq, c2561sNJMlCixmM24570sNJMlCixm, i2);
                }
                m24595OXoBRSAaYbLdHg(andIncrement);
                c2561sNJMlCixmM24570sNJMlCixm.m20585ixm();
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25941EcrQTnpuWeUzy();
            }
            if (objM24537GPDjtfZsNJMl != AbstractC1693oBRSAa.f21131RSAaYbLdHgwGP) {
                if (objM24537GPDjtfZsNJMl == AbstractC1693oBRSAa.f21137zyhKq) {
                    throw new IllegalStateException("unexpected");
                }
                c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(objM24537GPDjtfZsNJMl);
            }
            if (andIncrement < m24576zyhK()) {
                c2561sNJMlCixmM24570sNJMlCixm.m25954ixm();
            }
            c2561sNJMlCixm = c2561sNJMlCixmM24570sNJMlCixm;
        }
        return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24581ixm());
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m24586sNJMlCi(long j) {
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22356RSAaY;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j) {
                return;
            }
        } while (!f22356RSAaY.compareAndSet(this, j2, AbstractC1693oBRSAa.m22970sNJMlCixm(j3, (int) (j2 >> 60))));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1207sh
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public boolean mo21370OXoBRSAaYbL() {
        return m24597oBRSAaYb(f22356RSAaY.get(this));
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m24587Cixm(Throwable th, Object obj, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f22364EcrQTnpuWeUz;
        N.m18273ixm(interfaceC1907DjtfZs);
        AbstractC0440bb.m19707zyhKqkFVOX(interfaceC1907DjtfZs, obj, interfaceC2263LdHgwGPDjt);
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void m24588DjtfZsNJ(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22361LdHgwGPDjtfZsNJM;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j) {
                return;
            }
            long j3 = j;
            if (f22361LdHgwGPDjtfZsNJM.compareAndSet(this, j2, j3)) {
                return;
            } else {
                j = j3;
            }
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m24589bLdHgwGPDjtfZs(crQTnpuWeUz crqtnpuweuz) {
        C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
        crqtnpuweuz.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(m24593tfZsNJMlCixm())));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1207sh
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public Object mo21371zyhKqkFVOX(Object obj) {
        C2561sNJMlCixm c2561sNJMlCixmM24554zyhKq;
        if (m24563TnpuWeUzyhK(f22356RSAaY.get(this))) {
            return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25941EcrQTnpuWeUzy();
        }
        Object obj2 = AbstractC1693oBRSAa.f21127fZsNJMl;
        C2561sNJMlCixm c2561sNJMlCixm = (C2561sNJMlCixm) f22354lCixm.get(this);
        while (true) {
            long andIncrement = f22356RSAaY.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zM24597oBRSAaYb = m24597oBRSAaYb(andIncrement);
            int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
            long j2 = j / ((long) i);
            int i2 = (int) (j % ((long) i));
            if (c2561sNJMlCixm.f19289ixm != j2) {
                c2561sNJMlCixmM24554zyhKq = m24554zyhKq(j2, c2561sNJMlCixm);
                if (c2561sNJMlCixmM24554zyhKq == null) {
                    if (zM24597oBRSAaYb) {
                        return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
                    }
                }
            } else {
                c2561sNJMlCixmM24554zyhKq = c2561sNJMlCixm;
            }
            Object obj3 = obj;
            int iM24559NJMlC = m24559NJMlC(c2561sNJMlCixmM24554zyhKq, i2, obj3, j, obj2, zM24597oBRSAaYb);
            c2561sNJMlCixm = c2561sNJMlCixmM24554zyhKq;
            if (iM24559NJMlC == 0) {
                c2561sNJMlCixm.m25954ixm();
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(Ho.f16996zyhKqkFVOX);
            }
            if (iM24559NJMlC == 1) {
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25942ixm(Ho.f16996zyhKqkFVOX);
            }
            if (iM24559NJMlC == 2) {
                if (zM24597oBRSAaYb) {
                    c2561sNJMlCixm.m20585ixm();
                    return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
                }
                Lq lq = obj2 instanceof Lq ? (Lq) obj2 : null;
                if (lq != null) {
                    m24599x9b5a29ab(lq, c2561sNJMlCixm, i2);
                }
                c2561sNJMlCixm.m20585ixm();
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25941EcrQTnpuWeUzy();
            }
            if (iM24559NJMlC == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM24559NJMlC == 4) {
                if (j < m24546()) {
                    c2561sNJMlCixm.m25954ixm();
                }
                return AbstractC2511kFVOXoBRSAa.f23500zyhKqkFVOX.m25943zyhKqkFVOX(m24568Cixm());
            }
            if (iM24559NJMlC == 5) {
                c2561sNJMlCixm.m25954ixm();
            }
            obj = obj3;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0337Ue
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo19051oBRSAaY(CancellationException cancellationException) {
        m24564ZsNJMlCixm(cancellationException);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final C2561sNJMlCixm m24590VOXoBRSAaYb(long j, C2561sNJMlCixm c2561sNJMlCixm, long j2) {
        Object objM23332ixm;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22355EcrQTnpuWeU;
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) AbstractC1693oBRSAa.m22989hKqkFVOX();
        loop0: while (true) {
            objM23332ixm = AbstractC0071.m23332ixm(c2561sNJMlCixm, j, interfaceC1999vIEcrQ);
            if (!AbstractC0847kh.m20644ixm(objM23332ixm)) {
                AbstractC0802jh abstractC0802jhM20643EcrQTnpuWeUzy = AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
                while (true) {
                    AbstractC0802jh abstractC0802jh = (AbstractC0802jh) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0802jh.f19289ixm >= abstractC0802jhM20643EcrQTnpuWeUzy.f19289ixm) {
                        break loop0;
                    }
                    if (!abstractC0802jhM20643EcrQTnpuWeUzy.m20583lCixm()) {
                        break;
                    }
                    if (AbstractC1691zyhKq.m22949zyhKqkFVOX(atomicReferenceFieldUpdater, this, abstractC0802jh, abstractC0802jhM20643EcrQTnpuWeUzy)) {
                        if (!abstractC0802jh.m20582EcrQTnpuWeU()) {
                            break loop0;
                        }
                        abstractC0802jh.m25956zyhKq();
                        break loop0;
                    }
                    if (abstractC0802jhM20643EcrQTnpuWeUzy.m20582EcrQTnpuWeU()) {
                        abstractC0802jhM20643EcrQTnpuWeUzy.m25956zyhKq();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0847kh.m20644ixm(objM23332ixm)) {
            m24574YbLdHgw();
            m24540yhKqkFVOXoB(j, c2561sNJMlCixm);
            m24534JMlC(this, 0L, 1, null);
            return null;
        }
        C2561sNJMlCixm c2561sNJMlCixm2 = (C2561sNJMlCixm) AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
        if (c2561sNJMlCixm2.f19289ixm <= j) {
            return c2561sNJMlCixm2;
        }
        long j3 = c2561sNJMlCixm2.f19289ixm;
        int i = AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy;
        if (f22362jtfZsNJMlC.compareAndSet(this, j2 + 1, j3 * ((long) i))) {
            m24561kFVOXoBRSAaY((c2561sNJMlCixm2.f19289ixm * ((long) i)) - j2);
        } else {
            m24534JMlC(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final long m24591Cixm() {
        return f22362jtfZsNJMlC.get(this);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final J1 m24592jtfZsNJMlC(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        return new EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final Throwable m24593tfZsNJMlCixm() {
        Throwable thM24581ixm = m24581ixm();
        return thM24581ixm == null ? new C1709xc8b28940("Channel was closed") : thM24581ixm;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final void m24594fZsNJMl(Lq lq, boolean z) {
        if (lq instanceof crQTnpuWeUz) {
            vIEcrQTn viecrqtn = (vIEcrQTn) lq;
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(z ? m24593tfZsNJMlCixm() : m24568Cixm())));
        } else {
            if (lq instanceof zyhKqkFVOX) {
                ((zyhKqkFVOX) lq).m24604fZsNJMl();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + lq).toString());
        }
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m24595OXoBRSAaYbLdHg(long j) {
        eUzyh euzyh = this;
        if (euzyh.m24573qkFVOXoB()) {
            return;
        }
        while (euzyh.m24591Cixm() <= j) {
            euzyh = this;
        }
        int i = AbstractC1693oBRSAa.f21133ixm;
        for (int i2 = 0; i2 < i; i2++) {
            long jM24591Cixm = euzyh.m24591Cixm();
            if (jM24591Cixm == (4611686018427387903L & f22358zyhKqkFVO.get(euzyh)) && jM24591Cixm == euzyh.m24591Cixm()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22358zyhKqkFVO;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(euzyh);
            if (atomicLongFieldUpdater.compareAndSet(euzyh, j2, AbstractC1693oBRSAa.m22984xm(j2 & 4611686018427387903L, true))) {
                break;
            } else {
                euzyh = this;
            }
        }
        while (true) {
            long jM24591Cixm2 = euzyh.m24591Cixm();
            long j3 = f22358zyhKqkFVO.get(euzyh);
            long j4 = j3 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j3) != 0;
            if (jM24591Cixm2 == j4 && jM24591Cixm2 == euzyh.m24591Cixm()) {
                break;
            }
            if (z) {
                euzyh = this;
            } else {
                euzyh = this;
                f22358zyhKqkFVO.compareAndSet(euzyh, j3, AbstractC1693oBRSAa.m22984xm(j4, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f22358zyhKqkFVO;
        while (true) {
            long j5 = atomicLongFieldUpdater2.get(euzyh);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(euzyh, j5, AbstractC1693oBRSAa.m22984xm(j5 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            euzyh = this;
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m24596oBRSAaYbLdHgwGPD() {
        long j;
        long jM22970sNJMlCixm;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22356RSAaY;
        do {
            j = atomicLongFieldUpdater.get(this);
            int i = (int) (j >> 60);
            if (i == 0) {
                jM22970sNJMlCixm = AbstractC1693oBRSAa.m22970sNJMlCixm(1152921504606846975L & j, 2);
            } else if (i != 1) {
                return;
            } else {
                jM22970sNJMlCixm = AbstractC1693oBRSAa.m22970sNJMlCixm(1152921504606846975L & j, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, jM22970sNJMlCixm));
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m24597oBRSAaYb(long j) {
        return m24598jtfZsNJMl(j, false);
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final boolean m24598jtfZsNJMl(long j, boolean z) throws IllegalAccessException, InvocationTargetException {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        if (i == 2) {
            m24566OXoBRSAa(j & 1152921504606846975L);
            return (z && m24539RSAaYbLdHg()) ? false : true;
        }
        if (i == 3) {
            m24562eUzyhK(j & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i).toString());
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m24599x9b5a29ab(Lq lq, C2561sNJMlCixm c2561sNJMlCixm, int i) {
        lq.mo18092EcrQTnpuWeUzy(c2561sNJMlCixm, i + AbstractC1693oBRSAa.f21124EcrQTnpuWeUzy);
    }
}
