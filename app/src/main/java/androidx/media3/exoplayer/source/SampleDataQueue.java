package androidx.media3.exoplayer.source;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class SampleDataQueue {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f10523EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AllocationNode f10524RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f10525ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Allocator f10526zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AllocationNode f10527jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f10528qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AllocationNode f10529oBRSAaY;

    public static final class AllocationNode implements Allocator.AllocationNode {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f10530EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public AllocationNode f10531RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Allocation f10532ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f10533zyhKqkFVOX;

        public AllocationNode(long j, int i) {
            m11061RSAaYb(j, i);
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        public Allocator.AllocationNode next() {
            AllocationNode allocationNode = this.f10531RSAaYb;
            if (allocationNode == null || allocationNode.f10532ixm == null) {
                return null;
            }
            return allocationNode;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public AllocationNode m11060EcrQTnpuWeUzy() {
            this.f10532ixm = null;
            AllocationNode allocationNode = this.f10531RSAaYb;
            this.f10531RSAaYb = null;
            return allocationNode;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m11061RSAaYb(long j, int i) {
            Assertions.m8065qkFVOXoBRSAaY(this.f10532ixm == null);
            this.f10533zyhKqkFVOX = j;
            this.f10530EcrQTnpuWeUzy = j + ((long) i);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m11062ixm(Allocation allocation, AllocationNode allocationNode) {
            this.f10532ixm = allocation;
            this.f10531RSAaYb = allocationNode;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Allocation mo11063zyhKqkFVOX() {
            return (Allocation) Assertions.m8066oBRSAaY(this.f10532ixm);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m11064oBRSAaY(long j) {
            return ((int) (j - this.f10533zyhKqkFVOX)) + this.f10532ixm.f11118EcrQTnpuWeUzy;
        }
    }

    public SampleDataQueue(Allocator allocator) {
        this.f10526zyhKqkFVOX = allocator;
        int iMo11554oBRSAaY = allocator.mo11554oBRSAaY();
        this.f10523EcrQTnpuWeUzy = iMo11554oBRSAaY;
        this.f10525ixm = new ParsableByteArray(32);
        AllocationNode allocationNode = new AllocationNode(0L, iMo11554oBRSAaY);
        this.f10524RSAaYb = allocationNode;
        this.f10529oBRSAaY = allocationNode;
        this.f10527jtfZsNJMlC = allocationNode;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static AllocationNode m11043DjtfZs(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        if (decoderInputBuffer.m8797AaYbLdHgwGPDjtfZ()) {
            allocationNode = m11047YbLdHgwGPDjtfZsN(allocationNode, decoderInputBuffer, sampleExtrasHolder, parsableByteArray);
        }
        if (!decoderInputBuffer.m8778qkFVOXoB()) {
            decoderInputBuffer.m8798xm(sampleExtrasHolder.f10569zyhKqkFVOX);
            return m11046lCixm(allocationNode, sampleExtrasHolder.f10567EcrQTnpuWeUzy, decoderInputBuffer.f8649RSAaY, sampleExtrasHolder.f10569zyhKqkFVOX);
        }
        parsableByteArray.m8251sNJMlCixm(4);
        AllocationNode allocationNodeM11045fZsNJMl = m11045fZsNJMl(allocationNode, sampleExtrasHolder.f10567EcrQTnpuWeUzy, parsableByteArray.m8269oBRSAaY(), 4);
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        sampleExtrasHolder.f10567EcrQTnpuWeUzy += 4;
        sampleExtrasHolder.f10569zyhKqkFVOX -= 4;
        decoderInputBuffer.m8798xm(iM8247OXoBRSAa);
        AllocationNode allocationNodeM11046lCixm = m11046lCixm(allocationNodeM11045fZsNJMl, sampleExtrasHolder.f10567EcrQTnpuWeUzy, decoderInputBuffer.f8649RSAaY, iM8247OXoBRSAa);
        sampleExtrasHolder.f10567EcrQTnpuWeUzy += (long) iM8247OXoBRSAa;
        int i = sampleExtrasHolder.f10569zyhKqkFVOX - iM8247OXoBRSAa;
        sampleExtrasHolder.f10569zyhKqkFVOX = i;
        decoderInputBuffer.m8796EcrQTnpuWeUz(i);
        return m11046lCixm(allocationNodeM11046lCixm, sampleExtrasHolder.f10567EcrQTnpuWeUzy, decoderInputBuffer.f8650zyhKqkFVO, sampleExtrasHolder.f10569zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static AllocationNode m11044RSAaYb(AllocationNode allocationNode, long j) {
        while (j >= allocationNode.f10530EcrQTnpuWeUzy) {
            allocationNode = allocationNode.f10531RSAaYb;
        }
        return allocationNode;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static AllocationNode m11045fZsNJMl(AllocationNode allocationNode, long j, byte[] bArr, int i) {
        AllocationNode allocationNodeM11044RSAaYb = m11044RSAaYb(allocationNode, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (allocationNodeM11044RSAaYb.f10530EcrQTnpuWeUzy - j));
            System.arraycopy(allocationNodeM11044RSAaYb.f10532ixm.f11119zyhKqkFVOX, allocationNodeM11044RSAaYb.m11064oBRSAaY(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == allocationNodeM11044RSAaYb.f10530EcrQTnpuWeUzy) {
                allocationNodeM11044RSAaYb = allocationNodeM11044RSAaYb.f10531RSAaYb;
            }
        }
        return allocationNodeM11044RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static AllocationNode m11046lCixm(AllocationNode allocationNode, long j, ByteBuffer byteBuffer, int i) {
        AllocationNode allocationNodeM11044RSAaYb = m11044RSAaYb(allocationNode, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (allocationNodeM11044RSAaYb.f10530EcrQTnpuWeUzy - j));
            byteBuffer.put(allocationNodeM11044RSAaYb.f10532ixm.f11119zyhKqkFVOX, allocationNodeM11044RSAaYb.m11064oBRSAaY(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == allocationNodeM11044RSAaYb.f10530EcrQTnpuWeUzy) {
                allocationNodeM11044RSAaYb = allocationNodeM11044RSAaYb.f10531RSAaYb;
            }
        }
        return allocationNodeM11044RSAaYb;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static AllocationNode m11047YbLdHgwGPDjtfZsN(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        long j = sampleExtrasHolder.f10567EcrQTnpuWeUzy;
        int iM8233OXoBRS = 1;
        parsableByteArray.m8251sNJMlCixm(1);
        AllocationNode allocationNodeM11045fZsNJMl = m11045fZsNJMl(allocationNode, j, parsableByteArray.m8269oBRSAaY(), 1);
        long j2 = j + 1;
        byte b = parsableByteArray.m8269oBRSAaY()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        CryptoInfo cryptoInfo = decoderInputBuffer.f8648VOXoBRSAa;
        byte[] bArr = cryptoInfo.f8641zyhKqkFVOX;
        if (bArr == null) {
            cryptoInfo.f8641zyhKqkFVOX = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        AllocationNode allocationNodeM11045fZsNJMl2 = m11045fZsNJMl(allocationNodeM11045fZsNJMl, j2, cryptoInfo.f8641zyhKqkFVOX, i);
        long j3 = j2 + ((long) i);
        if (z) {
            parsableByteArray.m8251sNJMlCixm(2);
            allocationNodeM11045fZsNJMl2 = m11045fZsNJMl(allocationNodeM11045fZsNJMl2, j3, parsableByteArray.m8269oBRSAaY(), 2);
            j3 += 2;
            iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        }
        int i2 = iM8233OXoBRS;
        int[] iArr = cryptoInfo.f8636RSAaYb;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cryptoInfo.f8644oBRSAaY;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            parsableByteArray.m8251sNJMlCixm(i3);
            allocationNodeM11045fZsNJMl2 = m11045fZsNJMl(allocationNodeM11045fZsNJMl2, j3, parsableByteArray.m8269oBRSAaY(), i3);
            j3 += (long) i3;
            parsableByteArray.m8246x6428a58a(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = parsableByteArray.m8233OXoBRS();
                iArr4[i4] = parsableByteArray.m8247OXoBRSAa();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = sampleExtrasHolder.f10569zyhKqkFVOX - ((int) (j3 - sampleExtrasHolder.f10567EcrQTnpuWeUzy));
        }
        TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) Util.m8338lCixm(sampleExtrasHolder.f10568ixm);
        cryptoInfo.m8784ixm(i2, iArr2, iArr4, cryptoData.f11888EcrQTnpuWeUzy, cryptoInfo.f8641zyhKqkFVOX, cryptoData.f11891zyhKqkFVOX, cryptoData.f11890ixm, cryptoData.f11889RSAaYb);
        long j4 = sampleExtrasHolder.f10567EcrQTnpuWeUzy;
        int i5 = (int) (j3 - j4);
        sampleExtrasHolder.f10567EcrQTnpuWeUzy = j4 + ((long) i5);
        sampleExtrasHolder.f10569zyhKqkFVOX -= i5;
        return allocationNodeM11045fZsNJMl2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m11048EcrQTnpuWeUzy(long j) {
        AllocationNode allocationNode;
        if (j == -1) {
            return;
        }
        while (true) {
            allocationNode = this.f10524RSAaYb;
            if (j < allocationNode.f10530EcrQTnpuWeUzy) {
                break;
            }
            this.f10526zyhKqkFVOX.mo11552ixm(allocationNode.f10532ixm);
            this.f10524RSAaYb = this.f10524RSAaYb.m11060EcrQTnpuWeUzy();
        }
        if (this.f10529oBRSAaY.f10533zyhKqkFVOX < allocationNode.f10533zyhKqkFVOX) {
            this.f10529oBRSAaY = allocationNode;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m11049EcrQTnpuWeU(DataReader dataReader, int i, boolean z) throws EOFException {
        int iM11053puWeUzyhK = m11053puWeUzyhK(i);
        AllocationNode allocationNode = this.f10527jtfZsNJMlC;
        int i2 = dataReader.read(allocationNode.f10532ixm.f11119zyhKqkFVOX, allocationNode.m11064oBRSAaY(this.f10528qkFVOXoBRSAaY), iM11053puWeUzyhK);
        if (i2 != -1) {
            m11057qkFVOXoBRSAaY(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m11050RSAaYbLdHgwGP() {
        this.f10529oBRSAaY = this.f10524RSAaYb;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m11051qkFVOXoB(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        this.f10529oBRSAaY = m11043DjtfZs(this.f10529oBRSAaY, decoderInputBuffer, sampleExtrasHolder, this.f10525ixm);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m11052ixm(long j) {
        Assertions.m8063zyhKqkFVOX(j <= this.f10528qkFVOXoBRSAaY);
        this.f10528qkFVOXoBRSAaY = j;
        if (j != 0) {
            AllocationNode allocationNode = this.f10524RSAaYb;
            if (j != allocationNode.f10533zyhKqkFVOX) {
                while (this.f10528qkFVOXoBRSAaY > allocationNode.f10530EcrQTnpuWeUzy) {
                    allocationNode = allocationNode.f10531RSAaYb;
                }
                AllocationNode allocationNode2 = (AllocationNode) Assertions.m8066oBRSAaY(allocationNode.f10531RSAaYb);
                m11054zyhKqkFVOX(allocationNode2);
                AllocationNode allocationNode3 = new AllocationNode(allocationNode.f10530EcrQTnpuWeUzy, this.f10523EcrQTnpuWeUzy);
                allocationNode.f10531RSAaYb = allocationNode3;
                if (this.f10528qkFVOXoBRSAaY == allocationNode.f10530EcrQTnpuWeUzy) {
                    allocationNode = allocationNode3;
                }
                this.f10527jtfZsNJMlC = allocationNode;
                if (this.f10529oBRSAaY == allocationNode2) {
                    this.f10529oBRSAaY = allocationNode3;
                    return;
                }
                return;
            }
        }
        m11054zyhKqkFVOX(this.f10524RSAaYb);
        AllocationNode allocationNode4 = new AllocationNode(this.f10528qkFVOXoBRSAaY, this.f10523EcrQTnpuWeUzy);
        this.f10524RSAaYb = allocationNode4;
        this.f10529oBRSAaY = allocationNode4;
        this.f10527jtfZsNJMlC = allocationNode4;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m11053puWeUzyhK(int i) {
        AllocationNode allocationNode = this.f10527jtfZsNJMlC;
        if (allocationNode.f10532ixm == null) {
            allocationNode.m11062ixm(this.f10526zyhKqkFVOX.mo11550EcrQTnpuWeUzy(), new AllocationNode(this.f10527jtfZsNJMlC.f10530EcrQTnpuWeUzy, this.f10523EcrQTnpuWeUzy));
        }
        return Math.min(i, (int) (this.f10527jtfZsNJMlC.f10530EcrQTnpuWeUzy - this.f10528qkFVOXoBRSAaY));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m11054zyhKqkFVOX(AllocationNode allocationNode) {
        if (allocationNode.f10532ixm == null) {
            return;
        }
        this.f10526zyhKqkFVOX.mo11553zyhKqkFVOX(allocationNode);
        allocationNode.m11060EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m11055zyhKq() {
        m11054zyhKqkFVOX(this.f10524RSAaYb);
        this.f10524RSAaYb.m11061RSAaYb(0L, this.f10523EcrQTnpuWeUzy);
        AllocationNode allocationNode = this.f10524RSAaYb;
        this.f10529oBRSAaY = allocationNode;
        this.f10527jtfZsNJMlC = allocationNode;
        this.f10528qkFVOXoBRSAaY = 0L;
        this.f10526zyhKqkFVOX.mo11551RSAaYb();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m11056jtfZsNJMlC(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        m11043DjtfZs(this.f10529oBRSAaY, decoderInputBuffer, sampleExtrasHolder, this.f10525ixm);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m11057qkFVOXoBRSAaY(int i) {
        long j = this.f10528qkFVOXoBRSAaY + ((long) i);
        this.f10528qkFVOXoBRSAaY = j;
        AllocationNode allocationNode = this.f10527jtfZsNJMlC;
        if (j == allocationNode.f10530EcrQTnpuWeUzy) {
            this.f10527jtfZsNJMlC = allocationNode.f10531RSAaYb;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m11058zyhKqkFVOX(ParsableByteArray parsableByteArray, int i) {
        while (i > 0) {
            int iM11053puWeUzyhK = m11053puWeUzyhK(i);
            AllocationNode allocationNode = this.f10527jtfZsNJMlC;
            parsableByteArray.m8227DjtfZs(allocationNode.f10532ixm.f11119zyhKqkFVOX, allocationNode.m11064oBRSAaY(this.f10528qkFVOXoBRSAaY), iM11053puWeUzyhK);
            i -= iM11053puWeUzyhK;
            m11057qkFVOXoBRSAaY(iM11053puWeUzyhK);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long m11059oBRSAaY() {
        return this.f10528qkFVOXoBRSAaY;
    }
}
