package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcv extends zzbdf {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Context f29102lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public List f29103puWeUzyhK;

    public zzbcv(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, Context context) {
        super(zzbbsVar, "XXF2CX++qjQzFfJDmqd+84h356GlStFLqQSTRbbce/csPkd7M5mpQw1l7igXWffL", "FGCYjW2JaOcRH3mqSkgHIxbWzEwOVje6sx286yuA1xM=", zzaxmVar, i, 31);
        this.f29103puWeUzyhK = null;
        this.f29102lCixm = context;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        zzaxm zzaxmVar = this.f29126RSAaYb;
        zzaxmVar.m30385JMlC(-1L);
        zzaxmVar.m30411qkFVOXoBRSAaY(-1L);
        Context contextM30738EcrQTnpuWeUzy = this.f29102lCixm;
        if (contextM30738EcrQTnpuWeUzy == null) {
            contextM30738EcrQTnpuWeUzy = this.f29128zyhKqkFVOX.m30738EcrQTnpuWeUzy();
        }
        if (this.f29103puWeUzyhK == null) {
            this.f29103puWeUzyhK = (List) this.f29131oBRSAaY.invoke(null, contextM30738EcrQTnpuWeUzy);
        }
        List list = this.f29103puWeUzyhK;
        if (list == null || list.size() != 2) {
            return;
        }
        synchronized (zzaxmVar) {
            zzaxmVar.m30385JMlC(((Long) this.f29103puWeUzyhK.get(0)).longValue());
            zzaxmVar.m30411qkFVOXoBRSAaY(((Long) this.f29103puWeUzyhK.get(1)).longValue());
        }
    }
}
