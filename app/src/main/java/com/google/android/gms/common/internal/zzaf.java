package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaf extends Exception {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ConnectionResult f25845hKqkFVOX;

    public zzaf(ConnectionResult connectionResult) {
        Preconditions.m28476EcrQTnpuWeUzy(connectionResult.m27823qkFVOXoB(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f25845hKqkFVOX = connectionResult;
    }
}
