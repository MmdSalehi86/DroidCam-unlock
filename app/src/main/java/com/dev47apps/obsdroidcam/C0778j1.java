package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0778j1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f19260EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f19261ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object[] f19262zyhKqkFVOX = new Object[8];

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.j1$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final zyhKqkFVOX f19263zyhKqkFVOX = new zyhKqkFVOX();
    }

    public C0778j1() {
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.f19260EcrQTnpuWeUzy = iArr;
        this.f19261ixm = -1;
    }

    public String toString() {
        return m20552zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m20549EcrQTnpuWeUzy() {
        int i = this.f19261ixm;
        int[] iArr = this.f19260EcrQTnpuWeUzy;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            this.f19261ixm = i - 1;
        }
        int i2 = this.f19261ixm;
        if (i2 != -1) {
            this.f19261ixm = i2 - 1;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m20550RSAaYb() {
        int[] iArr = this.f19260EcrQTnpuWeUzy;
        int i = this.f19261ixm;
        if (iArr[i] == -2) {
            this.f19262zyhKqkFVOX[i] = zyhKqkFVOX.f19263zyhKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m20551ixm(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "sd");
        int i = this.f19261ixm + 1;
        this.f19261ixm = i;
        if (i == this.f19262zyhKqkFVOX.length) {
            m20555oBRSAaY();
        }
        this.f19262zyhKqkFVOX[i] = interfaceC0213Eh;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m20552zyhKqkFVOX() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i = this.f19261ixm + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = this.f19262zyhKqkFVOX[i2];
            if (obj instanceof InterfaceC0213Eh) {
                InterfaceC0213Eh interfaceC0213Eh = (InterfaceC0213Eh) obj;
                if (!N.m18265EcrQTnpuWeUzy(interfaceC0213Eh.mo17159oBRSAaY(), Tk.EcrQTnpuWeUzy.f17819zyhKqkFVOX)) {
                    int i3 = this.f19260EcrQTnpuWeUzy[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(interfaceC0213Eh.mo17158qkFVOXoBRSAaY(i3));
                    }
                } else if (this.f19260EcrQTnpuWeUzy[i2] != -1) {
                    sb.append("[");
                    sb.append(this.f19260EcrQTnpuWeUzy[i2]);
                    sb.append("]");
                }
            } else if (obj != zyhKqkFVOX.f19263zyhKqkFVOX) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m20553jtfZsNJMlC(Object obj) {
        int[] iArr = this.f19260EcrQTnpuWeUzy;
        int i = this.f19261ixm;
        if (iArr[i] != -2) {
            int i2 = i + 1;
            this.f19261ixm = i2;
            if (i2 == this.f19262zyhKqkFVOX.length) {
                m20555oBRSAaY();
            }
        }
        Object[] objArr = this.f19262zyhKqkFVOX;
        int i3 = this.f19261ixm;
        objArr[i3] = obj;
        this.f19260EcrQTnpuWeUzy[i3] = -2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m20554qkFVOXoBRSAaY(int i) {
        this.f19260EcrQTnpuWeUzy[this.f19261ixm] = i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m20555oBRSAaY() {
        int i = this.f19261ixm * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f19262zyhKqkFVOX, i);
        N.m18281oBRSAaY(objArrCopyOf, "copyOf(this, newSize)");
        this.f19262zyhKqkFVOX = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f19260EcrQTnpuWeUzy, i);
        N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
        this.f19260EcrQTnpuWeUzy = iArrCopyOf;
    }
}
