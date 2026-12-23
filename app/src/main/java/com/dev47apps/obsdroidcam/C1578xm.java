package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.HttpUrl;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ዬxḗm㡩Ëậëᠠἦ㕘ᐭḦ㒕㻡ᚐ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1578xm implements Serializable {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final C1578xm f20742RSAaY = new C1578xm(new int[0]);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f20743VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final transient int f20744EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int[] f20745hKqkFVOX;

    public C1578xm(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static C1578xm m22467zyhKqkFVOX(int[] iArr) {
        return iArr.length == 0 ? f20742RSAaY : new C1578xm(Arrays.copyOf(iArr, iArr.length));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static C1578xm m22468oBRSAaY() {
        return f20742RSAaY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1578xm)) {
            return false;
        }
        C1578xm c1578xm = (C1578xm) obj;
        if (m22470RSAaYb() != c1578xm.m22470RSAaYb()) {
            return false;
        }
        for (int i = 0; i < m22470RSAaYb(); i++) {
            if (m22469EcrQTnpuWeUzy(i) != c1578xm.m22469EcrQTnpuWeUzy(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iM18594lCixm = 1;
        for (int i = this.f20744EcrQTnpuWeUz; i < this.f20743VOXoBRSAa; i++) {
            iM18594lCixm = (iM18594lCixm * 31) + Q.m18594lCixm(this.f20745hKqkFVOX[i]);
        }
        return iM18594lCixm;
    }

    public String toString() {
        if (m22471ixm()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(m22470RSAaYb() * 5);
        sb.append('[');
        sb.append(this.f20745hKqkFVOX[this.f20744EcrQTnpuWeUz]);
        int i = this.f20744EcrQTnpuWeUz;
        while (true) {
            i++;
            if (i >= this.f20743VOXoBRSAa) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f20745hKqkFVOX[i]);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m22469EcrQTnpuWeUzy(int i) {
        AbstractC0342Vc.m19217puWeUzyhK(i, m22470RSAaYb());
        return this.f20745hKqkFVOX[this.f20744EcrQTnpuWeUz + i];
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m22470RSAaYb() {
        return this.f20743VOXoBRSAa - this.f20744EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m22471ixm() {
        return this.f20743VOXoBRSAa == this.f20744EcrQTnpuWeUz;
    }

    public C1578xm(int[] iArr, int i, int i2) {
        this.f20745hKqkFVOX = iArr;
        this.f20744EcrQTnpuWeUz = i;
        this.f20743VOXoBRSAa = i2;
    }
}
