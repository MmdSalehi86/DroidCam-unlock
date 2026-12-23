package com.dev47apps.obsdroidcam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0513d3 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final AbstractC0513d3 f18791EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final AbstractC0513d3 f18792zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.d3$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends AbstractC0513d3 {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Class f18793ixm = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public EcrQTnpuWeUzy() {
            super();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static List m19980jtfZsNJMlC(Object obj, long j) {
            return (List) Uo.m19108ZsNJMlCixm(obj, j);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static List m19981qkFVOXoBRSAaY(Object obj, long j, int i) {
            List listMo17745oBRSAaY;
            List listM19980jtfZsNJMlC = m19980jtfZsNJMlC(obj, j);
            if (listM19980jtfZsNJMlC.isEmpty()) {
                if (listM19980jtfZsNJMlC instanceof InterfaceC1499z2) {
                    listMo17745oBRSAaY = new C1454y2(i);
                } else {
                    listMo17745oBRSAaY = ((listM19980jtfZsNJMlC instanceof InterfaceC0755id) && (listM19980jtfZsNJMlC instanceof J.lCixm)) ? ((J.lCixm) listM19980jtfZsNJMlC).mo17745oBRSAaY(i) : new ArrayList(i);
                }
                Uo.m19126ixm(obj, j, listMo17745oBRSAaY);
                return listMo17745oBRSAaY;
            }
            if (f18793ixm.isAssignableFrom(listM19980jtfZsNJMlC.getClass())) {
                ArrayList arrayList = new ArrayList(listM19980jtfZsNJMlC.size() + i);
                arrayList.addAll(listM19980jtfZsNJMlC);
                Uo.m19126ixm(obj, j, arrayList);
                return arrayList;
            }
            if (listM19980jtfZsNJMlC instanceof Po) {
                C1454y2 c1454y2 = new C1454y2(listM19980jtfZsNJMlC.size() + i);
                c1454y2.addAll((Po) listM19980jtfZsNJMlC);
                Uo.m19126ixm(obj, j, c1454y2);
                return c1454y2;
            }
            if ((listM19980jtfZsNJMlC instanceof InterfaceC0755id) && (listM19980jtfZsNJMlC instanceof J.lCixm)) {
                J.lCixm lcixm = (J.lCixm) listM19980jtfZsNJMlC;
                if (!lcixm.mo17747zyhK()) {
                    J.lCixm lcixmMo17745oBRSAaY = lcixm.mo17745oBRSAaY(listM19980jtfZsNJMlC.size() + i);
                    Uo.m19126ixm(obj, j, lcixmMo17745oBRSAaY);
                    return lcixmMo17745oBRSAaY;
                }
            }
            return listM19980jtfZsNJMlC;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo19977RSAaYb(Object obj, Object obj2, long j) {
            List listM19980jtfZsNJMlC = m19980jtfZsNJMlC(obj2, j);
            List listM19981qkFVOXoBRSAaY = m19981qkFVOXoBRSAaY(obj, j, listM19980jtfZsNJMlC.size());
            int size = listM19981qkFVOXoBRSAaY.size();
            int size2 = listM19980jtfZsNJMlC.size();
            if (size > 0 && size2 > 0) {
                listM19981qkFVOXoBRSAaY.addAll(listM19980jtfZsNJMlC);
            }
            if (size > 0) {
                listM19980jtfZsNJMlC = listM19981qkFVOXoBRSAaY;
            }
            Uo.m19126ixm(obj, j, listM19980jtfZsNJMlC);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo19978ixm(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) Uo.m19108ZsNJMlCixm(obj, j);
            if (list instanceof InterfaceC1499z2) {
                objUnmodifiableList = ((InterfaceC1499z2) list).mo18580tfZsNJMlCixm();
            } else {
                if (f18793ixm.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC0755id) && (list instanceof J.lCixm)) {
                    J.lCixm lcixm = (J.lCixm) list;
                    if (lcixm.mo17747zyhK()) {
                        lcixm.mo17746fZsNJMl();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            Uo.m19126ixm(obj, j, objUnmodifiableList);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public List mo19979oBRSAaY(Object obj, long j) {
            return m19981qkFVOXoBRSAaY(obj, j, 10);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.d3$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm extends AbstractC0513d3 {
        public ixm() {
            super();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static J.lCixm m19982jtfZsNJMlC(Object obj, long j) {
            return (J.lCixm) Uo.m19108ZsNJMlCixm(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo19977RSAaYb(Object obj, Object obj2, long j) {
            J.lCixm lcixmM19982jtfZsNJMlC = m19982jtfZsNJMlC(obj, j);
            J.lCixm lcixmM19982jtfZsNJMlC2 = m19982jtfZsNJMlC(obj2, j);
            int size = lcixmM19982jtfZsNJMlC.size();
            int size2 = lcixmM19982jtfZsNJMlC2.size();
            if (size > 0 && size2 > 0) {
                if (!lcixmM19982jtfZsNJMlC.mo17747zyhK()) {
                    lcixmM19982jtfZsNJMlC = lcixmM19982jtfZsNJMlC.mo17745oBRSAaY(size2 + size);
                }
                lcixmM19982jtfZsNJMlC.addAll(lcixmM19982jtfZsNJMlC2);
            }
            if (size > 0) {
                lcixmM19982jtfZsNJMlC2 = lcixmM19982jtfZsNJMlC;
            }
            Uo.m19126ixm(obj, j, lcixmM19982jtfZsNJMlC2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo19978ixm(Object obj, long j) {
            m19982jtfZsNJMlC(obj, j).mo17746fZsNJMl();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0513d3
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public List mo19979oBRSAaY(Object obj, long j) {
            J.lCixm lcixmM19982jtfZsNJMlC = m19982jtfZsNJMlC(obj, j);
            if (lcixmM19982jtfZsNJMlC.mo17747zyhK()) {
                return lcixmM19982jtfZsNJMlC;
            }
            int size = lcixmM19982jtfZsNJMlC.size();
            J.lCixm lcixmMo17745oBRSAaY = lcixmM19982jtfZsNJMlC.mo17745oBRSAaY(size == 0 ? 10 : size * 2);
            Uo.m19126ixm(obj, j, lcixmMo17745oBRSAaY);
            return lcixmMo17745oBRSAaY;
        }
    }

    static {
        f18792zyhKqkFVOX = new EcrQTnpuWeUzy();
        f18791EcrQTnpuWeUzy = new ixm();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static AbstractC0513d3 m19975EcrQTnpuWeUzy() {
        return f18791EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static AbstractC0513d3 m19976zyhKqkFVOX() {
        return f18792zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void mo19977RSAaYb(Object obj, Object obj2, long j);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract void mo19978ixm(Object obj, long j);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract List mo19979oBRSAaY(Object obj, long j);

    public AbstractC0513d3() {
    }
}
