package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.internal.Buffer;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᰁÚᢢz㾖ûẑy㜅ÅယÃ㶂ÄッïᄱÝ㱒hᵏôᡁKᵋÏᢴÂ㲚qሕÍኧk㫢F㧲V㔔ç㬝O㰋ÕⱙØ㫇XᕃÞℌö㸰Ò, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1792zyhKqkFVOX extends AbstractC1706AaYbLdH {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f21541EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public C1863RSAaYbL f21542zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Logger f21540ixm = Logger.getLogger(AbstractC1792zyhKqkFVOX.class.getName());

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean f21539RSAaYb = Uo.m19117Cixm();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᰁÚᢢz㾖ûẑy㜅ÅယÃ㶂ÄッïᄱÝ㱒hᵏôᡁKᵋÏᢴÂ㲚qሕÍኧk㫢F㧲V㔔ç㬝O㰋ÕⱙØ㫇XᕃÞℌö㸰Ò$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static abstract class EcrQTnpuWeUzy extends AbstractC1792zyhKqkFVOX {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f21543puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f21544jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f21545qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final byte[] f21546oBRSAaY;

        public EcrQTnpuWeUzy(int i) {
            super();
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.f21546oBRSAaY = bArr;
            this.f21544jtfZsNJMlC = bArr.length;
        }

        /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
        public final void m23560lCixm(byte b) {
            byte[] bArr = this.f21546oBRSAaY;
            int i = this.f21545qkFVOXoBRSAaY;
            this.f21545qkFVOXoBRSAaY = i + 1;
            bArr[i] = b;
            this.f21543puWeUzyhK++;
        }

        /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
        public final void m23561kFVOXoB(int i) {
            if (i >= 0) {
                m23565npuWeUzy(i);
            } else {
                m23563XoBRSAaYbLdH(i);
            }
        }

        /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
        public final void m23562TnpuWeUzyhK(int i, int i2) {
            m23565npuWeUzy(Yr.m19441ixm(i, i2));
        }

        /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
        public final void m23563XoBRSAaYbLdH(long j) {
            if (!AbstractC1792zyhKqkFVOX.f21539RSAaYb) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f21546oBRSAaY;
                    int i = this.f21545qkFVOXoBRSAaY;
                    this.f21545qkFVOXoBRSAaY = i + 1;
                    bArr[i] = (byte) ((((int) j) & 127) | 128);
                    this.f21543puWeUzyhK++;
                    j >>>= 7;
                }
                byte[] bArr2 = this.f21546oBRSAaY;
                int i2 = this.f21545qkFVOXoBRSAaY;
                this.f21545qkFVOXoBRSAaY = i2 + 1;
                bArr2[i2] = (byte) j;
                this.f21543puWeUzyhK++;
                return;
            }
            long j2 = this.f21545qkFVOXoBRSAaY;
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.f21546oBRSAaY;
                int i3 = this.f21545qkFVOXoBRSAaY;
                this.f21545qkFVOXoBRSAaY = i3 + 1;
                Uo.m19095xb13f1487(bArr3, i3, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.f21546oBRSAaY;
            int i4 = this.f21545qkFVOXoBRSAaY;
            this.f21545qkFVOXoBRSAaY = i4 + 1;
            Uo.m19095xb13f1487(bArr4, i4, (byte) j);
            this.f21543puWeUzyhK += (int) (((long) this.f21545qkFVOXoBRSAaY) - j2);
        }

        /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
        public final void m23564EcrQTnpuWeUzy(long j) {
            byte[] bArr = this.f21546oBRSAaY;
            int i = this.f21545qkFVOXoBRSAaY;
            int i2 = i + 1;
            this.f21545qkFVOXoBRSAaY = i2;
            bArr[i] = (byte) (j & 255);
            int i3 = i + 2;
            this.f21545qkFVOXoBRSAaY = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i + 3;
            this.f21545qkFVOXoBRSAaY = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i + 4;
            this.f21545qkFVOXoBRSAaY = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i + 5;
            this.f21545qkFVOXoBRSAaY = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f21545qkFVOXoBRSAaY = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f21545qkFVOXoBRSAaY = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f21545qkFVOXoBRSAaY = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            this.f21543puWeUzyhK += 8;
        }

        /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
        public final void m23565npuWeUzy(int i) {
            if (!AbstractC1792zyhKqkFVOX.f21539RSAaYb) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.f21546oBRSAaY;
                    int i2 = this.f21545qkFVOXoBRSAaY;
                    this.f21545qkFVOXoBRSAaY = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | 128);
                    this.f21543puWeUzyhK++;
                    i >>>= 7;
                }
                byte[] bArr2 = this.f21546oBRSAaY;
                int i3 = this.f21545qkFVOXoBRSAaY;
                this.f21545qkFVOXoBRSAaY = i3 + 1;
                bArr2[i3] = (byte) i;
                this.f21543puWeUzyhK++;
                return;
            }
            long j = this.f21545qkFVOXoBRSAaY;
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.f21546oBRSAaY;
                int i4 = this.f21545qkFVOXoBRSAaY;
                this.f21545qkFVOXoBRSAaY = i4 + 1;
                Uo.m19095xb13f1487(bArr3, i4, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            byte[] bArr4 = this.f21546oBRSAaY;
            int i5 = this.f21545qkFVOXoBRSAaY;
            this.f21545qkFVOXoBRSAaY = i5 + 1;
            Uo.m19095xb13f1487(bArr4, i5, (byte) i);
            this.f21543puWeUzyhK += (int) (((long) this.f21545qkFVOXoBRSAaY) - j);
        }

        /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
        public final void m23566fZsNJMl(int i) {
            byte[] bArr = this.f21546oBRSAaY;
            int i2 = this.f21545qkFVOXoBRSAaY;
            int i3 = i2 + 1;
            this.f21545qkFVOXoBRSAaY = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f21545qkFVOXoBRSAaY = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f21545qkFVOXoBRSAaY = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f21545qkFVOXoBRSAaY = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
            this.f21543puWeUzyhK += 4;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
        public final int mo23518vIEcrQTnpuWeU() {
            throw new UnsupportedOperationException(bSkeQy.HOVbnEvuKBRyPs);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᰁÚᢢz㾖ûẑy㜅ÅယÃ㶂ÄッïᄱÝ㱒hᵏôᡁKᵋÏᢴÂ㲚qሕÍኧk㫢F㧲V㔔ç㬝O㰋ÕⱙØ㫇XᕃÞℌö㸰Ò$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb extends IOException {
        public RSAaYb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public RSAaYb(String str, Throwable th) {
            super(NucPvexsjct.BAx + str, th);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᰁÚᢢz㾖ûẑy㜅ÅယÃ㶂ÄッïᄱÝ㱒hᵏôᡁKᵋÏᢴÂ㲚qሕÍኧk㫢F㧲V㔔ç㬝O㰋ÕⱙØ㫇XᕃÞℌö㸰Ò$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static final class oBRSAaY extends EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final OutputStream f21551lCixm;

        public oBRSAaY(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f21551lCixm = outputStream;
        }

        /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
        public void m23573GPDjtfZsNJMl(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f21544jtfZsNJMlC;
            int i4 = this.f21545qkFVOXoBRSAaY;
            if (i3 - i4 >= i2) {
                System.arraycopy(bArr, i, this.f21546oBRSAaY, i4, i2);
                this.f21545qkFVOXoBRSAaY += i2;
                this.f21543puWeUzyhK += i2;
                return;
            }
            int i5 = i3 - i4;
            System.arraycopy(bArr, i, this.f21546oBRSAaY, i4, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.f21545qkFVOXoBRSAaY = this.f21544jtfZsNJMlC;
            this.f21543puWeUzyhK += i5;
            m23577qkFVOXoBRSAaY();
            if (i7 <= this.f21544jtfZsNJMlC) {
                System.arraycopy(bArr, i6, this.f21546oBRSAaY, 0, i7);
                this.f21545qkFVOXoBRSAaY = i7;
            } else {
                this.f21551lCixm.write(bArr, i6, i7);
            }
            this.f21543puWeUzyhK += i7;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX, com.dev47apps.obsdroidcam.AbstractC1706AaYbLdH
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo23093EcrQTnpuWeUzy(byte[] bArr, int i, int i2) throws IOException {
            m23573GPDjtfZsNJMl(bArr, i, i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
        public void mo23521yhKqkFVOXoB(int i, InterfaceC0830k8 interfaceC0830k8) throws IOException {
            mo23559x9b5a29ab(1, 3);
            mo23538zyhKq(2, i);
            m23575NJMlC(3, interfaceC0830k8);
            mo23559x9b5a29ab(1, 4);
        }

        /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
        public void m23574sNJMl(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws IOException {
            mo23532JMlC(ecrQTnpuWeUzyhK.size());
            ecrQTnpuWeUzyhK.mo21566XoBRSAaYbLdHgw(this);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
        public void mo23522hKqkFVOXoB(int i, long j) throws IOException {
            m23576RSAaYbLdHgwGPDjt(18);
            m23562TnpuWeUzyhK(i, 1);
            m23564EcrQTnpuWeUzy(j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
        public void mo23523fZsNJMlCixm(int i) throws IOException {
            if (i >= 0) {
                mo23532JMlC(i);
            } else {
                mo23534tfZsNJ(i);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
        public void mo23524EcrQTnpuW(int i) throws IOException {
            m23576RSAaYbLdHgwGPDjt(4);
            m23566fZsNJMl(i);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
        public void mo23526(byte b) throws IOException {
            if (this.f21545qkFVOXoBRSAaY == this.f21544jtfZsNJMlC) {
                m23577qkFVOXoBRSAaY();
            }
            m23560lCixm(b);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
        public void mo23532JMlC(int i) throws IOException {
            m23576RSAaYbLdHgwGPDjt(5);
            m23565npuWeUzy(i);
        }

        /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
        public void m23575NJMlC(int i, InterfaceC0830k8 interfaceC0830k8) throws IOException {
            mo23559x9b5a29ab(i, 2);
            m23579sNJMlCixm(interfaceC0830k8);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
        public void mo23534tfZsNJ(long j) throws IOException {
            m23576RSAaYbLdHgwGPDjt(10);
            m23563XoBRSAaYbLdH(j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
        public void mo23536SAaYbLdH(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws IOException {
            mo23559x9b5a29ab(i, 2);
            m23574sNJMl(ecrQTnpuWeUzyhK);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
        public void mo23538zyhKq(int i, int i2) throws IOException {
            m23576RSAaYbLdHgwGPDjt(20);
            m23562TnpuWeUzyhK(i, 0);
            m23565npuWeUzy(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
        public void mo23539x6428a58a() throws IOException {
            if (this.f21545qkFVOXoBRSAaY > 0) {
                m23577qkFVOXoBRSAaY();
            }
        }

        /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
        public final void m23576RSAaYbLdHgwGPDjt(int i) throws IOException {
            if (this.f21544jtfZsNJMlC - this.f21545qkFVOXoBRSAaY < i) {
                m23577qkFVOXoBRSAaY();
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
        public void mo23540Cixm(int i, boolean z) throws IOException {
            m23576RSAaYbLdHgwGPDjt(11);
            m23562TnpuWeUzyhK(i, 0);
            m23560lCixm(z ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
        public final void m23577qkFVOXoBRSAaY() throws IOException {
            this.f21551lCixm.write(this.f21546oBRSAaY, 0, this.f21545qkFVOXoBRSAaY);
            this.f21545qkFVOXoBRSAaY = 0;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
        public void mo23543qkFVOXoB(int i, int i2) throws IOException {
            m23576RSAaYbLdHgwGPDjt(20);
            m23562TnpuWeUzyhK(i, 0);
            m23561kFVOXoB(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
        public void mo23544EcrQTnpuWeUzyhK(int i, String str) throws IOException {
            mo23559x9b5a29ab(i, 2);
            m23580sNJMlCi(str);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1706AaYbLdH
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo23094zyhKqkFVOX(ByteBuffer byteBuffer) throws IOException {
            m23578(byteBuffer);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
        public void mo23546qkFVOXoBRSAaY(int i, long j) throws IOException {
            m23576RSAaYbLdHgwGPDjt(20);
            m23562TnpuWeUzyhK(i, 0);
            m23563XoBRSAaYbLdH(j);
        }

        /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
        public void m23578(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i = this.f21544jtfZsNJMlC;
            int i2 = this.f21545qkFVOXoBRSAaY;
            if (i - i2 >= iRemaining) {
                byteBuffer.get(this.f21546oBRSAaY, i2, iRemaining);
                this.f21545qkFVOXoBRSAaY += iRemaining;
                this.f21543puWeUzyhK += iRemaining;
                return;
            }
            int i3 = i - i2;
            byteBuffer.get(this.f21546oBRSAaY, i2, i3);
            int i4 = iRemaining - i3;
            this.f21545qkFVOXoBRSAaY = this.f21544jtfZsNJMlC;
            this.f21543puWeUzyhK += i3;
            m23577qkFVOXoBRSAaY();
            while (true) {
                int i5 = this.f21544jtfZsNJMlC;
                if (i4 <= i5) {
                    byteBuffer.get(this.f21546oBRSAaY, 0, i4);
                    this.f21545qkFVOXoBRSAaY = i4;
                    this.f21543puWeUzyhK += i4;
                    return;
                } else {
                    byteBuffer.get(this.f21546oBRSAaY, 0, i5);
                    this.f21551lCixm.write(this.f21546oBRSAaY, 0, this.f21544jtfZsNJMlC);
                    int i6 = this.f21544jtfZsNJMlC;
                    i4 -= i6;
                    this.f21543puWeUzyhK += i6;
                }
            }
        }

        /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
        public void m23579sNJMlCixm(InterfaceC0830k8 interfaceC0830k8) throws IOException {
            mo23532JMlC(interfaceC0830k8.getSerializedSize());
            interfaceC0830k8.writeTo(this);
        }

        /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
        public void m23580sNJMlCi(String str) throws IOException {
            int iM21739fZsNJMl;
            try {
                int length = str.length() * 3;
                int iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(length);
                int i = iM23513VOXoBRSAaYb + length;
                int i2 = this.f21544jtfZsNJMlC;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int iM21741lCixm = AbstractC1395wp.m21741lCixm(str, bArr, 0, length);
                    mo23532JMlC(iM21741lCixm);
                    mo23093EcrQTnpuWeUzy(bArr, 0, iM21741lCixm);
                    return;
                }
                if (i > i2 - this.f21545qkFVOXoBRSAaY) {
                    m23577qkFVOXoBRSAaY();
                }
                int iM23513VOXoBRSAaYb2 = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(str.length());
                int i3 = this.f21545qkFVOXoBRSAaY;
                try {
                    if (iM23513VOXoBRSAaYb2 == iM23513VOXoBRSAaYb) {
                        int i4 = i3 + iM23513VOXoBRSAaYb2;
                        this.f21545qkFVOXoBRSAaY = i4;
                        int iM21741lCixm2 = AbstractC1395wp.m21741lCixm(str, this.f21546oBRSAaY, i4, this.f21544jtfZsNJMlC - i4);
                        this.f21545qkFVOXoBRSAaY = i3;
                        iM21739fZsNJMl = (iM21741lCixm2 - i3) - iM23513VOXoBRSAaYb2;
                        m23565npuWeUzy(iM21739fZsNJMl);
                        this.f21545qkFVOXoBRSAaY = iM21741lCixm2;
                    } else {
                        iM21739fZsNJMl = AbstractC1395wp.m21739fZsNJMl(str);
                        m23565npuWeUzy(iM21739fZsNJMl);
                        this.f21545qkFVOXoBRSAaY = AbstractC1395wp.m21741lCixm(str, this.f21546oBRSAaY, this.f21545qkFVOXoBRSAaY, iM21739fZsNJMl);
                    }
                    this.f21543puWeUzyhK += iM21739fZsNJMl;
                } catch (AbstractC1395wp.RSAaYb e) {
                    this.f21543puWeUzyhK -= this.f21545qkFVOXoBRSAaY - i3;
                    this.f21545qkFVOXoBRSAaY = i3;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new RSAaYb(e2);
                }
            } catch (AbstractC1395wp.RSAaYb e3) {
                m23549ixm(str, e3);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
        public void mo23552JMlC(int i, int i2) throws IOException {
            m23576RSAaYbLdHgwGPDjt(14);
            m23562TnpuWeUzyhK(i, 5);
            m23566fZsNJMl(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
        public void mo23553Cixm(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws IOException {
            mo23559x9b5a29ab(1, 3);
            mo23538zyhKq(2, i);
            mo23536SAaYbLdH(3, ecrQTnpuWeUzyhK);
            mo23559x9b5a29ab(1, 4);
        }

        /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
        public void m23581DjtfZsNJ(InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) throws IOException {
            mo23532JMlC(((AbstractC1737XoBRSAaYbLdHgw) interfaceC0830k8).getSerializedSize(interfaceC0346Vg));
            interfaceC0346Vg.mo19239oBRSAaY(interfaceC0830k8, this.f21542zyhKqkFVOX);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
        public void mo23556oBRSAaYbLdHgwGPD(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) throws IOException {
            mo23559x9b5a29ab(i, 2);
            m23581DjtfZsNJ(interfaceC0830k8, interfaceC0346Vg);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
        public void mo23558jtfZsNJMl(long j) throws IOException {
            m23576RSAaYbLdHgwGPDjt(8);
            m23564EcrQTnpuWeUzy(j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
        public void mo23559x9b5a29ab(int i, int i2) throws IOException {
            mo23532JMlC(Yr.m19441ixm(i, i2));
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m23472DjtfZs(int i) {
        return m23508xm(i);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static int m23473lCixm(int i, long j) {
        return m23477OXoBRS(i) + m23488ZsNJMlCixm(j);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m23474fZsNJMl(double d) {
        return 8;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static int m23475xb13f1487(int i, int i2) {
        return m23477OXoBRS(i) + m23513VOXoBRSAaYb(i2);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m23476EcrQTnpuWeU(long j) {
        return 8;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static int m23477OXoBRS(int i) {
        return m23513VOXoBRSAaYb(Yr.m19441ixm(i, 0));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m23478lCixm(int i, double d) {
        return m23477OXoBRS(i) + m23474fZsNJMl(d);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static int m23479zyhKq(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int m23480EcrQTnpuWeU(int i, int i2) {
        return m23477OXoBRS(i) + m23496Cixm(i2);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static int m23481VOXoBRSAa(InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        return m23517hKqkFVOX(((AbstractC1737XoBRSAaYbLdHgw) interfaceC0830k8).getSerializedSize(interfaceC0346Vg));
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static AbstractC1792zyhKqkFVOX m23482LdHgwGPDjtfZ(OutputStream outputStream, int i) {
        return new oBRSAaY(outputStream, i);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int m23483RSAaY(int i) {
        return i > 4096 ? Buffer.SEGMENTING_THRESHOLD : i;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static int m23484XoBRSAaYbLdHgw(int i, long j) {
        return m23477OXoBRS(i) + m23487eUzyhK(j);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m23485zyhKqkFVO(int i) {
        return 4;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int m23486lCixm(int i, int i2) {
        return m23477OXoBRS(i) + m23508xm(i2);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static int m23487eUzyhK(long j) {
        return m23479zyhKq(m23514Cixm(j));
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static int m23488ZsNJMlCixm(long j) {
        return 8;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static int m23489sNJMlCixm(int i, long j) {
        return m23477OXoBRS(i) + m23506AaYbLdHgwGPDjtfZ(j);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m23490DjtfZsNJMl(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        return (m23477OXoBRS(i) * 2) + m23497ixm(interfaceC0830k8, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static int m23491OXoBRSAa(int i, String str) {
        return m23477OXoBRS(i) + m23501YbLdHgw(str);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static int m23492YbLdHgwGPDjtfZsN(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m23493RSAaYbLdHgwGP(int i, long j) {
        return m23477OXoBRS(i) + m23476EcrQTnpuWeU(j);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m23494qkFVOXoB(int i, int i2) {
        return m23477OXoBRS(i) + m23505zyhKq(i2);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static int m23495sNJMlCixm(int i, long j) {
        return m23477OXoBRS(i) + m23479zyhKq(j);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static int m23496Cixm(int i) {
        return m23513VOXoBRSAaYb(m23492YbLdHgwGPDjtfZsN(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m23497ixm(InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        return ((AbstractC1737XoBRSAaYbLdHgw) interfaceC0830k8).getSerializedSize(interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static int m23499EcrQTnpuWeUz(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        return m23477OXoBRS(i) + m23481VOXoBRSAa(interfaceC0830k8, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static AbstractC1792zyhKqkFVOX m23500YbLdHgwG(byte[] bArr, int i, int i2) {
        return new ixm(bArr, i, i2);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static int m23501YbLdHgw(String str) {
        int length;
        try {
            length = AbstractC1395wp.m21739fZsNJMl(str);
        } catch (AbstractC1395wp.RSAaYb unused) {
            length = str.getBytes(J.f17061EcrQTnpuWeUzy).length;
        }
        return m23517hKqkFVOX(length);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m23502puWeUzyhK(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
        return m23517hKqkFVOX(ecrQTnpuWeUzyhK.size());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m23503YbLdHgwGPDjtfZsN(int i, int i2) {
        return m23477OXoBRS(i) + m23472DjtfZs(i2);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m23504LdHgwGPDjtfZsNJM(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
        return (m23477OXoBRS(1) * 2) + m23475xb13f1487(2, i) + m23509qkFVOXoBRSAaY(3, ecrQTnpuWeUzyhK);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m23505zyhKq(int i) {
        return 4;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static int m23506AaYbLdHgwGPDjtfZ(long j) {
        return m23479zyhKq(j);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m23507jtfZsNJMlC(boolean z) {
        return 1;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m23508xm(int i) {
        if (i >= 0) {
            return m23513VOXoBRSAaYb(i);
        }
        return 10;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m23509qkFVOXoBRSAaY(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
        return m23477OXoBRS(i) + m23502puWeUzyhK(ecrQTnpuWeUzyhK);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m23510OXoBRSAaYbL(float f) {
        return 4;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m23511zyhKqkFVOX(int i, float f) {
        return m23477OXoBRS(i) + m23510OXoBRSAaYbL(f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m23512oBRSAaY(int i, boolean z) {
        return m23477OXoBRS(i) + m23507jtfZsNJMlC(z);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static int m23513VOXoBRSAaYb(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static long m23514Cixm(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static int m23515jtfZsNJMlC(int i, int i2) {
        return m23477OXoBRS(i) + m23485zyhKqkFVO(i2);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static AbstractC1792zyhKqkFVOX m23516tfZsNJMlCixm(byte[] bArr) {
        return m23500YbLdHgwG(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m23517hKqkFVOX(int i) {
        return m23513VOXoBRSAaYb(i) + i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1706AaYbLdH
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract void mo23093EcrQTnpuWeUzy(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public abstract int mo23518vIEcrQTnpuWeU();

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m23519yhKqkFVOX(int i, int i2) {
        mo23552JMlC(i, i2);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m23520RSAaYbLdHg(int i, int i2) {
        mo23543qkFVOXoB(i, i2);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public abstract void mo23521yhKqkFVOXoB(int i, InterfaceC0830k8 interfaceC0830k8);

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public abstract void mo23522hKqkFVOXoB(int i, long j);

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public abstract void mo23523fZsNJMlCixm(int i);

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public abstract void mo23524EcrQTnpuW(int i);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m23525RSAaYb() {
        if (mo23518vIEcrQTnpuWeU() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public abstract void mo23526(byte b);

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m23527x30d4d93a(int i, float f) {
        mo23552JMlC(i, Float.floatToRawIntBits(f));
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m23528LdHgwGPDj(int i, long j) {
        mo23522hKqkFVOXoB(i, j);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m23529Cixm(double d) {
        mo23558jtfZsNJMl(Double.doubleToRawLongBits(d));
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m23530AaYbLdH(float f) {
        mo23524EcrQTnpuW(Float.floatToRawIntBits(f));
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final void m23531fZsNJMlCix(int i, long j) {
        mo23546qkFVOXoBRSAaY(i, m23514Cixm(j));
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public abstract void mo23532JMlC(int i);

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m23533puWeUzyh(int i) {
        mo23532JMlC(m23492YbLdHgwGPDjtfZsN(i));
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public abstract void mo23534tfZsNJ(long j);

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m23535kFVOXoBRSAaY(int i) {
        mo23523fZsNJMlCixm(i);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public abstract void mo23536SAaYbLdH(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK);

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final void m23537hKqkFVO(long j) {
        mo23534tfZsNJ(m23514Cixm(j));
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public abstract void mo23538zyhKq(int i, int i2);

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public abstract void mo23539x6428a58a();

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public abstract void mo23540Cixm(int i, boolean z);

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m23541HgwGPDjtf(long j) {
        mo23534tfZsNJ(j);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m23542xm(InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        interfaceC0346Vg.mo19239oBRSAaY(interfaceC0830k8, this.f21542zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public abstract void mo23543qkFVOXoB(int i, int i2);

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public abstract void mo23544EcrQTnpuWeUzyhK(int i, String str);

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m23545zyhK(int i, double d) {
        mo23522hKqkFVOXoB(i, Double.doubleToRawLongBits(d));
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public abstract void mo23546qkFVOXoBRSAaY(int i, long j);

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m23547sNJMlC(int i, long j) {
        mo23546qkFVOXoBRSAaY(i, j);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m23548MlCixm(boolean z) {
        mo23526(z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m23549ixm(String str, AbstractC1395wp.RSAaYb rSAaYb) throws RSAaYb {
        f21540ixm.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) rSAaYb);
        byte[] bytes = str.getBytes(J.f17061EcrQTnpuWeUzy);
        try {
            mo23532JMlC(bytes.length);
            mo23093EcrQTnpuWeUzy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new RSAaYb(e);
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m23550Cixm(int i, int i2) {
        mo23538zyhKq(i, m23492YbLdHgwGPDjtfZsN(i2));
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m23551HgwGPDjtfZsNJMl(long j) {
        mo23558jtfZsNJMl(j);
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public abstract void mo23552JMlC(int i, int i2);

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public abstract void mo23553Cixm(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK);

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m23554bLdHgwGPDjtfZs(int i) {
        mo23524EcrQTnpuW(i);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean m23555Cixm() {
        return this.f21541EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public abstract void mo23556oBRSAaYbLdHgwGPD(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg);

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m23557oBRSAaYb(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) {
        mo23559x9b5a29ab(i, 3);
        m23542xm(interfaceC0830k8, interfaceC0346Vg);
        mo23559x9b5a29ab(i, 4);
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public abstract void mo23558jtfZsNJMl(long j);

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public abstract void mo23559x9b5a29ab(int i, int i2);

    public AbstractC1792zyhKqkFVOX() {
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᰁÚᢢz㾖ûẑy㜅ÅယÃ㶂ÄッïᄱÝ㱒hᵏôᡁKᵋÏᢴÂ㲚qሕÍኧk㫢F㧲V㔔ç㬝O㰋ÕⱙØ㫇XᕃÞℌö㸰Ò$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends AbstractC1792zyhKqkFVOX {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f21547puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f21548jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f21549qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final byte[] f21550oBRSAaY;

        public ixm(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.f21550oBRSAaY = bArr;
            this.f21548jtfZsNJMlC = i;
            this.f21547puWeUzyhK = i;
            this.f21549qkFVOXoBRSAaY = i3;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX, com.dev47apps.obsdroidcam.AbstractC1706AaYbLdH
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final void mo23093EcrQTnpuWeUzy(byte[] bArr, int i, int i2) throws RSAaYb {
            m23572fZsNJMl(bArr, i, i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
        public final int mo23518vIEcrQTnpuWeU() {
            return this.f21549qkFVOXoBRSAaY - this.f21547puWeUzyhK;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
        public final void mo23521yhKqkFVOXoB(int i, InterfaceC0830k8 interfaceC0830k8) throws RSAaYb {
            mo23559x9b5a29ab(1, 3);
            mo23538zyhKq(2, i);
            m23568kFVOXoB(3, interfaceC0830k8);
            mo23559x9b5a29ab(1, 4);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
        public final void mo23522hKqkFVOXoB(int i, long j) throws RSAaYb {
            mo23559x9b5a29ab(i, 1);
            mo23558jtfZsNJMl(j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
        public final void mo23523fZsNJMlCixm(int i) throws RSAaYb {
            if (i >= 0) {
                mo23532JMlC(i);
            } else {
                mo23534tfZsNJ(i);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
        public final void mo23524EcrQTnpuW(int i) throws RSAaYb {
            try {
                byte[] bArr = this.f21550oBRSAaY;
                int i2 = this.f21547puWeUzyhK;
                int i3 = i2 + 1;
                this.f21547puWeUzyhK = i3;
                bArr[i2] = (byte) (i & 255);
                int i4 = i2 + 2;
                this.f21547puWeUzyhK = i4;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i2 + 3;
                this.f21547puWeUzyhK = i5;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.f21547puWeUzyhK = i2 + 4;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), 1), e);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
        public final void mo23526(byte b) throws RSAaYb {
            try {
                byte[] bArr = this.f21550oBRSAaY;
                int i = this.f21547puWeUzyhK;
                this.f21547puWeUzyhK = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), 1), e);
            }
        }

        /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
        public final void m23567lCixm(ByteBuffer byteBuffer) throws RSAaYb {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f21550oBRSAaY, this.f21547puWeUzyhK, iRemaining);
                this.f21547puWeUzyhK += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), Integer.valueOf(iRemaining)), e);
            }
        }

        /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
        public final void m23568kFVOXoB(int i, InterfaceC0830k8 interfaceC0830k8) throws RSAaYb {
            mo23559x9b5a29ab(i, 2);
            m23569TnpuWeUzyhK(interfaceC0830k8);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
        public final void mo23532JMlC(int i) throws RSAaYb {
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr = this.f21550oBRSAaY;
                    int i2 = this.f21547puWeUzyhK;
                    this.f21547puWeUzyhK = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), 1), e);
                }
            }
            byte[] bArr2 = this.f21550oBRSAaY;
            int i3 = this.f21547puWeUzyhK;
            this.f21547puWeUzyhK = i3 + 1;
            bArr2[i3] = (byte) i;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
        public final void mo23534tfZsNJ(long j) throws RSAaYb {
            if (AbstractC1792zyhKqkFVOX.f21539RSAaYb && mo23518vIEcrQTnpuWeU() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f21550oBRSAaY;
                    int i = this.f21547puWeUzyhK;
                    this.f21547puWeUzyhK = i + 1;
                    Uo.m19095xb13f1487(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f21550oBRSAaY;
                int i2 = this.f21547puWeUzyhK;
                this.f21547puWeUzyhK = i2 + 1;
                Uo.m19095xb13f1487(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f21550oBRSAaY;
                    int i3 = this.f21547puWeUzyhK;
                    this.f21547puWeUzyhK = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), 1), e);
                }
            }
            byte[] bArr4 = this.f21550oBRSAaY;
            int i4 = this.f21547puWeUzyhK;
            this.f21547puWeUzyhK = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
        public final void mo23536SAaYbLdH(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws RSAaYb {
            mo23559x9b5a29ab(i, 2);
            m23570EcrQTnpuWeUzy(ecrQTnpuWeUzyhK);
        }

        /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
        public final void m23569TnpuWeUzyhK(InterfaceC0830k8 interfaceC0830k8) throws RSAaYb {
            mo23532JMlC(interfaceC0830k8.getSerializedSize());
            interfaceC0830k8.writeTo(this);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
        public final void mo23538zyhKq(int i, int i2) throws RSAaYb {
            mo23559x9b5a29ab(i, 0);
            mo23532JMlC(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
        public final void mo23540Cixm(int i, boolean z) throws RSAaYb {
            mo23559x9b5a29ab(i, 0);
            mo23526(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
        public final void mo23543qkFVOXoB(int i, int i2) throws RSAaYb {
            mo23559x9b5a29ab(i, 0);
            mo23523fZsNJMlCixm(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
        public final void mo23544EcrQTnpuWeUzyhK(int i, String str) throws RSAaYb {
            mo23559x9b5a29ab(i, 2);
            m23571npuWeUzy(str);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1706AaYbLdH
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final void mo23094zyhKqkFVOX(ByteBuffer byteBuffer) throws RSAaYb {
            m23567lCixm(byteBuffer);
        }

        /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
        public final void m23570EcrQTnpuWeUzy(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws RSAaYb {
            mo23532JMlC(ecrQTnpuWeUzyhK.size());
            ecrQTnpuWeUzyhK.mo21566XoBRSAaYbLdHgw(this);
        }

        /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
        public final void m23571npuWeUzy(String str) throws RSAaYb {
            int i = this.f21547puWeUzyhK;
            try {
                int iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(str.length() * 3);
                int iM23513VOXoBRSAaYb2 = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(str.length());
                if (iM23513VOXoBRSAaYb2 != iM23513VOXoBRSAaYb) {
                    mo23532JMlC(AbstractC1395wp.m21739fZsNJMl(str));
                    this.f21547puWeUzyhK = AbstractC1395wp.m21741lCixm(str, this.f21550oBRSAaY, this.f21547puWeUzyhK, mo23518vIEcrQTnpuWeU());
                    return;
                }
                int i2 = i + iM23513VOXoBRSAaYb2;
                this.f21547puWeUzyhK = i2;
                int iM21741lCixm = AbstractC1395wp.m21741lCixm(str, this.f21550oBRSAaY, i2, mo23518vIEcrQTnpuWeU());
                this.f21547puWeUzyhK = i;
                mo23532JMlC((iM21741lCixm - i) - iM23513VOXoBRSAaYb2);
                this.f21547puWeUzyhK = iM21741lCixm;
            } catch (AbstractC1395wp.RSAaYb e) {
                this.f21547puWeUzyhK = i;
                m23549ixm(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new RSAaYb(e2);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
        public final void mo23546qkFVOXoBRSAaY(int i, long j) throws RSAaYb {
            mo23559x9b5a29ab(i, 0);
            mo23534tfZsNJ(j);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
        public final void mo23552JMlC(int i, int i2) throws RSAaYb {
            mo23559x9b5a29ab(i, 5);
            mo23524EcrQTnpuW(i2);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
        public final void mo23553Cixm(int i, EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws RSAaYb {
            mo23559x9b5a29ab(1, 3);
            mo23538zyhKq(2, i);
            mo23536SAaYbLdH(3, ecrQTnpuWeUzyhK);
            mo23559x9b5a29ab(1, 4);
        }

        /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
        public final void m23572fZsNJMl(byte[] bArr, int i, int i2) throws RSAaYb {
            try {
                System.arraycopy(bArr, i, this.f21550oBRSAaY, this.f21547puWeUzyhK, i2);
                this.f21547puWeUzyhK += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
        public final void mo23556oBRSAaYbLdHgwGPD(int i, InterfaceC0830k8 interfaceC0830k8, InterfaceC0346Vg interfaceC0346Vg) throws RSAaYb {
            mo23559x9b5a29ab(i, 2);
            mo23532JMlC(((AbstractC1737XoBRSAaYbLdHgw) interfaceC0830k8).getSerializedSize(interfaceC0346Vg));
            interfaceC0346Vg.mo19239oBRSAaY(interfaceC0830k8, this.f21542zyhKqkFVOX);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
        public final void mo23558jtfZsNJMl(long j) throws RSAaYb {
            try {
                byte[] bArr = this.f21550oBRSAaY;
                int i = this.f21547puWeUzyhK;
                int i2 = i + 1;
                this.f21547puWeUzyhK = i2;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i + 2;
                this.f21547puWeUzyhK = i3;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i + 3;
                this.f21547puWeUzyhK = i4;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i + 4;
                this.f21547puWeUzyhK = i5;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i + 5;
                this.f21547puWeUzyhK = i6;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i + 6;
                this.f21547puWeUzyhK = i7;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i + 7;
                this.f21547puWeUzyhK = i8;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.f21547puWeUzyhK = i + 8;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new RSAaYb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21547puWeUzyhK), Integer.valueOf(this.f21549qkFVOXoBRSAaY), 1), e);
            }
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
        public final void mo23559x9b5a29ab(int i, int i2) throws RSAaYb {
            mo23532JMlC(Yr.m19441ixm(i, i2));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1792zyhKqkFVOX
        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
        public void mo23539x6428a58a() {
        }
    }
}
