package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcf extends zzbdf {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zzbdg f29080lCixm = new zzbdg();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Context f29081puWeUzyhK;

    public zzbcf(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, Context context) {
        super(zzbbsVar, "00Zqkn2vthPYFLR6iH1rsdxNkw6KyQ/MlAMxaONveqkDgXIjpGg039P2HSigYq2Q", "KTJvuGh/PMe9EapQHUkRl8FZKF5qWyAzLDZ/DWV/log=", zzaxmVar, i, 29);
        this.f29081puWeUzyhK = context;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        this.f29126RSAaYb.m30396zyhKq("E");
        Context context = this.f29081puWeUzyhK;
        AtomicReference atomicReferenceM30820zyhKqkFVOX = f29080lCixm.m30820zyhKqkFVOX(context.getPackageName());
        if (atomicReferenceM30820zyhKqkFVOX.get() == null) {
            synchronized (atomicReferenceM30820zyhKqkFVOX) {
                try {
                    if (atomicReferenceM30820zyhKqkFVOX.get() == null) {
                        atomicReferenceM30820zyhKqkFVOX.set((String) this.f29131oBRSAaY.invoke(null, context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = (String) atomicReferenceM30820zyhKqkFVOX.get();
        zzaxm zzaxmVar = this.f29126RSAaYb;
        synchronized (zzaxmVar) {
            zzaxmVar.m30396zyhKq(zzazi.m30637zyhKqkFVOX(str.getBytes(), true));
        }
    }
}
