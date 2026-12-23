package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxb extends zzguk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ Iterator f41894VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgtk f41895RSAaY;

    public zzgxb(Iterator it, zzgtk zzgtkVar) {
        this.f41894VOXoBRSAa = it;
        this.f41895RSAaY = zzgtkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo37420EcrQTnpuWeUzy() {
        zzgtk zzgtkVar;
        Object next;
        do {
            Iterator it = this.f41894VOXoBRSAa;
            if (!it.hasNext()) {
                m37421ixm();
                return null;
            }
            zzgtkVar = this.f41895RSAaY;
            next = it.next();
        } while (!zzgtkVar.mo28890RSAaYb(next));
        return next;
    }
}
