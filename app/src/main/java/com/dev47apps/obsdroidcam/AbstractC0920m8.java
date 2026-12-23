package com.dev47apps.obsdroidcam;

import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0920m8 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final char[] f19521zyhKqkFVOX;

    static {
        char[] cArr = new char[80];
        f19521zyhKqkFVOX = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m20752EcrQTnpuWeUzy(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof EcrQTnpuWeUzyhK) {
            return obj.equals(EcrQTnpuWeUzyhK.f21615EcrQTnpuWeUz);
        }
        if (obj instanceof InterfaceC0830k8) {
            return obj == ((InterfaceC0830k8) obj).getDefaultInstanceForType();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m20753RSAaYb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m20753RSAaYb(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m20753RSAaYb(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m20755zyhKqkFVOX(i, sb);
        sb.append(m20754ixm(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(Tl.m18916ixm((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof EcrQTnpuWeUzyhK) {
            sb.append(": \"");
            sb.append(Tl.m18917zyhKqkFVOX((EcrQTnpuWeUzyhK) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof BRSAaYbLdHgw) {
            sb.append(" {");
            m20757oBRSAaY((BRSAaYbLdHgw) obj, sb, i + 2);
            sb.append("\n");
            m20755zyhKqkFVOX(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i2 = i + 2;
        m20753RSAaYb(sb, i2, "key", entry.getKey());
        m20753RSAaYb(sb, i2, "value", entry.getValue());
        sb.append("\n");
        m20755zyhKqkFVOX(i, sb);
        sb.append("}");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m20754ixm(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i = 1; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m20755zyhKqkFVOX(int i, StringBuilder sb) {
        while (i > 0) {
            char[] cArr = f19521zyhKqkFVOX;
            int length = i > cArr.length ? cArr.length : i;
            sb.append(cArr, 0, length);
            i -= length;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m20756jtfZsNJMlC(InterfaceC0830k8 interfaceC0830k8, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m20757oBRSAaY(interfaceC0830k8, sb, 0);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0175, please report this as an issue */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m20757oBRSAaY(InterfaceC0830k8 interfaceC0830k8, StringBuilder sb, int i) {
        int i2;
        int i3;
        Method method;
        Method method2;
        Object objInvokeOrDie;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC0830k8.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method5 = declaredMethods[i4];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            String str = GbCuehJmsKna.DIWNA;
            if (!strSubstring.endsWith(str) || strSubstring.endsWith("OrBuilderList") || strSubstring.equals(str) || (method4 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method4.getReturnType().equals(List.class)) {
                    m20753RSAaYb(sb, i, strSubstring.substring(0, strSubstring.length() - 4), BRSAaYbLdHgw.invokeOrDie(method4, interfaceC0830k8, new Object[0]));
                }
                i2 = i3;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objInvokeOrDie = BRSAaYbLdHgw.invokeOrDie(method, interfaceC0830k8, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) BRSAaYbLdHgw.invokeOrDie(method2, interfaceC0830k8, new Object[0])).booleanValue();
                                } else if (m20752EcrQTnpuWeUzy(objInvokeOrDie)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    m20753RSAaYb(sb, i, strSubstring, objInvokeOrDie);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objInvokeOrDie = BRSAaYbLdHgw.invokeOrDie(method, interfaceC0830k8, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) BRSAaYbLdHgw.invokeOrDie(method2, interfaceC0830k8, new Object[0])).booleanValue();
                            } else if (m20752EcrQTnpuWeUzy(objInvokeOrDie)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                m20753RSAaYb(sb, i, strSubstring, objInvokeOrDie);
                            }
                        }
                    }
                }
            } else {
                m20753RSAaYb(sb, i, strSubstring.substring(0, strSubstring.length() - 3), BRSAaYbLdHgw.invokeOrDie(method3, interfaceC0830k8, new Object[0]));
            }
            i2 = i3;
        }
        Lo lo = ((BRSAaYbLdHgw) interfaceC0830k8).unknownFields;
        if (lo != null) {
            lo.m18090zyhKqkFVOX(sb, i);
        }
    }
}
