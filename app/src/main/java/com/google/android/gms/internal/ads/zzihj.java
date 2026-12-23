package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.K1;
import com.dev47apps.obsdroidcam.N;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihj implements Map, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f43623hKqkFVOX;

    public zzihj(Map map) {
        N.m18278jtfZsNJMlC(map, "delegate");
        this.f43623hKqkFVOX = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f43623hKqkFVOX.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f43623hKqkFVOX.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return new zzihn(this.f43623hKqkFVOX.entrySet());
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return N.m18265EcrQTnpuWeUzy(this.f43623hKqkFVOX, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f43623hKqkFVOX.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f43623hKqkFVOX.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f43623hKqkFVOX.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return new zzihp(this.f43623hKqkFVOX.keySet());
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return this.f43623hKqkFVOX.size();
    }

    public final String toString() {
        return this.f43623hKqkFVOX.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return new zzihk(this.f43623hKqkFVOX.values());
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
