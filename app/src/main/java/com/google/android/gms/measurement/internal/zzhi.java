package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhi implements ServiceConnection {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzhj f48179EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f48180hKqkFVOX;

    public zzhi(zzhj zzhjVar, String str) {
        Objects.requireNonNull(zzhjVar);
        this.f48179EcrQTnpuWeUz = zzhjVar;
        this.f48180hKqkFVOX = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f48179EcrQTnpuWeUz.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.zzbq zzbqVarM42324AaYbLdH = com.google.android.gms.internal.measurement.zzbp.m42324AaYbLdH(iBinder);
            if (zzbqVarM42324AaYbLdH == null) {
                this.f48179EcrQTnpuWeUz.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Install Referrer Service implementation was not found");
                return;
            }
            zzib zzibVar = this.f48179EcrQTnpuWeUz.f48181zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Install Referrer Service connected");
            zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzhh(this, zzbqVarM42324AaYbLdH, this));
        } catch (RuntimeException e) {
            this.f48179EcrQTnpuWeUz.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f48179EcrQTnpuWeUz.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Install Referrer Service disconnected");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ String m45057zyhKqkFVOX() {
        return this.f48180hKqkFVOX;
    }
}
