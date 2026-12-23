package com.dev47apps.obsdroidcam;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1032om {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19758EcrQTnpuWeUzy = AtomicIntegerFieldUpdater.newUpdater(C1032om.class, "_size$volatile");
    public volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InterfaceC1077pm[] f19759zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1077pm m21092EcrQTnpuWeUzy() {
        InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
        if (interfaceC1077pmArr != null) {
            return interfaceC1077pmArr[0];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m21093DjtfZs(int i) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (i3 >= m21097ixm()) {
                return;
            }
            InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
            N.m18273ixm(interfaceC1077pmArr);
            int i4 = i2 + 2;
            if (i4 < m21097ixm()) {
                InterfaceC1077pm interfaceC1077pm = interfaceC1077pmArr[i4];
                N.m18273ixm(interfaceC1077pm);
                InterfaceC1077pm interfaceC1077pm2 = interfaceC1077pmArr[i3];
                N.m18273ixm(interfaceC1077pm2);
                if (((Comparable) interfaceC1077pm).compareTo(interfaceC1077pm2) >= 0) {
                    i4 = i3;
                }
            } else {
                i4 = i3;
            }
            InterfaceC1077pm interfaceC1077pm3 = interfaceC1077pmArr[i];
            N.m18273ixm(interfaceC1077pm3);
            InterfaceC1077pm interfaceC1077pm4 = interfaceC1077pmArr[i4];
            N.m18273ixm(interfaceC1077pm4);
            if (((Comparable) interfaceC1077pm3).compareTo(interfaceC1077pm4) <= 0) {
                return;
            }
            m21101zyhKq(i, i4);
            i = i4;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final InterfaceC1077pm m21094fZsNJMl() {
        InterfaceC1077pm interfaceC1077pmM21095lCixm;
        synchronized (this) {
            interfaceC1077pmM21095lCixm = m21097ixm() > 0 ? m21095lCixm(0) : null;
        }
        return interfaceC1077pmM21095lCixm;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final InterfaceC1077pm m21095lCixm(int i) {
        InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
        N.m18273ixm(interfaceC1077pmArr);
        m21100YbLdHgwGPDjtfZsN(m21097ixm() - 1);
        if (i < m21097ixm()) {
            m21101zyhKq(i, m21097ixm());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                InterfaceC1077pm interfaceC1077pm = interfaceC1077pmArr[i];
                N.m18273ixm(interfaceC1077pm);
                InterfaceC1077pm interfaceC1077pm2 = interfaceC1077pmArr[i2];
                N.m18273ixm(interfaceC1077pm2);
                if (((Comparable) interfaceC1077pm).compareTo(interfaceC1077pm2) < 0) {
                    m21101zyhKq(i, i2);
                    m21096qkFVOXoB(i2);
                } else {
                    m21093DjtfZs(i);
                }
            } else {
                m21093DjtfZs(i);
            }
        }
        InterfaceC1077pm interfaceC1077pm3 = interfaceC1077pmArr[m21097ixm()];
        N.m18273ixm(interfaceC1077pm3);
        interfaceC1077pm3.mo21183RSAaYb(null);
        interfaceC1077pm3.setIndex(-1);
        interfaceC1077pmArr[m21097ixm()] = null;
        return interfaceC1077pm3;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m21096qkFVOXoB(int i) {
        while (i > 0) {
            InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
            N.m18273ixm(interfaceC1077pmArr);
            int i2 = (i - 1) / 2;
            InterfaceC1077pm interfaceC1077pm = interfaceC1077pmArr[i2];
            N.m18273ixm(interfaceC1077pm);
            InterfaceC1077pm interfaceC1077pm2 = interfaceC1077pmArr[i];
            N.m18273ixm(interfaceC1077pm2);
            if (((Comparable) interfaceC1077pm).compareTo(interfaceC1077pm2) <= 0) {
                return;
            }
            m21101zyhKq(i, i2);
            i = i2;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m21097ixm() {
        return f19758EcrQTnpuWeUzy.get(this);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m21098puWeUzyhK(InterfaceC1077pm interfaceC1077pm) {
        boolean z;
        synchronized (this) {
            if (interfaceC1077pm.mo21184puWeUzyhK() == null) {
                z = false;
            } else {
                m21095lCixm(interfaceC1077pm.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m21099zyhKqkFVOX(InterfaceC1077pm interfaceC1077pm) {
        interfaceC1077pm.mo21183RSAaYb(this);
        InterfaceC1077pm[] interfaceC1077pmArrM21103qkFVOXoBRSAaY = m21103qkFVOXoBRSAaY();
        int iM21097ixm = m21097ixm();
        m21100YbLdHgwGPDjtfZsN(iM21097ixm + 1);
        interfaceC1077pmArrM21103qkFVOXoBRSAaY[iM21097ixm] = interfaceC1077pm;
        interfaceC1077pm.setIndex(iM21097ixm);
        m21096qkFVOXoB(iM21097ixm);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m21100YbLdHgwGPDjtfZsN(int i) {
        f19758EcrQTnpuWeUzy.set(this, i);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m21101zyhKq(int i, int i2) {
        InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
        N.m18273ixm(interfaceC1077pmArr);
        InterfaceC1077pm interfaceC1077pm = interfaceC1077pmArr[i2];
        N.m18273ixm(interfaceC1077pm);
        InterfaceC1077pm interfaceC1077pm2 = interfaceC1077pmArr[i];
        N.m18273ixm(interfaceC1077pm2);
        interfaceC1077pmArr[i] = interfaceC1077pm;
        interfaceC1077pmArr[i2] = interfaceC1077pm2;
        interfaceC1077pm.setIndex(i);
        interfaceC1077pm2.setIndex(i2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceC1077pm m21102jtfZsNJMlC() {
        InterfaceC1077pm interfaceC1077pmM21092EcrQTnpuWeUzy;
        synchronized (this) {
            interfaceC1077pmM21092EcrQTnpuWeUzy = m21092EcrQTnpuWeUzy();
        }
        return interfaceC1077pmM21092EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InterfaceC1077pm[] m21103qkFVOXoBRSAaY() {
        InterfaceC1077pm[] interfaceC1077pmArr = this.f19759zyhKqkFVOX;
        if (interfaceC1077pmArr == null) {
            InterfaceC1077pm[] interfaceC1077pmArr2 = new InterfaceC1077pm[4];
            this.f19759zyhKqkFVOX = interfaceC1077pmArr2;
            return interfaceC1077pmArr2;
        }
        if (m21097ixm() < interfaceC1077pmArr.length) {
            return interfaceC1077pmArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC1077pmArr, m21097ixm() * 2);
        N.m18281oBRSAaY(objArrCopyOf, "copyOf(...)");
        InterfaceC1077pm[] interfaceC1077pmArr3 = (InterfaceC1077pm[]) objArrCopyOf;
        this.f19759zyhKqkFVOX = interfaceC1077pmArr3;
        return interfaceC1077pmArr3;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m21104oBRSAaY() {
        return m21097ixm() == 0;
    }
}
