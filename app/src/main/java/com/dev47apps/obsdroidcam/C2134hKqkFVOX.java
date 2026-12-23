package com.dev47apps.obsdroidcam;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗔Å㾅Ã㗜ÄㄱïჿÝႣh㾞ôᄸKⲥÏ㓰ÂⶳqმÍ㗍k㕛FᔀV㰂ç㧩O㽠ÕᠡØዋXⳟÞᔇöⱣÒ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2134hKqkFVOX implements InterfaceC0263Lb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentHashMap f22613EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1999vIEcrQ f22614zyhKqkFVOX;

    public C2134hKqkFVOX(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "compute");
        this.f22614zyhKqkFVOX = interfaceC1999vIEcrQ;
        this.f22613EcrQTnpuWeUzy = new ConcurrentHashMap();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0263Lb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo18020zyhKqkFVOX(F1 f1, List list) {
        Object objM17575EcrQTnpuWeUzy;
        Object objPutIfAbsent;
        N.m18278jtfZsNJMlC(f1, "key");
        N.m18278jtfZsNJMlC(list, "types");
        ConcurrentHashMap concurrentHashMap = this.f22613EcrQTnpuWeUzy;
        Class clsM16978zyhKqkFVOX = B1.m16978zyhKqkFVOX(f1);
        Object c0255Kb = concurrentHashMap.get(clsM16978zyhKqkFVOX);
        if (c0255Kb == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM16978zyhKqkFVOX, (c0255Kb = new C0255Kb()))) != null) {
            c0255Kb = objPutIfAbsent;
        }
        ConcurrentHashMap concurrentHashMap2 = ((C0255Kb) c0255Kb).f17162zyhKqkFVOX;
        Object obj = concurrentHashMap2.get(list);
        if (obj == null) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy((S1) this.f22614zyhKqkFVOX.invoke(f1, list));
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            C0227Gf c0227GfM17580zyhKqkFVOX = C0227Gf.m17580zyhKqkFVOX(objM17575EcrQTnpuWeUzy);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(list, c0227GfM17580zyhKqkFVOX);
            obj = objPutIfAbsent2 == null ? c0227GfM17580zyhKqkFVOX : objPutIfAbsent2;
        }
        N.m18281oBRSAaY(obj, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((C0227Gf) obj).m17584fZsNJMl();
    }
}
