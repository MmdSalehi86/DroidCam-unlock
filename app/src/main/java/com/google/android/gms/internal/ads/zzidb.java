package com.google.android.gms.internal.ads;

import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzidb extends zzide {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f43340DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f43341fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f43342lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f43343puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f43344YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final byte[] f43345jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f43346qkFVOXoBRSAaY;

    public /* synthetic */ zzidb(byte[] bArr, int i, int i2, boolean z, byte[] bArr2) {
        super(null);
        this.f43340DjtfZs = Integer.MAX_VALUE;
        this.f43345jtfZsNJMlC = bArr;
        this.f43346qkFVOXoBRSAaY = i2 + i;
        this.f43342lCixm = i;
        this.f43341fZsNJMl = i;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo39355EcrQTnpuWeUzy(int i) {
        this.f43340DjtfZs = i;
        m39375Cixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int mo39356DjtfZs() throws zziet {
        if (mo39377ixm()) {
            this.f43344YbLdHgwGPDjtfZsN = 0;
            return 0;
        }
        int iMo39365XoBRSAaYbLdHgw = mo39365XoBRSAaYbLdHgw();
        this.f43344YbLdHgwGPDjtfZsN = iMo39365XoBRSAaYbLdHgw;
        if ((iMo39365XoBRSAaYbLdHgw >>> 3) != 0) {
            return iMo39365XoBRSAaYbLdHgw;
        }
        throw new zziet("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final long m39357lCixm() throws zziet {
        int i = this.f43342lCixm;
        if (this.f43346qkFVOXoBRSAaY - i < 8) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f43345jtfZsNJMlC;
        this.f43342lCixm = i + 8;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        return ((((long) bArr[i + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo39358RSAaYb() {
        return this.f43342lCixm - this.f43341fZsNJMl;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int m39359xb13f1487() throws zziet {
        int i = this.f43342lCixm;
        if (this.f43346qkFVOXoBRSAaY - i < 4) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f43345jtfZsNJMlC;
        this.f43342lCixm = i + 4;
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final float mo39360EcrQTnpuWeU() {
        return Float.intBitsToFloat(m39359xb13f1487());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final long m39361OXoBRS() throws zziet {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM39369ZsNJMlCixm = m39369ZsNJMlCixm();
            j |= ((long) (bM39369ZsNJMlCixm & 127)) << i;
            if ((bM39369ZsNJMlCixm & 128) == 0) {
                return j;
            }
        }
        throw new zziet("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m39362EcrQTnpuWeU(int i) throws zziet {
        if (i >= 0) {
            int i2 = this.f43346qkFVOXoBRSAaY;
            int i3 = this.f43342lCixm;
            if (i <= i2 - i3) {
                this.f43342lCixm = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int mo39363VOXoBRSAa() {
        return mo39368eUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int mo39364RSAaY() {
        return m39359xb13f1487();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public abstract int mo39365XoBRSAaYbLdHgw();

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final long mo39366zyhKqkFVO() {
        return zzide.m39403YbLdHgwGPDjtfZsN(m39379YbLdHgw());
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int mo39367lCixm() {
        return m39359xb13f1487();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public abstract int mo39368eUzyhK();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final byte m39369ZsNJMlCixm() throws zziet {
        int i = this.f43342lCixm;
        if (i == this.f43346qkFVOXoBRSAaY) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f43345jtfZsNJMlC;
        this.f43342lCixm = i + 1;
        return bArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final String mo39370sNJMlCixm() throws zziet {
        int iMo39365XoBRSAaYbLdHgw = mo39365XoBRSAaYbLdHgw();
        if (iMo39365XoBRSAaYbLdHgw > 0) {
            int i = this.f43346qkFVOXoBRSAaY;
            int i2 = this.f43342lCixm;
            if (iMo39365XoBRSAaYbLdHgw <= i - i2) {
                String str = new String(this.f43345jtfZsNJMlC, i2, iMo39365XoBRSAaYbLdHgw, StandardCharsets.UTF_8);
                this.f43342lCixm += iMo39365XoBRSAaYbLdHgw;
                return str;
            }
        }
        if (iMo39365XoBRSAaYbLdHgw == 0) {
            return "";
        }
        if (iMo39365XoBRSAaYbLdHgw < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int mo39371DjtfZsNJMl() {
        return mo39368eUzyhK();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final int m39372OXoBRSAa() {
        int i;
        int i2 = this.f43342lCixm;
        int i3 = this.f43346qkFVOXoBRSAaY;
        if (i3 != i2) {
            byte[] bArr = this.f43345jtfZsNJMlC;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f43342lCixm = i4;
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
                this.f43342lCixm = i5;
                return i;
            }
        }
        return (int) m39361OXoBRS();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final double mo39373RSAaYbLdHgwGP() {
        return Double.longBitsToDouble(m39357lCixm());
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m39375Cixm() {
        int i = this.f43346qkFVOXoBRSAaY + this.f43343puWeUzyhK;
        this.f43346qkFVOXoBRSAaY = i;
        int i2 = i - this.f43341fZsNJMl;
        int i3 = this.f43340DjtfZs;
        if (i2 <= i3) {
            this.f43343puWeUzyhK = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f43343puWeUzyhK = i4;
        this.f43346qkFVOXoBRSAaY = i - i4;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final long mo39376ixm() {
        return m39357lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo39377ixm() {
        return this.f43342lCixm == this.f43346qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int mo39378EcrQTnpuWeUz() {
        return mo39365XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final long m39379YbLdHgw() {
        long j;
        long j2;
        long j3;
        int i = this.f43342lCixm;
        int i2 = this.f43346qkFVOXoBRSAaY;
        if (i2 != i) {
            byte[] bArr = this.f43345jtfZsNJMlC;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f43342lCixm = i3;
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
                this.f43342lCixm = i4;
                return j3;
            }
        }
        return m39361OXoBRS();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo39380zyhKqkFVOX(int i) {
        if (i < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = i + (this.f43342lCixm - this.f43341fZsNJMl);
        if (i2 < 0) {
            throw new zziet("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.f43340DjtfZs;
        if (i2 > i3) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f43340DjtfZs = i2;
        m39375Cixm();
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long mo39381LdHgwGPDjtfZsNJM() {
        return m39357lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean mo39382zyhKq(int i) throws zziet {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f43346qkFVOXoBRSAaY - this.f43342lCixm < 10) {
                while (i3 < 10) {
                    if (m39369ZsNJMlCixm() < 0) {
                        i3++;
                    }
                }
                throw new zziet("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                byte[] bArr = this.f43345jtfZsNJMlC;
                int i4 = this.f43342lCixm;
                this.f43342lCixm = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw new zziet("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            m39362EcrQTnpuWeU(8);
            return true;
        }
        if (i2 == 2) {
            m39362EcrQTnpuWeU(mo39365XoBRSAaYbLdHgw());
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
        m39362EcrQTnpuWeU(4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final String mo39383AaYbLdHgwGPDjtfZ() throws zziet {
        int iMo39365XoBRSAaYbLdHgw = mo39365XoBRSAaYbLdHgw();
        if (iMo39365XoBRSAaYbLdHgw > 0) {
            int i = this.f43346qkFVOXoBRSAaY;
            int i2 = this.f43342lCixm;
            if (iMo39365XoBRSAaYbLdHgw <= i - i2) {
                String strM39892RSAaYb = zzihf.m39892RSAaYb(this.f43345jtfZsNJMlC, i2, iMo39365XoBRSAaYbLdHgw);
                this.f43342lCixm += iMo39365XoBRSAaYbLdHgw;
                return strM39892RSAaYb;
            }
        }
        if (iMo39365XoBRSAaYbLdHgw == 0) {
            return "";
        }
        if (iMo39365XoBRSAaYbLdHgw <= 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean mo39384xm() {
        return m39379YbLdHgw() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final long mo39385OXoBRSAaYbL() {
        return m39379YbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final long mo39386zyhKqkFVOX() {
        return m39379YbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int mo39387jtfZsNJMlC() {
        return zzide.m39402fZsNJMl(mo39365XoBRSAaYbLdHgw());
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzida mo39388hKqkFVOX() throws zziet {
        int iMo39365XoBRSAaYbLdHgw = mo39365XoBRSAaYbLdHgw();
        if (iMo39365XoBRSAaYbLdHgw > 0) {
            int i = this.f43346qkFVOXoBRSAaY;
            int i2 = this.f43342lCixm;
            if (iMo39365XoBRSAaYbLdHgw <= i - i2) {
                zzida zzidaVarM39350jtfZsNJMlC = zzida.m39350jtfZsNJMlC(this.f43345jtfZsNJMlC, i2, iMo39365XoBRSAaYbLdHgw, false);
                this.f43342lCixm += iMo39365XoBRSAaYbLdHgw;
                return zzidaVarM39350jtfZsNJMlC;
            }
        }
        if (iMo39365XoBRSAaYbLdHgw == 0) {
            return zzida.f43338EcrQTnpuWeUz;
        }
        if (iMo39365XoBRSAaYbLdHgw > 0) {
            int i3 = this.f43346qkFVOXoBRSAaY;
            int i4 = this.f43342lCixm;
            if (iMo39365XoBRSAaYbLdHgw <= i3 - i4) {
                int i5 = iMo39365XoBRSAaYbLdHgw + i4;
                this.f43342lCixm = i5;
                return zzida.m39341lCixm(Arrays.copyOfRange(this.f43345jtfZsNJMlC, i4, i5), false);
            }
        }
        if (iMo39365XoBRSAaYbLdHgw <= 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzide
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo39374qkFVOXoB(int i) throws zziet {
        if (this.f43344YbLdHgwGPDjtfZsN != i) {
            throw new zziet(SnuEYR.RuQBzotgD);
        }
    }
}
