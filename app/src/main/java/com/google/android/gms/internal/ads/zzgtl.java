package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtl implements Serializable, zzgtk {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f41723hKqkFVOX;

    public final boolean equals(Object obj) {
        if (obj instanceof zzgtl) {
            return this.f41723hKqkFVOX.equals(((zzgtl) obj).f41723hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41723hKqkFVOX.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append("and(");
        boolean z = true;
        for (Object obj : this.f41723hKqkFVOX) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo28890RSAaYb(Object obj) {
        int i = 0;
        while (true) {
            List list = this.f41723hKqkFVOX;
            if (i >= list.size()) {
                return true;
            }
            if (!((zzgtk) list.get(i)).mo28890RSAaYb(obj)) {
                return false;
            }
            i++;
        }
    }
}
