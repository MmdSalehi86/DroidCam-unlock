package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeon {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f37827EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzepd f37828RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public zzfkq f37829lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzcxw f37830ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzeoo f37831puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f37832zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhcp f37833jtfZsNJMlC = zzhcp.m37831LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AtomicBoolean f37834qkFVOXoBRSAaY = new AtomicBoolean();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfry f37835oBRSAaY;

    public zzeon(Executor executor, ScheduledExecutorService scheduledExecutorService, zzcxw zzcxwVar, zzepd zzepdVar, zzfry zzfryVar) {
        this.f37832zyhKqkFVOX = executor;
        this.f37827EcrQTnpuWeUzy = scheduledExecutorService;
        this.f37830ixm = zzcxwVar;
        this.f37828RSAaYb = zzepdVar;
        this.f37835oBRSAaY = zzfryVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m34992RSAaYb(zzfkf zzfkfVar) {
        Iterator it = zzfkfVar.f39341zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            zzels zzelsVarMo33419zyhKqkFVOX = this.f37830ixm.mo33419zyhKqkFVOX(zzfkfVar.f39284EcrQTnpuWeUzy, (String) it.next());
            if (zzelsVarMo33419zyhKqkFVOX != null && zzelsVarMo33419zyhKqkFVOX.mo34930EcrQTnpuWeUzy(this.f37829lCixm, zzfkfVar)) {
                return zzhbw.m37800lCixm(zzelsVarMo33419zyhKqkFVOX.mo34931zyhKqkFVOX(this.f37829lCixm, zzfkfVar), zzfkfVar.f39305zyhKq, TimeUnit.MILLISECONDS, this.f37827EcrQTnpuWeUzy);
            }
        }
        return zzhbw.m37805ixm(new zzeed(3));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzeoo m34993ixm() {
        return this.f37831puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m34994zyhKqkFVOX(zzfkq zzfkqVar) {
        try {
            if (!this.f37834qkFVOXoBRSAaY.getAndSet(true)) {
                List list = zzfkqVar.f39408EcrQTnpuWeUzy.f39407zyhKqkFVOX;
                if (list.isEmpty()) {
                    this.f37833jtfZsNJMlC.mo36788YbLdHgwGPDjtfZsN(new zzeph(3, zzepk.m35035zyhKqkFVOX(zzfkqVar)));
                } else {
                    this.f37829lCixm = zzfkqVar;
                    zzepd zzepdVar = this.f37828RSAaYb;
                    this.f37831puWeUzyhK = new zzeoo(zzfkqVar, zzepdVar, this.f37833jtfZsNJMlC);
                    zzepdVar.m35023ixm(list);
                    zzfkf zzfkfVarM35001zyhKqkFVOX = this.f37831puWeUzyhK.m35001zyhKqkFVOX();
                    while (zzfkfVarM35001zyhKqkFVOX != null) {
                        m34991EcrQTnpuWeUzy(zzfkfVarM35001zyhKqkFVOX);
                        zzfkfVarM35001zyhKqkFVOX = this.f37831puWeUzyhK.m35001zyhKqkFVOX();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f37833jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m34991EcrQTnpuWeUzy(zzfkf zzfkfVar) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34992RSAaYb = m34992RSAaYb(zzfkfVar);
        this.f37828RSAaYb.m35031oBRSAaY(this.f37829lCixm, zzfkfVar, interfaceFutureC0647g3M34992RSAaYb, this.f37835oBRSAaY);
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M34992RSAaYb, new zzeom(this, zzfkfVar), this.f37832zyhKqkFVOX);
    }
}
