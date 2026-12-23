package com.dev47apps.obsdroidcam;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓊûᙞy㾋ÅⱋÃ㿷Ä㜊ï㬩Ýኚhማô㪍KᖃÏ㔨Â, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class yhK extends DjtfZs {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Thread f20852RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final AbstractC1954hKqkFVOX f20853LdHgwGPDjtfZsNJM;

    public yhK(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Thread thread, AbstractC1954hKqkFVOX abstractC1954hKqkFVOX) {
        super(interfaceC2263LdHgwGPDjt, true, true);
        this.f20852RSAaY = thread;
        this.f20853LdHgwGPDjtfZsNJM = abstractC1954hKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.C1407x0
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public void mo20301sNJMlCixm(Object obj) {
        if (N.m18265EcrQTnpuWeUzy(Thread.currentThread(), this.f20852RSAaY)) {
            return;
        }
        Thread thread = this.f20852RSAaY;
        AbstractC2459Cixm.m25790zyhKqkFVOX();
        LockSupport.unpark(thread);
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final Object m22710npuWeUzy() throws Throwable {
        AbstractC2459Cixm.m25790zyhKqkFVOX();
        try {
            AbstractC1954hKqkFVOX abstractC1954hKqkFVOX = this.f20853LdHgwGPDjtfZsNJM;
            if (abstractC1954hKqkFVOX != null) {
                AbstractC1954hKqkFVOX.m24213Cixm(abstractC1954hKqkFVOX, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC1954hKqkFVOX abstractC1954hKqkFVOX2 = this.f20853LdHgwGPDjtfZsNJM;
                    long jMo23189LdHgwGPDj = abstractC1954hKqkFVOX2 != null ? abstractC1954hKqkFVOX2.mo23189LdHgwGPDj() : Long.MAX_VALUE;
                    if (mo20342RSAaYb()) {
                        AbstractC1954hKqkFVOX abstractC1954hKqkFVOX3 = this.f20853LdHgwGPDjtfZsNJM;
                        if (abstractC1954hKqkFVOX3 != null) {
                            AbstractC1954hKqkFVOX.m24212fZsNJMlCixm(abstractC1954hKqkFVOX3, false, 1, null);
                        }
                        AbstractC2459Cixm.m25790zyhKqkFVOX();
                        Object objM21925puWeUzyhK = AbstractC1452y0.m21925puWeUzyhK(m21824SAaYbLdH());
                        hKqkFVOXoBRS hkqkfvoxobrs = objM21925puWeUzyhK instanceof hKqkFVOXoBRS ? (hKqkFVOXoBRS) objM21925puWeUzyhK : null;
                        if (hkqkfvoxobrs == null) {
                            return objM21925puWeUzyhK;
                        }
                        throw hkqkfvoxobrs.f20783zyhKqkFVOX;
                    }
                    AbstractC2459Cixm.m25790zyhKqkFVOX();
                    LockSupport.parkNanos(this, jMo23189LdHgwGPDj);
                } catch (Throwable th) {
                    AbstractC1954hKqkFVOX abstractC1954hKqkFVOX4 = this.f20853LdHgwGPDjtfZsNJM;
                    if (abstractC1954hKqkFVOX4 != null) {
                        AbstractC1954hKqkFVOX.m24212fZsNJMlCixm(abstractC1954hKqkFVOX4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m21837LdHgwGPDjtfZsNJM(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractC2459Cixm.m25790zyhKqkFVOX();
            throw th2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1407x0
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public boolean mo20302jtfZsNJMl() {
        return true;
    }
}
