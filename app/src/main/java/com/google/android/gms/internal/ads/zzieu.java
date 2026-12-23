package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzieu extends InputStream {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f43473lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43474VOXoBRSAa = 0;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f43475RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public byte[] f43476zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public long f43477ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ByteBuffer f43478EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f43479LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f43480jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Iterator f43481hKqkFVOX;

    public zzieu(Iterable iterable) {
        this.f43481hKqkFVOX = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f43474VOXoBRSAa++;
        }
        this.f43475RSAaY = -1;
        if (m39653zyhKqkFVOX()) {
            return;
        }
        this.f43478EcrQTnpuWeUz = zzier.f43470EcrQTnpuWeUzy;
        this.f43479LdHgwGPDjtfZsNJM = 0;
        this.f43477ZsNJMlCixm = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f43475RSAaY == this.f43474VOXoBRSAa) {
            return -1;
        }
        if (this.f43480jtfZsNJMlC) {
            int i = this.f43476zyhKqkFVO[this.f43479LdHgwGPDjtfZsNJM + this.f43473lCixm] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            m39652ixm(1);
            return i;
        }
        int iM39877xm = zziha.m39877xm(((long) this.f43479LdHgwGPDjtfZsNJM) + this.f43477ZsNJMlCixm) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        m39652ixm(1);
        return iM39877xm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m39652ixm(int i) {
        int i2 = this.f43479LdHgwGPDjtfZsNJM + i;
        this.f43479LdHgwGPDjtfZsNJM = i2;
        if (i2 == this.f43478EcrQTnpuWeUz.limit()) {
            m39653zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m39653zyhKqkFVOX() {
        ByteBuffer byteBuffer;
        do {
            this.f43475RSAaY++;
            if (!this.f43481hKqkFVOX.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) this.f43481hKqkFVOX.next();
            this.f43478EcrQTnpuWeUz = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.f43479LdHgwGPDjtfZsNJM = this.f43478EcrQTnpuWeUz.position();
        if (this.f43478EcrQTnpuWeUz.hasArray()) {
            this.f43480jtfZsNJMlC = true;
            this.f43476zyhKqkFVO = this.f43478EcrQTnpuWeUz.array();
            this.f43473lCixm = this.f43478EcrQTnpuWeUz.arrayOffset();
        } else {
            this.f43480jtfZsNJMlC = false;
            this.f43477ZsNJMlCixm = zziha.m39863sNJMlCixm(this.f43478EcrQTnpuWeUz);
            this.f43476zyhKqkFVO = null;
        }
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (this.f43475RSAaY == this.f43474VOXoBRSAa) {
            return -1;
        }
        int iLimit = this.f43478EcrQTnpuWeUz.limit();
        int i3 = this.f43479LdHgwGPDjtfZsNJM;
        int i4 = iLimit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.f43480jtfZsNJMlC) {
            System.arraycopy(this.f43476zyhKqkFVO, i3 + this.f43473lCixm, bArr, i, i2);
            m39652ixm(i2);
            return i2;
        }
        int iPosition = this.f43478EcrQTnpuWeUz.position();
        this.f43478EcrQTnpuWeUz.position(this.f43479LdHgwGPDjtfZsNJM);
        this.f43478EcrQTnpuWeUz.get(bArr, i, i2);
        this.f43478EcrQTnpuWeUz.position(iPosition);
        m39652ixm(i2);
        return i2;
    }
}
