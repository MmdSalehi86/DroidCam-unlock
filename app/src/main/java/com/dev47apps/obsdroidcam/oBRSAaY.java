package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᶘÞⱾöㅴÒώä㸪oᶃB㗼íẇü㰨ÎᡎÔ㐰ýᒊR㷌SᲺAᶺÑἄa㹗ê㚟ãㆻæᘅY, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class oBRSAaY {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ crQTnpuWeUzyh m23779EcrQTnpuWeUzy(crQTnpuWeUzyh crqtnpuweuzyh, int i, EnumC2337Cixm enumC2337Cixm, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            enumC2337Cixm = EnumC2337Cixm.SUSPEND;
        }
        return jtfZsNJMl.m22692zyhKqkFVOX(crqtnpuweuzyh, i, enumC2337Cixm);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final crQTnpuWeUzyh m23780RSAaYb(crQTnpuWeUzyh crqtnpuweuzyh, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        m23781ixm(interfaceC2263LdHgwGPDjt);
        if (N.m18265EcrQTnpuWeUzy(interfaceC2263LdHgwGPDjt, C2230YbLdHgw.f22967hKqkFVOX)) {
            return crqtnpuweuzyh;
        }
        if (crqtnpuweuzyh instanceof InterfaceC2334bLdHgwGPDjtfZsNJM) {
            return InterfaceC2334bLdHgwGPDjtfZsNJM.zyhKqkFVOX.m25547zyhKqkFVOX((InterfaceC2334bLdHgwGPDjtfZsNJM) crqtnpuweuzyh, interfaceC2263LdHgwGPDjt, 0, null, 6, null);
        }
        return new C2482ixm(crqtnpuweuzyh, interfaceC2263LdHgwGPDjt, 0, null, 12, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m23781ixm(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        if (interfaceC2263LdHgwGPDjt.get(InterfaceC0912m0.f19512zyhKq) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + interfaceC2263LdHgwGPDjt).toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final crQTnpuWeUzyh m23782zyhKqkFVOX(crQTnpuWeUzyh crqtnpuweuzyh, int i, EnumC2337Cixm enumC2337Cixm) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && enumC2337Cixm != EnumC2337Cixm.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            enumC2337Cixm = EnumC2337Cixm.DROP_OLDEST;
            i = 0;
        }
        int i2 = i;
        EnumC2337Cixm enumC2337Cixm2 = enumC2337Cixm;
        if (crqtnpuweuzyh instanceof InterfaceC2334bLdHgwGPDjtfZsNJM) {
            return InterfaceC2334bLdHgwGPDjtfZsNJM.zyhKqkFVOX.m25547zyhKqkFVOX((InterfaceC2334bLdHgwGPDjtfZsNJM) crqtnpuweuzyh, null, i2, enumC2337Cixm2, 1, null);
        }
        return new C2482ixm(crqtnpuweuzyh, null, i2, enumC2337Cixm2, 2, null);
    }
}
