package com.dev47apps.obsdroidcam;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1067pc {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final S1 m21129EcrQTnpuWeUzy(F1 f1) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        return m21135ixm(f1, new S1[0]);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final boolean m21130DjtfZs(F1 f1) {
        N.m18278jtfZsNJMlC(f1, "rootClass");
        return B1.m16978zyhKqkFVOX(f1).isArray();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final S1 m21131RSAaYb(Class cls, S1... s1Arr) throws IllegalAccessException, InvocationTargetException {
        S1 s1;
        Field field;
        S1 s1M21141qkFVOXoBRSAaY;
        N.m18278jtfZsNJMlC(cls, "<this>");
        N.m18278jtfZsNJMlC(s1Arr, "args");
        if (cls.isEnum() && m21132fZsNJMl(cls)) {
            return m21142oBRSAaY(cls);
        }
        if (cls.isInterface() && (s1M21141qkFVOXoBRSAaY = m21141qkFVOXoBRSAaY(cls)) != null) {
            return s1M21141qkFVOXoBRSAaY;
        }
        S1 s1M21136puWeUzyhK = m21136puWeUzyhK(cls, (S1[]) Arrays.copyOf(s1Arr, s1Arr.length));
        if (s1M21136puWeUzyhK != null) {
            return s1M21136puWeUzyhK;
        }
        S1 s1M21140jtfZsNJMlC = m21140jtfZsNJMlC(cls);
        if (s1M21140jtfZsNJMlC != null) {
            return s1M21140jtfZsNJMlC;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            N.m18281oBRSAaY(declaredClasses, "declaredClasses");
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (!z) {
                    }
                    if (s1 != null) {
                        return s1;
                    }
                    if (m21138YbLdHgwGPDjtfZsN(cls)) {
                        return new C0184Bc(B1.m16977ixm(cls));
                    }
                    return null;
                }
                Class<?> cls3 = declaredClasses[i];
                if (N.m18265EcrQTnpuWeUzy(cls3.getSimpleName(), "$serializer")) {
                    if (!z) {
                        z = true;
                        cls2 = cls3;
                    }
                }
                i++;
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            s1 = obj instanceof S1 ? (S1) obj : null;
        } catch (NoSuchFieldException unused) {
        }
        if (s1 != null) {
            return s1;
        }
        if (m21138YbLdHgwGPDjtfZsN(cls)) {
            return new C0184Bc(B1.m16977ixm(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final boolean m21132fZsNJMl(Class cls) {
        return cls.getAnnotation(InterfaceC0285Nh.class) == null && cls.getAnnotation(InterfaceC1472yc.class) == null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final boolean m21133lCixm(Object obj, F1 f1) {
        N.m18278jtfZsNJMlC(obj, "<this>");
        N.m18278jtfZsNJMlC(f1, "kclass");
        return B1.m16976EcrQTnpuWeUzy(f1).isInstance(obj);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Void m21134qkFVOXoB(F1 f1) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        AbstractC1202sc.m21363RSAaYb(f1);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final S1 m21135ixm(F1 f1, S1... s1Arr) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        N.m18278jtfZsNJMlC(s1Arr, "args");
        return m21131RSAaYb(B1.m16978zyhKqkFVOX(f1), (S1[]) Arrays.copyOf(s1Arr, s1Arr.length));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final S1 m21136puWeUzyhK(Class cls, S1... s1Arr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        Object objM21137zyhKqkFVOX = m21137zyhKqkFVOX(cls);
        if (objM21137zyhKqkFVOX == null) {
            return null;
        }
        try {
            if (s1Arr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = s1Arr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = S1.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = objM21137zyhKqkFVOX.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(objM21137zyhKqkFVOX, Arrays.copyOf(s1Arr, s1Arr.length));
            if (objInvoke instanceof S1) {
                return (S1) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object m21137zyhKqkFVOX(Class cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final boolean m21138YbLdHgwGPDjtfZsN(Class cls) {
        if (cls.getAnnotation(InterfaceC1472yc.class) != null) {
            return true;
        }
        InterfaceC0285Nh interfaceC0285Nh = (InterfaceC0285Nh) cls.getAnnotation(InterfaceC0285Nh.class);
        return interfaceC0285Nh != null && N.m18265EcrQTnpuWeUzy(AbstractC0399af.m19654EcrQTnpuWeUzy(interfaceC0285Nh.with()), AbstractC0399af.m19654EcrQTnpuWeUzy(C0184Bc.class));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final Object[] m21139zyhKq(ArrayList arrayList, F1 f1) {
        N.m18278jtfZsNJMlC(arrayList, "<this>");
        N.m18278jtfZsNJMlC(f1, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) B1.m16978zyhKqkFVOX(f1), arrayList.size());
        N.m18267RSAaYb(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        N.m18281oBRSAaY(array, "toArray(java.lang.reflec….java, size) as Array<E>)");
        return array;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final S1 m21140jtfZsNJMlC(Class cls) throws IllegalAccessException, InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        N.m18281oBRSAaY(declaredFields, "declaredFields");
        int length = declaredFields.length;
        int i = 0;
        Field field = null;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= length) {
                if (!z) {
                    break;
                }
                break;
            }
            Field field2 = declaredFields[i2];
            if (N.m18265EcrQTnpuWeUzy(field2.getName(), "INSTANCE") && N.m18265EcrQTnpuWeUzy(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                if (!z) {
                    z = true;
                    field = field2;
                }
            }
            i2++;
            field = null;
            break;
        }
        if (field == null) {
            return null;
        }
        Object obj = field.get(null);
        Method[] methods = cls.getMethods();
        N.m18281oBRSAaY(methods, "methods");
        int length2 = methods.length;
        Method method = null;
        boolean z2 = false;
        while (true) {
            if (i >= length2) {
                if (!z2) {
                    break;
                }
                break;
            }
            Method method2 = methods[i];
            if (N.m18265EcrQTnpuWeUzy(method2.getName(), "serializer")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                N.m18281oBRSAaY(parameterTypes, "it.parameterTypes");
                if (parameterTypes.length == 0 && N.m18265EcrQTnpuWeUzy(method2.getReturnType(), S1.class)) {
                    if (!z2) {
                        method = method2;
                        z2 = true;
                    }
                }
            }
            i++;
            method = null;
            break;
        }
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(obj, null);
        if (objInvoke instanceof S1) {
            return (S1) objInvoke;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final S1 m21141qkFVOXoBRSAaY(Class cls) {
        InterfaceC0285Nh interfaceC0285Nh = (InterfaceC0285Nh) cls.getAnnotation(InterfaceC0285Nh.class);
        if (interfaceC0285Nh == null || N.m18265EcrQTnpuWeUzy(AbstractC0399af.m19654EcrQTnpuWeUzy(interfaceC0285Nh.with()), AbstractC0399af.m19654EcrQTnpuWeUzy(C0184Bc.class))) {
            return new C0184Bc(B1.m16977ixm(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final S1 m21142oBRSAaY(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        N.m18281oBRSAaY(canonicalName, "canonicalName");
        N.m18267RSAaYb(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new C2151tfZsNJM(canonicalName, (Enum[]) enumConstants);
    }
}
