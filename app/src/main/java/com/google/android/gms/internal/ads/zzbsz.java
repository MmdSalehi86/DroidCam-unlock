package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbsz implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbtt f30857EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzbtu f30858RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbsp f30859ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ long f30860zyhKqkFVOX;

    public zzbsz(zzbtu zzbtuVar, long j, zzbtt zzbttVar, zzbsp zzbspVar) {
        this.f30860zyhKqkFVOX = j;
        this.f30857EcrQTnpuWeUzy = zzbttVar;
        this.f30859ixm = zzbspVar;
        Objects.requireNonNull(zzbtuVar);
        this.f30858RSAaYb = zzbtuVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - this.f30860zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(String.valueOf(jMo28736zyhKqkFVOX).length() + 42);
        sb.append("onGmsg /jsLoaded. JsLoaded latency is ");
        sb.append(jMo28736zyhKqkFVOX);
        sb.append(" ms.");
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        zzbtu zzbtuVar = this.f30858RSAaYb;
        synchronized (zzbtuVar.m31746qkFVOXoBRSAaY()) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            zzbtt zzbttVar = this.f30857EcrQTnpuWeUzy;
            if (zzbttVar.m32332oBRSAaY() != -1 && zzbttVar.m32332oBRSAaY() != 1) {
                zzbtuVar.m31737DjtfZs(0);
                zzbsp zzbspVar = this.f30859ixm;
                zzbspVar.mo31722EcrQTnpuWeU("/log", zzbpp.f30748qkFVOXoBRSAaY);
                zzbspVar.mo31722EcrQTnpuWeU("/result", zzbpp.f30735RSAaYbLdHgwGP);
                zzbttVar.m32327EcrQTnpuWeUzy(zzbspVar);
                zzbtuVar.m31739fZsNJMl(zzbttVar);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Successfully loaded JS Engine.");
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
