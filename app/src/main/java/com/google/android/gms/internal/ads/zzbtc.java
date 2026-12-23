package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbtc implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f30865VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ long f30866RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbsp f30867EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzbtu f30868LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbtt f30869hKqkFVOX;

    public zzbtc(zzbtu zzbtuVar, zzbtt zzbttVar, zzbsp zzbspVar, ArrayList arrayList, long j) {
        this.f30869hKqkFVOX = zzbttVar;
        this.f30867EcrQTnpuWeUz = zzbspVar;
        this.f30865VOXoBRSAa = arrayList;
        this.f30866RSAaY = j;
        Objects.requireNonNull(zzbtuVar);
        this.f30868LdHgwGPDjtfZsNJM = zzbtuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
        zzbtu zzbtuVar = this.f30868LdHgwGPDjtfZsNJM;
        synchronized (zzbtuVar.m31746qkFVOXoBRSAaY()) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                zzbtt zzbttVar = this.f30869hKqkFVOX;
                if (zzbttVar.m32332oBRSAaY() != -1 && zzbttVar.m32332oBRSAaY() != 1) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30122rQTnpuWeU)).booleanValue()) {
                        zzbttVar.m32328RSAaYb(new TimeoutException("Unable to fully load JS engine."), "SdkJavascriptFactory.loadJavascriptEngine.Runnable");
                    } else {
                        zzbttVar.m32329ixm();
                    }
                    zzhcg zzhcgVar = zzcfr.f31542jtfZsNJMlC;
                    final zzbsp zzbspVar = this.f30867EcrQTnpuWeUz;
                    Objects.requireNonNull(zzbspVar);
                    zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtb
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzbspVar.mo31715puWeUzyhK();
                        }
                    });
                    String strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30235oBRSAaY));
                    int iM32332oBRSAaY = zzbttVar.m32332oBRSAaY();
                    int iM31744YbLdHgwGPDjtfZsN = zzbtuVar.m31744YbLdHgwGPDjtfZsN();
                    ArrayList arrayList = this.f30865VOXoBRSAa;
                    if (arrayList.isEmpty()) {
                        string = ". Still waiting for the engine to be loaded";
                    } else {
                        String strValueOf2 = String.valueOf(arrayList.get(0));
                        StringBuilder sb = new StringBuilder(strValueOf2.length() + 88);
                        sb.append(". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ");
                        sb.append(strValueOf2);
                        string = sb.toString();
                    }
                    long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - this.f30866RSAaY;
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 107 + String.valueOf(iM32332oBRSAaY).length() + 36 + String.valueOf(iM31744YbLdHgwGPDjtfZsN).length() + string.length() + 39 + String.valueOf(jMo28736zyhKqkFVOX).length() + 26);
                    sb2.append("Could not finish the full JS engine loading in ");
                    sb2.append(strValueOf);
                    sb2.append(" ms. JS engine session reference status(fullLoadTimeout) is ");
                    sb2.append(iM32332oBRSAaY);
                    sb2.append(". Update status(fullLoadTimeout) is ");
                    sb2.append(iM31744YbLdHgwGPDjtfZsN);
                    sb2.append(string);
                    sb2.append(" ms. Total latency(fullLoadTimeout) is ");
                    sb2.append(jMo28736zyhKqkFVOX);
                    sb2.append(" ms at timeout. Rejecting.");
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                    return;
                }
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
