package com.google.android.gms.internal.consent_sdk;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzrs {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final char[] f45881zyhKqkFVOX;

    static {
        char[] cArr = new char[80];
        f45881zyhKqkFVOX = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m41989EcrQTnpuWeUzy(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m41989EcrQTnpuWeUzy(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m41989EcrQTnpuWeUzy(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m41991ixm(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            zzpm zzpmVar = zzpm.f45755EcrQTnpuWeUz;
            sb.append(zzsk.m42082zyhKqkFVOX(new zzpk(((String) obj).getBytes(zzqs.f45848zyhKqkFVOX))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzpm) {
            sb.append(": \"");
            sb.append(zzsk.m42082zyhKqkFVOX((zzpm) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzqm) {
            sb.append(" {");
            m41990RSAaYb((zzqm) obj, sb, i + 2);
            sb.append("\n");
            m41991ixm(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m41989EcrQTnpuWeUzy(sb, i3, "key", entry.getKey());
        m41989EcrQTnpuWeUzy(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m41991ixm(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m41990RSAaYb(zzrq zzrqVar, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzrqVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m41989EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 4), zzqm.m41934lCixm(method2, zzrqVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m41989EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 3), zzqm.m41934lCixm(method, zzrqVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM41934lCixm = zzqm.m41934lCixm(method4, zzrqVar, new Object[0]);
                    if (method5 == null) {
                        if (objM41934lCixm instanceof Boolean) {
                            if (((Boolean) objM41934lCixm).booleanValue()) {
                                m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                            }
                        } else if (objM41934lCixm instanceof Integer) {
                            if (((Integer) objM41934lCixm).intValue() != 0) {
                                m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                            }
                        } else if (objM41934lCixm instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM41934lCixm).floatValue()) != 0) {
                                m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                            }
                        } else if (!(objM41934lCixm instanceof Double)) {
                            if (objM41934lCixm instanceof String) {
                                zEquals = objM41934lCixm.equals("");
                            } else if (objM41934lCixm instanceof zzpm) {
                                zEquals = objM41934lCixm.equals(zzpm.f45755EcrQTnpuWeUz);
                            } else if (objM41934lCixm instanceof zzrq) {
                                if (objM41934lCixm != ((zzrq) objM41934lCixm).mo41944lCixm()) {
                                    m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                                }
                            } else if (!(objM41934lCixm instanceof Enum) || ((Enum) objM41934lCixm).ordinal() != 0) {
                                m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                            }
                            if (!zEquals) {
                                m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM41934lCixm).doubleValue()) != 0) {
                            m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                        }
                    } else if (((Boolean) zzqm.m41934lCixm(method5, zzrqVar, new Object[0])).booleanValue()) {
                        m41989EcrQTnpuWeUzy(sb, i, strSubstring, objM41934lCixm);
                    }
                }
            }
            i2 = 3;
        }
        if (zzrqVar instanceof zzqk) {
            Iterator itM41917jtfZsNJMlC = ((zzqk) zzrqVar).zzb.m41917jtfZsNJMlC();
            if (itM41917jtfZsNJMlC.hasNext()) {
                throw null;
            }
        }
        zzsq zzsqVar = ((zzqm) zzrqVar).zzc;
        if (zzsqVar != null) {
            zzsqVar.m42092qkFVOXoBRSAaY(sb, i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m41991ixm(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f45881zyhKqkFVOX, 0, i2);
            i -= i2;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m41992zyhKqkFVOX(zzrq zzrqVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m41990RSAaYb(zzrqVar, sb, 0);
        return sb.toString();
    }
}
