package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.U8;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes2.dex */
final class zzgso extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public /* synthetic */ Object f41692VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgsm f41693RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f41694EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1999vIEcrQ f41695LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object f41696hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgso(zzgsm zzgsmVar, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f41693RSAaY = zzgsmVar;
        this.f41695LdHgwGPDjtfZsNJM = interfaceC1999vIEcrQ;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        zzgso zzgsoVar = new zzgso(this.f41693RSAaY, this.f41695LdHgwGPDjtfZsNJM, viecrqtn);
        zzgsoVar.f41692VOXoBRSAa = obj;
        return zzgsoVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgso) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ;
        U8 u8M37347zyhKqkFVOX;
        U8 u8;
        Throwable th;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.f41694EcrQTnpuWeUz;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                AbstractC2145VOXoBRSAa.m25061oBRSAaY((InterfaceC2206gwGPDjtfZsNJM) this.f41692VOXoBRSAa);
                zzgsm zzgsmVar = this.f41693RSAaY;
                interfaceC1999vIEcrQ = this.f41695LdHgwGPDjtfZsNJM;
                u8M37347zyhKqkFVOX = zzgsmVar.m37347zyhKqkFVOX();
                this.f41692VOXoBRSAa = u8M37347zyhKqkFVOX;
                this.f41696hKqkFVOX = interfaceC1999vIEcrQ;
                this.f41694EcrQTnpuWeUz = 1;
                if (zzgsp.m37352oBRSAaY(u8M37347zyhKqkFVOX, this) != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i != 1) {
                u8 = (U8) this.f41692VOXoBRSAa;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    U8.zyhKqkFVOX.m18938EcrQTnpuWeUzy(u8, null, 1, null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    U8.zyhKqkFVOX.m18938EcrQTnpuWeUzy(u8, null, 1, null);
                    throw th;
                }
            }
            interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) this.f41696hKqkFVOX;
            U8 u9 = (U8) this.f41692VOXoBRSAa;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8M37347zyhKqkFVOX = u9;
            this.f41692VOXoBRSAa = u8M37347zyhKqkFVOX;
            this.f41696hKqkFVOX = null;
            this.f41694EcrQTnpuWeUz = 2;
            Object objM25057RSAaYb = AbstractC2145VOXoBRSAa.m25057RSAaYb(interfaceC1999vIEcrQ, this);
            if (objM25057RSAaYb != objM18390jtfZsNJMlC) {
                u8 = u8M37347zyhKqkFVOX;
                obj = objM25057RSAaYb;
                U8.zyhKqkFVOX.m18938EcrQTnpuWeUzy(u8, null, 1, null);
                return obj;
            }
            return objM18390jtfZsNJMlC;
        } catch (Throwable th3) {
            u8 = u8M37347zyhKqkFVOX;
            th = th3;
            U8.zyhKqkFVOX.m18938EcrQTnpuWeUzy(u8, null, 1, null);
            throw th;
        }
    }
}
