package com.inmobi.media;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC1271u;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C1123qn;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1342vh;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2781gh {
    public static final Map a = com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("revenue", "getRevenue"), AbstractC1393wn.m21734zyhKqkFVOX("revenue_precision", "getRevenuePrecision"), AbstractC1393wn.m21734zyhKqkFVOX("network_name", "getNetworkName"), AbstractC1393wn.m21734zyhKqkFVOX("dsp_name", "getDspName"), AbstractC1393wn.m21734zyhKqkFVOX("max_ad_unit_id", "getAdUnitId"), AbstractC1393wn.m21734zyhKqkFVOX("network_placement", "getNetworkPlacement"));
    public static final Map b;

    public static final JSONObject a(JSONObject jSONObject, String str, int i) throws JSONException {
        String str2 = str;
        int i2 = i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "prefix");
        if (i2 <= 0) {
            return jSONObject;
        }
        String[] strArr = {"ban", "int", "rew", "nat"};
        int i3 = 0;
        while (i3 < 4) {
            String str3 = str2 + strArr[i3];
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str3);
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray = new JSONArray();
                String strB = b(str2);
                long jCurrentTimeMillis = System.currentTimeMillis() - (((long) i2) * 1000);
                int length = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(strB)) {
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObjectOptJSONObject, "<this>");
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strB, "tsKey");
                        if (jSONObjectOptJSONObject.optLong(strB, 0L) >= jCurrentTimeMillis) {
                            jSONArray.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                jSONObject.put(str3, jSONArray);
            }
            i3++;
            str2 = str;
            i2 = i;
        }
        return jSONObject;
    }

    public static final C0239Ib b(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "obj_", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "auto_", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "dir_", false, 2, null)) {
                linkedHashMap2.put(str, value);
            } else {
                linkedHashMap.put(str, value);
            }
        }
        return new C0239Ib(linkedHashMap, linkedHashMap2);
    }

    public static final LinkedHashMap c(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            SignalsConfig.PublisherConfig.KeyData keyData = (SignalsConfig.PublisherConfig.KeyData) ((Map.Entry) it.next()).getValue();
            linkedHashMap.put(keyData.getName(), keyData.getType());
        }
        return linkedHashMap;
    }

    public static final LinkedHashMap d(Map map, SignalsConfig.PublisherConfig publisherConfig) {
        Object objA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(map);
        for (Map.Entry<String, String> entry : publisherConfig.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Object obj = map.get(key);
            if (obj != null && (objA = a(obj, value)) != null) {
                linkedHashMap2.remove(key);
                linkedHashMap.put(key, objA);
            }
        }
        for (Map.Entry<String, String> entry2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            String str = key2 + "_ban";
            String str2 = key2 + "_int";
            String str3 = key2 + "_rew";
            String str4 = key2 + "_nat";
            Object obj2 = map.get(str);
            Object objA2 = obj2 != null ? a(obj2, value2) : null;
            Object obj3 = map.get(str2);
            Object objA3 = obj3 != null ? a(obj3, value2) : null;
            Object obj4 = map.get(str3);
            Object objA4 = obj4 != null ? a(obj4, value2) : null;
            Object obj5 = map.get(str4);
            Object objA5 = obj5 != null ? a(obj5, value2) : null;
            if (objA2 != null || objA3 != null || objA4 != null || objA5 != null) {
                if (objA2 != null) {
                    linkedHashMap2.remove(str);
                }
                if (objA3 != null) {
                    linkedHashMap2.remove(str2);
                }
                if (objA4 != null) {
                    linkedHashMap2.remove(str3);
                }
                if (objA5 != null) {
                    linkedHashMap2.remove(str4);
                }
                JSONArray jSONArray = new JSONArray();
                if (objA2 == null) {
                    objA2 = a(value2);
                }
                JSONArray jSONArrayPut = jSONArray.put(objA2);
                if (objA3 == null) {
                    objA3 = a(value2);
                }
                JSONArray jSONArrayPut2 = jSONArrayPut.put(objA3);
                if (objA4 == null) {
                    objA4 = a(value2);
                }
                JSONArray jSONArrayPut3 = jSONArrayPut2.put(objA4);
                if (objA5 == null) {
                    objA5 = a(value2);
                }
                linkedHashMap.put(key2, jSONArrayPut3.put(objA5));
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            Xb.a((byte) 1, "PubSignalsUtils", "Publisher Signal, " + ((String) entry3.getKey()) + "=" + entry3.getValue() + " Not supported");
        }
        return linkedHashMap;
    }

    static {
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("BANNER", "ban");
        C0239Ib c0239IbM21734zyhKqkFVOX2 = AbstractC1393wn.m21734zyhKqkFVOX("MREC", "ban");
        C0239Ib c0239IbM21734zyhKqkFVOX3 = AbstractC1393wn.m21734zyhKqkFVOX("LEADER", "ban");
        C0239Ib c0239IbM21734zyhKqkFVOX4 = AbstractC1393wn.m21734zyhKqkFVOX("INTER", "int");
        String str = dlDaqGe.vaMFJUdumh;
        b = com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(c0239IbM21734zyhKqkFVOX, c0239IbM21734zyhKqkFVOX2, c0239IbM21734zyhKqkFVOX3, c0239IbM21734zyhKqkFVOX4, AbstractC1393wn.m21734zyhKqkFVOX("REWARDED", str), AbstractC1393wn.m21734zyhKqkFVOX("REWARDED_INTER", str), AbstractC1393wn.m21734zyhKqkFVOX("NATIVE", "nat"));
    }

    public static final C1123qn c(Map map, SignalsConfig.PublisherConfig publisherConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map.get("dir_type");
        String str = obj instanceof String ? (String) obj : null;
        Map map2 = b;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map2.get(str);
        if (str2 == null) {
            Xb.a((byte) 1, "PubSignalsUtils", "Missing or invalid dir_type for Publisher signals");
            return new C1123qn("", null, "");
        }
        C1123qn c1123qnA = a(map, publisherConfig.getDirect().getAllowedKeys(), publisherConfig.getDirect().getPrecision(), publisherConfig.getDirect().getStrLen());
        JSONObject jSONObject = (JSONObject) c1123qnA.m21275zyhKqkFVOX();
        List list = (List) c1123qnA.m21272EcrQTnpuWeUzy();
        List list2 = (List) c1123qnA.m21274ixm();
        jSONObject.put(b("dir_"), System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((String) obj2, "dir_type")) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            Xb.a((byte) 1, "PubSignalsUtils", "Publisher signal: " + ((String) obj3) + " not supported");
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Xb.a((byte) 1, "PubSignalsUtils", "Publisher signal: " + ((String) it.next()) + " invalid type");
        }
        String str3 = "dir_" + str2;
        linkedHashMap.put(str3, jSONObject);
        return new C1123qn(str3, jSONObject, str2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    public static final C1123qn b(Map map, SignalsConfig.PublisherConfig publisherConfig) {
        String str;
        Object objInvoke;
        String str2;
        boolean zA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        if (map.containsKey("obj_max")) {
            Object obj = map.get("obj_max");
            boolean z = false;
            if (obj != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj, "<this>");
                Class<?> cls = obj.getClass();
                try {
                    ClassLoader classLoader = cls.getClassLoader();
                    if (classLoader == null) {
                        classLoader = ClassLoader.getSystemClassLoader();
                    }
                    Class<?> cls2 = Class.forName("com.applovin.mediation.MaxAd", false, classLoader);
                    zA = (cls2.isInstance(obj) || cls2.isAssignableFrom(cls)) ? true : a(cls);
                } catch (Throwable unused) {
                }
                if (zA) {
                    z = true;
                }
            }
            if (z) {
                Object obj2 = map.get("obj_max");
                com.dev47apps.obsdroidcam.N.m18273ixm(obj2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj2, "<this>");
                try {
                    Object objInvoke2 = obj2.getClass().getMethod("getFormat", null).invoke(obj2, null);
                    if (objInvoke2 != null) {
                        Object objInvoke3 = objInvoke2.getClass().getMethod("getLabel", null).invoke(objInvoke2, null);
                        if (objInvoke3 instanceof String) {
                            str2 = (String) objInvoke3;
                        } else {
                            str2 = null;
                        }
                    } else {
                        str2 = null;
                    }
                    Map map2 = b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    str = (String) map2.get(str2);
                } catch (Exception unused2) {
                    str = null;
                }
                if (str == null) {
                    Xb.a((byte) 1, "PubSignalsUtils", "Missing or invalid format for MaxAd object: " + obj2);
                    return new C1123qn("", null, "");
                }
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj2, "<this>");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
                JSONObject jSONObject = new JSONObject();
                Class<?> cls3 = obj2.getClass();
                for (Map.Entry<String, SignalsConfig.PublisherConfig.KeyData> entry : publisherConfig.getObj().getAllowedKeysAnd().entrySet()) {
                    String key = entry.getKey();
                    SignalsConfig.PublisherConfig.KeyData value = entry.getValue();
                    String str3 = (String) a.get(key);
                    if (str3 != null) {
                        try {
                            objInvoke = cls3.getMethod(str3, null).invoke(obj2, null);
                        } catch (Exception unused3) {
                            objInvoke = null;
                        }
                        if (objInvoke != null) {
                            String name = value.getName();
                            Object objA = a(objInvoke, value.getType(), publisherConfig.getObj().getPrecision(), publisherConfig.getObj().getStrLen());
                            if (objA == null) {
                                objA = a(value.getType());
                            }
                            jSONObject.put(name, objA);
                        } else {
                            jSONObject.put(value.getName(), a(value.getType()));
                        }
                    }
                }
                jSONObject.put(b("obj_"), System.currentTimeMillis());
                return new C1123qn("obj_" + str, jSONObject, str);
            }
        }
        Xb.a((byte) 1, "PubSignalsUtils", "Missing or invalid obj_max for obj signal: " + map);
        return new C1123qn("", null, "");
    }

    public static final C1123qn a(Map map, SignalsConfig.PublisherConfig publisherConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        Object obj = map.get("auto_type");
        String str = obj instanceof String ? (String) obj : null;
        Map map2 = b;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map2.get(str);
        if (str2 == null) {
            map.toString();
            return new C1123qn("", null, "");
        }
        JSONObject jSONObject = (JSONObject) a(map, c(publisherConfig.getAuto().getAllowedKeys()), publisherConfig.getAuto().getPrecision(), publisherConfig.getAuto().getStrLen()).m21275zyhKqkFVOX();
        jSONObject.put(b("auto_"), System.currentTimeMillis());
        return new C1123qn("auto_" + str2, jSONObject, str2);
    }

    public static final boolean a(Class cls) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(cls, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("com.applovin.mediation.MaxAd", "targetFqcn");
        Class<?>[] interfaces = cls.getInterfaces();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(interfaces, "getInterfaces(...)");
        for (Class<?> cls2 : interfaces) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls2.getName(), "com.applovin.mediation.MaxAd")) {
                return true;
            }
            com.dev47apps.obsdroidcam.N.m18273ixm(cls2);
            if (a(cls2)) {
                return true;
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null) {
            return false;
        }
        return a(superclass);
    }

    public static final C1123qn a(Map map, Map map2, int i, int i2) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map2, "keys");
        JSONObject jSONObject = new JSONObject();
        Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(map);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Object obj = map.get(str);
            if (obj != null) {
                Object objA = a(obj, str2, i, i2);
                if (objA != null) {
                    jSONObject.put(str, objA);
                    mapM19186OXoBRSAaYbL.remove(str);
                } else {
                    jSONObject.put(str, a(str2));
                    arrayList.add(str);
                }
            }
        }
        return new C1123qn(jSONObject, AbstractC2183aYbLdHgw.m25145EcrQTnpuW(mapM19186OXoBRSAaYbL.keySet()), arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object a(Object obj, String str, int i, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        switch (str.hashCode()) {
            case -1881759115:
                if (str.equals("stringf") && (obj instanceof String)) {
                    return (String) obj;
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    Number number = obj instanceof Number ? (Number) obj : null;
                    if (number == null) {
                        return null;
                    }
                    double dDoubleValue = number.doubleValue();
                    if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                        int iM17459qkFVOXoBRSAaY = AbstractC0218Fe.m17459qkFVOXoBRSAaY(i, 0, 15);
                        if (iM17459qkFVOXoBRSAaY == 0) {
                            dDoubleValue = dDoubleValue > 0.0d ? Math.floor(dDoubleValue) : Math.ceil(dDoubleValue);
                        } else {
                            dDoubleValue = BigDecimal.valueOf(dDoubleValue).movePointRight(iM17459qkFVOXoBRSAaY).setScale(0, RoundingMode.DOWN).movePointLeft(iM17459qkFVOXoBRSAaY).doubleValue();
                        }
                    }
                    return Double.valueOf(dDoubleValue);
                }
                return null;
            case -891985903:
                if (str.equals("string")) {
                    String str2 = obj instanceof String ? (String) obj : null;
                    if (str2 == null) {
                        return null;
                    }
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "value");
                    if (str2.length() <= i2) {
                        return str2;
                    }
                    String strSubstring = str2.substring(0, i2);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    Number number2 = obj instanceof Number ? (Number) obj : null;
                    if (number2 != null) {
                        return Integer.valueOf(number2.intValue());
                    }
                    return null;
                }
                return null;
            case 3029738:
                if (str.equals("bool") && (obj instanceof Boolean)) {
                    return (Boolean) obj;
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    Number number3 = obj instanceof Number ? (Number) obj : null;
                    if (number3 != null) {
                        return Long.valueOf(number3.longValue());
                    }
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    public static final JSONObject b(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        if (jSONObject.toString().length() <= publisherConfig.getPayloadSize()) {
            return jSONObject;
        }
        Xb.a((byte) 1, "PubSignalsUtils", "Publisher Signal payload size exceeded.");
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(new IllegalStateException("Publisher signals size exceeds the limit")));
        return null;
    }

    public static final String b(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "prefix");
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "auto_")) {
            return "auto_sts";
        }
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "obj_") ? "obj_ts" : "dir_ts";
    }

    public static final JSONObject a(JSONObject jSONObject, String str, JSONObject jSONObject2, int i) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject2, "newObj");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        jSONArrayOptJSONArray.put(jSONObject2);
        while (true) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONArrayOptJSONArray, "<this>");
            if (jSONArrayOptJSONArray.length() > i) {
                jSONArrayOptJSONArray.remove(0);
            } else {
                jSONObject.put(str, jSONArrayOptJSONArray);
                return jSONObject;
            }
        }
    }

    public static final void a(JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, Set set) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject2, "cachedJson");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "formatKey");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "prefix");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(set, "allowedKeys");
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str2 + str);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            JSONArray jSONArray = new JSONArray();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    Object objOpt = jSONObjectOptJSONObject.opt(str3);
                    if (objOpt == null) {
                        objOpt = "-1";
                    }
                    jSONArray.put(objOpt);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str3);
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            jSONObject.put(str3, jSONArrayOptJSONArray2.put(jSONArray));
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0112 A[PHI: r18
  0x0112: PHI (r18v10 org.json.JSONArray) = (r18v8 org.json.JSONArray), (r18v11 org.json.JSONArray) binds: [B:37:0x010f, B:30:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Map a(Map map, JSONObject jSONObject, String str, String str2, Map map2) {
        JSONArray jSONArray;
        LinkedHashMap linkedHashMap;
        JSONArray jSONArray2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "cachedJson");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "prefix");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "format");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map2, "configKeys");
        Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(map2);
        mapM19186OXoBRSAaYbL.put(b(str), "long");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str + str2);
        if (jSONArrayOptJSONArray != null) {
            C1451y c1451yM17457YbLdHgwGPDjtfZsN = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = c1451yM17457YbLdHgwGPDjtfZsN.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((AbstractC1271u) it).nextInt());
                if (jSONObjectOptJSONObject != null) {
                    InterfaceC1342vh interfaceC1342vhM25156zyhKqkFVO = AbstractC2183aYbLdHgw.m25156zyhKqkFVO(mapM19186OXoBRSAaYbL.keySet());
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj : interfaceC1342vhM25156zyhKqkFVO) {
                        String str3 = (String) obj;
                        String str4 = (String) map2.get(str3);
                        Object objValueOf = "-1";
                        if (str4 != null) {
                            switch (str4.hashCode()) {
                                case -1881759115:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str4.equals("stringf")) {
                                        objValueOf = jSONObjectOptJSONObject.optString(str3, "-1");
                                        break;
                                    }
                                    break;
                                case -1325958191:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str4.equals("double")) {
                                        objValueOf = Double.valueOf(jSONObjectOptJSONObject.optDouble(str3, Double.parseDouble("-1")));
                                        break;
                                    }
                                    break;
                                case -891985903:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str4.equals("string")) {
                                        objValueOf = jSONObjectOptJSONObject.optString(str3, "-1");
                                        break;
                                    }
                                    break;
                                case 104431:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str4.equals("int")) {
                                        objValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt(str3, Integer.parseInt("-1")));
                                        break;
                                    }
                                    break;
                                case 3029738:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (str4.equals("bool")) {
                                        objValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean(str3, Boolean.parseBoolean("-1")));
                                        break;
                                    }
                                    break;
                                case 3327612:
                                    if (str4.equals("long")) {
                                        objValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong(str3, Long.parseLong("-1")));
                                        jSONArray2 = jSONArrayOptJSONArray;
                                    } else {
                                        jSONArray2 = jSONArrayOptJSONArray;
                                    }
                                    break;
                                default:
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    break;
                            }
                            linkedHashMap.put(obj, objValueOf);
                            jSONArrayOptJSONArray = jSONArray2;
                        } else {
                            jSONArray2 = jSONArrayOptJSONArray;
                        }
                        Object objOpt = jSONObjectOptJSONObject.opt(str3);
                        if (objOpt != null) {
                            objValueOf = objOpt;
                        }
                        linkedHashMap.put(obj, objValueOf);
                        jSONArrayOptJSONArray = jSONArray2;
                    }
                    jSONArray = jSONArrayOptJSONArray;
                } else {
                    jSONArray = jSONArrayOptJSONArray;
                    linkedHashMap = null;
                }
                if (linkedHashMap != null) {
                    arrayList.add(linkedHashMap);
                }
                jSONArrayOptJSONArray = jSONArray;
            }
            if (!arrayList.isEmpty()) {
                map.put(str + str2, arrayList);
            }
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        if (r3.equals("string") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        if (r3.equals("stringf") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        if ((r2 instanceof java.lang.String) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        return (java.lang.String) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0092, code lost:
    
        return null;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Object obj, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        switch (str.hashCode()) {
            case -1881759115:
                break;
            case -1325958191:
                if (str.equals("double")) {
                    if (obj instanceof Double) {
                        return (Double) obj;
                    }
                    if (obj instanceof Integer) {
                        return Double.valueOf(((Number) obj).intValue());
                    }
                    if (obj instanceof Float) {
                        return Double.valueOf(((Number) obj).floatValue());
                    }
                    return null;
                }
                return null;
            case -891985903:
                break;
            case 104431:
                if (str.equals("int") && (obj instanceof Integer)) {
                    return (Integer) obj;
                }
                return null;
            case 3029738:
                if (str.equals("bool") && (obj instanceof Boolean)) {
                    return (Boolean) obj;
                }
                return null;
            case 3327612:
                if (str.equals("long") && (obj instanceof Long)) {
                    return (Long) obj;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Object a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        switch (str.hashCode()) {
            case -1881759115:
                str.equals("stringf");
                return "-1";
            case -1325958191:
                if (str.equals("double")) {
                    return Double.valueOf(Double.parseDouble("-1"));
                }
                return "-1";
            case -891985903:
                str.equals("string");
                return "-1";
            case 104431:
                if (str.equals(WjRk.vyK)) {
                    return Integer.valueOf(Integer.parseInt("-1"));
                }
                return "-1";
            case 3029738:
                str.equals("bool");
                return "-1";
            case 3327612:
                if (str.equals("long")) {
                    return Long.valueOf(Long.parseLong("-1"));
                }
                return "-1";
            default:
                return "-1";
        }
    }

    public static final JSONObject a(Map map) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            } else if (value instanceof List) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof String) {
                        jSONArray.put(obj);
                    } else if (obj instanceof Integer) {
                        jSONArray.put(((Number) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        jSONArray.put(((Boolean) obj).booleanValue());
                    } else if (obj instanceof Double) {
                        jSONArray.put(((Number) obj).doubleValue());
                    } else if (obj instanceof Map) {
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(a((Map) obj));
                    }
                }
                jSONObject.put(str, jSONArray);
            } else {
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return jSONObject;
    }

    public static final LinkedHashMap a(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        Object objValueOf;
        Object objValueOf2;
        JSONObject jSONObject2 = jSONObject;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject2, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfig, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = publisherConfig.getGeneralKeys().entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = GbCuehJmsKna.jVdmprvJ;
            if (zHasNext) {
                Map.Entry<String, String> next = it.next();
                String key = next.getKey();
                String value = next.getValue();
                if (jSONObject2.has(key)) {
                    switch (value.hashCode()) {
                        case -1325958191:
                            if (value.equals("double")) {
                                objValueOf2 = Double.valueOf(jSONObject2.optDouble(key));
                            }
                            break;
                        case -891985903:
                            if (value.equals("string")) {
                                objValueOf2 = jSONObject2.optString(key);
                            }
                            break;
                        case 104431:
                            if (value.equals("int")) {
                                objValueOf2 = Integer.valueOf(jSONObject2.optInt(key));
                            }
                            break;
                        case 3029738:
                            if (value.equals(str)) {
                                objValueOf2 = Boolean.valueOf(jSONObject2.optBoolean(key));
                            }
                            break;
                        case 3327612:
                            if (value.equals("long")) {
                                objValueOf2 = Long.valueOf(jSONObject2.optLong(key));
                            }
                            break;
                        default:
                            continue;
                    }
                    linkedHashMap.put(key, objValueOf2);
                }
            } else {
                for (Map.Entry<String, String> entry : publisherConfig.getAdSpecificKeys().entrySet()) {
                    String key2 = entry.getKey();
                    String value2 = entry.getValue();
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(key2);
                    if (jSONArrayOptJSONArray != null) {
                        String[] strArr = {"ban", "int", "rew", "nat"};
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String str2 = key2 + "_" + strArr[i];
                            switch (value2.hashCode()) {
                                case -1325958191:
                                    if (value2.equals("double")) {
                                        objValueOf = Double.valueOf(jSONArrayOptJSONArray.optDouble(i));
                                        linkedHashMap.put(str2, objValueOf);
                                    }
                                    break;
                                case -891985903:
                                    if (value2.equals("string")) {
                                        objValueOf = jSONArrayOptJSONArray.optString(i);
                                        linkedHashMap.put(str2, objValueOf);
                                    }
                                    break;
                                case 104431:
                                    if (value2.equals("int")) {
                                        objValueOf = Integer.valueOf(jSONArrayOptJSONArray.optInt(i));
                                        linkedHashMap.put(str2, objValueOf);
                                    }
                                    break;
                                case 3029738:
                                    if (value2.equals(str)) {
                                        objValueOf = Boolean.valueOf(jSONArrayOptJSONArray.optBoolean(i));
                                        linkedHashMap.put(str2, objValueOf);
                                    }
                                    break;
                                case 3327612:
                                    if (value2.equals("long")) {
                                        objValueOf = Long.valueOf(jSONArrayOptJSONArray.optLong(i));
                                        linkedHashMap.put(str2, objValueOf);
                                    }
                                    break;
                            }
                        }
                    }
                    jSONObject2 = jSONObject;
                }
                return linkedHashMap;
            }
        }
    }
}
