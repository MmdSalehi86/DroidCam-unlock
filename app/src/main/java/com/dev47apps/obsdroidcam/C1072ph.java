package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1072ph {
    public volatile /* synthetic */ int _availablePermits$volatile;
    public volatile /* synthetic */ long deqIdx$volatile;
    public volatile /* synthetic */ long enqIdx$volatile;
    public volatile /* synthetic */ Object head$volatile;
    public volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC2260KqkFVOXoBRSA f19797EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f19798zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f19793ixm = AtomicReferenceFieldUpdater.newUpdater(C1072ph.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f19792RSAaYb = AtomicLongFieldUpdater.newUpdater(C1072ph.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f19796oBRSAaY = AtomicReferenceFieldUpdater.newUpdater(C1072ph.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f19794jtfZsNJMlC = AtomicLongFieldUpdater.newUpdater(C1072ph.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19795qkFVOXoBRSAaY = AtomicIntegerFieldUpdater.newUpdater(C1072ph.class, "_availablePermits$volatile");

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ph$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public /* synthetic */ class EcrQTnpuWeUzy extends AbstractC1662ZsNJMlC implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static final EcrQTnpuWeUzy f19799hKqkFVOX = new EcrQTnpuWeUzy();

        public EcrQTnpuWeUzy() {
            super(2, AbstractC1117qh.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21161lCixm(((Number) obj).longValue(), (C1162rh) obj2);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final C1162rh m21161lCixm(long j, C1162rh c1162rh) {
            return AbstractC1117qh.m21215puWeUzyhK(j, c1162rh);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ph$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public /* synthetic */ class zyhKqkFVOX extends AbstractC1662ZsNJMlC implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static final zyhKqkFVOX f19800hKqkFVOX = new zyhKqkFVOX();

        public zyhKqkFVOX() {
            super(2, AbstractC1117qh.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21162lCixm(((Number) obj).longValue(), (C1162rh) obj2);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final C1162rh m21162lCixm(long j, C1162rh c1162rh) {
            return AbstractC1117qh.m21215puWeUzyhK(j, c1162rh);
        }
    }

    public C1072ph(int i, int i2) {
        this.f19798zyhKqkFVOX = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        C1162rh c1162rh = new C1162rh(0L, null, 2);
        this.head$volatile = c1162rh;
        this.tail$volatile = c1162rh;
        this._availablePermits$volatile = i - i2;
        this.f19797EcrQTnpuWeUzy = new InterfaceC2260KqkFVOXoBRSA() { // from class: com.dev47apps.obsdroidcam.oh
            @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C1072ph.m21151zyhKq(this.f19727hKqkFVOX, (Throwable) obj, (Ho) obj2, (InterfaceC2263LdHgwGPDjt) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final Ho m21151zyhKq(C1072ph c1072ph, Throwable th, Ho ho, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        c1072ph.m21154RSAaYbLdHgwGP();
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m21152RSAaYb(crQTnpuWeUz crqtnpuweuz) {
        while (m21157qkFVOXoBRSAaY() <= 0) {
            N.m18267RSAaYb(crqtnpuweuz, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m21160oBRSAaY((Lq) crqtnpuweuz)) {
                return;
            }
        }
        crqtnpuweuz.mo19479qkFVOXoB(Ho.f16996zyhKqkFVOX, this.f19797EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m21153EcrQTnpuWeU() {
        while (true) {
            int i = f19795qkFVOXoBRSAaY.get(this);
            if (i > this.f19798zyhKqkFVOX) {
                m21156jtfZsNJMlC();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (f19795qkFVOXoBRSAaY.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m21154RSAaYbLdHgwGP() {
        do {
            int andIncrement = f19795qkFVOXoBRSAaY.getAndIncrement(this);
            if (andIncrement >= this.f19798zyhKqkFVOX) {
                m21156jtfZsNJMlC();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f19798zyhKqkFVOX).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m21158OXoBRSAaYbL());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m21155puWeUzyhK() {
        return Math.max(f19795qkFVOXoBRSAaY.get(this), 0);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m21156jtfZsNJMlC() {
        int i;
        do {
            i = f19795qkFVOXoBRSAaY.get(this);
            if (i <= this.f19798zyhKqkFVOX) {
                return;
            }
        } while (!f19795qkFVOXoBRSAaY.compareAndSet(this, i, this.f19798zyhKqkFVOX));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m21157qkFVOXoBRSAaY() {
        int andDecrement;
        do {
            andDecrement = f19795qkFVOXoBRSAaY.getAndDecrement(this);
        } while (andDecrement > this.f19798zyhKqkFVOX);
        return andDecrement;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m21158OXoBRSAaYbL() {
        Object objM23332ixm;
        C1162rh c1162rh = (C1162rh) f19793ixm.get(this);
        long andIncrement = f19792RSAaYb.getAndIncrement(this);
        long j = andIncrement / ((long) AbstractC1117qh.f19876jtfZsNJMlC);
        EcrQTnpuWeUzy ecrQTnpuWeUzy = EcrQTnpuWeUzy.f19799hKqkFVOX;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19793ixm;
        loop0: while (true) {
            objM23332ixm = AbstractC0071.m23332ixm(c1162rh, j, ecrQTnpuWeUzy);
            if (AbstractC0847kh.m20644ixm(objM23332ixm)) {
                break;
            }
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
        }
        C1162rh c1162rh2 = (C1162rh) AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
        c1162rh2.m25954ixm();
        if (c1162rh2.f19289ixm > j) {
            return false;
        }
        int i = (int) (andIncrement % ((long) AbstractC1117qh.f19876jtfZsNJMlC));
        Object andSet = c1162rh2.m21313xm().getAndSet(i, AbstractC1117qh.f19872EcrQTnpuWeUzy);
        if (andSet != null) {
            if (andSet == AbstractC1117qh.f19877oBRSAaY) {
                return false;
            }
            return m21159zyhKqkFVOX(andSet);
        }
        int i2 = AbstractC1117qh.f19875zyhKqkFVOX;
        for (int i3 = 0; i3 < i2; i3++) {
            if (c1162rh2.m21313xm().get(i) == AbstractC1117qh.f19874ixm) {
                return true;
            }
        }
        return !AbstractC2081kFVOXoB.m24705zyhKqkFVOX(c1162rh2.m21313xm(), i, AbstractC1117qh.f19872EcrQTnpuWeUzy, AbstractC1117qh.f19873RSAaYb);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m21159zyhKqkFVOX(Object obj) {
        if (!(obj instanceof crQTnpuWeUz)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        crQTnpuWeUz crqtnpuweuz = (crQTnpuWeUz) obj;
        Object objMo19476EcrQTnpuWeU = crqtnpuweuz.mo19476EcrQTnpuWeU(Ho.f16996zyhKqkFVOX, null, this.f19797EcrQTnpuWeUzy);
        if (objMo19476EcrQTnpuWeU == null) {
            return false;
        }
        crqtnpuweuz.mo19478DjtfZsNJMl(objMo19476EcrQTnpuWeU);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m21160oBRSAaY(Lq lq) {
        Object objM23332ixm;
        C1162rh c1162rh = (C1162rh) f19796oBRSAaY.get(this);
        long andIncrement = f19794jtfZsNJMlC.getAndIncrement(this);
        zyhKqkFVOX zyhkqkfvox = zyhKqkFVOX.f19800hKqkFVOX;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19796oBRSAaY;
        long j = andIncrement / ((long) AbstractC1117qh.f19876jtfZsNJMlC);
        loop0: while (true) {
            objM23332ixm = AbstractC0071.m23332ixm(c1162rh, j, zyhkqkfvox);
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
        C1162rh c1162rh2 = (C1162rh) AbstractC0847kh.m20643EcrQTnpuWeUzy(objM23332ixm);
        int i = (int) (andIncrement % ((long) AbstractC1117qh.f19876jtfZsNJMlC));
        if (AbstractC2081kFVOXoB.m24705zyhKqkFVOX(c1162rh2.m21313xm(), i, null, lq)) {
            lq.mo18092EcrQTnpuWeUzy(c1162rh2, i);
            return true;
        }
        if (!AbstractC2081kFVOXoB.m24705zyhKqkFVOX(c1162rh2.m21313xm(), i, AbstractC1117qh.f19872EcrQTnpuWeUzy, AbstractC1117qh.f19874ixm)) {
            return false;
        }
        if (lq instanceof crQTnpuWeUz) {
            N.m18267RSAaYb(lq, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((crQTnpuWeUz) lq).mo19479qkFVOXoB(Ho.f16996zyhKqkFVOX, this.f19797EcrQTnpuWeUzy);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + lq).toString());
    }
}
