package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzj extends com.google.android.gms.common.internal.zzw {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f26081hKqkFVOX;

    public zzj(byte[] bArr) {
        Preconditions.m28487zyhKqkFVOX(bArr.length == 25);
        this.f26081hKqkFVOX = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public static byte[] m28806xa7fb02d5(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperMo28658qkFVOXoBRSAaY;
        if (!(obj instanceof com.google.android.gms.common.internal.zzx)) {
            return false;
        }
        try {
            com.google.android.gms.common.internal.zzx zzxVar = (com.google.android.gms.common.internal.zzx) obj;
            if (zzxVar.mo28657ixm() == this.f26081hKqkFVOX && (iObjectWrapperMo28658qkFVOXoBRSAaY = zzxVar.mo28658qkFVOXoBRSAaY()) != null) {
                return Arrays.equals(mo28807DjtfZsNJ(), (byte[]) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo28658qkFVOXoBRSAaY));
            }
            return false;
        } catch (RemoteException e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            return false;
        }
    }

    public final int hashCode() {
        return this.f26081hKqkFVOX;
    }

    @Override // com.google.android.gms.common.internal.zzx
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo28657ixm() {
        return this.f26081hKqkFVOX;
    }

    @Override // com.google.android.gms.common.internal.zzx
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final IObjectWrapper mo28658qkFVOXoBRSAaY() {
        return ObjectWrapper.m28858xa7fb02d5(mo28807DjtfZsNJ());
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public abstract byte[] mo28807DjtfZsNJ();
}
