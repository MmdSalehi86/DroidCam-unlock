package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzanm implements zzagb {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final SparseArray f27585VOXoBRSAa = new SparseArray();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f27586RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzanj f27587EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzagb f27588hKqkFVOX;

    public zzanm(zzagb zzagbVar, zzanj zzanjVar) {
        this.f27588hKqkFVOX = zzagbVar;
        this.f27587EcrQTnpuWeUz = zzanjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzahk mo29410EcrQTnpuWeUzy(int i, int i2) {
        if (i2 != 3 && i2 != 5) {
            this.f27586RSAaY = true;
        }
        if (i2 != 3) {
            return this.f27588hKqkFVOX.mo29410EcrQTnpuWeUzy(i, i2);
        }
        SparseArray sparseArray = this.f27585VOXoBRSAa;
        zzano zzanoVar = (zzano) sparseArray.get(i);
        if (zzanoVar != null) {
            return zzanoVar;
        }
        zzano zzanoVar2 = new zzano(this.f27588hKqkFVOX.mo29410EcrQTnpuWeUzy(i, 3), this.f27587EcrQTnpuWeUz);
        sparseArray.put(i, zzanoVar2);
        return zzanoVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo29411VOXoBRSAa() {
        this.f27588hKqkFVOX.mo29411VOXoBRSAa();
        if (!this.f27586RSAaY) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f27585VOXoBRSAa;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zzano) sparseArray.valueAt(i)).m29775zyhKqkFVOX(true);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29412puWeUzyhK(zzahb zzahbVar) {
        this.f27588hKqkFVOX.mo29412puWeUzyhK(zzahbVar);
    }
}
