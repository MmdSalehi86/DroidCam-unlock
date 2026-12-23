package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㡓UᒋÈếÉᦾÚỷzὼû㹐y㺻Å㐨ÃẢÄဏï㯖ÝἨhᏫô㿧KㇲÏ㾄Â㫴qᜟÍ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2255UzyhKq implements I {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zyhKqkFVOX f23009EcrQTnpuWeUzy = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1869x8c2bc7ca f23010zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㡓UᒋÈếÉᦾÚỷzὼû㹐y㺻Å㐨ÃẢÄဏï㯖ÝἨhᏫô㿧KㇲÏ㾄Â㫴qᜟÍ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy implements Rj {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ RSAaYbLdHgwGPDjt f23011VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC2087eUzyhKqkFVOX f23012RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ AaYbLdHgwGP f23013EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f23014hKqkFVOX;

        public EcrQTnpuWeUzy(AaYbLdHgwGP aaYbLdHgwGP, RSAaYbLdHgwGPDjt rSAaYbLdHgwGPDjt, InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
            this.f23013EcrQTnpuWeUz = aaYbLdHgwGP;
            this.f23011VOXoBRSAa = rSAaYbLdHgwGPDjt;
            this.f23012RSAaY = interfaceC2087eUzyhKqkFVOX;
        }

        @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
            if (!this.f23014hKqkFVOX && !Jp.m17819DjtfZsNJMl(this, 100, TimeUnit.MILLISECONDS)) {
                this.f23014hKqkFVOX = true;
                this.f23011VOXoBRSAa.abort();
            }
            this.f23013EcrQTnpuWeUz.close();
        }

        @Override // com.dev47apps.obsdroidcam.Rj
        public long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
            N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
            try {
                long j2 = this.f23013EcrQTnpuWeUz.read(obrsaaybldh, j);
                if (j2 != -1) {
                    obrsaaybldh.m24324VOXoBRSAa(this.f23012RSAaY.getBuffer(), obrsaaybldh.size() - j2, j2);
                    this.f23012RSAaY.emitCompleteSegments();
                    return j2;
                }
                if (!this.f23014hKqkFVOX) {
                    this.f23014hKqkFVOX = true;
                    this.f23012RSAaY.close();
                }
                return -1L;
            } catch (IOException e) {
                if (this.f23014hKqkFVOX) {
                    throw e;
                }
                this.f23014hKqkFVOX = true;
                this.f23011VOXoBRSAa.abort();
                throw e;
            }
        }

        @Override // com.dev47apps.obsdroidcam.Rj
        public C1482ym timeout() {
            return this.f23013EcrQTnpuWeUz.timeout();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㡓UᒋÈếÉᦾÚỷzὼû㹐y㺻Å㐨ÃẢÄဏï㯖ÝἨhᏫô㿧KㇲÏ㾄Â㫴qᜟÍ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean m25406RSAaYb(String str) {
            return Mk.m18205EcrQTnpuWeUz("Content-Length", str, true) || Mk.m18205EcrQTnpuWeUz("Content-Encoding", str, true) || Mk.m18205EcrQTnpuWeUz("Content-Type", str, true);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final C2303MlCixm m25407ixm(C2303MlCixm c2303MlCixm, C2303MlCixm c2303MlCixm2) {
            C2303MlCixm.zyhKqkFVOX zyhkqkfvox = new C2303MlCixm.zyhKqkFVOX();
            int size = c2303MlCixm.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                String strM25477RSAaYb = c2303MlCixm.m25477RSAaYb(i2);
                String strM25478qkFVOXoB = c2303MlCixm.m25478qkFVOXoB(i2);
                if ((!Mk.m18205EcrQTnpuWeUz("Warning", strM25477RSAaYb, true) || !Mk.m18203OXoBRSAa(strM25478qkFVOXoB, "1", false, 2, null)) && (m25406RSAaYb(strM25477RSAaYb) || !m25409oBRSAaY(strM25477RSAaYb) || c2303MlCixm2.m25479ixm(strM25477RSAaYb) == null)) {
                    zyhkqkfvox.m25493ixm(strM25477RSAaYb, strM25478qkFVOXoB);
                }
                i2 = i3;
            }
            int size2 = c2303MlCixm2.size();
            while (i < size2) {
                int i4 = i + 1;
                String strM25477RSAaYb2 = c2303MlCixm2.m25477RSAaYb(i);
                if (!m25406RSAaYb(strM25477RSAaYb2) && m25409oBRSAaY(strM25477RSAaYb2)) {
                    zyhkqkfvox.m25493ixm(strM25477RSAaYb2, c2303MlCixm2.m25478qkFVOXoB(i));
                }
                i = i4;
            }
            return zyhkqkfvox.m25492RSAaYb();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final C0187Bf m25408jtfZsNJMlC(C0187Bf c0187Bf) {
            return (c0187Bf == null ? null : c0187Bf.m17025zyhKqkFVOX()) != null ? c0187Bf.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(null).m17046ixm() : c0187Bf;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final boolean m25409oBRSAaY(String str) {
            return (Mk.m18205EcrQTnpuWeUz("Connection", str, true) || Mk.m18205EcrQTnpuWeUz("Keep-Alive", str, true) || Mk.m18205EcrQTnpuWeUz("Proxy-Authenticate", str, true) || Mk.m18205EcrQTnpuWeUz("Proxy-Authorization", str, true) || Mk.m18205EcrQTnpuWeUz("TE", str, true) || Mk.m18205EcrQTnpuWeUz("Trailers", str, true) || Mk.m18205EcrQTnpuWeUz("Transfer-Encoding", str, true) || Mk.m18205EcrQTnpuWeUz("Upgrade", str, true)) ? false : true;
        }

        public zyhKqkFVOX() {
        }
    }

    public C2255UzyhKq(C1869x8c2bc7ca c1869x8c2bc7ca) {
        this.f23010zyhKqkFVOX = c1869x8c2bc7ca;
    }

    @Override // com.dev47apps.obsdroidcam.I
    public C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) throws IllegalAccessException, InvocationTargetException {
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX2;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX3;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        InterfaceC2377fZsNJMl interfaceC2377fZsNJMlCall = zyhkqkfvox.call();
        C1869x8c2bc7ca c1869x8c2bc7ca = this.f23010zyhKqkFVOX;
        C0187Bf c0187BfM23882ixm = c1869x8c2bc7ca == null ? null : c1869x8c2bc7ca.m23882ixm(zyhkqkfvox.request());
        C2344EcrQTnpuWeUzy c2344EcrQTnpuWeUzyM25568EcrQTnpuWeUzy = new C2344EcrQTnpuWeUzy.C0096EcrQTnpuWeUzy(System.currentTimeMillis(), zyhkqkfvox.request(), c0187BfM23882ixm).m25568EcrQTnpuWeUzy();
        C1250tf c1250tfM25566EcrQTnpuWeUzy = c2344EcrQTnpuWeUzyM25568EcrQTnpuWeUzy.m25566EcrQTnpuWeUzy();
        C0187Bf c0187BfM25567zyhKqkFVOX = c2344EcrQTnpuWeUzyM25568EcrQTnpuWeUzy.m25567zyhKqkFVOX();
        C1869x8c2bc7ca c1869x8c2bc7ca2 = this.f23010zyhKqkFVOX;
        if (c1869x8c2bc7ca2 != null) {
            c1869x8c2bc7ca2.m23880RSAaY(c2344EcrQTnpuWeUzyM25568EcrQTnpuWeUzy);
        }
        C0298Pe c0298Pe = interfaceC2377fZsNJMlCall instanceof C0298Pe ? (C0298Pe) interfaceC2377fZsNJMlCall : null;
        AbstractC1855LdHgwGPDjtfZsNJMl abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP = c0298Pe != null ? c0298Pe.m18463RSAaYbLdHgwGP() : null;
        if (abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP == null) {
            abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP = AbstractC1855LdHgwGPDjtfZsNJMl.f21695EcrQTnpuWeUzy;
        }
        if (c0187BfM23882ixm != null && c0187BfM25567zyhKqkFVOX == null && (abstractC0195CfM17025zyhKqkFVOX3 = c0187BfM23882ixm.m17025zyhKqkFVOX()) != null) {
            Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX3);
        }
        if (c1250tfM25566EcrQTnpuWeUzy == null && c0187BfM25567zyhKqkFVOX == null) {
            C0187Bf c0187BfM17046ixm = new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(zyhkqkfvox.request()).m17058zyhKqkFVOX(EnumC0350Wd.HTTP_1_1).m17056qkFVOXoBRSAaY(504).m17052zyhKq("Unsatisfiable Request (only-if-cached)").m17030EcrQTnpuWeUzy(Jp.f17128ixm).m17045ixm(-1L).m17057OXoBRSAaYbL(System.currentTimeMillis()).m17046ixm();
            abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23806VOXoBRSAa(interfaceC2377fZsNJMlCall, c0187BfM17046ixm);
            return c0187BfM17046ixm;
        }
        if (c1250tfM25566EcrQTnpuWeUzy == null) {
            N.m18273ixm(c0187BfM25567zyhKqkFVOX);
            C0187Bf c0187BfM17046ixm2 = c0187BfM25567zyhKqkFVOX.m17021YbLdHgwGPDjtfZsN().m17033RSAaYb(f23009EcrQTnpuWeUzy.m25408jtfZsNJMlC(c0187BfM25567zyhKqkFVOX)).m17046ixm();
            abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23800EcrQTnpuWeUzy(interfaceC2377fZsNJMlCall, c0187BfM17046ixm2);
            return c0187BfM17046ixm2;
        }
        if (c0187BfM25567zyhKqkFVOX != null) {
            abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23817zyhKqkFVOX(interfaceC2377fZsNJMlCall, c0187BfM25567zyhKqkFVOX);
        } else if (this.f23010zyhKqkFVOX != null) {
            abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23814ixm(interfaceC2377fZsNJMlCall);
        }
        try {
            C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfM25566EcrQTnpuWeUzy);
            if (c0187BfMo17650zyhKqkFVOX == null && c0187BfM23882ixm != null && (abstractC0195CfM17025zyhKqkFVOX2 = c0187BfM23882ixm.m17025zyhKqkFVOX()) != null) {
                Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX2);
            }
            if (c0187BfM25567zyhKqkFVOX != null) {
                if (c0187BfMo17650zyhKqkFVOX != null && c0187BfMo17650zyhKqkFVOX.m17015lCixm() == 304) {
                    C0187Bf.zyhKqkFVOX zyhkqkfvoxM17021YbLdHgwGPDjtfZsN = c0187BfM25567zyhKqkFVOX.m17021YbLdHgwGPDjtfZsN();
                    zyhKqkFVOX zyhkqkfvox2 = f23009EcrQTnpuWeUzy;
                    C0187Bf c0187BfM17046ixm3 = zyhkqkfvoxM17021YbLdHgwGPDjtfZsN.m17031DjtfZs(zyhkqkfvox2.m25407ixm(c0187BfM25567zyhKqkFVOX.m17018ZsNJMlCixm(), c0187BfMo17650zyhKqkFVOX.m17018ZsNJMlCixm())).m17045ixm(c0187BfMo17650zyhKqkFVOX.m17010vIEcrQTnpuWeU()).m17057OXoBRSAaYbL(c0187BfMo17650zyhKqkFVOX.m17017LdHgwGPDjtfZ()).m17033RSAaYb(zyhkqkfvox2.m25408jtfZsNJMlC(c0187BfM25567zyhKqkFVOX)).m17043RSAaYbLdHgwGP(zyhkqkfvox2.m25408jtfZsNJMlC(c0187BfMo17650zyhKqkFVOX)).m17046ixm();
                    AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX4 = c0187BfMo17650zyhKqkFVOX.m17025zyhKqkFVOX();
                    N.m18273ixm(abstractC0195CfM17025zyhKqkFVOX4);
                    abstractC0195CfM17025zyhKqkFVOX4.close();
                    C1869x8c2bc7ca c1869x8c2bc7ca3 = this.f23010zyhKqkFVOX;
                    N.m18273ixm(c1869x8c2bc7ca3);
                    c1869x8c2bc7ca3.m23879VOXoBRSAa();
                    this.f23010zyhKqkFVOX.m23881ZsNJMlCixm(c0187BfM25567zyhKqkFVOX, c0187BfM17046ixm3);
                    abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23800EcrQTnpuWeUzy(interfaceC2377fZsNJMlCall, c0187BfM17046ixm3);
                    return c0187BfM17046ixm3;
                }
                AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX5 = c0187BfM25567zyhKqkFVOX.m17025zyhKqkFVOX();
                if (abstractC0195CfM17025zyhKqkFVOX5 != null) {
                    Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX5);
                }
            }
            N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            C0187Bf.zyhKqkFVOX zyhkqkfvoxM17021YbLdHgwGPDjtfZsN2 = c0187BfMo17650zyhKqkFVOX.m17021YbLdHgwGPDjtfZsN();
            zyhKqkFVOX zyhkqkfvox3 = f23009EcrQTnpuWeUzy;
            C0187Bf c0187BfM17046ixm4 = zyhkqkfvoxM17021YbLdHgwGPDjtfZsN2.m17033RSAaYb(zyhkqkfvox3.m25408jtfZsNJMlC(c0187BfM25567zyhKqkFVOX)).m17043RSAaYbLdHgwGP(zyhkqkfvox3.m25408jtfZsNJMlC(c0187BfMo17650zyhKqkFVOX)).m17046ixm();
            if (this.f23010zyhKqkFVOX != null) {
                if (AbstractC2521ixm.m25962EcrQTnpuWeUzy(c0187BfM17046ixm4) && C2344EcrQTnpuWeUzy.f23108ixm.m25574zyhKqkFVOX(c0187BfM17046ixm4, c1250tfM25566EcrQTnpuWeUzy)) {
                    C0187Bf c0187BfM25403zyhKqkFVOX = m25403zyhKqkFVOX(this.f23010zyhKqkFVOX.m23878lCixm(c0187BfM17046ixm4), c0187BfM17046ixm4);
                    if (c0187BfM25567zyhKqkFVOX != null) {
                        abstractC1855LdHgwGPDjtfZsNJMlM18463RSAaYbLdHgwGP.m23814ixm(interfaceC2377fZsNJMlCall);
                    }
                    return c0187BfM25403zyhKqkFVOX;
                }
                if (C1986qkFVOXoB.f22132zyhKqkFVOX.m24391zyhKqkFVOX(c1250tfM25566EcrQTnpuWeUzy.m21458puWeUzyhK())) {
                    try {
                        this.f23010zyhKqkFVOX.m23877fZsNJMl(c1250tfM25566EcrQTnpuWeUzy);
                    } catch (IOException unused) {
                    }
                }
            }
            return c0187BfM17046ixm4;
        } catch (Throwable th) {
            if (c0187BfM23882ixm != null && (abstractC0195CfM17025zyhKqkFVOX = c0187BfM23882ixm.m17025zyhKqkFVOX()) != null) {
                Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C0187Bf m25403zyhKqkFVOX(RSAaYbLdHgwGPDjt rSAaYbLdHgwGPDjt, C0187Bf c0187Bf) {
        if (rSAaYbLdHgwGPDjt == null) {
            return c0187Bf;
        }
        InterfaceC1524zj interfaceC1524zjBody = rSAaYbLdHgwGPDjt.body();
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf.m17025zyhKqkFVOX();
        N.m18273ixm(abstractC0195CfM17025zyhKqkFVOX);
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy(abstractC0195CfM17025zyhKqkFVOX.source(), rSAaYbLdHgwGPDjt, AbstractC0340Va.m19199ixm(interfaceC1524zjBody));
        return c0187Bf.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(new C0330Te(C0187Bf.m17009RSAaY(c0187Bf, "Content-Type", null, 2, null), c0187Bf.m17025zyhKqkFVOX().contentLength(), AbstractC0340Va.m19196RSAaYb(ecrQTnpuWeUzy))).m17046ixm();
    }
}
