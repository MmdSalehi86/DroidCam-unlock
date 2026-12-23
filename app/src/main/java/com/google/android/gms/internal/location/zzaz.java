package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.StatusCallback;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaz extends zzi {

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final zzav f46032JMlC;

    public zzaz(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str, ClientSettings clientSettings) {
        super(context, looper, connectionCallbacks, onConnectionFailedListener, str, clientSettings);
        this.f46032JMlC = new zzav(context, this.f46078kFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m42200yhKqkFVOX(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        this.f46032JMlC.m42188lCixm(listenerKey, zzaiVar);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m42201yhKqkFVOXoB(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        this.f46032JMlC.m42192puWeUzyhK(listenerKey, zzaiVar);
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m42202fZsNJMlCixm(zzba zzbaVar, ListenerHolder listenerHolder, zzai zzaiVar) {
        synchronized (this.f46032JMlC) {
            this.f46032JMlC.m42198oBRSAaY(zzbaVar, listenerHolder, zzaiVar);
        }
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final Location m42203lCixm(String str) {
        return ArrayUtils.m28722EcrQTnpuWeUzy(m28405RSAaYbLdHgwGP(), com.google.android.gms.location.zzu.f47617ixm) ? this.f46032JMlC.m42193zyhKqkFVOX(str) : this.f46032JMlC.m42184EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m42204LdHgwGPDj(Location location) {
        this.f46032JMlC.m42185DjtfZs(location);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo27895lCixm() {
        synchronized (this.f46032JMlC) {
            if (m28413zyhKqkFVOX()) {
                try {
                    this.f46032JMlC.m42195zyhKq();
                    this.f46032JMlC.m42189RSAaYbLdHgwGP();
                } catch (Exception e) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);
                }
                super.mo27895lCixm();
            } else {
                super.mo27895lCixm();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final void m42205fZsNJMlCix(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(activityTransitionRequest, "activityTransitionRequest must be specified.");
        Preconditions.m28489zyhKq(pendingIntent, "PendingIntent must be specified.");
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42172zyhKq(activityTransitionRequest, pendingIntent, new StatusCallback(resultHolder));
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m42206JMlC(com.google.android.gms.location.zzbq zzbqVar, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(zzbqVar, "removeGeofencingRequest can't be null.");
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42168ixm(zzbqVar, new zzax(resultHolder));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public final boolean mo28392LdHgwGPDjtfZ() {
        return true;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m42207puWeUzyh(long j, PendingIntent pendingIntent) {
        m28400sNJMlCixm();
        Preconditions.m28484qkFVOXoB(pendingIntent);
        Preconditions.m28476EcrQTnpuWeUzy(j >= 0, "detectionIntervalMillis must be >= 0");
        ((zzam) m28408Cixm()).mo42175Cixm(j, true, pendingIntent);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m42208tfZsNJ(List list, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28476EcrQTnpuWeUzy(list != null && list.size() > 0, "geofenceRequestIds can't be null nor empty.");
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42169VOXoBRSA((String[]) list.toArray(new String[0]), new zzax(resultHolder), m28428jtfZsNJMlC().getPackageName());
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final void m42209hKqkFVO(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42165gwGPDjtfZsNJ(pendingIntent, new StatusCallback(resultHolder));
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m42210zyhKq(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(geofencingRequest, "geofencingRequest can't be null.");
        Preconditions.m28489zyhKq(pendingIntent, "PendingIntent must be specified.");
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42174eUzyhKqkFVOX(geofencingRequest, pendingIntent, new zzaw(resultHolder));
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m42211HgwGPDjtf(zzba zzbaVar, PendingIntent pendingIntent, zzai zzaiVar) {
        this.f46032JMlC.m42196jtfZsNJMlC(zzbaVar, pendingIntent, zzaiVar);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final LocationAvailability m42212qkFVOXoB() {
        return this.f46032JMlC.m42191ixm();
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m42213EcrQTnpuWeUzyhK(PendingIntent pendingIntent) {
        m28400sNJMlCixm();
        Preconditions.m28484qkFVOXoB(pendingIntent);
        ((zzam) m28408Cixm()).mo42162QTnpuWeUzyhKqkF(pendingIntent);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m42215sNJMlC(LocationRequest locationRequest, ListenerHolder listenerHolder, zzai zzaiVar) {
        synchronized (this.f46032JMlC) {
            this.f46032JMlC.m42186RSAaYb(locationRequest, listenerHolder, zzaiVar);
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m42217HgwGPDjtfZsNJMl(zzai zzaiVar) {
        this.f46032JMlC.m42190qkFVOXoB(zzaiVar);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m42218Cixm(PendingIntent pendingIntent, zzai zzaiVar) {
        this.f46032JMlC.m42187fZsNJMl(pendingIntent, zzaiVar);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m42219bLdHgwGPDjtfZs(boolean z) {
        this.f46032JMlC.m42194YbLdHgwGPDjtfZsN(z);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m42220oBRSAaYbLdHgwGPD(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        this.f46032JMlC.m42197qkFVOXoBRSAaY(locationRequest, pendingIntent, zzaiVar);
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m42221x9b5a29ab(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(pendingIntent, "PendingIntent must be specified.");
        Preconditions.m28489zyhKq(resultHolder, "ResultHolder not provided.");
        ((zzam) m28408Cixm()).mo42179gwGPDjtfZsNJMl(pendingIntent, new StatusCallback(resultHolder));
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m42214qkFVOXoBRSAaY(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        m28400sNJMlCixm();
        Preconditions.m28489zyhKq(pendingIntent, DkmxfR.AiOQQXNPV);
        Preconditions.m28489zyhKq(resultHolder, wpHIHuNE.UAYhPHxsbph);
        ((zzam) m28408Cixm()).mo42177Cixm(pendingIntent, new zzax(resultHolder), m28428jtfZsNJMlC().getPackageName());
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m42216Cixm(LocationSettingsRequest locationSettingsRequest, BaseImplementation.ResultHolder resultHolder, String str) {
        boolean z;
        m28400sNJMlCixm();
        boolean z2 = false;
        if (locationSettingsRequest != null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.m28476EcrQTnpuWeUzy(z, "locationSettingsRequest can't be null nor empty.");
        if (resultHolder != null) {
            z2 = true;
        }
        Preconditions.m28476EcrQTnpuWeUzy(z2, WjRk.Drp);
        ((zzam) m28408Cixm()).mo42163lCixm(locationSettingsRequest, new zzay(resultHolder), null);
    }
}
