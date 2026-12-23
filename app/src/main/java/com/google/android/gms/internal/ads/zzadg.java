package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadg extends Surface {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int f26462RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean f26463LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f26464VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzadf f26465EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f26466hKqkFVOX;

    public /* synthetic */ zzadg(zzadf zzadfVar, SurfaceTexture surfaceTexture, boolean z, byte[] bArr) {
        super(surfaceTexture);
        this.f26465EcrQTnpuWeUz = zzadfVar;
        this.f26466hKqkFVOX = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzadg m29170EcrQTnpuWeUzy(Context context, boolean z) {
        boolean z2 = true;
        if (z && !m29171zyhKqkFVOX(context)) {
            z2 = false;
        }
        zzgtj.m37382lCixm(z2);
        return new zzadf().m29169zyhKqkFVOX(z ? f26462RSAaY : 0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static synchronized boolean m29171zyhKqkFVOX(Context context) {
        int i;
        if (!f26463LdHgwGPDjtfZsNJM) {
            try {
                if (zzdx.m34339zyhKqkFVOX(context)) {
                    i = zzdx.m34336EcrQTnpuWeUzy() ? 1 : 2;
                } else {
                    i = 0;
                }
            } catch (zzdw e) {
                zzeg.m34742oBRSAaY("PlaceholderSurface", "Failed to determine secure mode due to GL error: ".concat(String.valueOf(e.getMessage())));
            }
            f26462RSAaY = i;
            f26463LdHgwGPDjtfZsNJM = true;
        }
        return f26462RSAaY != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        zzadf zzadfVar = this.f26465EcrQTnpuWeUz;
        synchronized (zzadfVar) {
            try {
                if (!this.f26464VOXoBRSAa) {
                    zzadfVar.m29168EcrQTnpuWeUzy();
                    this.f26464VOXoBRSAa = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
