package com.dev47apps.obsdroidcam;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸸ñὁåလiᵐx㺂m㜔Ëវë㺙ᄴ㰅ⰴ㕦ᢎဇ㾌㾸ὯỈ㺊㪐㥯ℑ㘗㨝㩐ቸ㳩㺁ㅧ〥㡏ፏ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2521ixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C0100 f23510EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0100 f23511zyhKqkFVOX;

    static {
        C0100.zyhKqkFVOX zyhkqkfvox = C0100.f23351RSAaY;
        f23511zyhKqkFVOX = zyhkqkfvox.m25770RSAaYb("\"\\");
        f23510EcrQTnpuWeUzy = zyhkqkfvox.m25770RSAaYb("\t ,=");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m25962EcrQTnpuWeUzy(C0187Bf c0187Bf) {
        N.m18278jtfZsNJMlC(c0187Bf, "<this>");
        if (N.m18265EcrQTnpuWeUzy(c0187Bf.m17029tfZsNJMlCixm().m21458puWeUzyhK(), "HEAD")) {
            return false;
        }
        int iM17015lCixm = c0187Bf.m17015lCixm();
        return (((iM17015lCixm >= 100 && iM17015lCixm < 200) || iM17015lCixm == 204 || iM17015lCixm == 304) && Jp.m17840xm(c0187Bf) == -1 && !Mk.m18205EcrQTnpuWeUz("chunked", C0187Bf.m17009RSAaY(c0187Bf, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String m25963RSAaYb(oBRSAaYbLdH obrsaaybldh) throws EOFException {
        if (obrsaaybldh.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        oBRSAaYbLdH obrsaaybldh2 = new oBRSAaYbLdH();
        while (true) {
            long jM24327YbLdHgwGPDjtfZsN = obrsaaybldh.m24327YbLdHgwGPDjtfZsN(f23511zyhKqkFVOX);
            if (jM24327YbLdHgwGPDjtfZsN == -1) {
                return null;
            }
            if (obrsaaybldh.m24319xb13f1487(jM24327YbLdHgwGPDjtfZsN) == 34) {
                obrsaaybldh2.mo17002EcrQTnpuW(obrsaaybldh, jM24327YbLdHgwGPDjtfZsN);
                obrsaaybldh.readByte();
                return obrsaaybldh2.readUtf8();
            }
            if (obrsaaybldh.size() == jM24327YbLdHgwGPDjtfZsN + 1) {
                return null;
            }
            obrsaaybldh2.mo17002EcrQTnpuW(obrsaaybldh, jM24327YbLdHgwGPDjtfZsN);
            obrsaaybldh.readByte();
            obrsaaybldh2.mo17002EcrQTnpuW(obrsaaybldh, 1L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x007b A[EDGE_INSN: B:59:0x007b->B:28:0x007b BREAK  A[LOOP:2: B:22:0x0068->B:49:0x00bb], SYNTHETIC] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m25964ixm(oBRSAaYbLdH obrsaaybldh, List list) throws EOFException {
        String strM25969oBRSAaY;
        while (true) {
            String strM25969oBRSAaY2 = null;
            while (true) {
                if (strM25969oBRSAaY2 == null) {
                    m25968qkFVOXoBRSAaY(obrsaaybldh);
                    strM25969oBRSAaY2 = m25969oBRSAaY(obrsaaybldh);
                    if (strM25969oBRSAaY2 == null) {
                        return;
                    }
                }
                boolean zM25968qkFVOXoBRSAaY = m25968qkFVOXoBRSAaY(obrsaaybldh);
                String strM25969oBRSAaY3 = m25969oBRSAaY(obrsaaybldh);
                if (strM25969oBRSAaY3 == null) {
                    if (obrsaaybldh.exhausted()) {
                        list.add(new C1749EcrQTnpuWeUzy(strM25969oBRSAaY2, V4.m19188oBRSAaY()));
                        return;
                    }
                    return;
                }
                int iM17821OXoBRSAa = Jp.m17821OXoBRSAa(obrsaaybldh, (byte) 61);
                boolean zM25968qkFVOXoBRSAaY2 = m25968qkFVOXoBRSAaY(obrsaaybldh);
                if (zM25968qkFVOXoBRSAaY || !(zM25968qkFVOXoBRSAaY2 || obrsaaybldh.exhausted())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iM17821OXoBRSAa2 = iM17821OXoBRSAa + Jp.m17821OXoBRSAa(obrsaaybldh, (byte) 61);
                    while (true) {
                        if (strM25969oBRSAaY3 == null) {
                            strM25969oBRSAaY3 = m25969oBRSAaY(obrsaaybldh);
                            if (m25968qkFVOXoBRSAaY(obrsaaybldh)) {
                                break;
                            }
                            iM17821OXoBRSAa2 = Jp.m17821OXoBRSAa(obrsaaybldh, (byte) 61);
                            if (iM17821OXoBRSAa2 == 0) {
                                break;
                            }
                            if (iM17821OXoBRSAa2 <= 1 || m25968qkFVOXoBRSAaY(obrsaaybldh)) {
                                return;
                            }
                            if (m25965puWeUzyhK(obrsaaybldh, (byte) 34)) {
                                strM25969oBRSAaY = m25963RSAaYb(obrsaaybldh);
                            } else {
                                strM25969oBRSAaY = m25969oBRSAaY(obrsaaybldh);
                            }
                            if (strM25969oBRSAaY != null || ((String) linkedHashMap.put(strM25969oBRSAaY3, strM25969oBRSAaY)) != null) {
                                return;
                            }
                            if (m25968qkFVOXoBRSAaY(obrsaaybldh) && !obrsaaybldh.exhausted()) {
                                return;
                            } else {
                                strM25969oBRSAaY3 = null;
                            }
                        } else {
                            if (iM17821OXoBRSAa2 == 0) {
                                break;
                                break;
                            }
                            if (iM17821OXoBRSAa2 <= 1) {
                                return;
                            }
                            if (m25965puWeUzyhK(obrsaaybldh, (byte) 34)) {
                                strM25969oBRSAaY = m25963RSAaYb(obrsaaybldh);
                            } else {
                                strM25969oBRSAaY = m25969oBRSAaY(obrsaaybldh);
                            }
                            if (strM25969oBRSAaY != null) {
                                return;
                            }
                            if (m25968qkFVOXoBRSAaY(obrsaaybldh)) {
                            }
                            strM25969oBRSAaY3 = null;
                        }
                    }
                    list.add(new C1749EcrQTnpuWeUzy(strM25969oBRSAaY2, linkedHashMap));
                    strM25969oBRSAaY2 = strM25969oBRSAaY3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, N.m18266DjtfZs(strM25969oBRSAaY3, Mk.m18209jtfZsNJMlC("=", iM17821OXoBRSAa)));
                    N.m18281oBRSAaY(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new C1749EcrQTnpuWeUzy(strM25969oBRSAaY2, mapSingletonMap));
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean m25965puWeUzyhK(oBRSAaYbLdH obrsaaybldh, byte b) {
        return !obrsaaybldh.exhausted() && obrsaaybldh.m24319xb13f1487(0L) == b;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final List m25966zyhKqkFVOX(C2303MlCixm c2303MlCixm, String str) {
        N.m18278jtfZsNJMlC(c2303MlCixm, "<this>");
        N.m18278jtfZsNJMlC(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c2303MlCixm.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (Mk.m18205EcrQTnpuWeUz(str, c2303MlCixm.m25477RSAaYb(i), true)) {
                try {
                    m25964ixm(new oBRSAaYbLdH().writeUtf8(c2303MlCixm.m25478qkFVOXoB(i)), arrayList);
                } catch (EOFException e) {
                    C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().m20770YbLdHgwGPDjtfZsN("Unable to parse challenge", 5, e);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final void m25967jtfZsNJMlC(InterfaceC1608Cixm interfaceC1608Cixm, C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, C2303MlCixm c2303MlCixm) {
        N.m18278jtfZsNJMlC(interfaceC1608Cixm, "<this>");
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
        N.m18278jtfZsNJMlC(c2303MlCixm, "headers");
        if (interfaceC1608Cixm == InterfaceC1608Cixm.f20838EcrQTnpuWeUzy) {
            return;
        }
        List listM24691oBRSAaY = C2073xd68f2968.f22448fZsNJMl.m24691oBRSAaY(c2102zyhKqkFVOXoB, c2303MlCixm);
        if (listM24691oBRSAaY.isEmpty()) {
            return;
        }
        interfaceC1608Cixm.mo22677zyhKqkFVOX(c2102zyhKqkFVOXoB, listM24691oBRSAaY);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final boolean m25968qkFVOXoBRSAaY(oBRSAaYbLdH obrsaaybldh) throws EOFException {
        boolean z = false;
        while (!obrsaaybldh.exhausted()) {
            byte bM24319xb13f1487 = obrsaaybldh.m24319xb13f1487(0L);
            if (bM24319xb13f1487 == 44) {
                obrsaaybldh.readByte();
                z = true;
            } else {
                if (bM24319xb13f1487 != 32 && bM24319xb13f1487 != 9) {
                    break;
                }
                obrsaaybldh.readByte();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String m25969oBRSAaY(oBRSAaYbLdH obrsaaybldh) {
        long jM24327YbLdHgwGPDjtfZsN = obrsaaybldh.m24327YbLdHgwGPDjtfZsN(f23510EcrQTnpuWeUzy);
        if (jM24327YbLdHgwGPDjtfZsN == -1) {
            jM24327YbLdHgwGPDjtfZsN = obrsaaybldh.size();
        }
        if (jM24327YbLdHgwGPDjtfZsN != 0) {
            return obrsaaybldh.readUtf8(jM24327YbLdHgwGPDjtfZsN);
        }
        return null;
    }
}
