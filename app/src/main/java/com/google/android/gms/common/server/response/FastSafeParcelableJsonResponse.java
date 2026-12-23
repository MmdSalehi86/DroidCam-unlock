package com.google.android.gms.common.server.response;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        FastJsonResponse fastJsonResponse = (FastJsonResponse) obj;
        for (FastJsonResponse.Field field : mo28688zyhKqkFVOX().values()) {
            if (m28690oBRSAaY(field)) {
                if (!fastJsonResponse.m28690oBRSAaY(field) || !Objects.m28473zyhKqkFVOX(m28686EcrQTnpuWeUzy(field), fastJsonResponse.m28686EcrQTnpuWeUzy(field))) {
                    return false;
                }
            } else if (fastJsonResponse.m28690oBRSAaY(field)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (FastJsonResponse.Field field : mo28688zyhKqkFVOX().values()) {
            if (m28690oBRSAaY(field)) {
                iHashCode = (iHashCode * 31) + Preconditions.m28484qkFVOXoB(m28686EcrQTnpuWeUzy(field)).hashCode();
            }
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Object mo28687ixm(String str) {
        return null;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo28689jtfZsNJMlC(String str) {
        return false;
    }
}
