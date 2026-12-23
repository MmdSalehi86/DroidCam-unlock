package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zabs {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Feature f25483EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ApiKey f25484zyhKqkFVOX;

    public /* synthetic */ zabs(ApiKey apiKey, Feature feature, zabr zabrVar) {
        this.f25484zyhKqkFVOX = apiKey;
        this.f25483EcrQTnpuWeUzy = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zabs)) {
            zabs zabsVar = (zabs) obj;
            if (Objects.m28473zyhKqkFVOX(this.f25484zyhKqkFVOX, zabsVar.f25484zyhKqkFVOX) && Objects.m28473zyhKqkFVOX(this.f25483EcrQTnpuWeUzy, zabsVar.f25483EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f25484zyhKqkFVOX, this.f25483EcrQTnpuWeUzy);
    }

    public final String toString() {
        return Objects.m28472ixm(this).m28474zyhKqkFVOX("key", this.f25484zyhKqkFVOX).m28474zyhKqkFVOX("feature", this.f25483EcrQTnpuWeUzy).toString();
    }
}
