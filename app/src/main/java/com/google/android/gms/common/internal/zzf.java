package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends zza {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ BaseGmsClient f25856puWeUzyhK;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final IBinder f25857qkFVOXoBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(BaseGmsClient baseGmsClient, int i, IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i, bundle);
        java.util.Objects.requireNonNull(baseGmsClient);
        this.f25856puWeUzyhK = baseGmsClient;
        this.f25857qkFVOXoBRSAaY = iBinder;
    }

    @Override // com.google.android.gms.common.internal.zza
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo28619jtfZsNJMlC(ConnectionResult connectionResult) {
        BaseGmsClient baseGmsClient = this.f25856puWeUzyhK;
        if (baseGmsClient.m28424JMlC() != null) {
            baseGmsClient.m28424JMlC().mo28433Cixm(connectionResult);
        }
        baseGmsClient.m28407sNJMlCixm(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.zza
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo28620oBRSAaY() {
        try {
            IBinder iBinder = this.f25857qkFVOXoBRSAaY;
            Preconditions.m28484qkFVOXoB(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            BaseGmsClient baseGmsClient = this.f25856puWeUzyhK;
            if (!baseGmsClient.mo28394XoBRSAaYbLdHgw().equals(interfaceDescriptor)) {
                String strMo28394XoBRSAaYbLdHgw = baseGmsClient.mo28394XoBRSAaYbLdHgw();
                StringBuilder sb = new StringBuilder(String.valueOf(strMo28394XoBRSAaYbLdHgw).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(strMo28394XoBRSAaYbLdHgw);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceMo28419AaYbLdHgwGPDjtfZ = baseGmsClient.mo28419AaYbLdHgwGPDjtfZ(this.f25857qkFVOXoBRSAaY);
            if (iInterfaceMo28419AaYbLdHgwGPDjtfZ == null || !(baseGmsClient.m28406Cixm(2, 4, iInterfaceMo28419AaYbLdHgwGPDjtfZ) || baseGmsClient.m28406Cixm(3, 4, iInterfaceMo28419AaYbLdHgwGPDjtfZ))) {
                return false;
            }
            baseGmsClient.m28379hKqkFVOXoB(null);
            BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacksM28396kFVOXoBRSAaY = baseGmsClient.m28396kFVOXoBRSAaY();
            Bundle bundleM28416LdHgwGPDjtfZsNJM = baseGmsClient.m28416LdHgwGPDjtfZsNJM();
            if (baseConnectionCallbacksM28396kFVOXoBRSAaY == null) {
                return true;
            }
            baseGmsClient.m28396kFVOXoBRSAaY().onConnected(bundleM28416LdHgwGPDjtfZsNJM);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
