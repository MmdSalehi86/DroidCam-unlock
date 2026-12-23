package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajf extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f27006EcrQTnpuWeUzy;

    public zzajf(String str, byte[] bArr) {
        super(str);
        this.f27006EcrQTnpuWeUzy = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajf.class == obj.getClass()) {
            zzajf zzajfVar = (zzajf) obj;
            if (this.f27030zyhKqkFVOX.equals(zzajfVar.f27030zyhKqkFVOX) && Arrays.equals(this.f27006EcrQTnpuWeUzy, zzajfVar.f27006EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f27030zyhKqkFVOX.hashCode() + 527) * 31) + Arrays.hashCode(this.f27006EcrQTnpuWeUzy);
    }
}
