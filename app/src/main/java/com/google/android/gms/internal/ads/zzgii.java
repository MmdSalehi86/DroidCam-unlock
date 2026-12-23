package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
final class zzgii extends zzgix {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Context f41086jtfZsNJMlC;

    public zzgii(zzaxm zzaxmVar, zzght zzghtVar, Context context, zzgqh zzgqhVar) {
        super("oPdLdhb7u3yhL0H4stSlq4J5+zu0hSfWU/8UAjsk/lyj10+V9FvGXbYfhf9vKrdX", "5RX+K+L/30Yl3K6xXlprdD5z7VBWrJlQaCLdeoJJHfI=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(115));
        this.f41086jtfZsNJMlC = context;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        int i = 1;
        Object[] objArr = (Object[]) method.invoke("", this.f41086jtfZsNJMlC);
        objArr.getClass();
        synchronized (zzaxmVar) {
            try {
                zzaxmVar.m30386LdHgwGPDjtfZ(((Integer) objArr[0]).intValue());
                zzaxmVar.m30370yhKqkFVOXoB(((Integer) objArr[1]).intValue());
                zzaxmVar.m30418Cixm(((Integer) objArr[2]).intValue());
                zzaxmVar.m30371hKqkFVOXoB(((Integer) objArr[3]).intValue());
                Boolean bool = (Boolean) objArr[4];
                if (bool == null) {
                    zzaxmVar.m30426oBRSAaYb(3);
                } else {
                    zzaxmVar.m30426oBRSAaYb(true != bool.booleanValue() ? 1 : 2);
                }
                Boolean bool2 = (Boolean) objArr[5];
                if (bool2 == null) {
                    zzaxmVar.m30382AaYbLdH(3);
                } else {
                    if (true == bool2.booleanValue()) {
                        i = 2;
                    }
                    zzaxmVar.m30382AaYbLdH(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
