package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zada<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zada f25539EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public PendingResult f25540RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f25541lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile ResultCallbacks f25542ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zacz f25543puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ResultTransform f25544zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Status f25545jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final WeakReference f25546qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object f25547oBRSAaY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final void m28287RSAaYbLdHgwGP(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).mo27935ixm();
            } catch (RuntimeException e) {
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(result)), e);
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m28293DjtfZs() {
        if (this.f25544zyhKqkFVOX == null && this.f25542ixm == null) {
            return;
        }
        GoogleApiClient googleApiClient = (GoogleApiClient) this.f25546qkFVOXoBRSAaY.get();
        if (!this.f25541lCixm && this.f25544zyhKqkFVOX != null && googleApiClient != null) {
            googleApiClient.mo27962YbLdHgwGPDjtfZsN(this);
            this.f25541lCixm = true;
        }
        Status status = this.f25545jtfZsNJMlC;
        if (status != null) {
            m28296qkFVOXoB(status);
            return;
        }
        PendingResult pendingResult = this.f25540RSAaYb;
        if (pendingResult != null) {
            pendingResult.mo27973oBRSAaY(this);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28294fZsNJMl(PendingResult pendingResult) {
        synchronized (this.f25547oBRSAaY) {
            this.f25540RSAaYb = pendingResult;
            m28293DjtfZs();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28295lCixm() {
        this.f25542ixm = null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m28296qkFVOXoB(Status status) {
        synchronized (this.f25547oBRSAaY) {
            try {
                ResultTransform resultTransform = this.f25544zyhKqkFVOX;
                if (resultTransform != null) {
                    ((zada) Preconditions.m28484qkFVOXoB(this.f25539EcrQTnpuWeUzy)).m28297YbLdHgwGPDjtfZsN((Status) Preconditions.m28489zyhKq(resultTransform.m27982zyhKqkFVOX(status), "onFailure must not return null"));
                } else if (m28298zyhKq()) {
                    ((ResultCallbacks) Preconditions.m28484qkFVOXoB(this.f25542ixm)).mo27975EcrQTnpuWeUzy(status);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27979zyhKqkFVOX(Result result) {
        synchronized (this.f25547oBRSAaY) {
            try {
                if (!result.mo27927Cixm().m27989sNJMlC()) {
                    m28297YbLdHgwGPDjtfZsN(result.mo27927Cixm());
                    m28287RSAaYbLdHgwGP(result);
                } else if (this.f25544zyhKqkFVOX != null) {
                    zaco.m28274zyhKqkFVOX().submit(new zacy(this, result));
                } else if (m28298zyhKq()) {
                    ((ResultCallbacks) Preconditions.m28484qkFVOXoB(this.f25542ixm)).m27980ixm(result);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m28297YbLdHgwGPDjtfZsN(Status status) {
        synchronized (this.f25547oBRSAaY) {
            this.f25545jtfZsNJMlC = status;
            m28296qkFVOXoB(status);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m28298zyhKq() {
        return (this.f25542ixm == null || ((GoogleApiClient) this.f25546qkFVOXoBRSAaY.get()) == null) ? false : true;
    }
}
