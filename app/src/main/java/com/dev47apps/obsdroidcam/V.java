package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class V extends AbstractC1362w0 {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f18010jtfZsNJMlC = AtomicIntegerFieldUpdater.newUpdater(V.class, "_invoked$volatile");
    public volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f18011LdHgwGPDjtfZsNJM;

    public V(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        this.f18011LdHgwGPDjtfZsNJM = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1362w0
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public boolean mo17690sNJMlCixm() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1362w0
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public void mo17691AaYbLdHgwGPDjtfZ(Throwable th) {
        if (f18010jtfZsNJMlC.compareAndSet(this, 0, 1)) {
            this.f18011LdHgwGPDjtfZsNJM.invoke(th);
        }
    }
}
