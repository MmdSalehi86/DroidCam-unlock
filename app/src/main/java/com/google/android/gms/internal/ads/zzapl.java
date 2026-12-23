package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.dev47apps.obsdroidcam.AbstractC1421xE;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapl implements zzafy {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f27877ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzapm f27878zyhKqkFVOX = new zzapm(null, 0, "audio/ac4");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f27876EcrQTnpuWeUzy = new zzet(Http2.INITIAL_MAX_FRAME_SIZE);

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ List mo29403EcrQTnpuWeUzy() {
        return AbstractC1421xE.m21875zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo29404RSAaYb() {
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo29405lCixm(zzafz zzafzVar, zzagy zzagyVar) {
        zzet zzetVar = this.f27876EcrQTnpuWeUzy;
        int iMo29380VOXoBRSAaYb = zzafzVar.mo29380VOXoBRSAaYb(zzetVar.m35148EcrQTnpuWeU(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (iMo29380VOXoBRSAaYb == -1) {
            return -1;
        }
        zzetVar.m35156ZsNJMlCixm(0);
        zzetVar.m35153zyhKqkFVO(iMo29380VOXoBRSAaYb);
        if (!this.f27877ixm) {
            this.f27878zyhKqkFVOX.mo29933puWeUzyh(0L, 4);
            this.f27877ixm = true;
        }
        this.f27878zyhKqkFVOX.mo29932fZsNJMlCix(zzetVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29406puWeUzyhK(zzagb zzagbVar) {
        this.f27878zyhKqkFVOX.mo29935Cixm(zzagbVar, new zzarh(BRSAaYbLdHgw.MUTABLE_FLAG_MASK, 0, 1));
        zzagbVar.mo29411VOXoBRSAa();
        zzagbVar.mo29412puWeUzyhK(new zzaha(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo29407jtfZsNJMlC(long j, long j2) {
        this.f27877ixm = false;
        this.f27878zyhKqkFVOX.mo29934zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo29408qkFVOXoBRSAaY(zzafz zzafzVar) throws EOFException, InterruptedIOException {
        int i;
        zzet zzetVar = new zzet(10);
        int i2 = 0;
        while (true) {
            zzafp zzafpVar = (zzafp) zzafzVar;
            zzafpVar.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 0, 10, false);
            zzetVar.m35156ZsNJMlCixm(0);
            if (zzetVar.m35184Cixm() != 4801587) {
                break;
            }
            zzetVar.m35152XoBRSAaYbLdHgw(3);
            int iM35177qkFVOXoBRSAaY = zzetVar.m35177qkFVOXoBRSAaY();
            i2 += iM35177qkFVOXoBRSAaY + 10;
            zzafpVar.m29373ixm(iM35177qkFVOXoBRSAaY, false);
        }
        zzafzVar.mo29367lCixm();
        zzafp zzafpVar2 = (zzafp) zzafzVar;
        zzafpVar2.m29373ixm(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            zzafpVar2.mo29376ixm(zzetVar.m35148EcrQTnpuWeU(), 0, 7, false);
            zzetVar.m35156ZsNJMlCixm(0);
            int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
            if (iM35161YbLdHgwGPDjtfZsN == 44096 || iM35161YbLdHgwGPDjtfZsN == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
                int[] iArr = zzafb.f26627zyhKqkFVOX;
                if (bArrM35148EcrQTnpuWeU.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArrM35148EcrQTnpuWeU[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArrM35148EcrQTnpuWeU[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    if (i6 == 65535) {
                        i6 = ((bArrM35148EcrQTnpuWeU[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArrM35148EcrQTnpuWeU[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArrM35148EcrQTnpuWeU[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    } else {
                        i5 = 4;
                    }
                    if (iM35161YbLdHgwGPDjtfZsN == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    return false;
                }
                zzafpVar2.m29373ixm(i - 7, false);
            } else {
                zzafzVar.mo29367lCixm();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                zzafpVar2.m29373ixm(i4, false);
                i3 = 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ zzafy mo29409oBRSAaY() {
        return AbstractC1421xE.m21874EcrQTnpuWeUzy(this);
    }
}
