package androidx.media3.common;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasePlayer implements Player {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Timeline.Window f7156zyhKqkFVOX = new Timeline.Window();

    @Override // androidx.media3.common.Player
    public final boolean isPlaying() {
        return mo7482VOXoBRSAa() == 3 && mo7491YbLdHgwGPDjtfZsN() && mo7483XoBRSAaYbLdHgw() == 0;
    }

    @Override // androidx.media3.common.Player
    public final void pause() {
        mo7673xm(false);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo7331DjtfZs() {
        mo7669DjtfZsNJMl(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean mo7332xb13f1487() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        return !timelineMo7487OXoBRSAa.m7847zyhKqkFVOX() && timelineMo7487OXoBRSAa.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).m7874jtfZsNJMlC();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean mo7333EcrQTnpuWeU() {
        return m7334zyhKq() != -1;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final int m7334zyhKq() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        if (timelineMo7487OXoBRSAa.m7847zyhKqkFVOX()) {
            return -1;
        }
        return timelineMo7487OXoBRSAa.mo7773DjtfZs(mo7485ZsNJMlCixm(), m7337YbLdHgwGPDjtfZsN(), mo7671YbLdHgw());
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean mo7335EcrQTnpuWeU() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        return !timelineMo7487OXoBRSAa.m7847zyhKqkFVOX() && timelineMo7487OXoBRSAa.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).f7826lCixm;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m7336x6428a58a(long j, int i) {
        mo7343Cixm(mo7485ZsNJMlCixm(), j, i, false);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final int m7337YbLdHgwGPDjtfZsN() {
        int iMo7668eUzyhK = mo7668eUzyhK();
        if (iMo7668eUzyhK == 1) {
            return 0;
        }
        return iMo7668eUzyhK;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int mo7338qkFVOXoB() {
        long jMo7672AaYbLdHgwGPDjtfZ = mo7672AaYbLdHgwGPDjtfZ();
        long duration = getDuration();
        if (jMo7672AaYbLdHgwGPDjtfZ == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return Util.m8332EcrQTnpuWeU((int) ((jMo7672AaYbLdHgwGPDjtfZ * 100) / duration), 0, 100);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final int m7339sNJMlCixm() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        if (timelineMo7487OXoBRSAa.m7847zyhKqkFVOX()) {
            return -1;
        }
        return timelineMo7487OXoBRSAa.mo7782oBRSAaY(mo7485ZsNJMlCixm(), m7337YbLdHgwGPDjtfZsN(), mo7671YbLdHgw());
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo7340qkFVOXoBRSAaY() {
        mo7673xm(true);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo7341OXoBRSAaYbL(long j) {
        m7336x6428a58a(j, 5);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final long m7342VOXoBRSAaYb() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        if (timelineMo7487OXoBRSAa.m7847zyhKqkFVOX()) {
            return -9223372036854775807L;
        }
        return timelineMo7487OXoBRSAa.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).m7871RSAaYb();
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public abstract void mo7343Cixm(int i, long j, int i2, boolean z);

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean mo7344jtfZsNJMlC() {
        return m7339sNJMlCixm() != -1;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean mo7345hKqkFVOX() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        return !timelineMo7487OXoBRSAa.m7847zyhKqkFVOX() && timelineMo7487OXoBRSAa.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).f7830puWeUzyhK;
    }
}
