package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzm extends zzj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final WeakReference f26086VOXoBRSAa = new WeakReference(null);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public WeakReference f26087EcrQTnpuWeUz;

    public zzm(byte[] bArr) {
        super(bArr);
        this.f26087EcrQTnpuWeUz = f26086VOXoBRSAa;
    }

    @Override // com.google.android.gms.common.zzj
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final byte[] mo28807DjtfZsNJ() {
        byte[] bArrMo28805ZsNJMlCi;
        synchronized (this) {
            try {
                bArrMo28805ZsNJMlCi = (byte[]) this.f26087EcrQTnpuWeUz.get();
                if (bArrMo28805ZsNJMlCi == null) {
                    bArrMo28805ZsNJMlCi = mo28805ZsNJMlCi();
                    this.f26087EcrQTnpuWeUz = new WeakReference(bArrMo28805ZsNJMlCi);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrMo28805ZsNJMlCi;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i */
    public abstract byte[] mo28805ZsNJMlCi();
}
