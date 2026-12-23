package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᕀMᮞé㡭ú㳗lᨳþ㪆ùႠòⰪÿ㮦C㟱µⳌñㅅå㶱i㕂xဣm㪌Ëᩐëሌᬠ㘡ᑿ㜦ㆨ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1634MlCixm {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m22737zyhKqkFVOX(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Throwable th) {
        Iterator it = AbstractC2288Cixm.m25458zyhKqkFVOX().iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2598aYbLdHgwGPDj) it.next()).handleException(interfaceC2263LdHgwGPDjt, th);
            } catch (Throwable th2) {
                AbstractC2288Cixm.m25457EcrQTnpuWeUzy(AbstractC1982Cixm.m24359EcrQTnpuWeUzy(th, th2));
            }
        }
        try {
            AbstractC2015x88314b18.m24459zyhKqkFVOX(th, new C1715dHgwGPDjtfZsNJ(interfaceC2263LdHgwGPDjt));
        } catch (Throwable unused) {
        }
        AbstractC2288Cixm.m25457EcrQTnpuWeUzy(th);
    }
}
