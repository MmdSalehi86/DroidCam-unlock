package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzoz;
import com.google.android.gms.internal.consent_sdk.zzpa;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzpa<MessageType extends zzpa<MessageType, BuilderType>, BuilderType extends zzoz<MessageType, BuilderType>> implements zzrq {
    protected int zza = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41795EcrQTnpuWeUzy(OutputStream outputStream) {
        int iMo41949zyhKq = mo41949zyhKq();
        Logger logger = zzpv.f45769EcrQTnpuWeUzy;
        if (iMo41949zyhKq > 4096) {
            iMo41949zyhKq = 4096;
        }
        zzpt zzptVar = new zzpt(outputStream, iMo41949zyhKq);
        mo41948zyhKqkFVOX(zzptVar);
        zzptVar.mo41836puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzpm mo41796fZsNJMl() {
        try {
            int iMo41949zyhKq = mo41949zyhKq();
            zzpm zzpmVar = zzpm.f45755EcrQTnpuWeUz;
            byte[] bArr = new byte[iMo41949zyhKq];
            Logger logger = zzpv.f45769EcrQTnpuWeUzy;
            zzpr zzprVar = new zzpr(bArr, 0, iMo41949zyhKq);
            mo41948zyhKqkFVOX(zzprVar);
            if (zzprVar.mo41817DjtfZs() == 0) {
                return new zzpk(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int mo41797ixm(zzsa zzsaVar) {
        throw null;
    }
}
