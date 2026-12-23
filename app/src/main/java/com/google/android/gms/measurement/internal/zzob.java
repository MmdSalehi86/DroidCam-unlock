package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzob extends zzg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f48715RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Handler f48716ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zznz f48717jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zznx f48718qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzoa f48719oBRSAaY;

    public zzob(zzib zzibVar) {
        super(zzibVar);
        this.f48715RSAaYb = true;
        this.f48719oBRSAaY = new zzoa(this);
        this.f48717jtfZsNJMlC = new zznz(this);
        this.f48718qkFVOXoBRSAaY = new zznx(this);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m45385EcrQTnpuWeU() {
        mo44836puWeUzyhK();
        return this.f48715RSAaYb;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m45391zyhKqkFVOX() {
        mo44836puWeUzyhK();
        if (this.f48716ixm == null) {
            this.f48716ixm = new com.google.android.gms.internal.measurement.zzcn(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final /* synthetic */ void m45387DjtfZsNJMl(long j) {
        mo44836puWeUzyhK();
        m45391zyhKqkFVOX();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Activity paused, time", Long.valueOf(j));
        this.f48718qkFVOXoBRSAaY.m45376EcrQTnpuWeUzy(j);
        if (zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
            this.f48717jtfZsNJMlC.m45378EcrQTnpuWeUzy(j);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45388RSAaYbLdHgwGP(boolean z) {
        mo44836puWeUzyhK();
        this.f48715RSAaYb = z;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return false;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final /* synthetic */ Handler m45389ixm() {
        return this.f48716ixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m45390OXoBRSAaYbL(long j) {
        mo44836puWeUzyhK();
        m45391zyhKqkFVOX();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Activity resumed, time", Long.valueOf(j));
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47978)) {
            if (zzibVar.m45141sNJMlCixm().m44670OXoBRS() || this.f48715RSAaYb) {
                this.f48717jtfZsNJMlC.m45381zyhKqkFVOX(j);
            }
        } else if (zzibVar.m45141sNJMlCixm().m44670OXoBRS() || zzibVar.m45154AaYbLdHgwGPDjtfZ().f48162ixm.m45032zyhKqkFVOX()) {
            this.f48717jtfZsNJMlC.m45381zyhKqkFVOX(j);
        }
        this.f48718qkFVOXoBRSAaY.m45377zyhKqkFVOX();
        zzoa zzoaVar = this.f48719oBRSAaY;
        zzob zzobVar = zzoaVar.f48714zyhKqkFVOX;
        zzobVar.mo44836puWeUzyhK();
        if (zzobVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY()) {
            zzoaVar.m45382EcrQTnpuWeUzy(zzobVar.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), false);
        }
    }
}
