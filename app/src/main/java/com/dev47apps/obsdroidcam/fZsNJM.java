package com.dev47apps.obsdroidcam;

import androidx.fragment.app.zb.TmKfQlOa;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥛâᕾÛጬfⱥÁᦘà㻲Z㨓è㼹ÙῺs㯔N㽕J㳻À㧬ð㫽M, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class fZsNJM implements F1, rQTnpuWeU {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final Map f21413VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final HashMap f21414RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Map f21415zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zyhKqkFVOX f21416EcrQTnpuWeUz = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final HashMap f21417LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final HashMap f21418jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Class f21419hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥛâᕾÛጬfⱥÁᦘà㻲Z㨓è㼹ÙῺs㯔N㽕J㳻À㧬ð㫽M$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String m23349EcrQTnpuWeUzy(Class cls) {
            String str;
            N.m18278jtfZsNJMlC(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (!cls.isLocalClass()) {
                if (!cls.isArray()) {
                    String str3 = (String) fZsNJM.f21415zyhKqkFVO.get(cls.getName());
                    return str3 == null ? cls.getSimpleName() : str3;
                }
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) fZsNJM.f21415zyhKqkFVO.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                return str2 == null ? "Array" : str2;
            }
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                N.m18273ixm(simpleName);
                String strM18529EcrQTnpuWeUzy = Pk.m18529EcrQTnpuWeUzy(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strM18529EcrQTnpuWeUzy != null) {
                    return strM18529EcrQTnpuWeUzy;
                }
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                N.m18273ixm(simpleName);
                return Pk.m18544fZsNJMl(simpleName, '$', null, 2, null);
            }
            N.m18273ixm(simpleName);
            return Pk.m18529EcrQTnpuWeUzy(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m23350ixm(Object obj, Class cls) {
            N.m18278jtfZsNJMlC(cls, "jClass");
            Map map = fZsNJM.f21413VOXoBRSAa;
            N.m18267RSAaYb(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return AbstractC1438xn.m21904lCixm(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = B1.m16976EcrQTnpuWeUzy(B1.m16977ixm(cls));
            }
            return cls.isInstance(obj);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m23351zyhKqkFVOX(Class cls) {
            String str;
            N.m18278jtfZsNJMlC(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String str3 = (String) fZsNJM.f21418jtfZsNJMlC.get(cls.getName());
                return str3 == null ? cls.getCanonicalName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) fZsNJM.f21418jtfZsNJMlC.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        public zyhKqkFVOX() {
        }
    }

    public fZsNJM(Class cls) {
        N.m18278jtfZsNJMlC(cls, "jClass");
        this.f21419hKqkFVOX = cls;
    }

    public boolean equals(Object obj) {
        return (obj instanceof fZsNJM) && N.m18265EcrQTnpuWeUzy(B1.m16976EcrQTnpuWeUzy(this), B1.m16976EcrQTnpuWeUzy((F1) obj));
    }

    public int hashCode() {
        return B1.m16976EcrQTnpuWeUzy(this).hashCode();
    }

    public String toString() {
        return mo17629oBRSAaY() + " (Kotlin reflection is not available)";
    }

    @Override // com.dev47apps.obsdroidcam.F1
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public String mo17399RSAaYb() {
        return f21416EcrQTnpuWeUz.m23349EcrQTnpuWeUzy(mo17629oBRSAaY());
    }

    @Override // com.dev47apps.obsdroidcam.F1
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo17400puWeUzyhK(Object obj) {
        return f21416EcrQTnpuWeUz.m23350ixm(obj, mo17629oBRSAaY());
    }

    @Override // com.dev47apps.obsdroidcam.F1
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo17401zyhKqkFVOX() {
        return f21416EcrQTnpuWeUz.m23351zyhKqkFVOX(mo17629oBRSAaY());
    }

    @Override // com.dev47apps.obsdroidcam.rQTnpuWeU
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Class mo17629oBRSAaY() {
        return this.f21419hKqkFVOX;
    }

    static {
        int i = 0;
        List listM24806qkFVOXoB = AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(gwGPDjtfZ.class, InterfaceC1907DjtfZs.class, InterfaceC1999vIEcrQ.class, InterfaceC2260KqkFVOXoBRSA.class, bLdHgwGPDjtf.class, InterfaceC2160FVOXoBRS.class, InterfaceC2212QTnpuWeU.class, InterfaceC2167EcrQTnpuWeUzyhK.class, SAaYbLd.class, InterfaceC2397oBRSAaYbLdHgwG.class, InterfaceC2365DjtfZsNJMlCixm.class, YbLdHgwGPDjtfZsNJM.class, InterfaceC1601x5b18857e.class, InterfaceC1668xfad7065c.class, InterfaceC1829EcrQTnpuWeUzy.class, EcrQTnpuWe.class, InterfaceC1938eUzyhKqkFVO.class, YbLdHgwGPDjtf.class, InterfaceC0079.class, InterfaceC2453ZsNJMlCixm.class, InterfaceC1747EcrQTn.class, InterfaceC2278hKqkFVOX.class, InterfaceC2432ZsNJMlCixm.class);
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(listM24806qkFVOXoB, 10));
        for (Object obj : listM24806qkFVOXoB) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
            }
            arrayList.add(AbstractC1393wn.m21734zyhKqkFVOX((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f21413VOXoBRSAa = V4.m19183zyhKq(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f21414RSAaY = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put(TmKfQlOa.eyYfpyW, "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f21417LdHgwGPDjtfZsNJM = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put(NucPvexsjct.MJbHKP, "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        N.m18281oBRSAaY(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            N.m18273ixm(str);
            sb.append(Pk.m18513TnpuWeUzyhK(str, '.', null, 2, null));
            sb.append("CompanionObject");
            C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(sb.toString(), str + ".Companion");
            map3.put(c0239IbM21734zyhKqkFVOX.m17686ixm(), c0239IbM21734zyhKqkFVOX.m17685RSAaYb());
        }
        for (Map.Entry entry : f21413VOXoBRSAa.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f21418jtfZsNJMlC = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(U4.m18932EcrQTnpuWeUzy(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            N.m18273ixm(str2);
            linkedHashMap.put(key, Pk.m18513TnpuWeUzyhK(str2, '.', null, 2, null));
        }
        f21415zyhKqkFVO = linkedHashMap;
    }
}
