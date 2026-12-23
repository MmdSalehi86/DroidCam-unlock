package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzciw implements Runnable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ int f31793lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ zzcja f31794EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ int f31795VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ int f31796RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ boolean f31797zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ int f31798ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f31799EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ long f31800LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ long f31801jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f31802hKqkFVOX;

    public zzciw(zzcja zzcjaVar, String str, String str2, int i, int i2, long j, long j2, boolean z, int i3, int i4) {
        this.f31802hKqkFVOX = str;
        this.f31799EcrQTnpuWeUz = str2;
        this.f31795VOXoBRSAa = i;
        this.f31796RSAaY = i2;
        this.f31800LdHgwGPDjtfZsNJM = j;
        this.f31801jtfZsNJMlC = j2;
        this.f31797zyhKqkFVO = z;
        this.f31793lCixm = i3;
        this.f31798ZsNJMlCixm = i4;
        Objects.requireNonNull(zzcjaVar);
        this.f31794EcrQTnpuWeU = zzcjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f31802hKqkFVOX);
        map.put("cachedSrc", this.f31799EcrQTnpuWeUz);
        map.put("bytesLoaded", Integer.toString(this.f31795VOXoBRSAa));
        map.put("totalBytes", Integer.toString(this.f31796RSAaY));
        map.put("bufferedDuration", Long.toString(this.f31800LdHgwGPDjtfZsNJM));
        map.put("totalDuration", Long.toString(this.f31801jtfZsNJMlC));
        map.put("cacheReady", true != this.f31797zyhKqkFVO ? "0" : "1");
        map.put("playerCount", Integer.toString(this.f31793lCixm));
        map.put("playerPreparedCount", Integer.toString(this.f31798ZsNJMlCixm));
        this.f31794EcrQTnpuWeU.m32568sNJMlCixm("onPrecacheEvent", map);
    }
}
