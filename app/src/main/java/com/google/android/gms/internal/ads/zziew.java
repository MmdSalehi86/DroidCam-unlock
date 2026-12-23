package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zziew implements Map.Entry {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map.Entry f43494hKqkFVOX;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f43494hKqkFVOX.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zziey zzieyVar = (zziey) this.f43494hKqkFVOX.getValue();
        if (zzieyVar == null) {
            return null;
        }
        zzieyVar.m39657RSAaYb(null);
        return zzieyVar.f43498zyhKqkFVOX;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzifp) {
            return ((zziey) this.f43494hKqkFVOX.getValue()).m39659zyhKqkFVOX((zzifp) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zziey m39655zyhKqkFVOX() {
        return (zziey) this.f43494hKqkFVOX.getValue();
    }
}
