package com.dev47apps.obsdroidcam;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0977nc {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.nc$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final Method f19614EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Method f19615ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final zyhKqkFVOX f19616zyhKqkFVOX = new zyhKqkFVOX();

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            N.m18273ixm(methods);
            int length = methods.length;
            int i = 0;
            while (true) {
                method = null;
                if (i >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i];
                if (N.m18265EcrQTnpuWeUzy(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    N.m18281oBRSAaY(parameterTypes, "getParameterTypes(...)");
                    if (N.m18265EcrQTnpuWeUzy(AbstractC1803YbLdHgwGPDjtf.m23625sNJMlCixm(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i++;
            }
            f19614EcrQTnpuWeUzy = method2;
            for (Method method3 : methods) {
                if (N.m18265EcrQTnpuWeUzy(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f19615ixm = method;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public AbstractC0186Be mo19603EcrQTnpuWeUzy() {
        return new NJMlCixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo19446zyhKqkFVOX(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        N.m18278jtfZsNJMlC(th, "cause");
        N.m18278jtfZsNJMlC(th2, "exception");
        Method method = zyhKqkFVOX.f19614EcrQTnpuWeUzy;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
