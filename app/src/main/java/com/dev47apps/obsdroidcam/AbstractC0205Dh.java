package com.dev47apps.obsdroidcam;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0205Dh extends AbstractC0197Ch {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Dh$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterable, K1 {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1342vh f16688hKqkFVOX;

        public zyhKqkFVOX(InterfaceC1342vh interfaceC1342vh) {
            this.f16688hKqkFVOX = interfaceC1342vh;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f16688hKqkFVOX.iterator();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final String m17249DjtfZs(InterfaceC1342vh interfaceC1342vh, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        return ((StringBuilder) m17255YbLdHgwGPDjtfZsN(interfaceC1342vh, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC1907DjtfZs)).toString();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static InterfaceC1342vh m17250fZsNJMl(InterfaceC1342vh interfaceC1342vh, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "predicate");
        return new C1616sNJMlC(interfaceC1342vh, false, interfaceC1907DjtfZs);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static List m17252RSAaYbLdHgwGP(InterfaceC1342vh interfaceC1342vh) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        Iterator it = interfaceC1342vh.iterator();
        if (!it.hasNext()) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC1959MlCi.m24248RSAaYb(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Iterable m17254puWeUzyhK(InterfaceC1342vh interfaceC1342vh) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        return new zyhKqkFVOX(interfaceC1342vh);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Appendable m17255YbLdHgwGPDjtfZsN(InterfaceC1342vh interfaceC1342vh, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) throws IOException {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        N.m18278jtfZsNJMlC(appendable, "buffer");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : interfaceC1342vh) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Ck.m17203zyhKqkFVOX(appendable, obj, interfaceC1907DjtfZs);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static InterfaceC1342vh m17256zyhKq(InterfaceC1342vh interfaceC1342vh, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "transform");
        return new Ym(interfaceC1342vh, interfaceC1907DjtfZs);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static InterfaceC1342vh m17251lCixm(InterfaceC1342vh interfaceC1342vh, int i) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return interfaceC1342vh;
            }
            return interfaceC1342vh instanceof InterfaceC1628EcrQTnpuWeUzy ? ((InterfaceC1628EcrQTnpuWeUzy) interfaceC1342vh).mo22720zyhKqkFVOX(i) : new C1850x5fb3ec12(interfaceC1342vh, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + DkmxfR.RQzs).toString());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* synthetic */ String m17253qkFVOXoB(InterfaceC1342vh interfaceC1342vh, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        int i3 = i2 & 2;
        String str = JmghxPSwNM.SvdDhQyFPUeaL;
        if (i3 != 0) {
            charSequence2 = str;
        }
        if ((i2 & 4) != 0) {
            charSequence3 = str;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            interfaceC1907DjtfZs = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = interfaceC1907DjtfZs;
        return m17249DjtfZs(interfaceC1342vh, charSequence, charSequence2, charSequence3, i, charSequence5, interfaceC1907DjtfZs2);
    }
}
