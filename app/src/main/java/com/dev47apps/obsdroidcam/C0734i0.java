package com.dev47apps.obsdroidcam;

import com.applovin.sdk.AppLovinMediationProvider;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0734i0 extends C0932mc {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f19160lCixm = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Method f19161RSAaYb;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Class f19162puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Method f19163jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Class f19164qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Method f19165oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i0$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C0932mc m20446zyhKqkFVOX() {
            String property = System.getProperty("java.specification.version", AppLovinMediationProvider.UNKNOWN);
            try {
                N.m18281oBRSAaY(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName(N.m18266DjtfZs("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, null);
                Class<?> cls3 = Class.forName(N.m18266DjtfZs("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, null);
                Class<?> cls4 = Class.forName(N.m18266DjtfZs("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                N.m18281oBRSAaY(method, "putMethod");
                N.m18281oBRSAaY(method2, "getMethod");
                N.m18281oBRSAaY(method3, "removeMethod");
                N.m18281oBRSAaY(cls3, "clientProviderClass");
                N.m18281oBRSAaY(cls4, "serverProviderClass");
                return new C0734i0(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i0$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements InvocationHandler {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f19166EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public String f19167ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f19168zyhKqkFVOX;

        public zyhKqkFVOX(List list) {
            N.m18278jtfZsNJMlC(list, "protocols");
            this.f19168zyhKqkFVOX = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            N.m18278jtfZsNJMlC(obj, "proxy");
            N.m18278jtfZsNJMlC(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (N.m18265EcrQTnpuWeUzy(name, "supports") && N.m18265EcrQTnpuWeUzy(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (N.m18265EcrQTnpuWeUzy(name, "unsupported") && N.m18265EcrQTnpuWeUzy(Void.TYPE, returnType)) {
                this.f19166EcrQTnpuWeUzy = true;
                return null;
            }
            if (N.m18265EcrQTnpuWeUzy(name, "protocols") && objArr.length == 0) {
                return this.f19168zyhKqkFVOX;
            }
            if ((N.m18265EcrQTnpuWeUzy(name, "selectProtocol") || N.m18265EcrQTnpuWeUzy(name, "select")) && N.m18265EcrQTnpuWeUzy(String.class, returnType) && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                    }
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            Object obj3 = list.get(i);
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            String str = (String) obj3;
                            if (this.f19168zyhKqkFVOX.contains(str)) {
                                this.f19167ixm = str;
                                return str;
                            }
                            if (i != size) {
                                i = i2;
                            }
                        }
                    }
                    String str2 = (String) this.f19168zyhKqkFVOX.get(0);
                    this.f19167ixm = str2;
                    return str2;
                }
            }
            if ((!N.m18265EcrQTnpuWeUzy(name, "protocolSelected") && !N.m18265EcrQTnpuWeUzy(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj4 = objArr[0];
            if (obj4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.f19167ixm = (String) obj4;
            return null;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m20447EcrQTnpuWeUzy() {
            return this.f19166EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m20448zyhKqkFVOX() {
            return this.f19167ixm;
        }
    }

    public C0734i0(Method method, Method method2, Method method3, Class cls, Class cls2) {
        N.m18278jtfZsNJMlC(method, "putMethod");
        N.m18278jtfZsNJMlC(method2, "getMethod");
        N.m18278jtfZsNJMlC(method3, "removeMethod");
        N.m18278jtfZsNJMlC(cls, "clientProviderClass");
        N.m18278jtfZsNJMlC(cls2, "serverProviderClass");
        this.f19161RSAaYb = method;
        this.f19165oBRSAaY = method2;
        this.f19163jtfZsNJMlC = method3;
        this.f19164qkFVOXoBRSAaY = cls;
        this.f19162puWeUzyhK = cls2;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo20445EcrQTnpuWeUzy(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        try {
            this.f19163jtfZsNJMlC.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public String mo19744puWeUzyhK(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f19165oBRSAaY.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            zyhKqkFVOX zyhkqkfvox = (zyhKqkFVOX) invocationHandler;
            if (!zyhkqkfvox.m20447EcrQTnpuWeUzy() && zyhkqkfvox.m20448zyhKqkFVOX() == null) {
                C0932mc.m20762DjtfZs(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (zyhkqkfvox.m20447EcrQTnpuWeUzy()) {
                return null;
            }
            return zyhkqkfvox.m20448zyhKqkFVOX();
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        try {
            this.f19161RSAaYb.invoke(null, sSLSocket, Proxy.newProxyInstance(C0932mc.class.getClassLoader(), new Class[]{this.f19164qkFVOXoBRSAaY, this.f19162puWeUzyhK}, new zyhKqkFVOX(C0932mc.f19537zyhKqkFVOX.m20774EcrQTnpuWeUzy(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }
}
