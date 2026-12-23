package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC2510EcrQTnpu;
import com.dev47apps.obsdroidcam.K1;
import com.dev47apps.obsdroidcam.N;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public class zzihk implements Collection, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Collection f43624hKqkFVOX;

    public zzihk(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "delegate");
        this.f43624hKqkFVOX = collection;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f43624hKqkFVOX.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        return this.f43624hKqkFVOX.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f43624hKqkFVOX.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new zzihl(this.f43624hKqkFVOX.iterator());
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return this.f43624hKqkFVOX.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC2510EcrQTnpu.m25934zyhKqkFVOX(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        return AbstractC2510EcrQTnpu.m25933EcrQTnpuWeUzy(this, objArr);
    }
}
