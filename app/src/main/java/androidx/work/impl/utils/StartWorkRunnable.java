package androidx.work.impl.utils;

import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes.dex */
public class StartWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public WorkerParameters.RuntimeExtras f16090VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f16091EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public WorkManagerImpl f16092hKqkFVOX;

    public StartWorkRunnable(WorkManagerImpl workManagerImpl, String str, WorkerParameters.RuntimeExtras runtimeExtras) {
        this.f16092hKqkFVOX = workManagerImpl;
        this.f16091EcrQTnpuWeUz = str;
        this.f16090VOXoBRSAa = runtimeExtras;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f16092hKqkFVOX.m15799qkFVOXoB().m15739YbLdHgwGPDjtfZsN(this.f16091EcrQTnpuWeUz, this.f16090VOXoBRSAa);
    }
}
