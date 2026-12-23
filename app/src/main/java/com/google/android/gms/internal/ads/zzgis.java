package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgis extends zzgix {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Context f41111jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map f41112qkFVOXoBRSAaY;

    public zzgis(zzaxm zzaxmVar, zzght zzghtVar, Map map, Context context, zzgqh zzgqhVar) {
        super("LdJAK+tGLa5RtfoE4Vj1lf7WBx7tLt5NokheHxJZ8WRPF5i3vkHONYq7jawQpmfE", "i59R9TSjiUVrKRVh1QlIoomNztzQtHmvvEjkodMX8Xo=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(120));
        this.f41111jtfZsNJMlC = context;
        this.f41112qkFVOXoBRSAaY = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        Long lValueOf = -1L;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Long l = (Long) method.invoke("", this.f41111jtfZsNJMlC);
                if (l == null) {
                    throw null;
                }
                lValueOf = l;
            } else {
                InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) this.f41112qkFVOXoBRSAaY.get("gs");
                if (interfaceFutureC0647g3 != null && interfaceFutureC0647g3.isDone()) {
                    lValueOf = Long.valueOf(((zzaym) interfaceFutureC0647g3.get()).m30503lCixm());
                }
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        synchronized (zzaxmVar) {
            zzaxmVar.m30367vIEcrQTnpuWeU(lValueOf.longValue());
        }
    }
}
