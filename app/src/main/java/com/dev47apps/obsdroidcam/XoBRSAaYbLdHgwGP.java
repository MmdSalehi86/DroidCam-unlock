package com.dev47apps.obsdroidcam;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᆩØ㤰XᚌÞᇣöᗒÒᬞäⶋo㡥BႷí㙣üⳊÎ㞷Ô㭚ý㤫R㯉S㴻AⅥÑ㫏aᘘêữã㩳æᗈY㗨ÐᔠbⴊÓផL㖎dᠫHᅂìᅪg㩦wᑼá㝗GᤌP, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class XoBRSAaYbLdHgwGP {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC2153hKqkFVOXoB m22232EcrQTnpuWeUzy(AbstractC1624fZsNJMlCixm abstractC1624fZsNJMlCixm) {
        return (InterfaceC2153hKqkFVOXoB) abstractC1624fZsNJMlCixm.getClass().getAnnotation(InterfaceC2153hKqkFVOXoB.class);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final StackTraceElement m22233RSAaYb(AbstractC1624fZsNJMlCixm abstractC1624fZsNJMlCixm) {
        String strC;
        N.m18278jtfZsNJMlC(abstractC1624fZsNJMlCixm, "<this>");
        InterfaceC2153hKqkFVOXoB interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy = m22232EcrQTnpuWeUzy(abstractC1624fZsNJMlCixm);
        if (interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy == null) {
            return null;
        }
        m22235zyhKqkFVOX(1, interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.v());
        int iM22234ixm = m22234ixm(abstractC1624fZsNJMlCixm);
        int i = iM22234ixm < 0 ? -1 : interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.l()[iM22234ixm];
        String strM22007EcrQTnpuWeUzy = C1505z8.f20399zyhKqkFVOX.m22007EcrQTnpuWeUzy(abstractC1624fZsNJMlCixm);
        if (strM22007EcrQTnpuWeUzy == null) {
            strC = interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.c();
        } else {
            strC = strM22007EcrQTnpuWeUzy + '/' + interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.c();
        }
        return new StackTraceElement(strC, interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.m(), interfaceC2153hKqkFVOXoBM22232EcrQTnpuWeUzy.f(), i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m22234ixm(AbstractC1624fZsNJMlCixm abstractC1624fZsNJMlCixm) {
        try {
            Field declaredField = abstractC1624fZsNJMlCixm.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC1624fZsNJMlCixm);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m22235zyhKqkFVOX(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }
}
