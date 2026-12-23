package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyq extends zzguk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Iterator f41943VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ Set f41944RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ Set f41945LdHgwGPDjtfZsNJM;

    public zzgyq(zzgyr zzgyrVar, Set set, Set set2) {
        this.f41944RSAaY = set;
        this.f41945LdHgwGPDjtfZsNJM = set2;
        Objects.requireNonNull(zzgyrVar);
        this.f41943VOXoBRSAa = set.iterator();
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo37420EcrQTnpuWeUzy() {
        Set set;
        Object next;
        do {
            Iterator it = this.f41943VOXoBRSAa;
            if (!it.hasNext()) {
                m37421ixm();
                return null;
            }
            set = this.f41945LdHgwGPDjtfZsNJM;
            next = it.next();
        } while (!set.contains(next));
        return next;
    }
}
