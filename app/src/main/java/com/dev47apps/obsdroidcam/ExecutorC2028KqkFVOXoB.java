package com.dev47apps.obsdroidcam;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.アôკK㺹Ï㨑Âᇖq㥺Íဪk㔘FᛓV㽂ç㤐OㇵÕ㽏ØᅎX㛼Þ㫳öᰣÒ㐊ä㗴oᎏB, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC2028KqkFVOXoB extends AbstractC0070 implements Executor {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final ExecutorC2028KqkFVOXoB f22328VOXoBRSAa = new ExecutorC2028KqkFVOXoB();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final AbstractC2035oBRSAaYbLdH f22329RSAaY = AbstractC2035oBRSAaYbLdH.m24496xm(No.f17410EcrQTnpuWeUz, Bl.m17141oBRSAaY("kotlinx.coroutines.io.parallelism", AbstractC0218Fe.m17451EcrQTnpuWeUzy(64, AbstractC1526zl.m22030zyhKqkFVOX()), 0, 0, 12, null), null, 2, null);

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo7140x30d4d93a(C2230YbLdHgw.f22967hKqkFVOX, runnable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public void mo7140x30d4d93a(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) {
        f22329RSAaY.mo7140x30d4d93a(interfaceC2263LdHgwGPDjt, runnable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public AbstractC2035oBRSAaYbLdH mo17995oBRSAaYb(int i, String str) {
        return No.f17410EcrQTnpuWeUz.mo17995oBRSAaYb(i, str);
    }
}
