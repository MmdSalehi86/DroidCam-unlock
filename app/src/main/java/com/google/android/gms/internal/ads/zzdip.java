package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class zzdip {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f35603hKqkFVOX = new HashMap();

    public zzdip(Set set) {
        m33685xa7fb02d5(set);
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final synchronized void m33684lCixm(zzdkq zzdkqVar) {
        m33687xad4fce11(zzdkqVar.f35674zyhKqkFVOX, zzdkqVar.f35673EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final synchronized void m33685xa7fb02d5(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m33684lCixm((zzdkq) it.next());
        }
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final synchronized void m33686fZsNJMlCixm(final zzdio zzdioVar) {
        for (Map.Entry entry : this.f35603hKqkFVOX.entrySet()) {
            final Object key = entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdin
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    try {
                        zzdioVar.mo33600RSAaYb(key);
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "EventEmitter.notify");
                        com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Event emitter exception.", th);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final synchronized void m33687xad4fce11(Object obj, Executor executor) {
        this.f35603hKqkFVOX.put(obj, executor);
    }
}
