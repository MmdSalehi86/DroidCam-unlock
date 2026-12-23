package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class L2 extends AbstractC2035oBRSAaYbLdH implements InterfaceC2401wGPDjtfZ {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f17198lCixm = AtomicIntegerFieldUpdater.newUpdater(L2.class, "runningWorkers$volatile");
    public volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AbstractC2035oBRSAaYbLdH f17199VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f17200RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Object f17201zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC2401wGPDjtfZ f17202EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String f17203LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final G3 f17204jtfZsNJMlC;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.L2$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public final class zyhKqkFVOX implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Runnable f17206hKqkFVOX;

        public zyhKqkFVOX(Runnable runnable) {
            this.f17206hKqkFVOX = runnable;
        }

        @Override // java.lang.Runnable
        public void run() throws vIEcrQTnpuWeUz {
            int i = 0;
            while (true) {
                try {
                    this.f17206hKqkFVOX.run();
                } catch (Throwable th) {
                    AbstractC1982Cixm.m24360zyhKqkFVOX(C2230YbLdHgw.f22967hKqkFVOX, th);
                }
                Runnable runnableM17992HgwGPDjtf = L2.this.m17992HgwGPDjtf();
                if (runnableM17992HgwGPDjtf == null) {
                    return;
                }
                this.f17206hKqkFVOX = runnableM17992HgwGPDjtf;
                i++;
                if (i >= 16 && AbstractC2116yhKqkFVOXoB.m24873RSAaYb(L2.this.f17199VOXoBRSAa, L2.this)) {
                    AbstractC2116yhKqkFVOXoB.m24874ixm(L2.this.f17199VOXoBRSAa, L2.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public L2(AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH, int i, String str) {
        InterfaceC2401wGPDjtfZ interfaceC2401wGPDjtfZ = abstractC2035oBRSAaYbLdH instanceof InterfaceC2401wGPDjtfZ ? (InterfaceC2401wGPDjtfZ) abstractC2035oBRSAaYbLdH : null;
        this.f17202EcrQTnpuWeUz = interfaceC2401wGPDjtfZ == null ? AbstractC0092.m25341zyhKqkFVOX() : interfaceC2401wGPDjtfZ;
        this.f17199VOXoBRSAa = abstractC2035oBRSAaYbLdH;
        this.f17200RSAaY = i;
        this.f17203LdHgwGPDjtfZsNJM = str;
        this.f17204jtfZsNJMlC = new G3(false);
        this.f17201zyhKqkFVO = new Object();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    public String toString() {
        String str = this.f17203LdHgwGPDjtfZsNJM;
        if (str != null) {
            return str;
        }
        return this.f17199VOXoBRSAa + ".limitedParallelism(" + this.f17200RSAaY + ')';
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public void mo7140x30d4d93a(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) throws vIEcrQTnpuWeUz {
        Runnable runnableM17992HgwGPDjtf;
        this.f17204jtfZsNJMlC.m17540zyhKqkFVOX(runnable);
        if (f17198lCixm.get(this) >= this.f17200RSAaY || !m17994oBRSAaYbLdHgwGPD() || (runnableM17992HgwGPDjtf = m17992HgwGPDjtf()) == null) {
            return;
        }
        AbstractC2116yhKqkFVOXoB.m24874ixm(this.f17199VOXoBRSAa, this, new zyhKqkFVOX(runnableM17992HgwGPDjtf));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public InterfaceC0107 mo17991ZsNJMlCixm(long j, Runnable runnable, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        return this.f17202EcrQTnpuWeUz.mo17991ZsNJMlCixm(j, runnable, interfaceC2263LdHgwGPDjt);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final Runnable m17992HgwGPDjtf() {
        while (true) {
            Runnable runnable = (Runnable) this.f17204jtfZsNJMlC.m17541oBRSAaY();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f17201zyhKqkFVO) {
                f17198lCixm.decrementAndGet(this);
                if (this.f17204jtfZsNJMlC.m17539ixm() == 0) {
                    return null;
                }
                f17198lCixm.incrementAndGet(this);
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void mo17993YbLdHgw(long j, crQTnpuWeUz crqtnpuweuz) {
        this.f17202EcrQTnpuWeUz.mo17993YbLdHgw(j, crqtnpuweuz);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final boolean m17994oBRSAaYbLdHgwGPD() {
        synchronized (this.f17201zyhKqkFVO) {
            if (f17198lCixm.get(this) >= this.f17200RSAaY) {
                return false;
            }
            f17198lCixm.incrementAndGet(this);
            return true;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public AbstractC2035oBRSAaYbLdH mo17995oBRSAaYb(int i, String str) {
        M2.m18105zyhKqkFVOX(i);
        return i >= this.f17200RSAaY ? M2.m18104EcrQTnpuWeUzy(this, str) : super.mo17995oBRSAaYb(i, str);
    }
}
