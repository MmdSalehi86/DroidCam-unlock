package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓷÛ㵵f㝤Áቶà㟋Z㯢èᬳÙ㷑s〹N㴽J㨢Àᦖð㩜MᲶéცúᙙlㇰþ㬱ùℐò㕋ÿ㝒Cㄅµ㝁ñᐗåぜiᣂxⅎm㫂Ë㽘ë㿚ᣰᲨᒬᣳ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1624fZsNJMlCixm implements Serializable, vIEcrQTn, XoBRSAaYbLdHgwGPD {
    public final vIEcrQTn completion;

    public AbstractC1624fZsNJMlCixm(vIEcrQTn viecrqtn) {
        this.completion = viecrqtn;
    }

    public vIEcrQTn create(vIEcrQTn viecrqtn) {
        N.m18278jtfZsNJMlC(viecrqtn, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public XoBRSAaYbLdHgwGPD getCallerFrame() {
        vIEcrQTn viecrqtn = this.completion;
        if (viecrqtn instanceof XoBRSAaYbLdHgwGPD) {
            return (XoBRSAaYbLdHgwGPD) viecrqtn;
        }
        return null;
    }

    public final vIEcrQTn getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return XoBRSAaYbLdHgwGP.m22233RSAaYb(this);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public final void resumeWith(Object obj) {
        vIEcrQTn viecrqtn = this;
        while (true) {
            AbstractC1987vIEcrQTnp.m24392EcrQTnpuWeUzy(viecrqtn);
            AbstractC1624fZsNJMlCixm abstractC1624fZsNJMlCixm = (AbstractC1624fZsNJMlCixm) viecrqtn;
            vIEcrQTn viecrqtn2 = abstractC1624fZsNJMlCixm.completion;
            N.m18273ixm(viecrqtn2);
            try {
                Object objInvokeSuspend = abstractC1624fZsNJMlCixm.invokeSuspend(obj);
                if (objInvokeSuspend == P.m18390jtfZsNJMlC()) {
                    return;
                } else {
                    obj = C0227Gf.m17575EcrQTnpuWeUzy(objInvokeSuspend);
                }
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                obj = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            abstractC1624fZsNJMlCixm.releaseIntercepted();
            if (!(viecrqtn2 instanceof AbstractC1624fZsNJMlCixm)) {
                viecrqtn2.resumeWith(obj);
                return;
            }
            viecrqtn = viecrqtn2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        N.m18278jtfZsNJMlC(viecrqtn, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
