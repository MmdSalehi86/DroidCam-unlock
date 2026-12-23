package com.google.android.gms.internal.measurement;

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
final class zznn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final char[] f46660zyhKqkFVOX;

    static {
        char[] cArr = new char[80];
        f46660zyhKqkFVOX = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m43467EcrQTnpuWeUzy(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m43467EcrQTnpuWeUzy(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m43467EcrQTnpuWeUzy(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m43468RSAaYb(i, sb);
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
            zzlg zzlgVar = zzlg.f46534EcrQTnpuWeUz;
            sb.append(zzof.m43574zyhKqkFVOX(new zzlf(((String) obj).getBytes(zzmo.f46626zyhKqkFVOX))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzlg) {
            sb.append(": \"");
            sb.append(zzof.m43574zyhKqkFVOX((zzlg) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzme) {
            sb.append(" {");
            m43469ixm((zzme) obj, sb, i + 2);
            sb.append("\n");
            m43468RSAaYb(i, sb);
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
        m43467EcrQTnpuWeUzy(sb, i3, "key", entry.getKey());
        m43467EcrQTnpuWeUzy(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m43468RSAaYb(i, sb);
        sb.append("}");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m43468RSAaYb(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f46660zyhKqkFVOX, 0, i2);
            i -= i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m43469ixm(zznl zznlVar, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zznlVar.getClass().getDeclaredMethods();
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
                m43467EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 4), zzme.m43407xm(method2, zznlVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m43467EcrQTnpuWeUzy(sb, i, strSubstring.substring(0, strSubstring.length() - 3), zzme.m43407xm(method, zznlVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM43407xm = zzme.m43407xm(method4, zznlVar, new Object[0]);
                    if (method5 == null) {
                        if (objM43407xm instanceof Boolean) {
                            if (((Boolean) objM43407xm).booleanValue()) {
                                m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                            }
                        } else if (objM43407xm instanceof Integer) {
                            if (((Integer) objM43407xm).intValue() != 0) {
                                m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                            }
                        } else if (objM43407xm instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM43407xm).floatValue()) != 0) {
                                m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                            }
                        } else if (!(objM43407xm instanceof Double)) {
                            if (objM43407xm instanceof String) {
                                zEquals = objM43407xm.equals("");
                            } else if (objM43407xm instanceof zzlg) {
                                zEquals = objM43407xm.equals(zzlg.f46534EcrQTnpuWeUz);
                            } else if (objM43407xm instanceof zznl) {
                                if (objM43407xm != ((zznl) objM43407xm).mo43418qkFVOXoBRSAaY()) {
                                    m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                                }
                            } else if (!(objM43407xm instanceof Enum) || ((Enum) objM43407xm).ordinal() != 0) {
                                m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                            }
                            if (!zEquals) {
                                m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM43407xm).doubleValue()) != 0) {
                            m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                        }
                    } else if (((Boolean) zzme.m43407xm(method5, zznlVar, new Object[0])).booleanValue()) {
                        m43467EcrQTnpuWeUzy(sb, i, strSubstring, objM43407xm);
                    }
                }
            }
            i2 = 3;
        }
        if (zznlVar instanceof zzmb) {
            Iterator itM43373ixm = ((zzmb) zznlVar).zzb.m43373ixm();
            if (itM43373ixm.hasNext()) {
                throw null;
            }
        }
        zzoi zzoiVar = ((zzme) zznlVar).zzc;
        if (zzoiVar != null) {
            zzoiVar.m43582fZsNJMl(sb, i);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m43470zyhKqkFVOX(zznl zznlVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m43469ixm(zznlVar, sb, 0);
        return sb.toString();
    }
}
