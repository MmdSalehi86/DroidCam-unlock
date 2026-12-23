package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zah extends zad {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ListenerHolder.ListenerKey f25557ixm;

    public zah(ListenerHolder.ListenerKey listenerKey, TaskCompletionSource taskCompletionSource) {
        super(4, taskCompletionSource);
        this.f25557ixm = listenerKey;
    }

    @Override // com.google.android.gms.common.api.internal.zad, com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo28281RSAaYb(zaad zaadVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.zad
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo28283puWeUzyhK(zabq zabqVar) {
        zaci zaciVar = (zaci) zabqVar.m28252xm().remove(this.f25557ixm);
        if (zaciVar == null) {
            this.f25538EcrQTnpuWeUzy.trySetResult(Boolean.FALSE);
            return;
        }
        zaciVar.f25514EcrQTnpuWeUzy.mo28107EcrQTnpuWeUzy(zabqVar.m28244ixm(), this.f25538EcrQTnpuWeUzy);
        zaciVar.f25516zyhKqkFVOX.m28080zyhKqkFVOX();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo28270jtfZsNJMlC(zabq zabqVar) {
        zaci zaciVar = (zaci) zabqVar.m28252xm().get(this.f25557ixm);
        return zaciVar != null && zaciVar.f25516zyhKqkFVOX.m28081jtfZsNJMlC();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Feature[] mo28271qkFVOXoBRSAaY(zabq zabqVar) {
        zaci zaciVar = (zaci) zabqVar.m28252xm().get(this.f25557ixm);
        if (zaciVar == null) {
            return null;
        }
        return zaciVar.f25516zyhKqkFVOX.m28079ixm();
    }
}
