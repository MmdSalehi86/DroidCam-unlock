package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgie extends zzgix {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final long f41071fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long f41072lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzgec f41073puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f41074jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Context f41075qkFVOXoBRSAaY;

    public zzgie(zzaxm zzaxmVar, zzght zzghtVar, Map map, Context context, zzgec zzgecVar, zzgdf zzgdfVar, zzgqh zzgqhVar) {
        super("xY3gDYg3ehHtRa/OArDkyuYqE4ANbddC+yAYvnChUVnwqVQ4d5eLbYgJUUNK/LyJ", "Ni/EfqOeHVEZXBaAYj8opGVmmXN/Fcivd07F+tESqqU=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(113));
        this.f41075qkFVOXoBRSAaY = context;
        this.f41074jtfZsNJMlC = map;
        this.f41073puWeUzyhK = zzgecVar;
        this.f41072lCixm = zzgdfVar.m36854bLdHgwGPDjtfZs();
        this.f41071fZsNJMl = zzgdfVar.m36834LdHgwGPDj();
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        zzaym zzaymVar;
        Object[] objArr = (Object[]) method.invoke("", this.f41075qkFVOXoBRSAaY, Integer.valueOf(this.f41073puWeUzyhK.ordinal()));
        objArr.getClass();
        String strM30551DjtfZsNJ = "E";
        try {
            InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) this.f41074jtfZsNJMlC.get("gs");
            if (interfaceFutureC0647g3 != null && ((Build.VERSION.SDK_INT < 31 || interfaceFutureC0647g3.isDone()) && (zzaymVar = (zzaym) interfaceFutureC0647g3.get(this.f41072lCixm, TimeUnit.MILLISECONDS)) != null && zzaymVar.m30551DjtfZsNJ().length() > 1)) {
                strM30551DjtfZsNJ = zzaymVar.m30551DjtfZsNJ();
            }
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused) {
        }
        if (strM30551DjtfZsNJ.equals("E")) {
            try {
                InterfaceFutureC0647g3 interfaceFutureC0647g4 = (InterfaceFutureC0647g3) this.f41074jtfZsNJMlC.get("ai");
                if (interfaceFutureC0647g4 != null) {
                    String str = (String) interfaceFutureC0647g4.get(this.f41071fZsNJMl, TimeUnit.MILLISECONDS);
                    if (!zzgua.m37410ixm(str)) {
                        strM30551DjtfZsNJ = str;
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused2) {
            }
        }
        Boolean bool = (Boolean) objArr[5];
        synchronized (zzaxmVar) {
            try {
                zzaxmVar.m30424fZsNJMl(((Long) objArr[0]).longValue());
                zzaxmVar.m30376lCixm((String) objArr[1]);
                zzaxmVar.m30406YbLdHgw((String) objArr[2]);
                zzaxmVar.m30380OXoBRS((String) objArr[3]);
                zzgzh zzgzhVarMo37663qkFVOXoBRSAaY = zzgzh.m37665DjtfZs().mo37663qkFVOXoBRSAaY();
                byte[] bArr = (byte[]) objArr[4];
                zzaxmVar.m30396zyhKq(zzgzhVarMo37663qkFVOXoBRSAaY.m37669puWeUzyhK(bArr, 0, bArr.length));
                zzaxmVar.m30428x9b5a29ab(strM30551DjtfZsNJ);
                if (bool != null) {
                    zzaxmVar.m30372fZsNJMlCixm(true != bool.booleanValue() ? 1 : 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
