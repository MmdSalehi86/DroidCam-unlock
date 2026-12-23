package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0511d1 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C2234x648841d1.zyhKqkFVOX f18790zyhKqkFVOX = new C2234x648841d1.zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.d1$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public /* synthetic */ class zyhKqkFVOX extends AbstractC1662ZsNJMlC implements gwGPDjtfZ {
        public zyhKqkFVOX(Object obj) {
            super(0, obj, AbstractC0511d1.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Map invoke() {
            return AbstractC0511d1.m19970zyhKqkFVOX((InterfaceC0213Eh) this.receiver);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m19968RSAaYb(InterfaceC0213Eh interfaceC0213Eh, A0 a0, String str) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(str, "name");
        int iMo17151RSAaYb = interfaceC0213Eh.mo17151RSAaYb(str);
        if (iMo17151RSAaYb != -3 || !a0.m16917oBRSAaY().m17390fZsNJMl()) {
            return iMo17151RSAaYb;
        }
        Integer num = (Integer) ((Map) AbstractC1003o1.m20928zyhKqkFVOX(a0).m25363EcrQTnpuWeUzy(interfaceC0213Eh, f18790zyhKqkFVOX, new zyhKqkFVOX(interfaceC0213Eh))).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final C2234x648841d1.zyhKqkFVOX m19969ixm() {
        return f18790zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Map m19970zyhKqkFVOX(InterfaceC0213Eh interfaceC0213Eh) {
        String[] strArrNames;
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        int iMo17157jtfZsNJMlC = interfaceC0213Eh.mo17157jtfZsNJMlC();
        Map mapM24866zyhKqkFVOX = null;
        for (int i = 0; i < iMo17157jtfZsNJMlC; i++) {
            List listMo17155puWeUzyhK = interfaceC0213Eh.mo17155puWeUzyhK(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo17155puWeUzyhK) {
                if (obj instanceof InterfaceC0466c1) {
                    arrayList.add(obj);
                }
            }
            InterfaceC0466c1 interfaceC0466c1 = (InterfaceC0466c1) AbstractC2183aYbLdHgw.m25164Cixm(arrayList);
            if (interfaceC0466c1 != null && (strArrNames = interfaceC0466c1.names()) != null) {
                for (String str : strArrNames) {
                    if (mapM24866zyhKqkFVOX == null) {
                        mapM24866zyhKqkFVOX = AbstractC2112m.m24866zyhKqkFVOX(interfaceC0213Eh.mo17157jtfZsNJMlC());
                    }
                    N.m18273ixm(mapM24866zyhKqkFVOX);
                    m19967EcrQTnpuWeUzy(mapM24866zyhKqkFVOX, interfaceC0213Eh, str, i);
                }
            }
        }
        return mapM24866zyhKqkFVOX == null ? V4.m19188oBRSAaY() : mapM24866zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ int m19971jtfZsNJMlC(InterfaceC0213Eh interfaceC0213Eh, A0 a0, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return m19972oBRSAaY(interfaceC0213Eh, a0, str, str2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m19972oBRSAaY(InterfaceC0213Eh interfaceC0213Eh, A0 a0, String str, String str2) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(str, "name");
        N.m18278jtfZsNJMlC(str2, "suffix");
        int iM19968RSAaYb = m19968RSAaYb(interfaceC0213Eh, a0, str);
        if (iM19968RSAaYb != -3) {
            return iM19968RSAaYb;
        }
        throw new C0301Ph(interfaceC0213Eh.mo17156zyhKqkFVOX() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m19967EcrQTnpuWeUzy(Map map, InterfaceC0213Eh interfaceC0213Eh, String str, int i) {
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new V0("The suggested name '" + str + "' for property " + interfaceC0213Eh.mo17158qkFVOXoBRSAaY(i) + " is already one of the names for property " + interfaceC0213Eh.mo17158qkFVOXoBRSAaY(((Number) V4.m19184jtfZsNJMlC(map, str)).intValue()) + OinyKsWeRKQE.GVr + interfaceC0213Eh);
    }
}
