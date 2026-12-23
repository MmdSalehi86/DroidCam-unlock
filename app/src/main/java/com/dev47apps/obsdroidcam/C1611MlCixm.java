package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᒺÀᣪð㿬Mᓝéᅞúᣈlἒþၓù㩶ò㓋ÿᨼC㪛µṋñ㔛å㧎iᨭxᏭm㛊Ëᓫëቂ㤕ፃᄬᛠっ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1611MlCixm extends C0624fh {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20848LdHgwGPDjtfZsNJM = AtomicIntegerFieldUpdater.newUpdater(C1611MlCixm.class, "_decision$volatile");
    public volatile /* synthetic */ int _decision$volatile;

    public C1611MlCixm(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, vIEcrQTn viecrqtn) {
        super(interfaceC2263LdHgwGPDjt, viecrqtn);
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    private final boolean m22701RSAaYbLdHgwGPDjt() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20848LdHgwGPDjtfZsNJM;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f20848LdHgwGPDjtfZsNJM.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    private final boolean m22703() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20848LdHgwGPDjtfZsNJM;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f20848LdHgwGPDjtfZsNJM.compareAndSet(this, 0, 1));
        return true;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final Object m22704XoBRSAaYbLdH() {
        if (m22703()) {
            return P.m18390jtfZsNJMlC();
        }
        Object objM21925puWeUzyhK = AbstractC1452y0.m21925puWeUzyhK(m21824SAaYbLdH());
        if (objM21925puWeUzyhK instanceof hKqkFVOXoBRS) {
            throw ((hKqkFVOXoBRS) objM21925puWeUzyhK).f20783zyhKqkFVOX;
        }
        return objM21925puWeUzyhK;
    }

    @Override // com.dev47apps.obsdroidcam.C0624fh, com.dev47apps.obsdroidcam.C1407x0
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public void mo20301sNJMlCixm(Object obj) throws vIEcrQTnpuWeUz {
        mo16967fZsNJMl(obj);
    }

    @Override // com.dev47apps.obsdroidcam.C0624fh, com.dev47apps.obsdroidcam.DjtfZs
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public void mo16967fZsNJMl(Object obj) throws vIEcrQTnpuWeUz {
        if (m22701RSAaYbLdHgwGPDjt()) {
            return;
        }
        AbstractC2116yhKqkFVOXoB.m24872EcrQTnpuWeUzy(O.m18337ixm(this.f19011RSAaY), AbstractC2469KqkFVOX.m25863zyhKqkFVOX(obj, this.f19011RSAaY));
    }
}
