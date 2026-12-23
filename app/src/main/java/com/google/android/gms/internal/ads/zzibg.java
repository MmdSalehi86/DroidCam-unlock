package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzibg {
    @Deprecated
    public zzibg() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzicf zzicfVar = new zzicf(zzica.m39226zyhKqkFVOX(sb));
            zzicfVar.m39267zyhKqkFVOX(zzibl.LENIENT);
            zzicb.f43285zyhKqkFVOX.m39227zyhKqkFVOX(zzicfVar, this);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzibi m39198RSAaYb() {
        if (this instanceof zzibi) {
            return (zzibi) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public String mo39196ixm() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzibf m39199jtfZsNJMlC() {
        if (this instanceof zzibf) {
            return (zzibf) this;
        }
        throw new IllegalStateException("Not a JSON Array: ".concat(toString()));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzibk m39200qkFVOXoBRSAaY() {
        if (this instanceof zzibk) {
            return (zzibk) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(toString()));
    }
}
