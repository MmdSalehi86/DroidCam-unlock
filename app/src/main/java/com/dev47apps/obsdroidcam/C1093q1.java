package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1093q1 implements A1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f19850EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public char[] f19851zyhKqkFVOX = C1587m.f20799zyhKqkFVOX.m22578EcrQTnpuWeUzy();

    public String toString() {
        return new String(this.f19851zyhKqkFVOX, 0, this.f19850EcrQTnpuWeUzy);
    }

    @Override // com.dev47apps.obsdroidcam.A1
    public void writeLong(long j) {
        mo16919ixm(String.valueOf(j));
    }

    @Override // com.dev47apps.obsdroidcam.A1
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo16918EcrQTnpuWeUzy(String str) {
        N.m18278jtfZsNJMlC(str, "text");
        m21195oBRSAaY(str.length() + 2);
        char[] cArr = this.f19851zyhKqkFVOX;
        int i = this.f19850EcrQTnpuWeUzy;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < AbstractC1525zk.m22024zyhKqkFVOX().length && AbstractC1525zk.m22024zyhKqkFVOX()[c] != 0) {
                m21192RSAaYb(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = '\"';
        this.f19850EcrQTnpuWeUzy = i3 + 1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m21192RSAaYb(int i, int i2, String str) {
        byte b;
        int length = str.length();
        while (i < length) {
            int iM21193jtfZsNJMlC = m21193jtfZsNJMlC(i2, 2);
            char cCharAt = str.charAt(i);
            if (cCharAt >= AbstractC1525zk.m22024zyhKqkFVOX().length || (b = AbstractC1525zk.m22024zyhKqkFVOX()[cCharAt]) == 0) {
                int i3 = iM21193jtfZsNJMlC + 1;
                this.f19851zyhKqkFVOX[iM21193jtfZsNJMlC] = cCharAt;
                i2 = i3;
            } else if (b == 1) {
                String str2 = AbstractC1525zk.m22021EcrQTnpuWeUzy()[cCharAt];
                N.m18273ixm(str2);
                int iM21193jtfZsNJMlC2 = m21193jtfZsNJMlC(iM21193jtfZsNJMlC, str2.length());
                str2.getChars(0, str2.length(), this.f19851zyhKqkFVOX, iM21193jtfZsNJMlC2);
                i2 = iM21193jtfZsNJMlC2 + str2.length();
                this.f19850EcrQTnpuWeUzy = i2;
            } else {
                char[] cArr = this.f19851zyhKqkFVOX;
                cArr[iM21193jtfZsNJMlC] = '\\';
                cArr[iM21193jtfZsNJMlC + 1] = (char) b;
                i2 = iM21193jtfZsNJMlC + 2;
                this.f19850EcrQTnpuWeUzy = i2;
            }
            i++;
        }
        int iM21193jtfZsNJMlC3 = m21193jtfZsNJMlC(i2, 1);
        this.f19851zyhKqkFVOX[iM21193jtfZsNJMlC3] = '\"';
        this.f19850EcrQTnpuWeUzy = iM21193jtfZsNJMlC3 + 1;
    }

    @Override // com.dev47apps.obsdroidcam.A1
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo16919ixm(String str) {
        N.m18278jtfZsNJMlC(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        m21195oBRSAaY(length);
        str.getChars(0, str.length(), this.f19851zyhKqkFVOX, this.f19850EcrQTnpuWeUzy);
        this.f19850EcrQTnpuWeUzy += length;
    }

    @Override // com.dev47apps.obsdroidcam.A1
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo16920zyhKqkFVOX(char c) {
        m21195oBRSAaY(1);
        char[] cArr = this.f19851zyhKqkFVOX;
        int i = this.f19850EcrQTnpuWeUzy;
        this.f19850EcrQTnpuWeUzy = i + 1;
        cArr[i] = c;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m21193jtfZsNJMlC(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.f19851zyhKqkFVOX;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, AbstractC0218Fe.m17451EcrQTnpuWeUzy(i3, i * 2));
            N.m18281oBRSAaY(cArrCopyOf, "copyOf(this, newSize)");
            this.f19851zyhKqkFVOX = cArrCopyOf;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m21194qkFVOXoBRSAaY() {
        C1587m.f20799zyhKqkFVOX.m22579zyhKqkFVOX(this.f19851zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m21195oBRSAaY(int i) {
        m21193jtfZsNJMlC(this.f19850EcrQTnpuWeUzy, i);
    }
}
