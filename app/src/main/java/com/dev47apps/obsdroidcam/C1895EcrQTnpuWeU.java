package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ἪÜ㺥Æ㟿ªዥºㄣE㠬cⱉrⵜîᯄQἊø㸙TᣇnㇳÌ㤙pᶪuᰅW㘛õᙦe㞠UᡢÈᚪÉ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1895EcrQTnpuWeU implements InterfaceC1035op {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C2189qkFVOX f21798EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f21799zyhKqkFVOX;

    public C1895EcrQTnpuWeU(Set set, C2189qkFVOX c2189qkFVOX) {
        this.f21799zyhKqkFVOX = m23973RSAaYb(set);
        this.f21798EcrQTnpuWeUzy = c2189qkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC1035op m23972EcrQTnpuWeUzy(InterfaceC1807xm interfaceC1807xm) {
        return new C1895EcrQTnpuWeU(interfaceC1807xm.mo17247qkFVOXoBRSAaY(G2.class), C2189qkFVOX.m25243zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m23973RSAaYb(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            G2 g2 = (G2) it.next();
            sb.append(g2.mo17535EcrQTnpuWeUzy());
            sb.append('/');
            sb.append(g2.mo17536ixm());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static C2379GPDjtfZsNJMlC m23974ixm() {
        return C2379GPDjtfZsNJMlC.m25681oBRSAaY(InterfaceC1035op.class).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25370YbLdHgwGPDjtfZsN(G2.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.㥙ÐḮbᖀÓᆬLㅒdᎷH㾂ìⰉg㩯w㸴áᴽGⶎPჍD
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return C1895EcrQTnpuWeU.m23972EcrQTnpuWeUzy(interfaceC1807xm);
            }
        }).m25694ixm();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1035op
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo21107zyhKqkFVOX() {
        if (this.f21798EcrQTnpuWeUzy.m25244EcrQTnpuWeUzy().isEmpty()) {
            return this.f21799zyhKqkFVOX;
        }
        return this.f21799zyhKqkFVOX + ' ' + m23973RSAaYb(this.f21798EcrQTnpuWeUzy.m25244EcrQTnpuWeUzy());
    }
}
