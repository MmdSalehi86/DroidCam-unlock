package com.dev47apps.obsdroidcam;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㼊ýᮕRᐇSᴯA㻛Ñᨣaᔨê㻍ã㟶æᖆY㽔ÐᨱbᄆÓルL㮕d㔋Hᱏìᑡg㗢w㤵áパGᬕPℾDᚖj㖚Çᐽt, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2560RSAaYbLdHgwGPDjt extends AbstractC1954hKqkFVOX {
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public void mo24717fZsNJMlCix(long j, aYbLdHgwGPDjtfZsNJ.ixm ixmVar) {
        RunnableC0087.f22499lCixm.m23194XoBRSAaYbLdH(j, ixmVar);
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public abstract Thread mo24718puWeUzyh();

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final void m26013hKqkFVO() {
        Thread threadMo24718puWeUzyh = mo24718puWeUzyh();
        if (Thread.currentThread() != threadMo24718puWeUzyh) {
            AbstractC2459Cixm.m25790zyhKqkFVOX();
            LockSupport.unpark(threadMo24718puWeUzyh);
        }
    }
}
