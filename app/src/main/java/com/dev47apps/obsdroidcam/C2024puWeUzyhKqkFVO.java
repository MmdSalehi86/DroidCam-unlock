package com.dev47apps.obsdroidcam;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2024puWeUzyhKqkFVO extends C0932mc {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f22321jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zyhKqkFVOX f22322oBRSAaY = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f22323RSAaYb;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m24474EcrQTnpuWeUzy() {
            return C2024puWeUzyhKqkFVO.f22321jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C0932mc m24475zyhKqkFVOX() {
            if (m24474EcrQTnpuWeUzy()) {
                return new C2024puWeUzyhKqkFVO();
            }
            return null;
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        f22321jtfZsNJMlC = C0932mc.f19537zyhKqkFVOX.m20779puWeUzyhK() && Build.VERSION.SDK_INT >= 29;
    }

    public C2024puWeUzyhKqkFVO() {
        List listM24809zyhKq = AbstractC2104HgwGPDjtfZsNJMl.m24809zyhKq(C1832Cixm.f21649zyhKqkFVOX.m23772zyhKqkFVOX(), new C1964vIEcrQTnpuWeUzy(C1595ZsNJMl.f20813jtfZsNJMlC.m22639RSAaYb()), new C1964vIEcrQTnpuWeUzy(uWeUzyhKqk.f21565zyhKqkFVOX.m23639zyhKqkFVOX()), new C1964vIEcrQTnpuWeUzy(QTnpuWeUzyhKq.f20851zyhKqkFVOX.m22709zyhKqkFVOX()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM24809zyhKq) {
            if (((Jj) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f22323RSAaYb = arrayList;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo20765fZsNJMl(String str) {
        N.m18278jtfZsNJMlC(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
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
        Iterator it = this.f22323RSAaYb.iterator();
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
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        Object next;
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        Iterator it = this.f22323RSAaYb.iterator();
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
