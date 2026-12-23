package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class K3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ AbstractC0628fl c;
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K3(long j, vIEcrQTn viecrqtn, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(2, viecrqtn);
        this.c = (AbstractC0628fl) interfaceC1907DjtfZs;
        this.d = j;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        K3 k3 = new K3(this.d, viecrqtn, this.c);
        k3.b = obj;
        return k3;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((K3) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f A[PHI: r1
  0x003f: PHI (r1v3 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú) = 
  (r1v2 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v4 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v6 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
 binds: [B:15:0x003e, B:22:0x005c, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[PHI: r1
  0x0052: PHI (r1v4 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú) = 
  (r1v3 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v8 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
 binds: [B:19:0x004f, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005c -> B:16:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()
            int r1 = r6.a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L22
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            java.lang.Object r1 = r6.b
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r1 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r1
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)
            goto L52
        L22:
            java.lang.Object r1 = r6.b
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r1 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r1
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)
            goto L3f
        L2a:
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)
            java.lang.Object r7 = r6.b
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r7 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r7
            r6.b = r7
            r6.a = r4
            r4 = 0
            java.lang.Object r1 = com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(r4, r6)
            if (r1 != r0) goto L3e
            goto L5e
        L3e:
            r1 = r7
        L3f:
            boolean r7 = com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa.m25060jtfZsNJMlC(r1)
            if (r7 == 0) goto L5f
            com.dev47apps.obsdroidcam.fl r7 = r6.c
            r6.b = r1
            r6.a = r3
            java.lang.Object r7 = r7.invoke(r6)
            if (r7 != r0) goto L52
            goto L5e
        L52:
            long r4 = r6.d
            r6.b = r1
            r6.a = r2
            java.lang.Object r7 = com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(r4, r6)
            if (r7 != r0) goto L3f
        L5e:
            return r0
        L5f:
            com.dev47apps.obsdroidcam.Ho r7 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.K3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
