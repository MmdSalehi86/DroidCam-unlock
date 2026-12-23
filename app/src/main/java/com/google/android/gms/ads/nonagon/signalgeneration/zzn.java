package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzn extends LinkedHashMap {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzq f24975hKqkFVOX;

    public zzn(zzq zzqVar) {
        Objects.requireNonNull(zzqVar);
        this.f24975hKqkFVOX = zzqVar;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        zzq zzqVar = this.f24975hKqkFVOX;
        synchronized (zzqVar) {
            try {
                if (size() <= zzqVar.m27721qkFVOXoBRSAaY()) {
                    return false;
                }
                zzqVar.m27717puWeUzyhK().add(new Pair((String) entry.getKey(), ((zzo) entry.getValue()).f24976EcrQTnpuWeUzy));
                return size() > zzqVar.m27721qkFVOXoBRSAaY();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
