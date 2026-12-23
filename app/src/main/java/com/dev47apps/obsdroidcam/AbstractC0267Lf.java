package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0267Lf {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Object m18036zyhKqkFVOX(int i, Object obj, InterfaceC2420ZsNJMlCixm interfaceC2420ZsNJMlCixm, InterfaceC0283Nf interfaceC0283Nf) {
        Object objApply;
        if (i < 1) {
            return interfaceC2420ZsNJMlCixm.apply(obj);
        }
        do {
            objApply = interfaceC2420ZsNJMlCixm.apply(obj);
            obj = interfaceC0283Nf.mo18308zyhKqkFVOX(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
