package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.InstallStatusListener;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zau extends zaa {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ InstallStatusListener f25931VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zay f25932RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25933EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f25934hKqkFVOX;

    public zau(zay zayVar, AtomicReference atomicReference, TaskCompletionSource taskCompletionSource, InstallStatusListener installStatusListener) {
        this.f25932RSAaY = zayVar;
        this.f25934hKqkFVOX = atomicReference;
        this.f25933EcrQTnpuWeUz = taskCompletionSource;
        this.f25931VOXoBRSAa = installStatusListener;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    /* JADX INFO: renamed from: ჂR㵸SᖽA㟷ÑᔟaⲠêᑲãᅙæ㹠YみÐ㾎bᄃÓ㡪L㕄d㚖HけìⅤgᙵw㗯á㫻G㡰PてD */
    public final void mo28670RSAaYbLdHgwGPD(Status status, ModuleInstallResponse moduleInstallResponse) {
        if (moduleInstallResponse != null) {
            this.f25934hKqkFVOX.set(moduleInstallResponse);
        }
        TaskUtil.m28104RSAaYb(status, null, this.f25933EcrQTnpuWeUz);
        if (!status.m27989sNJMlC() || (moduleInstallResponse != null && moduleInstallResponse.m28665AaYbLdH())) {
            this.f25932RSAaY.m27949qkFVOXoBRSAaY(ListenerHolders.m28070EcrQTnpuWeUzy(this.f25931VOXoBRSAa, InstallStatusListener.class.getSimpleName()), 27306);
        }
    }
}
