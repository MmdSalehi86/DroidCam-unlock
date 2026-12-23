package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes2.dex */
public final class W4 extends C1773eUzyhKqkFVOX {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f18085zyhKqkFVOX;

    public W4(float f) {
        this.f18085zyhKqkFVOX = f - 0.001f;
    }

    @Override // com.dev47apps.obsdroidcam.C1773eUzyhKqkFVOX
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo18129EcrQTnpuWeUzy(float f, float f2, float f3, C1118qi c1118qi) {
        float fSqrt = (float) ((((double) this.f18085zyhKqkFVOX) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f18085zyhKqkFVOX, 2.0d) - Math.pow(fSqrt, 2.0d));
        c1118qi.m21235zyhKq(f2 - fSqrt, ((float) (-((((double) this.f18085zyhKqkFVOX) * Math.sqrt(2.0d)) - ((double) this.f18085zyhKqkFVOX)))) + fSqrt2);
        c1118qi.m21229qkFVOXoB(f2, (float) (-((((double) this.f18085zyhKqkFVOX) * Math.sqrt(2.0d)) - ((double) this.f18085zyhKqkFVOX))));
        c1118qi.m21229qkFVOXoB(f2 + fSqrt, ((float) (-((((double) this.f18085zyhKqkFVOX) * Math.sqrt(2.0d)) - ((double) this.f18085zyhKqkFVOX)))) + fSqrt2);
    }

    @Override // com.dev47apps.obsdroidcam.C1773eUzyhKqkFVOX
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo18130zyhKqkFVOX() {
        return true;
    }
}
