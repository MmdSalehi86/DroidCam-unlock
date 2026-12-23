package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzibo extends Number {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f43252hKqkFVOX;

    public zzibo(String str) {
        this.f43252hKqkFVOX = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f43252hKqkFVOX);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzibo) {
            return this.f43252hKqkFVOX.equals(((zzibo) obj).f43252hKqkFVOX);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f43252hKqkFVOX);
    }

    public final int hashCode() {
        return this.f43252hKqkFVOX.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f43252hKqkFVOX);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f43252hKqkFVOX);
            }
        } catch (NumberFormatException unused2) {
            return zzibx.m39224zyhKqkFVOX(this.f43252hKqkFVOX).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f43252hKqkFVOX);
        } catch (NumberFormatException unused) {
            return zzibx.m39224zyhKqkFVOX(this.f43252hKqkFVOX).longValue();
        }
    }

    public final String toString() {
        return this.f43252hKqkFVOX;
    }
}
