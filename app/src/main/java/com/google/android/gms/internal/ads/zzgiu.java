package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgiu extends zzgix {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Long f41118lCixm = -1L;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Map f41119puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgec f41120jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Context f41121qkFVOXoBRSAaY;

    public zzgiu(zzaxm zzaxmVar, zzght zzghtVar, zzgec zzgecVar, Context context, Map map, zzgqh zzgqhVar) {
        super("l+kgGKMz/Iv8su4g8cwY9wke7SfZsr0faZH/ngMWgPU8rl0NeXLqH/yGmwd3VO0X", "i+H002K9niN4AH5EysFvLiWEIE/4786FSVH14vFL1Is=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(121));
        this.f41120jtfZsNJMlC = zzgecVar;
        this.f41121qkFVOXoBRSAaY = context;
        this.f41119puWeUzyhK = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        zzgec zzgecVar = this.f41120jtfZsNJMlC;
        Object[] objArr = (Object[]) method.invoke("", Integer.valueOf(zzgecVar.ordinal()), this.f41121qkFVOXoBRSAaY, zzgtg.m37373zyhKqkFVOX(this.f41119puWeUzyhK.get("up"), Boolean.TRUE));
        objArr.getClass();
        synchronized (zzaxmVar) {
            try {
                if (zzgecVar == zzgec.QUERY) {
                    Object obj = objArr[0];
                    Long l = f41118lCixm;
                    zzaxmVar.m30385JMlC(((Long) zzgtg.m37373zyhKqkFVOX(obj, l)).longValue());
                    zzaxmVar.m30411qkFVOXoBRSAaY(((Long) zzgtg.m37373zyhKqkFVOX(objArr[1], l)).longValue());
                }
                zzaxmVar.m30419bLdHgwGPDjtfZs(((Long) objArr[2]).longValue());
                zzaxmVar.m30404YbLdHgwG(((Long) objArr[3]).longValue());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
