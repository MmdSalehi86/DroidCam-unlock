package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class V2 implements K1, Iterator {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final zyhKqkFVOX f18017jtfZsNJMlC = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f18018VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f18019RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f18020EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f18021LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final CharSequence f18022hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.V2$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public V2(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "string");
        this.f18022hKqkFVOX = charSequence;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        int i2;
        int i3 = this.f18020EcrQTnpuWeUz;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.f18021LdHgwGPDjtfZsNJM < 0) {
            this.f18020EcrQTnpuWeUz = 2;
            return false;
        }
        int length = this.f18022hKqkFVOX.length();
        int length2 = this.f18022hKqkFVOX.length();
        for (int i4 = this.f18018VOXoBRSAa; i4 < length2; i4++) {
            char cCharAt = this.f18022hKqkFVOX.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < this.f18022hKqkFVOX.length() && this.f18022hKqkFVOX.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.f18020EcrQTnpuWeUz = 1;
                this.f18021LdHgwGPDjtfZsNJM = i;
                this.f18019RSAaY = length;
                return true;
            }
        }
        i = -1;
        this.f18020EcrQTnpuWeUz = 1;
        this.f18021LdHgwGPDjtfZsNJM = i;
        this.f18019RSAaY = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f18020EcrQTnpuWeUz = 0;
        int i = this.f18019RSAaY;
        int i2 = this.f18018VOXoBRSAa;
        this.f18018VOXoBRSAa = this.f18021LdHgwGPDjtfZsNJM + i;
        return this.f18022hKqkFVOX.subSequence(i2, i).toString();
    }
}
