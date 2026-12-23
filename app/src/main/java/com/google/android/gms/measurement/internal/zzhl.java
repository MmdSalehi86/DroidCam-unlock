package com.google.android.gms.measurement.internal;

import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhl extends LruCache {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zzhs f48183fZsNJMl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhl(zzhs zzhsVar, int i) {
        super(20);
        Objects.requireNonNull(zzhsVar);
        this.f48183fZsNJMl = zzhsVar;
    }

    @Override // androidx.collection.LruCache
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo2029zyhKqkFVOX(Object obj) {
        String str = (String) obj;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        return this.f48183fZsNJMl.m45078RSAaYbLdHgwGP(str);
    }
}
