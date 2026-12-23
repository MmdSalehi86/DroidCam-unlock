package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zza {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ BaseGmsClient f25858qkFVOXoBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(BaseGmsClient baseGmsClient, int i, Bundle bundle) {
        super(baseGmsClient, i, bundle);
        java.util.Objects.requireNonNull(baseGmsClient);
        this.f25858qkFVOXoBRSAaY = baseGmsClient;
    }

    @Override // com.google.android.gms.common.internal.zza
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo28619jtfZsNJMlC(ConnectionResult connectionResult) {
        BaseGmsClient baseGmsClient = this.f25858qkFVOXoBRSAaY;
        if (baseGmsClient.m28432hKqkFVOX() && baseGmsClient.m28398SAaYbLdH()) {
            baseGmsClient.m28417MlCixm(16);
        } else {
            baseGmsClient.f25674OXoBRS.mo28159zyhKqkFVOX(connectionResult);
            baseGmsClient.m28407sNJMlCixm(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.zza
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo28620oBRSAaY() {
        this.f25858qkFVOXoBRSAaY.f25674OXoBRS.mo28159zyhKqkFVOX(ConnectionResult.f25123jtfZsNJMlC);
        return true;
    }
}
