package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgiy extends zzgix {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f41133jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgec f41134qkFVOXoBRSAaY;

    public zzgiy(zzaxm zzaxmVar, zzght zzghtVar, zzgec zzgecVar, Map map, zzgqh zzgqhVar) {
        super("XWXJTGd1s4KBDryg9VrXAlY4jSAcYHe04/o6OdELnmUPXEyQBHBmyyV+Jg4HZM6P", "cfM2dBB5yNtLTWMY73EdilHQtVEOY0O+uF0cubJKH2M=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(122));
        this.f41133jtfZsNJMlC = map;
        this.f41134qkFVOXoBRSAaY = zzgecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        Long[] lArr = new Long[9];
        Arrays.fill((Object[]) lArr, (Object) (-1L));
        Map map = this.f41133jtfZsNJMlC;
        lArr[0] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tcq"), -1L);
        lArr[1] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tpq"), -1L);
        lArr[2] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tcv"), -1L);
        lArr[3] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tpv"), -1L);
        lArr[4] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tchv"), -1L);
        lArr[5] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tphv"), -1L);
        lArr[6] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tcc"), -1L);
        lArr[7] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tpc"), -1L);
        lArr[8] = (Long) zzgtg.m37373zyhKqkFVOX((Long) map.get("tst"), -1L);
        for (int i = 0; i < 9; i++) {
            if (lArr[i] == null) {
                lArr[i] = -1L;
            }
        }
        Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(this.f41134qkFVOXoBRSAaY.ordinal()));
        lArr2.getClass();
        synchronized (zzaxmVar) {
            zzaxmVar.m30427jtfZsNJMl(lArr2[0].longValue());
            zzaxmVar.m30389tfZsNJ(lArr2[1].longValue());
            zzaxmVar.m30407EcrQTnpuWeUzyhK(lArr2[2].longValue());
            zzaxmVar.m30387puWeUzyh(lArr2[3].longValue());
            zzaxmVar.m30369RSAaYbLdHg(lArr2[4].longValue());
            zzaxmVar.m30390kFVOXoBRSAaY(lArr2[5].longValue());
            zzaxmVar.m30377xb13f1487(lArr2[6].longValue());
            zzaxmVar.m30420VOXoBRSAaYb(lArr2[7].longValue());
        }
    }
}
