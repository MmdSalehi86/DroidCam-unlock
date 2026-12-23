package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class jtfZsNJMlC extends CancellationException {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final transient Object f23056hKqkFVOX;

    public jtfZsNJMlC(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f23056hKqkFVOX = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
