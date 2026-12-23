package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzapg implements zzang {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f27856EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long[] f27857ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f27858zyhKqkFVOX;

    public zzapg(List list) {
        this.f27858zyhKqkFVOX = Collections.unmodifiableList(new ArrayList(list));
        int size = list.size();
        this.f27856EcrQTnpuWeUzy = new long[size + size];
        for (int i = 0; i < list.size(); i++) {
            zzaow zzaowVar = (zzaow) list.get(i);
            long[] jArr = this.f27856EcrQTnpuWeUzy;
            int i2 = i + i;
            jArr[i2] = zzaowVar.f27824EcrQTnpuWeUzy;
            jArr[i2 + 1] = zzaowVar.f27825ixm;
        }
        long[] jArr2 = this.f27856EcrQTnpuWeUzy;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f27857ixm = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.google.android.gms.internal.ads.zzang
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final long mo29768EcrQTnpuWeUzy(int i) {
        zzgtj.m37387zyhKqkFVOX(i >= 0);
        long[] jArr = this.f27857ixm;
        zzgtj.m37387zyhKqkFVOX(i < jArr.length);
        return jArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzang
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final List mo29769ixm(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            List list = this.f27858zyhKqkFVOX;
            if (i >= list.size()) {
                break;
            }
            long[] jArr = this.f27856EcrQTnpuWeUzy;
            int i2 = i + i;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                zzaow zzaowVar = (zzaow) list.get(i);
                zzcx zzcxVar = zzaowVar.f27826zyhKqkFVOX;
                if (zzcxVar.f35087oBRSAaY == -3.4028235E38f) {
                    arrayList2.add(zzaowVar);
                } else {
                    arrayList.add(zzcxVar);
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzapf
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return Long.compare(((zzaow) obj).f27824EcrQTnpuWeUzy, ((zzaow) obj2).f27824EcrQTnpuWeUzy);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            zzcw zzcwVarM33373zyhKqkFVOX = ((zzaow) arrayList2.get(i3)).f27826zyhKqkFVOX.m33373zyhKqkFVOX();
            zzcwVarM33373zyhKqkFVOX.m33341jtfZsNJMlC((-1) - i3, 1);
            arrayList.add(zzcwVarM33373zyhKqkFVOX.m33343OXoBRSAaYbL());
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzang
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo29770zyhKqkFVOX() {
        return this.f27857ixm.length;
    }
}
