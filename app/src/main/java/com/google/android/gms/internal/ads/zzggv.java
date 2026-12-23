package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzggv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgha f40791EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f40792RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Set f40793ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f40794zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzght f40795jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgqh f40796qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzaxm f40797oBRSAaY;

    public zzggv(zzhcg zzhcgVar, zzgha zzghaVar, zzght zzghtVar, zzgec zzgecVar, String str, zzaxm zzaxmVar, zzinj zzinjVar, zzinj zzinjVar2, zzinj zzinjVar3, zzgqh zzgqhVar) {
        this.f40794zyhKqkFVOX = zzhcgVar;
        this.f40791EcrQTnpuWeUzy = zzghaVar;
        this.f40792RSAaYb = str;
        this.f40795jtfZsNJMlC = zzghtVar;
        this.f40797oBRSAaY = zzaxmVar;
        this.f40796qkFVOXoBRSAaY = zzgqhVar;
        int iOrdinal = zzgecVar.ordinal();
        if (iOrdinal == 0) {
            this.f40793ixm = ((zzing) zzinjVar).mo27186EcrQTnpuWeUzy();
        } else if (iOrdinal == 1) {
            this.f40793ixm = ((zzing) zzinjVar2).mo27186EcrQTnpuWeUzy();
        } else {
            if (iOrdinal != 2) {
                throw new IllegalStateException();
            }
            this.f40793ixm = ((zzing) zzinjVar3).mo27186EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ String m37004EcrQTnpuWeUzy() {
        return this.f40791EcrQTnpuWeUzy.m37015qkFVOXoBRSAaY(Http2.INITIAL_MAX_FRAME_SIZE, this.f40792RSAaYb);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ String m37005RSAaYb() {
        zzaym zzaymVar = (zzaym) this.f40797oBRSAaY.m39587LdHgwGPDjtfZsNJM();
        String str = this.f40792RSAaYb;
        zzgha zzghaVar = this.f40791EcrQTnpuWeUzy;
        try {
            return Base64.encodeToString(((zzazf) zzghaVar.m37014jtfZsNJMlC(zzaymVar.m39282fZsNJMl(), str).m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 11);
        } catch (IllegalArgumentException unused) {
            return zzghaVar.m37015qkFVOXoBRSAaY(Buffer.SEGMENTING_THRESHOLD, str);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ String m37006ixm() {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzggt
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f40789zyhKqkFVOX.m37005RSAaYb();
            }
        };
        zzgqf zzgqfVarM37255zyhKqkFVOX = this.f40796qkFVOXoBRSAaY.m37255zyhKqkFVOX(101);
        try {
            zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
            Object objCall = callable.call();
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            return (String) objCall;
        } catch (Throwable th) {
            try {
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(th);
                throw th;
            } catch (Throwable th2) {
                zzgqfVarM37255zyhKqkFVOX.m37250ixm();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m37007zyhKqkFVOX() {
        if (!this.f40791EcrQTnpuWeUzy.m37012ixm()) {
            return zzhbw.m37807zyhKqkFVOX(Integer.toString(7));
        }
        if (!this.f40795jtfZsNJMlC.mo37023EcrQTnpuWeUzy()) {
            return zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.internal.ads.zzggu
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f40790zyhKqkFVOX.m37004EcrQTnpuWeUzy();
                }
            }, this.f40794zyhKqkFVOX);
        }
        Set set = this.f40793ixm;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f40794zyhKqkFVOX.mo37761MlCixm((zzgiw) it.next()));
        }
        return zzhbw.m37809zyhKq(arrayList).m37794zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzggs
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f40788zyhKqkFVOX.m37006ixm();
            }
        }, zzhcn.m37826zyhKqkFVOX());
    }
}
