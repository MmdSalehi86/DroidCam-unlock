package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdw implements zzbeq {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f31412VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f31413RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object f31414EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f31415hKqkFVOX;

    public zzcdw(Context context, String str) {
        this.f31415hKqkFVOX = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f31412VOXoBRSAa = str;
        this.f31413RSAaY = false;
        this.f31414EcrQTnpuWeUz = new Object();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m32188EcrQTnpuWeUzy() {
        return this.f31412VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32189zyhKqkFVOX(boolean z) {
        zzcdz zzcdzVarM27394RSAaYb = com.google.android.gms.ads.internal.zzt.m27394RSAaYb();
        Context context = this.f31415hKqkFVOX;
        if (zzcdzVarM27394RSAaYb.m32206zyhKqkFVOX(context)) {
            synchronized (this.f31414EcrQTnpuWeUz) {
                try {
                    if (this.f31413RSAaY == z) {
                        return;
                    }
                    this.f31413RSAaY = z;
                    String str = this.f31412VOXoBRSAa;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.f31413RSAaY) {
                        com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32194RSAaYb(context, str);
                    } else {
                        com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32213oBRSAaY(context, str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final void mo30929fZsNJMl(zzbep zzbepVar) {
        m32189zyhKqkFVOX(zzbepVar.f29171fZsNJMl);
    }
}
