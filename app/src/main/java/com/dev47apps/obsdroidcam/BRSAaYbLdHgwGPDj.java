package com.dev47apps.obsdroidcam;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᡞB㙍íᶯüᬛÎ㦥Ô㜘ýỄR㔪SᡜA㟅ÑኜaᗐêᰄãῪæ㖆Y㜨Ðដb㷰ÓᗋL㣛dῌH㸮ìℽg㸯wḑáᎊGịPᛖD㙱j, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class BRSAaYbLdHgwGPDj implements InterfaceC0317Rh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentHashMap f21349EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f21350zyhKqkFVOX;

    public BRSAaYbLdHgwGPDj(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "compute");
        this.f21350zyhKqkFVOX = interfaceC1907DjtfZs;
        this.f21349EcrQTnpuWeUzy = new ConcurrentHashMap();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0317Rh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public S1 mo18715zyhKqkFVOX(F1 f1) {
        Object objPutIfAbsent;
        N.m18278jtfZsNJMlC(f1, "key");
        ConcurrentHashMap concurrentHashMap = this.f21349EcrQTnpuWeUzy;
        Class clsM16978zyhKqkFVOX = B1.m16978zyhKqkFVOX(f1);
        Object c2518hKqkFVOX = concurrentHashMap.get(clsM16978zyhKqkFVOX);
        if (c2518hKqkFVOX == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM16978zyhKqkFVOX, (c2518hKqkFVOX = new C2518hKqkFVOX((S1) this.f21350zyhKqkFVOX.invoke(f1))))) != null) {
            c2518hKqkFVOX = objPutIfAbsent;
        }
        return ((C2518hKqkFVOX) c2518hKqkFVOX).f23507zyhKqkFVOX;
    }
}
