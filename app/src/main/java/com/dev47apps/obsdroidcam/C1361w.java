package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1361w implements Iterable, K1 {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zyhKqkFVOX f20203RSAaY = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f20204VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f20205EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f20206hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.w$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1361w m21698zyhKqkFVOX(int i, int i2, int i3) {
            return new C1361w(i, i2, i3);
        }

        public zyhKqkFVOX() {
        }
    }

    public C1361w(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f20206hKqkFVOX = i;
        this.f20205EcrQTnpuWeUz = AbstractC1518zd.m22018EcrQTnpuWeUzy(i, i2, i3);
        this.f20204VOXoBRSAa = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1361w)) {
            return false;
        }
        if (isEmpty() && ((C1361w) obj).isEmpty()) {
            return true;
        }
        C1361w c1361w = (C1361w) obj;
        return this.f20206hKqkFVOX == c1361w.f20206hKqkFVOX && this.f20205EcrQTnpuWeUz == c1361w.f20205EcrQTnpuWeUz && this.f20204VOXoBRSAa == c1361w.f20204VOXoBRSAa;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f20206hKqkFVOX * 31) + this.f20205EcrQTnpuWeUz) * 31) + this.f20204VOXoBRSAa;
    }

    public boolean isEmpty() {
        if (this.f20204VOXoBRSAa > 0) {
            return this.f20206hKqkFVOX > this.f20205EcrQTnpuWeUz;
        }
        return this.f20206hKqkFVOX < this.f20205EcrQTnpuWeUz;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f20204VOXoBRSAa > 0) {
            sb = new StringBuilder();
            sb.append(this.f20206hKqkFVOX);
            sb.append("..");
            sb.append(this.f20205EcrQTnpuWeUz);
            sb.append(" step ");
            i = this.f20204VOXoBRSAa;
        } else {
            sb = new StringBuilder();
            sb.append(this.f20206hKqkFVOX);
            sb.append(" downTo ");
            sb.append(this.f20205EcrQTnpuWeUz);
            sb.append(" step ");
            i = -this.f20204VOXoBRSAa;
        }
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m21694RSAaYb() {
        return this.f20205EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m21695ixm() {
        return this.f20206hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m21696jtfZsNJMlC() {
        return this.f20204VOXoBRSAa;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1271u iterator() {
        return new C1406x(this.f20206hKqkFVOX, this.f20205EcrQTnpuWeUz, this.f20204VOXoBRSAa);
    }
}
