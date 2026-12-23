package com.dev47apps.obsdroidcam;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.EcrQTnpuWeUzy;
import com.google.android.material.carousel.ixm;
import com.google.android.material.carousel.zyhKqkFVOX;

/* JADX INFO: loaded from: classes2.dex */
public final class K8 extends zyhKqkFVOX {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int[] f17153RSAaYb = {1};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f17154oBRSAaY = {1, 0};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f17155ixm = 0;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m17887lCixm(puWeUzyhKq puweuzyhkq, int i) {
        int iM23735oBRSAaY = puweuzyhkq.m23735oBRSAaY() - i;
        boolean z = iM23735oBRSAaY > 0 && (puweuzyhkq.f21607ixm > 0 || puweuzyhkq.f21606RSAaYb > 1);
        while (iM23735oBRSAaY > 0) {
            int i2 = puweuzyhkq.f21607ixm;
            if (i2 > 0) {
                puweuzyhkq.f21607ixm = i2 - 1;
            } else {
                int i3 = puweuzyhkq.f21606RSAaYb;
                if (i3 > 1) {
                    puweuzyhkq.f21606RSAaYb = i3 - 1;
                }
            }
            iM23735oBRSAaY--;
        }
        return z;
    }

    @Override // com.google.android.material.carousel.zyhKqkFVOX
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean mo17888puWeUzyhK(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, int i) {
        if (i >= this.f17155ixm || interfaceC1995aYbLdHgw.m24431jtfZsNJMlC() < this.f17155ixm) {
            return i >= this.f17155ixm && interfaceC1995aYbLdHgw.m24431jtfZsNJMlC() < this.f17155ixm;
        }
        return true;
    }

    @Override // com.google.android.material.carousel.zyhKqkFVOX
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ixm mo17889qkFVOXoBRSAaY(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, View view) {
        boolean z;
        int iMo24429EcrQTnpuWeUzy = interfaceC1995aYbLdHgw.mo24429EcrQTnpuWeUzy();
        if (interfaceC1995aYbLdHgw.mo24432qkFVOXoBRSAaY()) {
            iMo24429EcrQTnpuWeUzy = interfaceC1995aYbLdHgw.mo24430zyhKqkFVOX();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC1995aYbLdHgw.mo24432qkFVOXoBRSAaY()) {
            f = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fM46031RSAaYb = m46031RSAaYb() + f;
        float fMax = Math.max(m46032ixm() + f, fM46031RSAaYb);
        float f2 = iMo24429EcrQTnpuWeUzy;
        float fMin = Math.min(measuredHeight + f, f2);
        float fM4521zyhKqkFVOX = MathUtils.m4521zyhKqkFVOX((measuredHeight / 3.0f) + f, fM46031RSAaYb + f, fMax + f);
        float f3 = (fMin + fM4521zyhKqkFVOX) / 2.0f;
        int[] iArrM46030zyhKqkFVOX = f17153RSAaYb;
        float f4 = 2.0f * fM46031RSAaYb;
        if (f2 <= f4) {
            iArrM46030zyhKqkFVOX = new int[]{0};
        }
        int[] iArrM46030zyhKqkFVOX2 = f17154oBRSAaY;
        if (interfaceC1995aYbLdHgw.mo24433oBRSAaY() == 1) {
            iArrM46030zyhKqkFVOX = zyhKqkFVOX.m46030zyhKqkFVOX(iArrM46030zyhKqkFVOX);
            iArrM46030zyhKqkFVOX2 = zyhKqkFVOX.m46030zyhKqkFVOX(iArrM46030zyhKqkFVOX2);
        }
        int[] iArr = iArrM46030zyhKqkFVOX2;
        int[] iArr2 = iArrM46030zyhKqkFVOX;
        float f5 = f;
        int iMax = (int) Math.max(1.0d, Math.floor(((f2 - (EcrQTnpuWeUzy.m45971lCixm(iArr) * f3)) - (EcrQTnpuWeUzy.m45971lCixm(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f2 / fMin);
        int i = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = iCeil - i2;
        }
        puWeUzyhKq puweuzyhkqM23729ixm = puWeUzyhKq.m23729ixm(f2, fM4521zyhKqkFVOX, fM46031RSAaYb, fMax, iArr2, f3, iArr, fMin, iArr3);
        this.f17155ixm = puweuzyhkqM23729ixm.m23735oBRSAaY();
        boolean zM17887lCixm = m17887lCixm(puweuzyhkqM23729ixm, interfaceC1995aYbLdHgw.m24431jtfZsNJMlC());
        int i3 = puweuzyhkqM23729ixm.f21606RSAaYb;
        if (i3 == 0 && puweuzyhkqM23729ixm.f21607ixm == 0 && f2 > f4) {
            puweuzyhkqM23729ixm.f21607ixm = 1;
            z = true;
        } else {
            z = zM17887lCixm;
        }
        if (z) {
            puweuzyhkqM23729ixm = puWeUzyhKq.m23729ixm(f2, fM4521zyhKqkFVOX, fM46031RSAaYb, fMax, new int[]{puweuzyhkqM23729ixm.f21607ixm}, f3, new int[]{i3}, fMin, new int[]{puweuzyhkqM23729ixm.f21611qkFVOXoBRSAaY});
        }
        return EcrQTnpuWeUzy.m45969RSAaYb(view.getContext(), f5, iMo24429EcrQTnpuWeUzy, puweuzyhkqM23729ixm, interfaceC1995aYbLdHgw.mo24433oBRSAaY());
    }
}
