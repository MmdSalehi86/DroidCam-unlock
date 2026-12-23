package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhbj extends zzhcd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Executor f42068VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhbk f42069RSAaY;

    public zzhbj(zzhbk zzhbkVar, Executor executor) {
        Objects.requireNonNull(zzhbkVar);
        this.f42069RSAaY = zzhbkVar;
        executor.getClass();
        this.f42068VOXoBRSAa = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo37786RSAaYb() {
        return this.f42069RSAaY.isDone();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m37787lCixm() {
        try {
            this.f42068VOXoBRSAa.execute(this);
        } catch (RejectedExecutionException e) {
            this.f42069RSAaY.mo36788YbLdHgwGPDjtfZsN(e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract void mo37784puWeUzyhK(Object obj);

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo37788jtfZsNJMlC(Throwable th) {
        zzhbk zzhbkVar = this.f42069RSAaY;
        zzhbkVar.m37790zyhKq(null);
        if (th instanceof ExecutionException) {
            zzhbkVar.mo36788YbLdHgwGPDjtfZsN(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            zzhbkVar.cancel(false);
        } else {
            zzhbkVar.mo36788YbLdHgwGPDjtfZsN(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo37789oBRSAaY(Object obj) {
        this.f42069RSAaY.m37790zyhKq(null);
        mo37784puWeUzyhK(obj);
    }
}
