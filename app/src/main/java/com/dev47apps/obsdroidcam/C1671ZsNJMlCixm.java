package com.dev47apps.obsdroidcam;

import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘄà㢦Z㺷èኍÙồsㇻN㗺JᵸÀᦇðⲷMᵫéᏮú㸧l㭎þㆩùΉò㛑ÿყCᢄµᵡñ㦕åᑑi㓨xᑂmᯏË㮐ëᓋⵌぽᯜⱢᆽ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1671ZsNJMlCixm extends AbstractC1820vIEcrQ {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f20959EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f20960zyhKqkFVOX;

    public C1671ZsNJMlCixm(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f20960zyhKqkFVOX = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f20959EcrQTnpuWeUzy = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1820vIEcrQ) {
            AbstractC1820vIEcrQ abstractC1820vIEcrQ = (AbstractC1820vIEcrQ) obj;
            if (this.f20960zyhKqkFVOX.equals(abstractC1820vIEcrQ.mo22808ixm()) && this.f20959EcrQTnpuWeUzy.equals(abstractC1820vIEcrQ.mo22807EcrQTnpuWeUzy())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f20960zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ this.f20959EcrQTnpuWeUzy.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f20960zyhKqkFVOX + ", usedDates=" + this.f20959EcrQTnpuWeUzy + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1820vIEcrQ
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public List mo22807EcrQTnpuWeUzy() {
        return this.f20959EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1820vIEcrQ
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String mo22808ixm() {
        return this.f20960zyhKqkFVOX;
    }
}
