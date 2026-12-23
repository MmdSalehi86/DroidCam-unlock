package com.dev47apps.obsdroidcam;

import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥻nᱞÌᵢpᥥuᎽWᢵõⴹeằUㄘÈᢌÉᚈÚ㬀zመû㰏y㢺ÅᑧÃ㻪ÄጛïểÝᴰhⳤô, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2308npuWeUzyh extends qkFVOXoBRSAa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f23057zyhKqkFVOX;

    public C2308npuWeUzyh(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f23057zyhKqkFVOX = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qkFVOXoBRSAa) {
            return this.f23057zyhKqkFVOX.equals(((qkFVOXoBRSAa) obj).mo23044ixm());
        }
        return false;
    }

    public int hashCode() {
        return this.f23057zyhKqkFVOX.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f23057zyhKqkFVOX + "}";
    }

    @Override // com.dev47apps.obsdroidcam.qkFVOXoBRSAa
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public List mo23044ixm() {
        return this.f23057zyhKqkFVOX;
    }
}
