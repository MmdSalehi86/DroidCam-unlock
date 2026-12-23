package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzms implements Map.Entry {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map.Entry f46639hKqkFVOX;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f46639hKqkFVOX.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzmu) this.f46639hKqkFVOX.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zznl) {
            return ((zzmu) this.f46639hKqkFVOX.getValue()).m43440zyhKqkFVOX((zznl) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzmu m43436zyhKqkFVOX() {
        return (zzmu) this.f46639hKqkFVOX.getValue();
    }
}
