package com.dev47apps.obsdroidcam;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1869x8c2bc7ca implements Flushable, Closeable {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f21723zyhKqkFVO = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f21724VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f21725RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f21726EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f21727LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f21728jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C1708ZsNJMl f21729hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String m23887EcrQTnpuWeUzy(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB) {
            N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
            return C0100.f23351RSAaY.m25770RSAaYb(c2102zyhKqkFVOXoB.toString()).m25762ixm().mo20800zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Set m23888RSAaYb(C2303MlCixm c2303MlCixm) {
            int size = c2303MlCixm.size();
            TreeSet treeSet = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if (Mk.m18205EcrQTnpuWeUz("Vary", c2303MlCixm.m25477RSAaYb(i), true)) {
                    String strM25478qkFVOXoB = c2303MlCixm.m25478qkFVOXoB(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(Mk.m18195VOXoBRSAa(C1345vk.f20184zyhKqkFVOX));
                    }
                    Iterator it = Pk.m18506fZsNJMlCix(strM25478qkFVOXoB, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(Pk.m18515XoBRSAaYbLdH((String) it.next()).toString());
                    }
                }
                i = i2;
            }
            return treeSet == null ? AbstractC0670gi.m20364EcrQTnpuWeUzy() : treeSet;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int m23889ixm(AaYbLdHgwGP aaYbLdHgwGP) throws IOException {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
            try {
                long decimalLong = aaYbLdHgwGP.readDecimalLong();
                String utf8LineStrict = aaYbLdHgwGP.readUtf8LineStrict();
                if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.length() <= 0) {
                    return (int) decimalLong;
                }
                throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean m23890zyhKqkFVOX(C0187Bf c0187Bf) {
            N.m18278jtfZsNJMlC(c0187Bf, "<this>");
            return m23888RSAaYb(c0187Bf.m17018ZsNJMlCixm()).contains("*");
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final C2303MlCixm m23891jtfZsNJMlC(C0187Bf c0187Bf) {
            N.m18278jtfZsNJMlC(c0187Bf, "<this>");
            C0187Bf c0187BfM17013xb13f1487 = c0187Bf.m17013xb13f1487();
            N.m18273ixm(c0187BfM17013xb13f1487);
            return m23893oBRSAaY(c0187BfM17013xb13f1487.m17029tfZsNJMlCixm().m21463oBRSAaY(), c0187Bf.m17018ZsNJMlCixm());
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean m23892qkFVOXoBRSAaY(C0187Bf c0187Bf, C2303MlCixm c2303MlCixm, C1250tf c1250tf) {
            N.m18278jtfZsNJMlC(c0187Bf, "cachedResponse");
            N.m18278jtfZsNJMlC(c2303MlCixm, "cachedRequest");
            N.m18278jtfZsNJMlC(c1250tf, "newRequest");
            Set<String> setM23888RSAaYb = m23888RSAaYb(c0187Bf.m17018ZsNJMlCixm());
            if (AbstractC0361Ya.m19411zyhKqkFVOX(setM23888RSAaYb) && setM23888RSAaYb.isEmpty()) {
                return true;
            }
            for (String str : setM23888RSAaYb) {
                if (!N.m18265EcrQTnpuWeUzy(c2303MlCixm.m25480zyhKq(str), c1250tf.m21461jtfZsNJMlC(str))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final C2303MlCixm m23893oBRSAaY(C2303MlCixm c2303MlCixm, C2303MlCixm c2303MlCixm2) {
            Set setM23888RSAaYb = m23888RSAaYb(c2303MlCixm2);
            if (setM23888RSAaYb.isEmpty()) {
                return Jp.f17125EcrQTnpuWeUzy;
            }
            C2303MlCixm.zyhKqkFVOX zyhkqkfvox = new C2303MlCixm.zyhKqkFVOX();
            int size = c2303MlCixm.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strM25477RSAaYb = c2303MlCixm.m25477RSAaYb(i);
                if (setM23888RSAaYb.contains(strM25477RSAaYb)) {
                    zyhkqkfvox.m25495zyhKqkFVOX(strM25477RSAaYb, c2303MlCixm.m25478qkFVOXoB(i));
                }
                i = i2;
            }
            return zyhkqkfvox.m25492RSAaYb();
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public final class RSAaYb implements RSAaYbLdHgwGPDjt {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final InterfaceC1524zj f21730EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f21731RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final InterfaceC1524zj f21732ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1708ZsNJMl.EcrQTnpuWeUzy f21733zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ C1869x8c2bc7ca f21734oBRSAaY;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX extends AbstractC2044x8b7ac713 {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final /* synthetic */ RSAaYb f21735VOXoBRSAa;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ C1869x8c2bc7ca f21736EcrQTnpuWeUz;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public zyhKqkFVOX(C1869x8c2bc7ca c1869x8c2bc7ca, RSAaYb rSAaYb, InterfaceC1524zj interfaceC1524zj) {
                super(interfaceC1524zj);
                this.f21736EcrQTnpuWeUz = c1869x8c2bc7ca;
                this.f21735VOXoBRSAa = rSAaYb;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC2044x8b7ac713, com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C1869x8c2bc7ca c1869x8c2bc7ca = this.f21736EcrQTnpuWeUz;
                RSAaYb rSAaYb = this.f21735VOXoBRSAa;
                synchronized (c1869x8c2bc7ca) {
                    if (rSAaYb.m23895EcrQTnpuWeUzy()) {
                        return;
                    }
                    rSAaYb.m23896ixm(true);
                    c1869x8c2bc7ca.m23883EcrQTnpuWeUz(c1869x8c2bc7ca.m23886oBRSAaY() + 1);
                    super.close();
                    this.f21735VOXoBRSAa.f21733zyhKqkFVOX.m23147EcrQTnpuWeUzy();
                }
            }
        }

        public RSAaYb(C1869x8c2bc7ca c1869x8c2bc7ca, C1708ZsNJMl.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
            N.m18278jtfZsNJMlC(c1869x8c2bc7ca, "this$0");
            N.m18278jtfZsNJMlC(ecrQTnpuWeUzy, "editor");
            this.f21734oBRSAaY = c1869x8c2bc7ca;
            this.f21733zyhKqkFVOX = ecrQTnpuWeUzy;
            InterfaceC1524zj interfaceC1524zjM23151jtfZsNJMlC = ecrQTnpuWeUzy.m23151jtfZsNJMlC(1);
            this.f21730EcrQTnpuWeUzy = interfaceC1524zjM23151jtfZsNJMlC;
            this.f21732ixm = new zyhKqkFVOX(c1869x8c2bc7ca, this, interfaceC1524zjM23151jtfZsNJMlC);
        }

        @Override // com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjt
        public void abort() {
            C1869x8c2bc7ca c1869x8c2bc7ca = this.f21734oBRSAaY;
            synchronized (c1869x8c2bc7ca) {
                if (m23895EcrQTnpuWeUzy()) {
                    return;
                }
                m23896ixm(true);
                c1869x8c2bc7ca.m23885YbLdHgwGPDjtfZsN(c1869x8c2bc7ca.m23876RSAaYb() + 1);
                Jp.m17824qkFVOXoB(this.f21730EcrQTnpuWeUzy);
                try {
                    this.f21733zyhKqkFVOX.m23150zyhKqkFVOX();
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjt
        public InterfaceC1524zj body() {
            return this.f21732ixm;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m23895EcrQTnpuWeUzy() {
            return this.f21731RSAaYb;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m23896ixm(boolean z) {
            this.f21731RSAaYb = z;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC0195Cf {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final String f21750VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final AaYbLdHgwGP f21751RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final String f21752EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final C1708ZsNJMl.RSAaYb f21753hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static final class C0075zyhKqkFVOX extends AbstractC1908TnpuWeUzyhKq {

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ zyhKqkFVOX f21754EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ Rj f21755hKqkFVOX;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0075zyhKqkFVOX(Rj rj, zyhKqkFVOX zyhkqkfvox) {
                super(rj);
                this.f21755hKqkFVOX = rj;
                this.f21754EcrQTnpuWeUz = zyhkqkfvox;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC1908TnpuWeUzyhKq, com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
            public void close() throws IOException {
                this.f21754EcrQTnpuWeUz.m23903ixm().close();
                super.close();
            }
        }

        public zyhKqkFVOX(C1708ZsNJMl.RSAaYb rSAaYb, String str, String str2) {
            N.m18278jtfZsNJMlC(rSAaYb, "snapshot");
            this.f21753hKqkFVOX = rSAaYb;
            this.f21752EcrQTnpuWeUz = str;
            this.f21750VOXoBRSAa = str2;
            this.f21751RSAaY = AbstractC0340Va.m19196RSAaYb(new C0075zyhKqkFVOX(rSAaYb.m23153ixm(1), this));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
        public long contentLength() {
            String str = this.f21750VOXoBRSAa;
            if (str == null) {
                return -1L;
            }
            return Jp.m17836ixm(str, -1L);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
        public X7 contentType() {
            String str = this.f21752EcrQTnpuWeUz;
            if (str == null) {
                return null;
            }
            return X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy(str);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
        public AaYbLdHgwGP source() {
            return this.f21751RSAaY;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final C1708ZsNJMl.RSAaYb m23903ixm() {
            return this.f21753hKqkFVOX;
        }
    }

    public C1869x8c2bc7ca(File file, long j, RSAaYbLd rSAaYbLd) {
        N.m18278jtfZsNJMlC(file, "directory");
        N.m18278jtfZsNJMlC(rSAaYbLd, "fileSystem");
        this.f21729hKqkFVOX = new C1708ZsNJMl(rSAaYbLd, file, 201105, 2, j, Ml.f17324lCixm);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f21729hKqkFVOX.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f21729hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m23876RSAaYb() {
        return this.f21724VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m23877fZsNJMl(C1250tf c1250tf) {
        N.m18278jtfZsNJMlC(c1250tf, "request");
        this.f21729hKqkFVOX.m23140xm(f21723zyhKqkFVO.m23887EcrQTnpuWeUzy(c1250tf.m21453DjtfZs()));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final RSAaYbLdHgwGPDjt m23878lCixm(C0187Bf c0187Bf) throws IllegalAccessException, InvocationTargetException {
        C1708ZsNJMl.EcrQTnpuWeUzy ecrQTnpuWeUzyM23121YbLdHgw;
        N.m18278jtfZsNJMlC(c0187Bf, "response");
        String strM21458puWeUzyhK = c0187Bf.m17029tfZsNJMlCixm().m21458puWeUzyhK();
        if (C1986qkFVOXoB.f22132zyhKqkFVOX.m24391zyhKqkFVOX(c0187Bf.m17029tfZsNJMlCixm().m21458puWeUzyhK())) {
            try {
                m23877fZsNJMl(c0187Bf.m17029tfZsNJMlCixm());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!N.m18265EcrQTnpuWeUzy(strM21458puWeUzyhK, "GET")) {
            return null;
        }
        EcrQTnpuWeUzy ecrQTnpuWeUzy = f21723zyhKqkFVO;
        if (ecrQTnpuWeUzy.m23890zyhKqkFVOX(c0187Bf)) {
            return null;
        }
        ixm ixmVar = new ixm(c0187Bf);
        try {
            ecrQTnpuWeUzyM23121YbLdHgw = C1708ZsNJMl.m23121YbLdHgw(this.f21729hKqkFVOX, ecrQTnpuWeUzy.m23887EcrQTnpuWeUzy(c0187Bf.m17029tfZsNJMlCixm().m21453DjtfZs()), 0L, 2, null);
            if (ecrQTnpuWeUzyM23121YbLdHgw == null) {
                return null;
            }
            try {
                ixmVar.m23901jtfZsNJMlC(ecrQTnpuWeUzyM23121YbLdHgw);
                return new RSAaYb(this, ecrQTnpuWeUzyM23121YbLdHgw);
            } catch (IOException unused2) {
                m23884zyhKqkFVOX(ecrQTnpuWeUzyM23121YbLdHgw);
                return null;
            }
        } catch (IOException unused3) {
            ecrQTnpuWeUzyM23121YbLdHgw = null;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final synchronized void m23879VOXoBRSAa() {
        this.f21727LdHgwGPDjtfZsNJM++;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final synchronized void m23880RSAaY(C2344EcrQTnpuWeUzy c2344EcrQTnpuWeUzy) {
        try {
            N.m18278jtfZsNJMlC(c2344EcrQTnpuWeUzy, "cacheStrategy");
            this.f21728jtfZsNJMlC++;
            if (c2344EcrQTnpuWeUzy.m25566EcrQTnpuWeUzy() != null) {
                this.f21725RSAaY++;
            } else if (c2344EcrQTnpuWeUzy.m25567zyhKqkFVOX() != null) {
                this.f21727LdHgwGPDjtfZsNJM++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m23881ZsNJMlCixm(C0187Bf c0187Bf, C0187Bf c0187Bf2) throws IllegalAccessException, InvocationTargetException {
        C1708ZsNJMl.EcrQTnpuWeUzy ecrQTnpuWeUzyM23154zyhKqkFVOX;
        N.m18278jtfZsNJMlC(c0187Bf, "cached");
        N.m18278jtfZsNJMlC(c0187Bf2, "network");
        ixm ixmVar = new ixm(c0187Bf2);
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf.m17025zyhKqkFVOX();
        if (abstractC0195CfM17025zyhKqkFVOX == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        try {
            ecrQTnpuWeUzyM23154zyhKqkFVOX = ((zyhKqkFVOX) abstractC0195CfM17025zyhKqkFVOX).m23903ixm().m23154zyhKqkFVOX();
            if (ecrQTnpuWeUzyM23154zyhKqkFVOX == null) {
                return;
            }
            try {
                ixmVar.m23901jtfZsNJMlC(ecrQTnpuWeUzyM23154zyhKqkFVOX);
                ecrQTnpuWeUzyM23154zyhKqkFVOX.m23147EcrQTnpuWeUzy();
            } catch (IOException unused) {
                m23884zyhKqkFVOX(ecrQTnpuWeUzyM23154zyhKqkFVOX);
            }
        } catch (IOException unused2) {
            ecrQTnpuWeUzyM23154zyhKqkFVOX = null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C0187Bf m23882ixm(C1250tf c1250tf) {
        N.m18278jtfZsNJMlC(c1250tf, "request");
        try {
            C1708ZsNJMl.RSAaYb rSAaYbM23130OXoBRS = this.f21729hKqkFVOX.m23130OXoBRS(f21723zyhKqkFVO.m23887EcrQTnpuWeUzy(c1250tf.m21453DjtfZs()));
            if (rSAaYbM23130OXoBRS == null) {
                return null;
            }
            try {
                ixm ixmVar = new ixm(rSAaYbM23130OXoBRS.m23153ixm(0));
                C0187Bf c0187BfM23898RSAaYb = ixmVar.m23898RSAaYb(rSAaYbM23130OXoBRS);
                if (ixmVar.m23897EcrQTnpuWeUzy(c1250tf, c0187BfM23898RSAaYb)) {
                    return c0187BfM23898RSAaYb;
                }
                AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187BfM23898RSAaYb.m17025zyhKqkFVOX();
                if (abstractC0195CfM17025zyhKqkFVOX != null) {
                    Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX);
                }
                return null;
            } catch (IOException unused) {
                Jp.m17824qkFVOXoB(rSAaYbM23130OXoBRS);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m23883EcrQTnpuWeUz(int i) {
        this.f21726EcrQTnpuWeUz = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m23884zyhKqkFVOX(C1708ZsNJMl.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        if (ecrQTnpuWeUzy == null) {
            return;
        }
        try {
            ecrQTnpuWeUzy.m23150zyhKqkFVOX();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m23885YbLdHgwGPDjtfZsN(int i) {
        this.f21724VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m23886oBRSAaY() {
        return this.f21726EcrQTnpuWeUz;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1869x8c2bc7ca(File file, long j) {
        this(file, j, RSAaYbLd.f21186EcrQTnpuWeUzy);
        N.m18278jtfZsNJMlC(file, "directory");
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static final String f21737DjtfZs;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final String f21738qkFVOXoB;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static final zyhKqkFVOX f21739YbLdHgwGPDjtfZsN = new zyhKqkFVOX(null);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final C2303MlCixm f21740EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final EnumC0350Wd f21741RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final long f21742fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final long f21743lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f21744ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final C2060gwGPDjtfZsNJM f21745puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C2102zyhKqkFVOXoB f21746zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String f21747jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final C2303MlCixm f21748qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f21749oBRSAaY;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX {
            public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
                this();
            }

            public zyhKqkFVOX() {
            }
        }

        static {
            C0932mc.zyhKqkFVOX zyhkqkfvox = C0932mc.f19537zyhKqkFVOX;
            f21737DjtfZs = N.m18266DjtfZs(zyhkqkfvox.m20782qkFVOXoBRSAaY().m20772qkFVOXoBRSAaY(), "-Sent-Millis");
            f21738qkFVOXoB = N.m18266DjtfZs(zyhkqkfvox.m20782qkFVOXoBRSAaY().m20772qkFVOXoBRSAaY(), "-Received-Millis");
        }

        public ixm(Rj rj) throws IllegalAccessException, IOException, InvocationTargetException {
            N.m18278jtfZsNJMlC(rj, "rawSource");
            Rj rj2 = rj;
            try {
                AaYbLdHgwGP aaYbLdHgwGPM19196RSAaYb = AbstractC0340Va.m19196RSAaYb(rj);
                String utf8LineStrict = aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict();
                C2102zyhKqkFVOXoB c2102zyhKqkFVOXoBM24756jtfZsNJMlC = C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24756jtfZsNJMlC(utf8LineStrict);
                if (c2102zyhKqkFVOXoBM24756jtfZsNJMlC == null) {
                    IOException iOException = new IOException(N.m18266DjtfZs("Cache corruption for ", utf8LineStrict));
                    C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().m20770YbLdHgwGPDjtfZsN("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f21746zyhKqkFVOX = c2102zyhKqkFVOXoBM24756jtfZsNJMlC;
                this.f21744ixm = aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict();
                C2303MlCixm.zyhKqkFVOX zyhkqkfvox = new C2303MlCixm.zyhKqkFVOX();
                int iM23889ixm = C1869x8c2bc7ca.f21723zyhKqkFVO.m23889ixm(aaYbLdHgwGPM19196RSAaYb);
                int i = 0;
                int i2 = 0;
                while (i2 < iM23889ixm) {
                    i2++;
                    zyhkqkfvox.m25491EcrQTnpuWeUzy(aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict());
                }
                this.f21740EcrQTnpuWeUzy = zyhkqkfvox.m25492RSAaYb();
                C1030ok c1030okM21089zyhKqkFVOX = C1030ok.f19754RSAaYb.m21089zyhKqkFVOX(aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict());
                this.f21741RSAaYb = c1030okM21089zyhKqkFVOX.f19757zyhKqkFVOX;
                this.f21749oBRSAaY = c1030okM21089zyhKqkFVOX.f19755EcrQTnpuWeUzy;
                this.f21747jtfZsNJMlC = c1030okM21089zyhKqkFVOX.f19756ixm;
                C2303MlCixm.zyhKqkFVOX zyhkqkfvox2 = new C2303MlCixm.zyhKqkFVOX();
                int iM23889ixm2 = C1869x8c2bc7ca.f21723zyhKqkFVO.m23889ixm(aaYbLdHgwGPM19196RSAaYb);
                while (i < iM23889ixm2) {
                    i++;
                    zyhkqkfvox2.m25491EcrQTnpuWeUzy(aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict());
                }
                String str = f21737DjtfZs;
                String strM25498oBRSAaY = zyhkqkfvox2.m25498oBRSAaY(str);
                String str2 = f21738qkFVOXoB;
                String strM25498oBRSAaY2 = zyhkqkfvox2.m25498oBRSAaY(str2);
                zyhkqkfvox2.m25497qkFVOXoBRSAaY(str);
                zyhkqkfvox2.m25497qkFVOXoBRSAaY(str2);
                long j = 0;
                this.f21743lCixm = strM25498oBRSAaY == null ? 0L : Long.parseLong(strM25498oBRSAaY);
                if (strM25498oBRSAaY2 != null) {
                    j = Long.parseLong(strM25498oBRSAaY2);
                }
                this.f21742fZsNJMl = j;
                this.f21748qkFVOXoBRSAaY = zyhkqkfvox2.m25492RSAaYb();
                if (m23900zyhKqkFVOX()) {
                    String utf8LineStrict2 = aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict();
                    if (utf8LineStrict2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + utf8LineStrict2 + '\"');
                    }
                    this.f21745puWeUzyhK = C2060gwGPDjtfZsNJM.f22429oBRSAaY.m24664zyhKqkFVOX(!aaYbLdHgwGPM19196RSAaYb.exhausted() ? Em.f16796EcrQTnpuWeUz.m17382zyhKqkFVOX(aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict()) : Em.SSL_3_0, oBR.f22198EcrQTnpuWeUzy.m24466EcrQTnpuWeUzy(aaYbLdHgwGPM19196RSAaYb.readUtf8LineStrict()), m23899ixm(aaYbLdHgwGPM19196RSAaYb), m23899ixm(aaYbLdHgwGPM19196RSAaYb));
                } else {
                    this.f21745puWeUzyhK = null;
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(rj2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(rj2, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m23897EcrQTnpuWeUzy(C1250tf c1250tf, C0187Bf c0187Bf) {
            N.m18278jtfZsNJMlC(c1250tf, "request");
            N.m18278jtfZsNJMlC(c0187Bf, "response");
            return N.m18265EcrQTnpuWeUzy(this.f21746zyhKqkFVOX, c1250tf.m21453DjtfZs()) && N.m18265EcrQTnpuWeUzy(this.f21744ixm, c1250tf.m21458puWeUzyhK()) && C1869x8c2bc7ca.f21723zyhKqkFVO.m23892qkFVOXoBRSAaY(c0187Bf, this.f21740EcrQTnpuWeUzy, c1250tf);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final C0187Bf m23898RSAaYb(C1708ZsNJMl.RSAaYb rSAaYb) {
            N.m18278jtfZsNJMlC(rSAaYb, "snapshot");
            String strM25479ixm = this.f21748qkFVOXoBRSAaY.m25479ixm("Content-Type");
            String strM25479ixm2 = this.f21748qkFVOXoBRSAaY.m25479ixm("Content-Length");
            return new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(new C1250tf.zyhKqkFVOX().m21474ixm(this.f21746zyhKqkFVOX).m21467fZsNJMl(this.f21744ixm, null).m21469lCixm(this.f21740EcrQTnpuWeUzy).m21464EcrQTnpuWeUzy()).m17058zyhKqkFVOX(this.f21741RSAaYb).m17056qkFVOXoBRSAaY(this.f21749oBRSAaY).m17052zyhKq(this.f21747jtfZsNJMlC).m17031DjtfZs(this.f21748qkFVOXoBRSAaY).m17030EcrQTnpuWeUzy(new zyhKqkFVOX(rSAaYb, strM25479ixm, strM25479ixm2)).m17034fZsNJMl(this.f21745puWeUzyhK).m17045ixm(this.f21743lCixm).m17057OXoBRSAaYbL(this.f21742fZsNJMl).m17046ixm();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List m23899ixm(AaYbLdHgwGP aaYbLdHgwGP) throws IOException {
            int iM23889ixm = C1869x8c2bc7ca.f21723zyhKqkFVO.m23889ixm(aaYbLdHgwGP);
            if (iM23889ixm == -1) {
                return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM23889ixm);
                int i = 0;
                while (i < iM23889ixm) {
                    i++;
                    String utf8LineStrict = aaYbLdHgwGP.readUtf8LineStrict();
                    oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
                    C0100 c0100M25772zyhKqkFVOX = C0100.f23351RSAaY.m25772zyhKqkFVOX(utf8LineStrict);
                    N.m18273ixm(c0100M25772zyhKqkFVOX);
                    obrsaaybldh.mo18306eUzyhK(c0100M25772zyhKqkFVOX);
                    arrayList.add(certificateFactory.generateCertificate(obrsaaybldh.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean m23900zyhKqkFVOX() {
            return N.m18265EcrQTnpuWeUzy(this.f21746zyhKqkFVOX.m24744zyhKqkFVOX(), "https");
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m23901jtfZsNJMlC(C1708ZsNJMl.EcrQTnpuWeUzy ecrQTnpuWeUzy) throws IllegalAccessException, IOException, InvocationTargetException {
            N.m18278jtfZsNJMlC(ecrQTnpuWeUzy, "editor");
            InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOXM19199ixm = AbstractC0340Va.m19199ixm(ecrQTnpuWeUzy.m23151jtfZsNJMlC(0));
            try {
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(this.f21746zyhKqkFVOX.toString()).writeByte(10);
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(this.f21744ixm).writeByte(10);
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeDecimalLong(this.f21740EcrQTnpuWeUzy.size()).writeByte(10);
                int size = this.f21740EcrQTnpuWeUzy.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(this.f21740EcrQTnpuWeUzy.m25477RSAaYb(i)).writeUtf8(": ").writeUtf8(this.f21740EcrQTnpuWeUzy.m25478qkFVOXoB(i)).writeByte(10);
                    i = i2;
                }
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(new C1030ok(this.f21741RSAaYb, this.f21749oBRSAaY, this.f21747jtfZsNJMlC).toString()).writeByte(10);
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeDecimalLong(this.f21748qkFVOXoBRSAaY.size() + 2).writeByte(10);
                int size2 = this.f21748qkFVOXoBRSAaY.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(this.f21748qkFVOXoBRSAaY.m25477RSAaYb(i3)).writeUtf8(": ").writeUtf8(this.f21748qkFVOXoBRSAaY.m25478qkFVOXoB(i3)).writeByte(10);
                }
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(f21737DjtfZs).writeUtf8(": ").writeDecimalLong(this.f21743lCixm).writeByte(10);
                interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(f21738qkFVOXoB).writeUtf8(": ").writeDecimalLong(this.f21742fZsNJMl).writeByte(10);
                if (m23900zyhKqkFVOX()) {
                    interfaceC2087eUzyhKqkFVOXM19199ixm.writeByte(10);
                    C2060gwGPDjtfZsNJM c2060gwGPDjtfZsNJM = this.f21745puWeUzyhK;
                    N.m18273ixm(c2060gwGPDjtfZsNJM);
                    interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(c2060gwGPDjtfZsNJM.m24660zyhKqkFVOX().m24464ixm()).writeByte(10);
                    m23902oBRSAaY(interfaceC2087eUzyhKqkFVOXM19199ixm, this.f21745puWeUzyhK.m24658RSAaYb());
                    m23902oBRSAaY(interfaceC2087eUzyhKqkFVOXM19199ixm, this.f21745puWeUzyhK.m24659ixm());
                    interfaceC2087eUzyhKqkFVOXM19199ixm.writeUtf8(this.f21745puWeUzyhK.m24661oBRSAaY().m17381oBRSAaY()).writeByte(10);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(interfaceC2087eUzyhKqkFVOXM19199ixm, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(interfaceC2087eUzyhKqkFVOXM19199ixm, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m23902oBRSAaY(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX, List list) throws IOException {
            try {
                interfaceC2087eUzyhKqkFVOX.writeDecimalLong(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    C0100.zyhKqkFVOX zyhkqkfvox = C0100.f23351RSAaY;
                    N.m18281oBRSAaY(encoded, "bytes");
                    interfaceC2087eUzyhKqkFVOX.writeUtf8(C0100.zyhKqkFVOX.m25768jtfZsNJMlC(zyhkqkfvox, encoded, 0, 0, 3, null).mo20788RSAaYb()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public ixm(C0187Bf c0187Bf) {
            N.m18278jtfZsNJMlC(c0187Bf, "response");
            this.f21746zyhKqkFVOX = c0187Bf.m17029tfZsNJMlCixm().m21453DjtfZs();
            this.f21740EcrQTnpuWeUzy = C1869x8c2bc7ca.f21723zyhKqkFVO.m23891jtfZsNJMlC(c0187Bf);
            this.f21744ixm = c0187Bf.m17029tfZsNJMlCixm().m21458puWeUzyhK();
            this.f21741RSAaYb = c0187Bf.m17019x6428a58a();
            this.f21749oBRSAaY = c0187Bf.m17015lCixm();
            this.f21747jtfZsNJMlC = c0187Bf.m17014OXoBRS();
            this.f21748qkFVOXoBRSAaY = c0187Bf.m17018ZsNJMlCixm();
            this.f21745puWeUzyhK = c0187Bf.m17026YbLdHgwGPDjtfZsN();
            this.f21743lCixm = c0187Bf.m17010vIEcrQTnpuWeU();
            this.f21742fZsNJMl = c0187Bf.m17017LdHgwGPDjtfZ();
        }
    }
}
