package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Dn extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ En c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dn(En en, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = en;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Dn dn = new Dn(this.c, viecrqtn);
        dn.b = obj;
        return dn;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Dn dn = new Dn(this.c, (vIEcrQTn) obj2);
        dn.b = (InterfaceC2206gwGPDjtfZsNJM) obj;
        return dn.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030 A[PHI: r1
  0x0030: PHI (r1v5 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú) = 
  (r1v2 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v4 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v9 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
 binds: [B:14:0x0028, B:22:0x0052, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0036 A[Catch: IllegalStateException -> 0x0026, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0026, blocks: (B:17:0x0036, B:10:0x0022), top: B:26:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[PHI: r1
  0x0046: PHI (r1v4 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú) = 
  (r1v3 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v5 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
  (r1v7 com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú)
 binds: [B:20:0x0043, B:18:0x0040, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0052 -> B:15:0x0030). Please report as a decompilation issue!!! */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r6.b
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r1 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r1
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)
            goto L30
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            java.lang.Object r1 = r6.b
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r1 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r1
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)     // Catch: java.lang.IllegalStateException -> L26
            goto L46
        L26:
            r7 = move-exception
            goto L43
        L28:
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r7)
            java.lang.Object r7 = r6.b
            r1 = r7
            com.dev47apps.obsdroidcam.㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú r1 = (com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM) r1
        L30:
            boolean r7 = com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa.m25060jtfZsNJMlC(r1)
            if (r7 == 0) goto L55
            com.inmobi.media.En r7 = r6.c     // Catch: java.lang.IllegalStateException -> L26
            r6.b = r1     // Catch: java.lang.IllegalStateException -> L26
            r6.a = r3     // Catch: java.lang.IllegalStateException -> L26
            java.lang.Object r7 = com.inmobi.media.En.a(r7, r6)     // Catch: java.lang.IllegalStateException -> L26
            if (r7 != r0) goto L46
            goto L54
        L43:
            r7.toString()
        L46:
            com.inmobi.media.En r7 = r6.c
            long r4 = r7.c
            r6.b = r1
            r6.a = r2
            java.lang.Object r7 = com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(r4, r6)
            if (r7 != r0) goto L30
        L54:
            return r0
        L55:
            com.dev47apps.obsdroidcam.Ho r7 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Dn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
