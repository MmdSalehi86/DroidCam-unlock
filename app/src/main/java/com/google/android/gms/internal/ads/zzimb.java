package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzimb implements zzaup {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final zzimm f43667lCixm = zzimm.m40041EcrQTnpuWeUzy(zzimb.class);

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ByteBuffer f43669RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzimg f43670zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f43672LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f43674hKqkFVOX;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f43673jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f43668VOXoBRSAa = true;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f43671EcrQTnpuWeUz = true;

    public zzimb(String str) {
        this.f43674hKqkFVOX = str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m40032EcrQTnpuWeUzy() {
        try {
            if (this.f43668VOXoBRSAa) {
                return;
            }
            try {
                zzimm zzimmVar = f43667lCixm;
                String str = this.f43674hKqkFVOX;
                zzimmVar.mo40039zyhKqkFVOX(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                this.f43669RSAaY = this.f43670zyhKqkFVO.mo32553jtfZsNJMlC(this.f43672LdHgwGPDjtfZsNJM, this.f43673jtfZsNJMlC);
                this.f43668VOXoBRSAa = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract void mo30209RSAaYb(ByteBuffer byteBuffer);

    @Override // com.google.android.gms.internal.ads.zzaup
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo30207ixm(zzimg zzimgVar, ByteBuffer byteBuffer, long j, zzaum zzaumVar) {
        this.f43672LdHgwGPDjtfZsNJM = zzimgVar.zzc();
        byteBuffer.remaining();
        this.f43673jtfZsNJMlC = j;
        this.f43670zyhKqkFVO = zzimgVar;
        zzimgVar.mo32552puWeUzyhK(zzimgVar.zzc() + j);
        this.f43668VOXoBRSAa = false;
        this.f43671EcrQTnpuWeUz = false;
        m40033oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzaup
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo30208zyhKqkFVOX() {
        return this.f43674hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m40033oBRSAaY() {
        try {
            m40032EcrQTnpuWeUzy();
            zzimm zzimmVar = f43667lCixm;
            String str = this.f43674hKqkFVOX;
            zzimmVar.mo40039zyhKqkFVOX(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
            ByteBuffer byteBuffer = this.f43669RSAaY;
            if (byteBuffer != null) {
                this.f43671EcrQTnpuWeUz = true;
                byteBuffer.rewind();
                mo30209RSAaYb(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.f43669RSAaY = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
