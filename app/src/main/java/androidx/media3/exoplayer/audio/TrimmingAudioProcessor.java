package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class TrimmingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f9691DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f9692fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f9693lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f9694RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public byte[] f9695qkFVOXoB = Util.f8242jtfZsNJMlC;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f9696YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f9697zyhKq;

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo7955EcrQTnpuWeUzy() {
        return super.mo7955EcrQTnpuWeUzy() && this.f9697zyhKq == 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public ByteBuffer mo7956RSAaYb() {
        int i;
        if (super.mo7955EcrQTnpuWeUzy() && (i = this.f9697zyhKq) > 0) {
            m7966DjtfZs(i).put(this.f9695qkFVOXoB, 0, this.f9697zyhKq).flip();
            this.f9697zyhKq = 0;
        }
        return super.mo7956RSAaYb();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo7967fZsNJMl() {
        if (this.f9696YbLdHgwGPDjtfZsN) {
            int i = this.f9697zyhKq;
            if (i > 0) {
                this.f9694RSAaYbLdHgwGP += (long) (i / this.f7982EcrQTnpuWeUzy.f7978RSAaYb);
            }
            this.f9697zyhKq = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo7968lCixm() {
        if (this.f9696YbLdHgwGPDjtfZsN) {
            this.f9696YbLdHgwGPDjtfZsN = false;
            int i = this.f9692fZsNJMl;
            int i2 = this.f7982EcrQTnpuWeUzy.f7978RSAaYb;
            this.f9695qkFVOXoB = new byte[i * i2];
            this.f9691DjtfZs = this.f9693lCixm * i2;
        }
        this.f9697zyhKq = 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m10100RSAaYbLdHgwGP(int i, int i2) {
        this.f9693lCixm = i;
        this.f9692fZsNJMl = i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long m10101qkFVOXoB() {
        return this.f9694RSAaYbLdHgwGP;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f7979ixm != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.f9696YbLdHgwGPDjtfZsN = true;
        return (this.f9693lCixm == 0 && this.f9692fZsNJMl == 0) ? AudioProcessor.AudioFormat.f7976oBRSAaY : audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7971YbLdHgwGPDjtfZsN() {
        this.f9695qkFVOXoB = Util.f8242jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m10102zyhKq() {
        this.f9694RSAaYbLdHgwGP = 0L;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.f9691DjtfZs);
        this.f9694RSAaYbLdHgwGP += (long) (iMin / this.f7982EcrQTnpuWeUzy.f7978RSAaYb);
        this.f9691DjtfZs -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f9691DjtfZs > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.f9697zyhKq + i2) - this.f9695qkFVOXoB.length;
        ByteBuffer byteBufferM7966DjtfZs = m7966DjtfZs(length);
        int iM8332EcrQTnpuWeU = Util.m8332EcrQTnpuWeU(length, 0, this.f9697zyhKq);
        byteBufferM7966DjtfZs.put(this.f9695qkFVOXoB, 0, iM8332EcrQTnpuWeU);
        int iM8332EcrQTnpuWeU2 = Util.m8332EcrQTnpuWeU(length - iM8332EcrQTnpuWeU, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iM8332EcrQTnpuWeU2);
        byteBufferM7966DjtfZs.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iM8332EcrQTnpuWeU2;
        int i4 = this.f9697zyhKq - iM8332EcrQTnpuWeU;
        this.f9697zyhKq = i4;
        byte[] bArr = this.f9695qkFVOXoB;
        System.arraycopy(bArr, iM8332EcrQTnpuWeU, bArr, 0, i4);
        byteBuffer.get(this.f9695qkFVOXoB, this.f9697zyhKq, i3);
        this.f9697zyhKq += i3;
        byteBufferM7966DjtfZs.flip();
    }
}
