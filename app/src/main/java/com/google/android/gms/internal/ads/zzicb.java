package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzicb extends zzibm {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzicb f43285zyhKqkFVOX = new zzicb();

    private zzicb() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m39227zyhKqkFVOX(zzicf zzicfVar, zzibg zzibgVar) {
        if (zzibgVar == null || (zzibgVar instanceof zzibh)) {
            zzicfVar.m39259RSAaY();
            return;
        }
        if (zzibgVar instanceof zzibk) {
            zzibk zzibkVarM39200qkFVOXoBRSAaY = zzibgVar.m39200qkFVOXoBRSAaY();
            if (zzibkVarM39200qkFVOXoBRSAaY.zzc()) {
                zzicfVar.m39257VOXoBRSAa(zzibkVarM39200qkFVOXoBRSAaY.m39209qkFVOXoB());
                return;
            } else if (zzibkVarM39200qkFVOXoBRSAaY.m39210zyhKqkFVOX()) {
                zzicfVar.m39265EcrQTnpuWeUz(zzibkVarM39200qkFVOXoBRSAaY.m39206DjtfZs());
                return;
            } else {
                zzicfVar.m39268YbLdHgwGPDjtfZsN(zzibkVarM39200qkFVOXoBRSAaY.mo39196ixm());
                return;
            }
        }
        if (zzibgVar instanceof zzibf) {
            zzicfVar.m39264ixm();
            Iterator it = zzibgVar.m39199jtfZsNJMlC().iterator();
            while (it.hasNext()) {
                m39227zyhKqkFVOX(zzicfVar, (zzibg) it.next());
            }
            zzicfVar.m39252RSAaYb();
            return;
        }
        if (!(zzibgVar instanceof zzibi)) {
            throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(zzibgVar.getClass())));
        }
        zzicfVar.m39269oBRSAaY();
        for (Map.Entry entry : zzibgVar.m39198RSAaYb().m39203qkFVOXoB()) {
            zzicfVar.m39253fZsNJMl((String) entry.getKey());
            m39227zyhKqkFVOX(zzicfVar, (zzibg) entry.getValue());
        }
        zzicfVar.m39256lCixm();
    }
}
