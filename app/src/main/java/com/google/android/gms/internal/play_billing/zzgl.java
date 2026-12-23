package com.google.android.gms.internal.play_billing;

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
final class zzgl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final char[] f47179zyhKqkFVOX;

    static {
        char[] cArr = new char[80];
        f47179zyhKqkFVOX = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m44286EcrQTnpuWeUzy(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m44286EcrQTnpuWeUzy(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m44286EcrQTnpuWeUzy(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m44288ixm(i, sb);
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
            zzeg zzegVar = zzeg.f47059EcrQTnpuWeUz;
            sb.append(zzhd.m44392zyhKqkFVOX(new zzee(((String) obj).getBytes(zzfm.f47150zyhKqkFVOX))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzeg) {
            sb.append(": \"");
            sb.append(zzhd.m44392zyhKqkFVOX((zzeg) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzfg) {
            sb.append(" {");
            m44287RSAaYb((zzfg) obj, sb, i + 2);
            sb.append("\n");
            m44288ixm(i, sb);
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
        m44286EcrQTnpuWeUzy(sb, i3, "key", entry.getKey());
        m44286EcrQTnpuWeUzy(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m44288ixm(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m44287RSAaYb(zzgj zzgjVar, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzgjVar.getClass().getDeclaredMethods();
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
                m44286EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 4), zzfg.m44231EcrQTnpuWeUz(method2, zzgjVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m44286EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 3), zzfg.m44231EcrQTnpuWeUz(method, zzgjVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM44231EcrQTnpuWeUz = zzfg.m44231EcrQTnpuWeUz(method4, zzgjVar, new Object[0]);
                    if (method5 == null) {
                        if (objM44231EcrQTnpuWeUz instanceof Boolean) {
                            if (((Boolean) objM44231EcrQTnpuWeUz).booleanValue()) {
                                m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                            }
                        } else if (objM44231EcrQTnpuWeUz instanceof Integer) {
                            if (((Integer) objM44231EcrQTnpuWeUz).intValue() != 0) {
                                m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                            }
                        } else if (objM44231EcrQTnpuWeUz instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM44231EcrQTnpuWeUz).floatValue()) != 0) {
                                m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                            }
                        } else if (!(objM44231EcrQTnpuWeUz instanceof Double)) {
                            if (objM44231EcrQTnpuWeUz instanceof String) {
                                zEquals = objM44231EcrQTnpuWeUz.equals("");
                            } else if (objM44231EcrQTnpuWeUz instanceof zzeg) {
                                zEquals = objM44231EcrQTnpuWeUz.equals(zzeg.f47059EcrQTnpuWeUz);
                            } else if (objM44231EcrQTnpuWeUz instanceof zzgj) {
                                if (objM44231EcrQTnpuWeUz != ((zzgj) objM44231EcrQTnpuWeUz).mo44243puWeUzyhK()) {
                                    m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                                }
                            } else if (!(objM44231EcrQTnpuWeUz instanceof Enum) || ((Enum) objM44231EcrQTnpuWeUz).ordinal() != 0) {
                                m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                            }
                            if (!zEquals) {
                                m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM44231EcrQTnpuWeUz).doubleValue()) != 0) {
                            m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                        }
                    } else if (((Boolean) zzfg.m44231EcrQTnpuWeUz(method5, zzgjVar, new Object[0])).booleanValue()) {
                        m44286EcrQTnpuWeUzy(sb, i, strSubstring, objM44231EcrQTnpuWeUz);
                    }
                }
            }
            i2 = 3;
        }
        if (zzgjVar instanceof zzfd) {
            Iterator itM44204jtfZsNJMlC = ((zzfd) zzgjVar).zzb.m44204jtfZsNJMlC();
            if (itM44204jtfZsNJMlC.hasNext()) {
                throw null;
            }
        }
        zzhg zzhgVar = ((zzfg) zzgjVar).zzc;
        if (zzhgVar != null) {
            zzhgVar.m44403lCixm(sb, i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m44288ixm(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f47179zyhKqkFVOX, 0, i2);
            i -= i2;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m44289zyhKqkFVOX(zzgj zzgjVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m44287RSAaYb(zzgjVar, sb, 0);
        return sb.toString();
    }
}
