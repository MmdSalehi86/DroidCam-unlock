package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfvh extends zzfvk {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zzfvh f40093RSAaY = new zzfvh();

    private zzfvh() {
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static zzfvh m36352lCixm() {
        return f40093RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzfvk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo36353EcrQTnpuWeUzy() {
        Iterator it = zzfvi.m36355zyhKqkFVOX().m36359jtfZsNJMlC().iterator();
        while (it.hasNext()) {
            View viewM36323lCixm = ((zzfuo) it.next()).m36323lCixm();
            if (viewM36323lCixm != null && viewM36323lCixm.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfvk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo36354ixm(boolean z) {
        Iterator it = zzfvi.m36355zyhKqkFVOX().m36361oBRSAaY().iterator();
        while (it.hasNext()) {
            ((zzfuo) it.next()).m36327qkFVOXoBRSAaY().m36419jtfZsNJMlC(z);
        }
    }
}
