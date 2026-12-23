package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzidd extends zzide {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f43347DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f43348fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f43349lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f43350qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f43351puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f43352YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InputStream f43353jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final byte[] f43354qkFVOXoBRSAaY;

    public /* synthetic */ zzidd(InputStream inputStream, int i, byte[] bArr) {
        super(null);
        this.f43350qkFVOXoB = Integer.MAX_VALUE;
        this.f43353jtfZsNJMlC = inputStream;
        this.f43354qkFVOXoBRSAaY = new byte[Buffer.SEGMENTING_THRESHOLD];
        this.f43351puWeUzyhK = 0;
        this.f43348fZsNJMl = 0;
        this.f43347DjtfZs = 0;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    private final void m39389EcrQTnpuWeU(int i) throws zziet {
        if (m39399Cixm(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f43347DjtfZs) - this.f43348fZsNJMl) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zziet("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo39355EcrQTnpuWeUzy(int i) {
        this.f43350qkFVOXoB = i;
        m39396ZsNJMlCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final int mo39356DjtfZs() throws zziet {
        if (mo39377ixm()) {
            this.f43352YbLdHgwGPDjtfZsN = 0;
            return 0;
        }
        int iM39400YbLdHgw = m39400YbLdHgw();
        this.f43352YbLdHgwGPDjtfZsN = iM39400YbLdHgw;
        if ((iM39400YbLdHgw >>> 3) != 0) {
            return iM39400YbLdHgw;
        }
        throw new zziet("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m39390lCixm(int i) throws zziet {
        int i2 = this.f43351puWeUzyhK;
        int i3 = this.f43348fZsNJMl;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f43348fZsNJMl = i3 + i;
            return;
        }
        if (i < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.f43347DjtfZs;
        int i6 = i5 + i3;
        int i7 = this.f43350qkFVOXoB;
        if (i6 + i > i7) {
            m39390lCixm((i7 - i5) - i3);
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f43347DjtfZs = i6;
        this.f43351puWeUzyhK = 0;
        this.f43348fZsNJMl = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                try {
                    long jSkip = this.f43353jtfZsNJMlC.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(this.f43353jtfZsNJMlC.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (zziet e) {
                    e.m39651zyhKqkFVOX();
                    throw e;
                }
            } catch (Throwable th) {
                this.f43347DjtfZs += i4;
                m39396ZsNJMlCixm();
                throw th;
            }
        }
        this.f43347DjtfZs += i4;
        m39396ZsNJMlCixm();
        if (i4 >= i) {
            return;
        }
        int i8 = this.f43351puWeUzyhK;
        int i9 = i8 - this.f43348fZsNJMl;
        this.f43348fZsNJMl = i8;
        m39389EcrQTnpuWeU(1);
        while (true) {
            int i10 = i - i9;
            int i11 = this.f43351puWeUzyhK;
            if (i10 <= i11) {
                this.f43348fZsNJMl = i10;
                return;
            } else {
                i9 += i11;
                this.f43348fZsNJMl = i11;
                m39389EcrQTnpuWeU(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo39358RSAaYb() {
        return this.f43347DjtfZs + this.f43348fZsNJMl;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final long m39391xb13f1487() throws zziet {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM39393zyhKq = m39393zyhKq();
            j |= ((long) (bM39393zyhKq & 127)) << i;
            if ((bM39393zyhKq & 128) == 0) {
                return j;
            }
        }
        throw new zziet("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final float mo39360EcrQTnpuWeU() {
        return Float.intBitsToFloat(m39401VOXoBRSAaYb());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final long m39392OXoBRS() {
        long j;
        long j2;
        long j3;
        int i = this.f43348fZsNJMl;
        int i2 = this.f43351puWeUzyhK;
        if (i2 != i) {
            byte[] bArr = this.f43354qkFVOXoBRSAaY;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f43348fZsNJMl = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j3 = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j3 = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j3 = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = (((long) bArr[i8]) << 28) ^ ((long) i9);
                            if (j5 >= 0) {
                                j3 = j5 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j6 = (((long) bArr[i6]) << 35) ^ j5;
                                if (j6 < 0) {
                                    j = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 42);
                                    if (j7 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j6 = j7 ^ (((long) bArr[i10]) << 49);
                                        if (j6 < 0) {
                                            j = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j7 = j6 ^ (((long) bArr[i4]) << 56);
                                            if (j7 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i4 = i + 10;
                                                j6 = j7 ^ (((long) bArr[i10]) << 63);
                                                if (j6 >= 0) {
                                                    j = -9151873028817141888L;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j2 ^ j7;
                                    i4 = i10;
                                }
                                j3 = j6 ^ j;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.f43348fZsNJMl = i4;
                return j3;
            }
        }
        return m39391xb13f1487();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final byte m39393zyhKq() throws zziet {
        if (this.f43348fZsNJMl == this.f43351puWeUzyhK) {
            m39389EcrQTnpuWeU(1);
        }
        byte[] bArr = this.f43354qkFVOXoBRSAaY;
        int i = this.f43348fZsNJMl;
        this.f43348fZsNJMl = i + 1;
        return bArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final int mo39363VOXoBRSAa() {
        return m39400YbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final int mo39364RSAaY() {
        return m39401VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final byte[] m39394XoBRSAaYbLdHgw(int i, boolean z) throws IOException {
        byte[] bArrM39395eUzyhK = m39395eUzyhK(i);
        if (bArrM39395eUzyhK != null) {
            return bArrM39395eUzyhK;
        }
        int i2 = this.f43348fZsNJMl;
        int i3 = this.f43351puWeUzyhK;
        int i4 = i3 - i2;
        this.f43347DjtfZs += i3;
        this.f43348fZsNJMl = 0;
        this.f43351puWeUzyhK = 0;
        List<byte[]> listM39397OXoBRSAa = m39397OXoBRSAa(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f43354qkFVOXoBRSAaY, i2, bArr, 0, i4);
        for (byte[] bArr2 : listM39397OXoBRSAa) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final long mo39366zyhKqkFVO() {
        return zzide.m39403YbLdHgwGPDjtfZsN(m39392OXoBRS());
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final int mo39367lCixm() {
        return m39401VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final byte[] m39395eUzyhK(int i) throws IOException {
        if (i == 0) {
            return zzier.f43471zyhKqkFVOX;
        }
        int i2 = this.f43347DjtfZs;
        int i3 = this.f43348fZsNJMl;
        int i4 = i2 + i3 + i;
        if ((-2147483647) + i4 > 0) {
            throw new zziet("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i5 = this.f43350qkFVOXoB;
        if (i4 > i5) {
            m39390lCixm((i5 - i2) - i3);
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = this.f43351puWeUzyhK - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.f43353jtfZsNJMlC.available()) {
                    return null;
                }
            } catch (zziet e) {
                e.m39651zyhKqkFVOX();
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f43354qkFVOXoBRSAaY, this.f43348fZsNJMl, bArr, 0, i6);
        this.f43347DjtfZs += this.f43351puWeUzyhK;
        this.f43348fZsNJMl = 0;
        this.f43351puWeUzyhK = 0;
        while (i6 < i) {
            try {
                int i8 = this.f43353jtfZsNJMlC.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f43347DjtfZs += i8;
                i6 += i8;
            } catch (zziet e2) {
                e2.m39651zyhKqkFVOX();
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m39396ZsNJMlCixm() {
        int i = this.f43351puWeUzyhK + this.f43349lCixm;
        this.f43351puWeUzyhK = i;
        int i2 = this.f43347DjtfZs + i;
        int i3 = this.f43350qkFVOXoB;
        if (i2 <= i3) {
            this.f43349lCixm = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f43349lCixm = i4;
        this.f43351puWeUzyhK = i - i4;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final String mo39370sNJMlCixm() throws zziet {
        int iM39400YbLdHgw = m39400YbLdHgw();
        if (iM39400YbLdHgw > 0) {
            int i = this.f43351puWeUzyhK;
            int i2 = this.f43348fZsNJMl;
            if (iM39400YbLdHgw <= i - i2) {
                String str = new String(this.f43354qkFVOXoBRSAaY, i2, iM39400YbLdHgw, StandardCharsets.UTF_8);
                this.f43348fZsNJMl += iM39400YbLdHgw;
                return str;
            }
        }
        if (iM39400YbLdHgw == 0) {
            return "";
        }
        if (iM39400YbLdHgw < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iM39400YbLdHgw > this.f43351puWeUzyhK) {
            return new String(m39394XoBRSAaYbLdHgw(iM39400YbLdHgw, false), StandardCharsets.UTF_8);
        }
        m39389EcrQTnpuWeU(iM39400YbLdHgw);
        String str2 = new String(this.f43354qkFVOXoBRSAaY, this.f43348fZsNJMl, iM39400YbLdHgw, StandardCharsets.UTF_8);
        this.f43348fZsNJMl += iM39400YbLdHgw;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final int mo39371DjtfZsNJMl() {
        return m39400YbLdHgw();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final List m39397OXoBRSAa(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, Buffer.SEGMENTING_THRESHOLD);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.f43353jtfZsNJMlC.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.f43347DjtfZs += i3;
                    i2 += i3;
                } catch (zziet e) {
                    e.m39651zyhKqkFVOX();
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final double mo39373RSAaYbLdHgwGP() {
        return Double.longBitsToDouble(m39398sNJMlCixm());
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo39374qkFVOXoB(int i) throws zziet {
        if (this.f43352YbLdHgwGPDjtfZsN != i) {
            throw new zziet("Protocol message end-group tag did not match expected tag.");
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final long m39398sNJMlCixm() throws zziet {
        int i = this.f43348fZsNJMl;
        if (this.f43351puWeUzyhK - i < 8) {
            m39389EcrQTnpuWeU(8);
            i = this.f43348fZsNJMl;
        }
        byte[] bArr = this.f43354qkFVOXoBRSAaY;
        this.f43348fZsNJMl = i + 8;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        return ((((long) bArr[i + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m39399Cixm(int i) throws IOException {
        int i2 = this.f43348fZsNJMl;
        int i3 = i2 + i;
        int i4 = this.f43351puWeUzyhK;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.f43347DjtfZs;
        if (i > (Integer.MAX_VALUE - i5) - i2 || i5 + i2 + i > this.f43350qkFVOXoB) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.f43354qkFVOXoBRSAaY;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            i5 = this.f43347DjtfZs + i2;
            this.f43347DjtfZs = i5;
            i4 = this.f43351puWeUzyhK - i2;
            this.f43351puWeUzyhK = i4;
            this.f43348fZsNJMl = 0;
        }
        try {
            int i6 = this.f43353jtfZsNJMlC.read(this.f43354qkFVOXoBRSAaY, i4, Math.min(4096 - i4, (Integer.MAX_VALUE - i5) - i4));
            if (i6 != 0 && i6 >= -1 && i6 <= 4096) {
                if (i6 <= 0) {
                    return false;
                }
                this.f43351puWeUzyhK += i6;
                m39396ZsNJMlCixm();
                return this.f43351puWeUzyhK >= i || m39399Cixm(i);
            }
            String strValueOf = String.valueOf(this.f43353jtfZsNJMlC.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + String.valueOf(i6).length() + 41);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i6);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (zziet e) {
            e.m39651zyhKqkFVOX();
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final long mo39376ixm() {
        return m39398sNJMlCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo39377ixm() {
        return this.f43348fZsNJMl == this.f43351puWeUzyhK && !m39399Cixm(1);
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final int mo39378EcrQTnpuWeUz() {
        return m39400YbLdHgw();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m39400YbLdHgw() {
        int i;
        int i2 = this.f43348fZsNJMl;
        int i3 = this.f43351puWeUzyhK;
        if (i3 != i2) {
            byte[] bArr = this.f43354qkFVOXoBRSAaY;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f43348fZsNJMl = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f43348fZsNJMl = i5;
                return i;
            }
        }
        return (int) m39391xb13f1487();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo39380zyhKqkFVOX(int i) throws zziet {
        if (i < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = i + this.f43347DjtfZs + this.f43348fZsNJMl;
        if (i2 < 0) {
            throw new zziet("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.f43350qkFVOXoB;
        if (i2 > i3) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f43350qkFVOXoB = i2;
        m39396ZsNJMlCixm();
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final long mo39381LdHgwGPDjtfZsNJM() {
        return m39398sNJMlCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo39382zyhKq(int i) throws zziet {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f43351puWeUzyhK - this.f43348fZsNJMl < 10) {
                while (i3 < 10) {
                    if (m39393zyhKq() < 0) {
                        i3++;
                    }
                }
                throw new zziet("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                byte[] bArr = this.f43354qkFVOXoBRSAaY;
                int i4 = this.f43348fZsNJMl;
                this.f43348fZsNJMl = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw new zziet("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            m39390lCixm(8);
            return true;
        }
        if (i2 == 2) {
            m39390lCixm(m39400YbLdHgw());
            return true;
        }
        if (i2 == 3) {
            m39406lCixm();
            mo39374qkFVOXoB(((i >>> 3) << 3) | 4);
            return true;
        }
        if (i2 == 4) {
            m39407puWeUzyhK();
            return false;
        }
        if (i2 != 5) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
        m39390lCixm(4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final String mo39383AaYbLdHgwGPDjtfZ() throws IOException {
        byte[] bArrM39394XoBRSAaYbLdHgw;
        int iM39400YbLdHgw = m39400YbLdHgw();
        int i = this.f43348fZsNJMl;
        int i2 = this.f43351puWeUzyhK;
        if (iM39400YbLdHgw <= i2 - i && iM39400YbLdHgw > 0) {
            bArrM39394XoBRSAaYbLdHgw = this.f43354qkFVOXoBRSAaY;
            this.f43348fZsNJMl = i + iM39400YbLdHgw;
        } else {
            if (iM39400YbLdHgw == 0) {
                return "";
            }
            if (iM39400YbLdHgw < 0) {
                throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i = 0;
            if (iM39400YbLdHgw <= i2) {
                m39389EcrQTnpuWeU(iM39400YbLdHgw);
                bArrM39394XoBRSAaYbLdHgw = this.f43354qkFVOXoBRSAaY;
                this.f43348fZsNJMl = iM39400YbLdHgw;
            } else {
                bArrM39394XoBRSAaYbLdHgw = m39394XoBRSAaYbLdHgw(iM39400YbLdHgw, false);
            }
        }
        return zzihf.m39892RSAaYb(bArrM39394XoBRSAaYbLdHgw, i, iM39400YbLdHgw);
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final boolean mo39384xm() {
        return m39392OXoBRS() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final long mo39385OXoBRSAaYbL() {
        return m39392OXoBRS();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final long mo39386zyhKqkFVOX() {
        return m39392OXoBRS();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m39401VOXoBRSAaYb() throws zziet {
        int i = this.f43348fZsNJMl;
        if (this.f43351puWeUzyhK - i < 4) {
            m39389EcrQTnpuWeU(4);
            i = this.f43348fZsNJMl;
        }
        byte[] bArr = this.f43354qkFVOXoBRSAaY;
        this.f43348fZsNJMl = i + 4;
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final int mo39387jtfZsNJMlC() {
        return zzide.m39402fZsNJMl(m39400YbLdHgw());
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final zzida mo39388hKqkFVOX() throws IOException {
        int iM39400YbLdHgw = m39400YbLdHgw();
        int i = this.f43351puWeUzyhK;
        int i2 = this.f43348fZsNJMl;
        if (iM39400YbLdHgw <= i - i2 && iM39400YbLdHgw > 0) {
            zzida zzidaVarM39350jtfZsNJMlC = zzida.m39350jtfZsNJMlC(this.f43354qkFVOXoBRSAaY, i2, iM39400YbLdHgw, false);
            this.f43348fZsNJMl += iM39400YbLdHgw;
            return zzidaVarM39350jtfZsNJMlC;
        }
        if (iM39400YbLdHgw == 0) {
            return zzida.f43338EcrQTnpuWeUz;
        }
        if (iM39400YbLdHgw < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrM39395eUzyhK = m39395eUzyhK(iM39400YbLdHgw);
        if (bArrM39395eUzyhK != null) {
            return zzida.m39350jtfZsNJMlC(bArrM39395eUzyhK, 0, bArrM39395eUzyhK.length, false);
        }
        int i3 = this.f43348fZsNJMl;
        int i4 = this.f43351puWeUzyhK;
        int i5 = i4 - i3;
        this.f43347DjtfZs += i4;
        this.f43348fZsNJMl = 0;
        this.f43351puWeUzyhK = 0;
        List<byte[]> listM39397OXoBRSAa = m39397OXoBRSAa(iM39400YbLdHgw - i5);
        byte[] bArr = new byte[iM39400YbLdHgw];
        System.arraycopy(this.f43354qkFVOXoBRSAaY, i3, bArr, 0, i5);
        for (byte[] bArr2 : listM39397OXoBRSAa) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        return zzida.m39344zyhKqkFVO(bArr);
    }
}
