package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zztz extends zzcp {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f44759DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f44760fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f44762lCixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f44765YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public byte[] f44766zyhKq;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public byte[] f44767zyhKqkFVOX;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f44764qkFVOXoB = 0;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f44763RSAaYbLdHgwGP = 0;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f44761EcrQTnpuWeU = 0;

    public zztz() {
        byte[] bArr = zzfl.f39464EcrQTnpuWeUzy;
        this.f44766zyhKq = bArr;
        this.f44767zyhKqkFVOX = bArr;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m41003ixm(byte b, byte b2) {
        return (b << 8) | (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final boolean m41004xm(byte b, byte b2) {
        return Math.abs(m41003ixm(b, b2)) > 1024;
    }

    @Override // com.google.android.gms.internal.ads.zzcp, com.google.android.gms.internal.ads.zzco
    public final boolean zzc() {
        return super.zzc() && this.f44760fZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo33001DjtfZs() {
        if (this.f44761EcrQTnpuWeU > 0) {
            m41010zyhKqkFVOX(true);
            this.f44764qkFVOXoB = 0;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final long m41005EcrQTnpuWeU() {
        return this.f44759DjtfZs;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m41006lCixm(long j) {
        return (int) ((j * ((long) this.f32797EcrQTnpuWeUzy.f32000zyhKqkFVOX)) / 1000000);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m41007DjtfZsNJMl(int i, int i2) {
        int i3;
        if (i == 0) {
            return;
        }
        zzgtj.m37387zyhKqkFVOX(this.f44761EcrQTnpuWeU >= i);
        if (i2 == 2) {
            int i4 = this.f44763RSAaYbLdHgwGP;
            int i5 = this.f44761EcrQTnpuWeU;
            int i6 = i4 + i5;
            byte[] bArr = this.f44766zyhKq;
            int length = bArr.length;
            if (i6 <= length) {
                System.arraycopy(bArr, i6 - i, this.f44767zyhKqkFVOX, 0, i);
            } else {
                int i7 = i5 - (length - i4);
                if (i7 >= i) {
                    System.arraycopy(bArr, i7 - i, this.f44767zyhKqkFVOX, 0, i);
                } else {
                    int i8 = i - i7;
                    System.arraycopy(bArr, length - i8, this.f44767zyhKqkFVOX, 0, i8);
                    System.arraycopy(this.f44766zyhKq, 0, this.f44767zyhKqkFVOX, i8, i7);
                }
            }
        } else {
            int i9 = this.f44763RSAaYbLdHgwGP;
            int i10 = i9 + i;
            byte[] bArr2 = this.f44766zyhKq;
            int length2 = bArr2.length;
            if (i10 <= length2) {
                System.arraycopy(bArr2, i9, this.f44767zyhKqkFVOX, 0, i);
            } else {
                int i11 = length2 - i9;
                System.arraycopy(bArr2, i9, this.f44767zyhKqkFVOX, 0, i11);
                System.arraycopy(this.f44766zyhKq, 0, this.f44767zyhKqkFVOX, i11, i - i11);
            }
        }
        zzgtj.m37379RSAaYb(i % this.f44762lCixm == 0, "sizeToOutput is not aligned to frame size: %s", i);
        zzgtj.m37382lCixm(this.f44763RSAaYbLdHgwGP < this.f44766zyhKq.length);
        byte[] bArr3 = this.f44767zyhKqkFVOX;
        zzgtj.m37379RSAaYb(i % this.f44762lCixm == 0, "byteOutput size is not aligned to frame size %s", i);
        if (i2 != 3) {
            for (int i12 = 0; i12 < i; i12 += 2) {
                int i13 = i12 + 1;
                int iM41003ixm = m41003ixm(bArr3[i13], bArr3[i12]);
                if (i2 == 0) {
                    i3 = ((((i12 * 1000) / (i - 1)) * (-90)) / 1000) + 100;
                } else {
                    i3 = 10;
                    if (i2 == 2) {
                        i3 = 10 + (((90000 * i12) / (i - 1)) / 1000);
                    }
                }
                int i14 = (iM41003ixm * i3) / 100;
                if (i14 >= 32767) {
                    bArr3[i12] = -1;
                    bArr3[i13] = 127;
                } else if (i14 <= -32768) {
                    bArr3[i12] = 0;
                    bArr3[i13] = -128;
                } else {
                    bArr3[i12] = (byte) (i14 & 255);
                    bArr3[i13] = (byte) (i14 >> 8);
                }
            }
        }
        m33003lCixm(i).put(bArr3, 0, i).flip();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m41008RSAaYbLdHgwGP(boolean z) {
        this.f44760fZsNJMl = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33004qkFVOXoB(zzcm zzcmVar) {
        if (zzc()) {
            int i = this.f32797EcrQTnpuWeUzy.f31997EcrQTnpuWeUzy;
            this.f44762lCixm = i + i;
            int iM41006lCixm = m41006lCixm(100000L) / 2;
            int i2 = this.f44762lCixm;
            int i3 = (iM41006lCixm / i2) * i2;
            int i4 = i3 + i3;
            if (this.f44766zyhKq.length != i4) {
                this.f44766zyhKq = new byte[i4];
                this.f44767zyhKqkFVOX = new byte[i4];
            }
        }
        this.f44765YbLdHgwGPDjtfZsN = 0;
        this.f44759DjtfZs = 0L;
        this.f44764qkFVOXoB = 0;
        this.f44763RSAaYbLdHgwGP = 0;
        this.f44761EcrQTnpuWeU = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcl mo33005YbLdHgwGPDjtfZsN(zzcl zzclVar) throws zzcn {
        if (zzclVar.f31999ixm == 2) {
            return zzclVar.f32000zyhKqkFVOX == -1 ? zzcl.f31996oBRSAaY : zzclVar;
        }
        throw new zzcn("Unhandled input format:", zzclVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo33006zyhKq() {
        this.f44760fZsNJMl = false;
        byte[] bArr = zzfl.f39464EcrQTnpuWeUzy;
        this.f44766zyhKq = bArr;
        this.f44767zyhKqkFVOX = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32945jtfZsNJMlC(ByteBuffer byteBuffer) {
        int iLimit;
        int i;
        int iPosition;
        while (byteBuffer.hasRemaining() && !m33002fZsNJMl()) {
            if (this.f44765YbLdHgwGPDjtfZsN != 0) {
                zzgtj.m37382lCixm(this.f44763RSAaYbLdHgwGP < this.f44766zyhKq.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (m41004xm(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i2 = this.f44762lCixm;
                            iLimit = i2 * (iPosition2 / i2);
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i3 = this.f44763RSAaYbLdHgwGP;
                int i4 = this.f44761EcrQTnpuWeU;
                int i5 = i3 + i4;
                int length = this.f44766zyhKq.length;
                if (i5 < length) {
                    i = length - i5;
                } else {
                    i5 = i4 - (length - i3);
                    i = i3 - i5;
                }
                int iMin = Math.min(iPosition3, i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f44766zyhKq, i5, iMin);
                int i6 = this.f44761EcrQTnpuWeU + iMin;
                this.f44761EcrQTnpuWeU = i6;
                zzgtj.m37382lCixm(i6 <= this.f44766zyhKq.length);
                boolean z = iLimit < iLimit2 && iPosition3 < i;
                m41010zyhKqkFVOX(z);
                if (z) {
                    this.f44765YbLdHgwGPDjtfZsN = 0;
                    this.f44764qkFVOXoB = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.f44766zyhKq.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (m41004xm(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i7 = this.f44762lCixm;
                            iPosition = ((iLimit4 / i7) * i7) + i7;
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f44765YbLdHgwGPDjtfZsN = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    m33003lCixm(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m41009OXoBRSAaYbL(int i) {
        int iM41006lCixm = ((m41006lCixm(2000000L) - this.f44764qkFVOXoB) * this.f44762lCixm) - (this.f44766zyhKq.length >> 1);
        zzgtj.m37382lCixm(iM41006lCixm >= 0);
        int iMin = (int) Math.min((i * 0.2f) + 0.5f, iM41006lCixm);
        int i2 = this.f44762lCixm;
        return (iMin / i2) * i2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m41010zyhKqkFVOX(boolean z) {
        int i;
        int length;
        int i2 = this.f44761EcrQTnpuWeU;
        int length2 = this.f44766zyhKq.length;
        if (i2 != length2) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        if (this.f44764qkFVOXoB == 0) {
            if (z) {
                m41007DjtfZsNJMl(i2, 3);
                length = i2;
            } else {
                zzgtj.m37382lCixm(i2 >= (length2 >> 1));
                length = this.f44766zyhKq.length >> 1;
                m41007DjtfZsNJMl(length, 0);
            }
            i = length;
        } else {
            int i3 = length2 >> 1;
            int i4 = i2 - i3;
            if (z) {
                int iM41009OXoBRSAaYbL = m41009OXoBRSAaYbL(i4) + (this.f44766zyhKq.length >> 1);
                m41007DjtfZsNJMl(iM41009OXoBRSAaYbL, 2);
                int i5 = i3 + i4;
                i = iM41009OXoBRSAaYbL;
                length = i5;
            } else {
                int iM41009OXoBRSAaYbL2 = m41009OXoBRSAaYbL(i4);
                m41007DjtfZsNJMl(iM41009OXoBRSAaYbL2, 1);
                i = iM41009OXoBRSAaYbL2;
                length = i4;
            }
        }
        if (length % this.f44762lCixm != 0) {
            throw new IllegalStateException(zzgua.m37409RSAaYb("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
        }
        zzgtj.m37382lCixm(i2 >= i);
        this.f44761EcrQTnpuWeU -= length;
        int i6 = this.f44763RSAaYbLdHgwGP + length;
        this.f44763RSAaYbLdHgwGP = i6;
        this.f44763RSAaYbLdHgwGP = i6 % this.f44766zyhKq.length;
        int i7 = this.f44764qkFVOXoB;
        int i8 = this.f44762lCixm;
        this.f44764qkFVOXoB = i7 + (i / i8);
        this.f44759DjtfZs += (long) ((length - i) / i8);
    }
}
