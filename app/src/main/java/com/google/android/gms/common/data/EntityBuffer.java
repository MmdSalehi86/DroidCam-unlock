package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ArrayList f25632VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f25633EcrQTnpuWeUz;

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final Object get(int i) {
        int iIntValue;
        int iIntValue2;
        m28345OXoBRS();
        int iM28348OXoBRSAa = m28348OXoBRSAa(i);
        int i2 = 0;
        if (i >= 0 && i != this.f25632VOXoBRSAa.size()) {
            if (i == this.f25632VOXoBRSAa.size() - 1) {
                iIntValue = ((DataHolder) Preconditions.m28484qkFVOXoB(this.f25603hKqkFVOX)).getCount();
                iIntValue2 = ((Integer) this.f25632VOXoBRSAa.get(i)).intValue();
            } else {
                iIntValue = ((Integer) this.f25632VOXoBRSAa.get(i + 1)).intValue();
                iIntValue2 = ((Integer) this.f25632VOXoBRSAa.get(i)).intValue();
            }
            int i3 = iIntValue - iIntValue2;
            if (i3 == 1) {
                int iM28348OXoBRSAa2 = m28348OXoBRSAa(i);
                int iM28341qkFVOXoB = ((DataHolder) Preconditions.m28484qkFVOXoB(this.f25603hKqkFVOX)).m28341qkFVOXoB(iM28348OXoBRSAa2);
                String strM28344RSAaYb = m28344RSAaYb();
                if (strM28344RSAaYb == null || this.f25603hKqkFVOX.m28340xm(strM28344RSAaYb, iM28348OXoBRSAa2, iM28341qkFVOXoB) != null) {
                    i2 = 1;
                }
            } else {
                i2 = i3;
            }
        }
        return m28346VOXoBRSAa(iM28348OXoBRSAa, i2);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        m28345OXoBRS();
        return this.f25632VOXoBRSAa.size();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String m28344RSAaYb() {
        return null;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m28345OXoBRS() {
        synchronized (this) {
            try {
                if (!this.f25633EcrQTnpuWeUz) {
                    int count = ((DataHolder) Preconditions.m28484qkFVOXoB(this.f25603hKqkFVOX)).getCount();
                    ArrayList arrayList = new ArrayList();
                    this.f25632VOXoBRSAa = arrayList;
                    if (count > 0) {
                        arrayList.add(0);
                        String strM28347ZsNJMlCixm = m28347ZsNJMlCixm();
                        String strM28340xm = this.f25603hKqkFVOX.m28340xm(strM28347ZsNJMlCixm, 0, this.f25603hKqkFVOX.m28341qkFVOXoB(0));
                        for (int i = 1; i < count; i++) {
                            int iM28341qkFVOXoB = this.f25603hKqkFVOX.m28341qkFVOXoB(i);
                            String strM28340xm2 = this.f25603hKqkFVOX.m28340xm(strM28347ZsNJMlCixm, i, iM28341qkFVOXoB);
                            if (strM28340xm2 == null) {
                                throw new NullPointerException("Missing value for markerColumn: " + strM28347ZsNJMlCixm + ", at row: " + i + ", for window: " + iM28341qkFVOXoB);
                            }
                            if (!strM28340xm2.equals(strM28340xm)) {
                                this.f25632VOXoBRSAa.add(Integer.valueOf(i));
                                strM28340xm = strM28340xm2;
                            }
                        }
                    }
                    this.f25633EcrQTnpuWeUz = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public abstract Object m28346VOXoBRSAa(int i, int i2);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public abstract String m28347ZsNJMlCixm();

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final int m28348OXoBRSAa(int i) {
        if (i >= 0 && i < this.f25632VOXoBRSAa.size()) {
            return ((Integer) this.f25632VOXoBRSAa.get(i)).intValue();
        }
        throw new IllegalArgumentException("Position " + i + " is out of bounds for this buffer");
    }
}
