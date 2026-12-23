package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⱄÄⲊïᓆÝ㒷hⶭôᚔKᒣÏጂÂ㣓q㠗Í㿳k㒮F㯨VᇘçᖏOᥫÕ㪴Ø㸀X, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1954hKqkFVOX extends AbstractC2035oBRSAaYbLdH {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f22036VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public C1769NJMlCixm f22037RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f22038EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static /* synthetic */ void m24212fZsNJMlCixm(AbstractC1954hKqkFVOX abstractC1954hKqkFVOX, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC1954hKqkFVOX.m24217qkFVOXoB(z);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public static /* synthetic */ void m24213Cixm(AbstractC1954hKqkFVOX abstractC1954hKqkFVOX, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC1954hKqkFVOX.m24215yhKqkFVOXoB(z);
    }

    public abstract void shutdown();

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final boolean m24214yhKqkFVOX() {
        return this.f22038EcrQTnpuWeUz >= m24218sNJMlC(true);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m24215yhKqkFVOXoB(boolean z) {
        this.f22038EcrQTnpuWeUz += m24218sNJMlC(z);
        if (z) {
            return;
        }
        this.f22036VOXoBRSAa = true;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public abstract long mo23189LdHgwGPDj();

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m24216HgwGPDjtf(EcrQTnpuWeUzyhKq ecrQTnpuWeUzyhKq) {
        C1769NJMlCixm c1769NJMlCixm = this.f22037RSAaY;
        if (c1769NJMlCixm == null) {
            c1769NJMlCixm = new C1769NJMlCixm();
            this.f22037RSAaY = c1769NJMlCixm;
        }
        c1769NJMlCixm.addLast(ecrQTnpuWeUzyhKq);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m24217qkFVOXoB(boolean z) {
        long jM24218sNJMlC = this.f22038EcrQTnpuWeUz - m24218sNJMlC(z);
        this.f22038EcrQTnpuWeUz = jM24218sNJMlC;
        if (jM24218sNJMlC <= 0 && this.f22036VOXoBRSAa) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final long m24218sNJMlC(boolean z) {
        return z ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public boolean m24219Cixm() {
        return false;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final boolean m24220HgwGPDjtfZsNJMl() {
        EcrQTnpuWeUzyhKq ecrQTnpuWeUzyhKq;
        C1769NJMlCixm c1769NJMlCixm = this.f22037RSAaY;
        if (c1769NJMlCixm == null || (ecrQTnpuWeUzyhKq = (EcrQTnpuWeUzyhKq) c1769NJMlCixm.m23415ixm()) == null) {
            return false;
        }
        ecrQTnpuWeUzyhKq.run();
        return true;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final boolean m24221bLdHgwGPDjtfZs() {
        C1769NJMlCixm c1769NJMlCixm = this.f22037RSAaY;
        if (c1769NJMlCixm != null) {
            return c1769NJMlCixm.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public long mo23201oBRSAaYbLdHgwGPD() {
        C1769NJMlCixm c1769NJMlCixm = this.f22037RSAaY;
        return (c1769NJMlCixm == null || c1769NJMlCixm.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public final AbstractC2035oBRSAaYbLdH mo17995oBRSAaYb(int i, String str) {
        M2.m18105zyhKqkFVOX(i);
        return M2.m18104EcrQTnpuWeUzy(this, str);
    }
}
