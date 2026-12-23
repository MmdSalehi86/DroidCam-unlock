package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P4 extends AbstractC2137YbLdHgwGPDjtfZsN {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final S1 f17478EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final S1 f17479zyhKqkFVOX;

    public /* synthetic */ P4(S1 s1, S1 s2, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(s1, s2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public abstract InterfaceC0213Eh getDescriptor();

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        int iMo17201oBRSAaY = mo17201oBRSAaY(obj);
        InterfaceC0213Eh descriptor = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo17483lCixm = interfaceC2499zyhKqkFVOX.mo17483lCixm(descriptor, iMo17201oBRSAaY);
        Iterator itMo19310RSAaYb = mo19310RSAaYb(obj);
        int i = 0;
        while (itMo19310RSAaYb.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo19310RSAaYb.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17500ixm(getDescriptor(), i, m18420qkFVOXoB(), key);
            i += 2;
            interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17500ixm(getDescriptor(), i2, m18421zyhKq(), value);
        }
        interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17501ixm(descriptor);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo17196puWeUzyhK(InterfaceC1660Cixm interfaceC1660Cixm, int i, Map map, boolean z) {
        int iMo17986DjtfZsNJMl;
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        N.m18278jtfZsNJMlC(map, "builder");
        Object objM22789ixm = InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660Cixm, getDescriptor(), i, this.f17479zyhKqkFVOX, null, 8, null);
        if (z) {
            iMo17986DjtfZsNJMl = interfaceC1660Cixm.mo17986DjtfZsNJMl(getDescriptor());
            if (iMo17986DjtfZsNJMl != i + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i + ", returned index for value: " + iMo17986DjtfZsNJMl).toString());
            }
        } else {
            iMo17986DjtfZsNJMl = i + 1;
        }
        int i2 = iMo17986DjtfZsNJMl;
        map.put(objM22789ixm, (!map.containsKey(objM22789ixm) || (this.f17478EcrQTnpuWeUzy.getDescriptor().mo17159oBRSAaY() instanceof AbstractC0710hd)) ? InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660Cixm, getDescriptor(), i2, this.f17478EcrQTnpuWeUzy, null, 8, null) : interfaceC1660Cixm.mo17348zyhKqkFVO(getDescriptor(), i2, this.f17478EcrQTnpuWeUzy, V4.m19184jtfZsNJMlC(map, objM22789ixm)));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo18422qkFVOXoBRSAaY(InterfaceC1660Cixm interfaceC1660Cixm, Map map, int i, int i2) {
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        N.m18278jtfZsNJMlC(map, "builder");
        if (i2 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        C1361w c1361wM17453fZsNJMl = AbstractC0218Fe.m17453fZsNJMl(AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(0, i2 * 2), 2);
        int iM21695ixm = c1361wM17453fZsNJMl.m21695ixm();
        int iM21694RSAaYb = c1361wM17453fZsNJMl.m21694RSAaYb();
        int iM21696jtfZsNJMlC = c1361wM17453fZsNJMl.m21696jtfZsNJMlC();
        if ((iM21696jtfZsNJMlC <= 0 || iM21695ixm > iM21694RSAaYb) && (iM21696jtfZsNJMlC >= 0 || iM21694RSAaYb > iM21695ixm)) {
            return;
        }
        while (true) {
            mo17196puWeUzyhK(interfaceC1660Cixm, i + iM21695ixm, map, false);
            if (iM21695ixm == iM21694RSAaYb) {
                return;
            } else {
                iM21695ixm += iM21696jtfZsNJMlC;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final S1 m18420qkFVOXoB() {
        return this.f17479zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final S1 m18421zyhKq() {
        return this.f17478EcrQTnpuWeUzy;
    }

    public P4(S1 s1, S1 s2) {
        super(null);
        this.f17479zyhKqkFVOX = s1;
        this.f17478EcrQTnpuWeUzy = s2;
    }
}
