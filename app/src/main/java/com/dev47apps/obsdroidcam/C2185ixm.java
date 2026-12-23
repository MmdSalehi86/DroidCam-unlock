package com.dev47apps.obsdroidcam;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2185ixm extends C0932mc {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zyhKqkFVOX f22817jtfZsNJMlC = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final boolean f22818qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f22819RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C1844fZsNJM f22820oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy implements InterfaceC1213sn {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Method f22821EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final X509TrustManager f22822zyhKqkFVOX;

        public EcrQTnpuWeUzy(X509TrustManager x509TrustManager, Method method) {
            N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
            N.m18278jtfZsNJMlC(method, "findByIssuerAndSignatureMethod");
            this.f22822zyhKqkFVOX = x509TrustManager;
            this.f22821EcrQTnpuWeUzy = method;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EcrQTnpuWeUzy)) {
                return false;
            }
            EcrQTnpuWeUzy ecrQTnpuWeUzy = (EcrQTnpuWeUzy) obj;
            return N.m18265EcrQTnpuWeUzy(this.f22822zyhKqkFVOX, ecrQTnpuWeUzy.f22822zyhKqkFVOX) && N.m18265EcrQTnpuWeUzy(this.f22821EcrQTnpuWeUzy, ecrQTnpuWeUzy.f22821EcrQTnpuWeUzy);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1213sn
        public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
            N.m18278jtfZsNJMlC(x509Certificate, "cert");
            try {
                Object objInvoke = this.f22821EcrQTnpuWeUzy.invoke(this.f22822zyhKqkFVOX, x509Certificate);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public int hashCode() {
            return (this.f22822zyhKqkFVOX.hashCode() * 31) + this.f22821EcrQTnpuWeUzy.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f22822zyhKqkFVOX + ", findByIssuerAndSignatureMethod=" + this.f22821EcrQTnpuWeUzy + ')';
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m25180EcrQTnpuWeUzy() {
            return C2185ixm.f22818qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C0932mc m25181zyhKqkFVOX() {
            if (m25180EcrQTnpuWeUzy()) {
                return new C2185ixm();
            }
            return null;
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        boolean z = false;
        if (C0932mc.f19537zyhKqkFVOX.m20779puWeUzyhK() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        f22818qkFVOXoBRSAaY = z;
    }

    public C2185ixm() {
        List listM24809zyhKq = AbstractC2104HgwGPDjtfZsNJMl.m24809zyhKq(Yj.zyhKqkFVOX.m19414EcrQTnpuWeUzy(Yj.f18223fZsNJMl, null, 1, null), new C1964vIEcrQTnpuWeUzy(C1595ZsNJMl.f20813jtfZsNJMlC.m22639RSAaYb()), new C1964vIEcrQTnpuWeUzy(uWeUzyhKqk.f21565zyhKqkFVOX.m23639zyhKqkFVOX()), new C1964vIEcrQTnpuWeUzy(QTnpuWeUzyhKq.f20851zyhKqkFVOX.m22709zyhKqkFVOX()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM24809zyhKq) {
            if (((Jj) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f22819RSAaYb = arrayList;
        this.f22820oBRSAaY = C1844fZsNJM.f21678RSAaYb.m23787zyhKqkFVOX();
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public InterfaceC1213sn mo20764RSAaYb(X509TrustManager x509TrustManager) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            N.m18281oBRSAaY(declaredMethod, "method");
            return new EcrQTnpuWeUzy(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo20764RSAaYb(x509TrustManager);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo20765fZsNJMl(String str) {
        N.m18278jtfZsNJMlC(str, "hostname");
        return Build.VERSION.SDK_INT >= 24 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str) : NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Object mo20766lCixm(String str) {
        N.m18278jtfZsNJMlC(str, "closer");
        return this.f22820oBRSAaY.m23786zyhKqkFVOX(str);
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo20768qkFVOXoB(String str, Object obj) {
        N.m18278jtfZsNJMlC(str, "message");
        if (this.f22820oBRSAaY.m23785EcrQTnpuWeUzy(obj)) {
            return;
        }
        C0932mc.m20762DjtfZs(this, str, 5, null, 4, null);
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public AbstractC2099XoBRSAaYbLdHgw mo20769ixm(X509TrustManager x509TrustManager) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        TnpuWeUzyh tnpuWeUzyhM22057zyhKqkFVOX = TnpuWeUzyh.f20453RSAaYb.m22057zyhKqkFVOX(x509TrustManager);
        return tnpuWeUzyhM22057zyhKqkFVOX == null ? super.mo20769ixm(x509TrustManager) : tnpuWeUzyhM22057zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public String mo19744puWeUzyhK(SSLSocket sSLSocket) {
        Object next;
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        Iterator it = this.f22819RSAaYb.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Jj) next).matchesSocket(sSLSocket));
        Jj jj = (Jj) next;
        if (jj == null) {
            return null;
        }
        return jj.getSelectedProtocol(sSLSocket);
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo20771jtfZsNJMlC(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        N.m18278jtfZsNJMlC(socket, "socket");
        N.m18278jtfZsNJMlC(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        Object next;
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        Iterator it = this.f22819RSAaYb.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Jj) next).matchesSocket(sSLSocket));
        Jj jj = (Jj) next;
        if (jj == null) {
            return;
        }
        jj.configureTlsExtensions(sSLSocket, str, list);
    }
}
