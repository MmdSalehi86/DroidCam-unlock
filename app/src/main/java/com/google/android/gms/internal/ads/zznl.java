package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0393aH;

/* JADX INFO: loaded from: classes2.dex */
public final class zznl implements zzmb {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f44243VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzav f44244RSAaY = zzav.f28479RSAaYb;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f44245EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f44246hKqkFVOX;

    public zznl(zzdo zzdoVar) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m40525EcrQTnpuWeUzy() {
        if (this.f44246hKqkFVOX) {
            m40526ixm(mo40180oBRSAaY());
            this.f44246hKqkFVOX = false;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m40526ixm(long j) {
        this.f44245EcrQTnpuWeUz = j;
        if (this.f44246hKqkFVOX) {
            this.f44243VOXoBRSAa = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final zzav mo40175puWeUzyhK() {
        return this.f44244RSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m40527zyhKqkFVOX() {
        if (this.f44246hKqkFVOX) {
            return;
        }
        this.f44243VOXoBRSAa = SystemClock.elapsedRealtime();
        this.f44246hKqkFVOX = true;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo40177YbLdHgwGPDjtfZsN(zzav zzavVar) {
        if (this.f44246hKqkFVOX) {
            m40526ixm(mo40180oBRSAaY());
        }
        this.f44244RSAaY = zzavVar;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* synthetic */ boolean mo40178jtfZsNJMlC() {
        return AbstractC0393aH.m19652zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final long mo40180oBRSAaY() {
        long j = this.f44245EcrQTnpuWeUz;
        if (!this.f44246hKqkFVOX) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f44243VOXoBRSAa;
        zzav zzavVar = this.f44244RSAaY;
        return j + (zzavVar.f28482zyhKqkFVOX == 1.0f ? zzfl.m35679zyhKq(jElapsedRealtime) : zzavVar.m30219zyhKqkFVOX(jElapsedRealtime));
    }
}
