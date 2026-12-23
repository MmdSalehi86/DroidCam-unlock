package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmg implements zzdcu {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzcfi f39521VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f39522EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final HashSet f39523hKqkFVOX = new HashSet();

    public zzfmg(Context context, zzcfi zzcfiVar) {
        this.f39522EcrQTnpuWeUz = context;
        this.f39521VOXoBRSAa = zzcfiVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bundle m35802EcrQTnpuWeUzy() {
        return this.f39521VOXoBRSAa.m32308qkFVOXoB(this.f39522EcrQTnpuWeUz, this);
    }

    @Override // com.google.android.gms.internal.ads.zzdcu
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final synchronized void mo33219EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (zzeVar.f24039hKqkFVOX != 3) {
            this.f39521VOXoBRSAa.m32303EcrQTnpuWeUzy(this.f39523hKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35803zyhKqkFVOX(HashSet hashSet) {
        HashSet hashSet2 = this.f39523hKqkFVOX;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }
}
