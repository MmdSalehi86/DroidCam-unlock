package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzach {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f26351RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f26354jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f26355oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Comparator f26349qkFVOXoBRSAaY = new Comparator() { // from class: com.google.android.gms.internal.ads.zzacg
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((zzace) obj).f26345zyhKqkFVOX - ((zzace) obj2).f26345zyhKqkFVOX;
        }
    };

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Comparator f26348puWeUzyhK = new Comparator() { // from class: com.google.android.gms.internal.ads.zzacf
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return Float.compare(((zzace) obj).f26344ixm, ((zzace) obj2).f26344ixm);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzace[] f26350EcrQTnpuWeUzy = new zzace[5];

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f26353zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f26352ixm = -1;

    public zzach(int i) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29024EcrQTnpuWeUzy(int i, float f) {
        zzace zzaceVar;
        if (this.f26352ixm != 1) {
            Collections.sort(this.f26353zyhKqkFVOX, f26349qkFVOXoBRSAaY);
            this.f26352ixm = 1;
        }
        int i2 = this.f26354jtfZsNJMlC;
        if (i2 > 0) {
            zzace[] zzaceVarArr = this.f26350EcrQTnpuWeUzy;
            int i3 = i2 - 1;
            this.f26354jtfZsNJMlC = i3;
            zzaceVar = zzaceVarArr[i3];
        } else {
            zzaceVar = new zzace(null);
        }
        int i4 = this.f26351RSAaYb;
        this.f26351RSAaYb = i4 + 1;
        zzaceVar.f26345zyhKqkFVOX = i4;
        zzaceVar.f26343EcrQTnpuWeUzy = i;
        zzaceVar.f26344ixm = f;
        ArrayList arrayList = this.f26353zyhKqkFVOX;
        arrayList.add(zzaceVar);
        this.f26355oBRSAaY += i;
        while (true) {
            int i5 = this.f26355oBRSAaY;
            if (i5 <= 2000) {
                return;
            }
            int i6 = i5 - 2000;
            zzace zzaceVar2 = (zzace) arrayList.get(0);
            int i7 = zzaceVar2.f26343EcrQTnpuWeUzy;
            if (i7 <= i6) {
                this.f26355oBRSAaY -= i7;
                arrayList.remove(0);
                int i8 = this.f26354jtfZsNJMlC;
                if (i8 < 5) {
                    zzace[] zzaceVarArr2 = this.f26350EcrQTnpuWeUzy;
                    this.f26354jtfZsNJMlC = i8 + 1;
                    zzaceVarArr2[i8] = zzaceVar2;
                }
            } else {
                zzaceVar2.f26343EcrQTnpuWeUzy = i7 - i6;
                this.f26355oBRSAaY -= i6;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float m29025ixm(float f) {
        int i = 0;
        if (this.f26352ixm != 0) {
            Collections.sort(this.f26353zyhKqkFVOX, f26348puWeUzyhK);
            this.f26352ixm = 0;
        }
        float f2 = this.f26355oBRSAaY;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f26353zyhKqkFVOX;
            if (i >= arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((zzace) arrayList.get(arrayList.size() - 1)).f26344ixm;
            }
            float f3 = 0.5f * f2;
            zzace zzaceVar = (zzace) arrayList.get(i);
            i2 += zzaceVar.f26343EcrQTnpuWeUzy;
            if (i2 >= f3) {
                return zzaceVar.f26344ixm;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29026zyhKqkFVOX() {
        this.f26353zyhKqkFVOX.clear();
        this.f26352ixm = -1;
        this.f26351RSAaYb = 0;
        this.f26355oBRSAaY = 0;
    }
}
