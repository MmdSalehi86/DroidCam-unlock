package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
final class zzgjc extends zzgix {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final DisplayMetrics f41161jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final View f41162qkFVOXoBRSAaY;

    public zzgjc(zzaxm zzaxmVar, zzght zzghtVar, DisplayMetrics displayMetrics, View view, zzgqh zzgqhVar) {
        super("vv376EC8RwpMxMmfATqMVweHyPhjqO5Qlm7WPZKD2npMq6jNCymiQXlS7PGFwNKe", "PixIPnnEkiaTW1Va/iznvLY8lrCk4xSlXLHjlbwwIbo=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(124));
        this.f41161jtfZsNJMlC = displayMetrics;
        this.f41162qkFVOXoBRSAaY = view;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) throws IllegalAccessException, InvocationTargetException {
        View view = this.f41162qkFVOXoBRSAaY;
        if (view == null) {
            return;
        }
        Object objInvoke = method.invoke("", this.f41161jtfZsNJMlC, view);
        objInvoke.getClass();
        Long[] lArr = (Long[]) objInvoke;
        zzayk zzaykVarM30485SAaYbLdH = zzayl.m30485SAaYbLdH();
        zzaykVarM30485SAaYbLdH.m30480XoBRSAaYbLdHgw(lArr[2].longValue());
        zzaykVarM30485SAaYbLdH.m30481eUzyhK(lArr[1].longValue());
        zzaykVarM30485SAaYbLdH.m30483YbLdHgw(lArr[0].longValue());
        zzaykVarM30485SAaYbLdH.m30482Cixm(lArr[3].longValue());
        zzaykVarM30485SAaYbLdH.m30479OXoBRS(lArr[4].longValue());
        zzaxmVar.m30414ixm((zzayl) zzaykVarM30485SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
    }
}
