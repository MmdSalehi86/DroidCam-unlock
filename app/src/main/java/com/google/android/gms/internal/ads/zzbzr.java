package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbzr extends zzcei {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ QueryInfoGenerationCallback f31131hKqkFVOX;

    public zzbzr(zzbzs zzbzsVar, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        this.f31131hKqkFVOX = queryInfoGenerationCallback;
        Objects.requireNonNull(zzbzsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcej
    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public final void mo32022xd714511d(String str, String str2, Bundle bundle) {
        this.f31131hKqkFVOX.mo27685EcrQTnpuWeUzy(new QueryInfo(new com.google.android.gms.ads.internal.client.zzex(str, bundle, str2)));
    }

    @Override // com.google.android.gms.internal.ads.zzcej
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo32023xm(String str) {
        this.f31131hKqkFVOX.mo27686zyhKqkFVOX(str);
    }
}
