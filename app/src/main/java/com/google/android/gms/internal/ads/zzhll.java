package com.google.android.gms.internal.ads;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
final class zzhll extends Number {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f42546hKqkFVOX;

    public zzhll(String str) {
        this.f42546hKqkFVOX = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f42546hKqkFVOX);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhll) {
            return this.f42546hKqkFVOX.equals(((zzhll) obj).f42546hKqkFVOX);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f42546hKqkFVOX);
    }

    public final int hashCode() {
        return this.f42546hKqkFVOX.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f42546hKqkFVOX);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f42546hKqkFVOX);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f42546hKqkFVOX).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f42546hKqkFVOX);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f42546hKqkFVOX).longValue();
        }
    }

    public final String toString() {
        return this.f42546hKqkFVOX;
    }
}
