package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0802jh extends AbstractC2516EcrQTnpuWeUzy implements InterfaceC0795ja {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19288RSAaYb = AtomicIntegerFieldUpdater.newUpdater(AbstractC0802jh.class, "cleanedAndPointers$volatile");
    public volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f19289ixm;

    public AbstractC0802jh(long j, AbstractC0802jh abstractC0802jh, int i) {
        super(abstractC0802jh);
        this.f19289ixm = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m20582EcrQTnpuWeU() {
        return f19288RSAaYb.addAndGet(this, -65536) == mo20587OXoBRSAaYbL() && !m25950DjtfZs();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m20583lCixm() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f19288RSAaYb;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i == mo20587OXoBRSAaYbL() && !m25950DjtfZs()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public abstract void mo20584DjtfZsNJMl(int i, Throwable th, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt);

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m20585ixm() {
        if (f19288RSAaYb.incrementAndGet(this) == mo20587OXoBRSAaYbL()) {
            m25956zyhKq();
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2516EcrQTnpuWeUzy
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo20586YbLdHgwGPDjtfZsN() {
        return f19288RSAaYb.get(this) == mo20587OXoBRSAaYbL() && !m25950DjtfZs();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public abstract int mo20587OXoBRSAaYbL();
}
