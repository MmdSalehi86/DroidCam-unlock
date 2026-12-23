package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.dev47apps.obsdroidcam.AbstractC0527dH;
import com.dev47apps.obsdroidcam.AbstractC0784j7;
import com.dev47apps.obsdroidcam.AbstractC1279u7;
import com.dev47apps.obsdroidcam.AbstractC1459y7;
import com.dev47apps.obsdroidcam.C6;
import com.dev47apps.obsdroidcam.N6;
import com.dev47apps.obsdroidcam.W6;
import com.dev47apps.obsdroidcam.Y6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqb implements zznp, zzqc {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public zzqa f44352xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public zzqa f44353OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public zzv f44354zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public String f44355EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzqd f44356VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f44357LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final PlaybackSession f44358RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f44359XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f44363x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public zzv f44365YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public zzv f44366sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public PlaybackMetrics.Builder f44367Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public zzau f44369YbLdHgw;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f44371ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public zzqa f44372VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f44373Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f44375Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f44376tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f44377hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Executor f44368EcrQTnpuWeUz = zzdh.m33666zyhKqkFVOX();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzbe f44374jtfZsNJMlC = new zzbe();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzbd f44360zyhKqkFVO = new zzbd();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final HashMap f44362ZsNJMlCixm = new HashMap();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final HashMap f44351lCixm = new HashMap();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long f44370LdHgwGPDjtfZsNJM = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f44361eUzyhK = 0;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f44364OXoBRSAa = 0;

    public zzqb(Context context, PlaybackSession playbackSession) {
        this.f44377hKqkFVOX = context.getApplicationContext();
        this.f44358RSAaY = playbackSession;
        zzpu zzpuVar = new zzpu(zzpu.f44326puWeUzyhK);
        this.f44356VOXoBRSAa = zzpuVar;
        zzpuVar.mo40604ixm(this);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m40613DjtfZsNJMl(int i) {
        switch (zzfl.m35702puWeUzyhK(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static zzqb m40614ixm(Context context) {
        MediaMetricsManager mediaMetricsManagerM21951zyhKqkFVOX = AbstractC1459y7.m21951zyhKqkFVOX(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM21951zyhKqkFVOX == null) {
            return null;
        }
        return new zzqb(context, mediaMetricsManagerM21951zyhKqkFVOX.createPlaybackSession());
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32637EcrQTnpuWeUzy(zznn zznnVar, int i, long j, long j2) {
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        if (zzxkVar != null) {
            String strMo40609qkFVOXoBRSAaY = this.f44356VOXoBRSAa.mo40609qkFVOXoBRSAaY(zznnVar.f44247EcrQTnpuWeUzy, zzxkVar);
            HashMap map = this.f44362ZsNJMlCixm;
            Long l = (Long) map.get(strMo40609qkFVOXoBRSAaY);
            HashMap map2 = this.f44351lCixm;
            Long l2 = (Long) map2.get(strMo40609qkFVOXoBRSAaY);
            map.put(strMo40609qkFVOXoBRSAaY, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strMo40609qkFVOXoBRSAaY, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m40615DjtfZs(zzbf zzbfVar, zzxk zzxkVar) {
        int iMo30793oBRSAaY;
        PlaybackMetrics.Builder builder = this.f44367Cixm;
        if (zzxkVar == null || (iMo30793oBRSAaY = zzbfVar.mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX)) == -1) {
            return;
        }
        zzbd zzbdVar = this.f44360zyhKqkFVO;
        int i = 0;
        zzbfVar.mo30789RSAaYb(iMo30793oBRSAaY, zzbdVar, false);
        zzbe zzbeVar = this.f44374jtfZsNJMlC;
        zzbfVar.mo30788EcrQTnpuWeUzy(zzbdVar.f29110ixm, zzbeVar, 0L);
        zzag zzagVar = zzbeVar.f29152ixm.f27056EcrQTnpuWeUzy;
        if (zzagVar != null) {
            int iM35678lCixm = zzfl.m35678lCixm(zzagVar.f26717zyhKqkFVOX);
            if (iM35678lCixm == 0) {
                i = 3;
            } else if (iM35678lCixm != 1) {
                i = iM35678lCixm != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        builder.setStreamType(i);
        long j = zzbeVar.f29147DjtfZs;
        if (j != -9223372036854775807L && !zzbeVar.f29149fZsNJMl && !zzbeVar.f29153puWeUzyhK && !zzbeVar.m30876EcrQTnpuWeUzy()) {
            builder.setMediaDurationMillis(zzfl.m35696sNJMlCixm(j));
        }
        builder.setPlaybackType(true != zzbeVar.m30876EcrQTnpuWeUzy() ? 1 : 2);
        this.f44376tfZsNJMlCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo40616RSAaYb(zznn zznnVar, String str) {
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        if (zzxkVar == null || !zzxkVar.m41252EcrQTnpuWeUzy()) {
            m40627OXoBRSAaYbL();
            this.f44355EcrQTnpuWeU = str;
            this.f44367Cixm = Y6.m19408zyhKqkFVOX().setPlayerName("AndroidXMedia3").setPlayerVersion("1.10.0-rc02");
            m40615DjtfZs(zznnVar.f44247EcrQTnpuWeUzy, zzxkVar);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m40617fZsNJMl(int i, long j, zzv zzvVar, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C6.m17163zyhKqkFVOX(i).setTimeSinceCreatedMillis(j - this.f44370LdHgwGPDjtfZsNJM);
        if (zzvVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = zzvVar.f44852RSAaYbLdHgwGP;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zzvVar.f44838EcrQTnpuWeU;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zzvVar.f44861YbLdHgwGPDjtfZsN;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = zzvVar.f44836fZsNJMl;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = zzvVar.f44849sNJMlCixm;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = zzvVar.f44864AaYbLdHgwGPDjtfZ;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = zzvVar.f44841EcrQTnpuWeU;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = zzvVar.f44854Cixm;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = zzvVar.f44835RSAaYb;
            if (str4 != null) {
                String str5 = zzfl.f39469zyhKqkFVOX;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = zzvVar.f44842VOXoBRSAa;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f44376tfZsNJMlCixm = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44339hKqkFVOX.m40629hKqkFVOX(trackChangeEventBuild);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo32640EcrQTnpuWeU(zznn zznnVar, zzxg zzxgVar) {
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        if (zzxkVar == null) {
            return;
        }
        zzv zzvVar = zzxgVar.f45066EcrQTnpuWeUzy;
        zzvVar.getClass();
        zzqa zzqaVar = new zzqa(zzvVar, 0, this.f44356VOXoBRSAa.mo40609qkFVOXoBRSAaY(zznnVar.f44247EcrQTnpuWeUzy, zzxkVar));
        int i = zzxgVar.f45069zyhKqkFVOX;
        if (i != 0) {
            if (i == 1) {
                this.f44352xb13f1487 = zzqaVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.f44372VOXoBRSAaYb = zzqaVar;
                return;
            }
        }
        this.f44353OXoBRS = zzqaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo40618lCixm(zznn zznnVar, String str, boolean z) {
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        if ((zzxkVar == null || !zzxkVar.m41252EcrQTnpuWeUzy()) && str.equals(this.f44355EcrQTnpuWeU)) {
            m40627OXoBRSAaYbL();
        }
        this.f44351lCixm.remove(str);
        this.f44362ZsNJMlCixm.remove(str);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m40619VOXoBRSAa(zzqa zzqaVar) {
        if (zzqaVar != null) {
            return zzqaVar.f44349ixm.equals(this.f44356VOXoBRSAa.mo40599RSAaYb());
        }
        return false;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m40620RSAaY(long j, zzv zzvVar, int i) {
        if (Objects.equals(this.f44366sNJMlCixm, zzvVar)) {
            return;
        }
        int i2 = this.f44366sNJMlCixm == null ? 1 : 0;
        this.f44366sNJMlCixm = zzvVar;
        m40617fZsNJMl(1, j, zzvVar, i2);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final LogSessionId m40621lCixm() {
        return this.f44358RSAaY.getSessionId();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final /* synthetic */ void m40622sNJMlCixm(NetworkEvent networkEvent) {
        this.f44358RSAaY.reportNetworkEvent(networkEvent);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo32642RSAaYbLdHgwGP(zznn zznnVar, zzbv zzbvVar) {
        zzqa zzqaVar = this.f44353OXoBRS;
        if (zzqaVar != null) {
            zzv zzvVar = zzqaVar.f44350zyhKqkFVOX;
            if (zzvVar.f44864AaYbLdHgwGPDjtfZ == -1) {
                zzt zztVarM41078zyhKqkFVOX = zzvVar.m41078zyhKqkFVOX();
                zztVarM41078zyhKqkFVOX.m40887Cixm(zzbvVar.f30959zyhKqkFVOX);
                zztVarM41078zyhKqkFVOX.m40822yhKqkFVOX(zzbvVar.f30957EcrQTnpuWeUzy);
                this.f44353OXoBRS = new zzqa(zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP(), 0, zzqaVar.f44349ixm);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public /* synthetic */ void mo32644qkFVOXoB(zznn zznnVar, Object obj, long j) {
        AbstractC0527dH.m19988fZsNJMl(this, zznnVar, obj, j);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo32645ixm(zznn zznnVar, zzv zzvVar, zzjc zzjcVar) {
        AbstractC0527dH.m19991puWeUzyhK(this, zznnVar, zzvVar, zzjcVar);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ void m40623EcrQTnpuWeUz(PlaybackMetrics playbackMetrics) {
        this.f44358RSAaY.reportPlaybackMetrics(playbackMetrics);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ void mo32647puWeUzyhK(zznn zznnVar, zzv zzvVar, zzjc zzjcVar) {
        AbstractC0527dH.m19994qkFVOXoBRSAaY(this, zznnVar, zzvVar, zzjcVar);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo32648zyhKqkFVOX(zznn zznnVar, int i) {
        AbstractC0527dH.m19993jtfZsNJMlC(this, zznnVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x0201  */
    /* JADX WARN: Code duplicated, block: B:146:0x020d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213  */
    /* JADX WARN: Code duplicated, block: B:149:0x0219  */
    /* JADX WARN: Code duplicated, block: B:151:0x021d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0220  */
    /* JADX WARN: Code duplicated, block: B:154:0x0224  */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:157:0x022c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0238  */
    /* JADX WARN: Code duplicated, block: B:161:0x0244  */
    /* JADX WARN: Code duplicated, block: B:171:0x0291  */
    /* JADX WARN: Code duplicated, block: B:173:0x0296  */
    /* JADX WARN: Code duplicated, block: B:175:0x029b  */
    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo32649YbLdHgwGPDjtfZsN(zzbb zzbbVar, zzno zznoVar) {
        int i;
        int i2;
        int iM40613DjtfZsNJMl;
        int i3;
        int errorCode;
        int iM35698ixm;
        zzq zzqVar;
        int i4;
        int i5;
        if (zznoVar.m40558ixm() == 0) {
            return;
        }
        for (int i6 = 0; i6 < zznoVar.m40558ixm(); i6++) {
            int iM40557RSAaYb = zznoVar.m40557RSAaYb(i6);
            zznn zznnVarM40559zyhKqkFVOX = zznoVar.m40559zyhKqkFVOX(iM40557RSAaYb);
            if (iM40557RSAaYb == 0) {
                this.f44356VOXoBRSAa.mo40597EcrQTnpuWeUzy(zznnVarM40559zyhKqkFVOX);
            } else if (iM40557RSAaYb == 11) {
                this.f44356VOXoBRSAa.mo40605zyhKqkFVOX(zznnVarM40559zyhKqkFVOX, this.f44359XoBRSAaYbLdHgw);
            } else {
                this.f44356VOXoBRSAa.mo40608jtfZsNJMlC(zznnVarM40559zyhKqkFVOX);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zznoVar.m40556EcrQTnpuWeUzy(0)) {
            zznn zznnVarM40559zyhKqkFVOX2 = zznoVar.m40559zyhKqkFVOX(0);
            if (this.f44367Cixm != null) {
                m40615DjtfZs(zznnVarM40559zyhKqkFVOX2.f44247EcrQTnpuWeUzy, zznnVarM40559zyhKqkFVOX2.f44248RSAaYb);
            }
        }
        if (zznoVar.m40556EcrQTnpuWeUzy(2) && this.f44367Cixm != null) {
            zzgwm zzgwmVarM31580zyhKqkFVOX = zzbbVar.mo30722OXoBRSAaYbL().m31580zyhKqkFVOX();
            int size = zzgwmVarM31580zyhKqkFVOX.size();
            int i7 = 0;
            loop1: while (true) {
                if (i7 >= size) {
                    zzqVar = null;
                    break;
                }
                zzbm zzbmVar = (zzbm) zzgwmVarM31580zyhKqkFVOX.get(i7);
                int i8 = 0;
                while (true) {
                    i5 = i7 + 1;
                    if (i8 < zzbmVar.f30681zyhKqkFVOX) {
                        if (zzbmVar.m31513ixm(i8) && (zzqVar = zzbmVar.m31514zyhKqkFVOX(i8).f44855ixm) != null) {
                            break loop1;
                        } else {
                            i8++;
                        }
                    }
                }
                i7 = i5;
            }
            if (zzqVar != null) {
                PlaybackMetrics.Builder builder = this.f44367Cixm;
                String str = zzfl.f39469zyhKqkFVOX;
                PlaybackMetrics.Builder builderM19262zyhKqkFVOX = W6.m19262zyhKqkFVOX(builder);
                int i9 = 0;
                while (true) {
                    if (i9 >= zzqVar.f44345RSAaY) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = zzqVar.m40612zyhKqkFVOX(i9).f44284EcrQTnpuWeUz;
                    if (uuid.equals(zzg.f40304RSAaYb)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(zzg.f40307oBRSAaY)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(zzg.f40305ixm)) {
                            i4 = 6;
                            break;
                        }
                        i9++;
                    }
                }
                builderM19262zyhKqkFVOX.setDrmType(i4);
            }
        }
        if (zznoVar.m40556EcrQTnpuWeUzy(1011)) {
            this.f44357LdHgwGPDjtfZ++;
        }
        zzau zzauVar = this.f44369YbLdHgw;
        if (zzauVar != null) {
            Context context = this.f44377hKqkFVOX;
            int i10 = zzauVar.f28405hKqkFVOX;
            if (i10 == 1001) {
                i3 = 20;
            } else {
                zzjk zzjkVar = (zzjk) zzauVar;
                boolean z = zzjkVar.f43834VOXoBRSAa == 1;
                int i11 = zzjkVar.f43836zyhKqkFVO;
                Throwable cause = zzauVar.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof zzig) {
                        iM35698ixm = ((zzig) cause).f43538VOXoBRSAa;
                        i3 = 5;
                    } else if ((cause instanceof zzif) || (cause instanceof zzat)) {
                        iM35698ixm = 0;
                        i3 = 11;
                    } else {
                        boolean z2 = cause instanceof zzie;
                        if (z2 || (cause instanceof zzio)) {
                            if (zzer.m35063zyhKqkFVOX(context).m35066ixm() == 1) {
                                iM35698ixm = 0;
                                i3 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iM35698ixm = 0;
                                    i3 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iM35698ixm = 0;
                                    i3 = 7;
                                } else if (z2 && ((zzie) cause).f43451EcrQTnpuWeUz == 1) {
                                    iM35698ixm = 0;
                                    i3 = 4;
                                } else {
                                    iM35698ixm = 0;
                                    i3 = 8;
                                }
                            }
                        } else if (i10 == 1002) {
                            i3 = 21;
                        } else if (cause instanceof zzuf) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zzfl.m35698ixm(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iM40613DjtfZsNJMl = m40613DjtfZsNJMl(errorCode);
                                int i12 = iM40613DjtfZsNJMl;
                                iM35698ixm = errorCode;
                                i3 = i12;
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i3 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i3 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i3 = 29;
                            } else if (cause3 instanceof zzup) {
                                iM35698ixm = 0;
                                i3 = 23;
                            } else {
                                i3 = cause3 instanceof zzue ? 28 : 30;
                            }
                        } else if ((cause instanceof zzib) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i3 = 32;
                            } else {
                                iM35698ixm = 0;
                                i3 = 31;
                            }
                        } else {
                            iM35698ixm = 0;
                            i3 = 9;
                        }
                    }
                } else if (z) {
                    i3 = 35;
                    if (i11 != 0 && i11 != 1) {
                        if (!z && i11 == 3) {
                            i3 = 15;
                        } else if (!z && i11 == 2) {
                            iM35698ixm = 0;
                            i3 = 23;
                        } else if (cause instanceof zzvp) {
                            iM35698ixm = zzfl.m35698ixm(((zzvp) cause).f44903RSAaY);
                            i3 = 13;
                        } else {
                            iM40613DjtfZsNJMl = 14;
                            if (cause instanceof zzvl) {
                                errorCode = ((zzvl) cause).f44888hKqkFVOX;
                            } else if (cause instanceof OutOfMemoryError) {
                                i3 = 14;
                            } else if (cause instanceof zzsa) {
                                i3 = 17;
                            } else if (cause instanceof zzsd) {
                                errorCode = ((zzsd) cause).f44506hKqkFVOX;
                                iM40613DjtfZsNJMl = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iM40613DjtfZsNJMl = m40613DjtfZsNJMl(errorCode);
                            } else {
                                i3 = 22;
                            }
                            int i13 = iM40613DjtfZsNJMl;
                            iM35698ixm = errorCode;
                            i3 = i13;
                        }
                    }
                } else if (!z) {
                    if (!z) {
                    }
                    if (cause instanceof zzvp) {
                        iM35698ixm = zzfl.m35698ixm(((zzvp) cause).f44903RSAaY);
                        i3 = 13;
                    } else {
                        iM40613DjtfZsNJMl = 14;
                        if (cause instanceof zzvl) {
                            errorCode = ((zzvl) cause).f44888hKqkFVOX;
                        } else if (cause instanceof OutOfMemoryError) {
                            i3 = 14;
                        } else if (cause instanceof zzsa) {
                            i3 = 17;
                        } else if (cause instanceof zzsd) {
                            errorCode = ((zzsd) cause).f44506hKqkFVOX;
                            iM40613DjtfZsNJMl = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iM40613DjtfZsNJMl = m40613DjtfZsNJMl(errorCode);
                        } else {
                            i3 = 22;
                        }
                        int i14 = iM40613DjtfZsNJMl;
                        iM35698ixm = errorCode;
                        i3 = i14;
                    }
                } else {
                    if (!z) {
                    }
                    if (cause instanceof zzvp) {
                        iM35698ixm = zzfl.m35698ixm(((zzvp) cause).f44903RSAaY);
                        i3 = 13;
                    } else {
                        iM40613DjtfZsNJMl = 14;
                        if (cause instanceof zzvl) {
                            errorCode = ((zzvl) cause).f44888hKqkFVOX;
                        } else if (cause instanceof OutOfMemoryError) {
                            i3 = 14;
                        } else if (cause instanceof zzsa) {
                            i3 = 17;
                        } else if (cause instanceof zzsd) {
                            errorCode = ((zzsd) cause).f44506hKqkFVOX;
                            iM40613DjtfZsNJMl = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iM40613DjtfZsNJMl = m40613DjtfZsNJMl(errorCode);
                        } else {
                            i3 = 22;
                        }
                        int i15 = iM40613DjtfZsNJMl;
                        iM35698ixm = errorCode;
                        i3 = i15;
                    }
                }
                final PlaybackErrorEvent playbackErrorEventBuild = AbstractC0784j7.m20559zyhKqkFVOX().setTimeSinceCreatedMillis(jElapsedRealtime - this.f44370LdHgwGPDjtfZsNJM).setErrorCode(i3).setSubErrorCode(iM35698ixm).setException(zzauVar).build();
                this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpz
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f44343hKqkFVOX.m40626xm(playbackErrorEventBuild);
                    }
                });
                this.f44376tfZsNJMlCixm = true;
                this.f44369YbLdHgw = null;
            }
            iM35698ixm = 0;
            final PlaybackErrorEvent playbackErrorEventBuild2 = AbstractC0784j7.m20559zyhKqkFVOX().setTimeSinceCreatedMillis(jElapsedRealtime - this.f44370LdHgwGPDjtfZsNJM).setErrorCode(i3).setSubErrorCode(iM35698ixm).setException(zzauVar).build();
            this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44343hKqkFVOX.m40626xm(playbackErrorEventBuild2);
                }
            });
            this.f44376tfZsNJMlCixm = true;
            this.f44369YbLdHgw = null;
        }
        if (zznoVar.m40556EcrQTnpuWeUzy(2)) {
            zzbn zzbnVarMo30722OXoBRSAaYbL = zzbbVar.mo30722OXoBRSAaYbL();
            boolean zM31579EcrQTnpuWeUzy = zzbnVarMo30722OXoBRSAaYbL.m31579EcrQTnpuWeUzy(2);
            boolean zM31579EcrQTnpuWeUzy2 = zzbnVarMo30722OXoBRSAaYbL.m31579EcrQTnpuWeUzy(1);
            boolean zM31579EcrQTnpuWeUzy3 = zzbnVarMo30722OXoBRSAaYbL.m31579EcrQTnpuWeUzy(3);
            if (zM31579EcrQTnpuWeUzy || zM31579EcrQTnpuWeUzy2) {
                if (!zM31579EcrQTnpuWeUzy) {
                    m40620RSAaY(jElapsedRealtime, null, 0);
                }
                if (!zM31579EcrQTnpuWeUzy2) {
                    m40624LdHgwGPDjtfZsNJM(jElapsedRealtime, null, 0);
                }
                if (!zM31579EcrQTnpuWeUzy3) {
                    m40628jtfZsNJMlC(jElapsedRealtime, null, 0);
                }
            } else if (zM31579EcrQTnpuWeUzy3) {
                zM31579EcrQTnpuWeUzy3 = true;
                if (!zM31579EcrQTnpuWeUzy) {
                    m40620RSAaY(jElapsedRealtime, null, 0);
                }
                if (!zM31579EcrQTnpuWeUzy2) {
                    m40624LdHgwGPDjtfZsNJM(jElapsedRealtime, null, 0);
                }
                if (!zM31579EcrQTnpuWeUzy3) {
                    m40628jtfZsNJMlC(jElapsedRealtime, null, 0);
                }
            }
        }
        if (m40619VOXoBRSAa(this.f44353OXoBRS)) {
            zzv zzvVar = this.f44353OXoBRS.f44350zyhKqkFVOX;
            if (zzvVar.f44864AaYbLdHgwGPDjtfZ != -1) {
                m40620RSAaY(jElapsedRealtime, zzvVar, 0);
                this.f44353OXoBRS = null;
            }
        }
        if (m40619VOXoBRSAa(this.f44352xb13f1487)) {
            m40624LdHgwGPDjtfZsNJM(jElapsedRealtime, this.f44352xb13f1487.f44350zyhKqkFVOX, 0);
            this.f44352xb13f1487 = null;
        }
        if (m40619VOXoBRSAa(this.f44372VOXoBRSAaYb)) {
            m40628jtfZsNJMlC(jElapsedRealtime, this.f44372VOXoBRSAaYb.f44350zyhKqkFVOX, 0);
            this.f44372VOXoBRSAaYb = null;
        }
        switch (zzer.m35063zyhKqkFVOX(this.f44377hKqkFVOX).m35066ixm()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 9;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
            case 8:
            default:
                i = 1;
                break;
            case 7:
                i = 3;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 7;
                break;
        }
        if (i != this.f44364OXoBRSAa) {
            this.f44364OXoBRSAa = i;
            final NetworkEvent networkEventBuild = N6.m18293zyhKqkFVOX().setNetworkType(i).setTimeSinceCreatedMillis(jElapsedRealtime - this.f44370LdHgwGPDjtfZsNJM).build();
            this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44335hKqkFVOX.m40622sNJMlCixm(networkEventBuild);
                }
            });
        }
        if (zzbbVar.mo30720jtfZsNJMlC() != 2) {
            this.f44373Cixm = false;
        }
        if (((zznk) zzbbVar).m40524xm() == null) {
            this.f44363x6428a58a = false;
        } else if (zznoVar.m40556EcrQTnpuWeUzy(10)) {
            this.f44363x6428a58a = true;
        }
        int iMo30720jtfZsNJMlC = zzbbVar.mo30720jtfZsNJMlC();
        if (this.f44373Cixm) {
            i2 = 5;
        } else if (this.f44363x6428a58a) {
            i2 = 13;
        } else {
            i2 = 4;
            if (iMo30720jtfZsNJMlC == 4) {
                i2 = 11;
            } else if (iMo30720jtfZsNJMlC == 2) {
                int i16 = this.f44361eUzyhK;
                if (i16 == 0 || i16 == 2 || i16 == 12) {
                    i2 = 2;
                } else if (zzbbVar.mo30701fZsNJMl()) {
                    i2 = zzbbVar.mo30717YbLdHgwGPDjtfZsN() != 0 ? 10 : 6;
                } else {
                    i2 = 7;
                }
            } else if (iMo30720jtfZsNJMlC != 3) {
                i2 = (iMo30720jtfZsNJMlC != 1 || this.f44361eUzyhK == 0) ? this.f44361eUzyhK : 12;
            } else if (zzbbVar.mo30701fZsNJMl()) {
                i2 = zzbbVar.mo30717YbLdHgwGPDjtfZsN() != 0 ? 9 : 3;
            }
        }
        if (this.f44361eUzyhK != i2) {
            this.f44361eUzyhK = i2;
            this.f44376tfZsNJMlCixm = true;
            final PlaybackStateEvent playbackStateEventBuild = AbstractC1279u7.m21563zyhKqkFVOX().setState(this.f44361eUzyhK).setTimeSinceCreatedMillis(jElapsedRealtime - this.f44370LdHgwGPDjtfZsNJM).build();
            this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44337hKqkFVOX.m40625AaYbLdHgwGPDjtfZ(playbackStateEventBuild);
                }
            });
        }
        if (zznoVar.m40556EcrQTnpuWeUzy(1028)) {
            this.f44356VOXoBRSAa.mo40610oBRSAaY(zznoVar.m40559zyhKqkFVOX(1028));
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m40624LdHgwGPDjtfZsNJM(long j, zzv zzvVar, int i) {
        if (Objects.equals(this.f44354zyhKq, zzvVar)) {
            return;
        }
        int i2 = this.f44354zyhKq == null ? 1 : 0;
        this.f44354zyhKq = zzvVar;
        m40617fZsNJMl(0, j, zzvVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo32651zyhKq(zznn zznnVar, zzxb zzxbVar, zzxg zzxgVar, IOException iOException, boolean z) {
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ void m40625AaYbLdHgwGPDjtfZ(PlaybackStateEvent playbackStateEvent) {
        this.f44358RSAaY.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* synthetic */ void mo32652jtfZsNJMlC(zznn zznnVar, int i, long j) {
        AbstractC0527dH.m19989lCixm(this, zznnVar, i, j);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final /* synthetic */ void m40626xm(PlaybackErrorEvent playbackErrorEvent) {
        this.f44358RSAaY.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32653qkFVOXoBRSAaY(zznn zznnVar, zzjb zzjbVar) {
        this.f44371ixm += zzjbVar.f43782qkFVOXoBRSAaY;
        this.f44375Cixm += zzjbVar.f43783oBRSAaY;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m40627OXoBRSAaYbL() {
        PlaybackMetrics.Builder builder = this.f44367Cixm;
        if (builder != null && this.f44376tfZsNJMlCixm) {
            builder.setAudioUnderrunCount(this.f44357LdHgwGPDjtfZ);
            this.f44367Cixm.setVideoFramesDropped(this.f44371ixm);
            this.f44367Cixm.setVideoFramesPlayed(this.f44375Cixm);
            Long l = (Long) this.f44351lCixm.get(this.f44355EcrQTnpuWeU);
            this.f44367Cixm.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f44362ZsNJMlCixm.get(this.f44355EcrQTnpuWeU);
            this.f44367Cixm.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.f44367Cixm.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f44367Cixm.build();
            this.f44368EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44341hKqkFVOX.m40623EcrQTnpuWeUz(playbackMetricsBuild);
                }
            });
        }
        this.f44367Cixm = null;
        this.f44355EcrQTnpuWeU = null;
        this.f44357LdHgwGPDjtfZ = 0;
        this.f44371ixm = 0;
        this.f44375Cixm = 0;
        this.f44366sNJMlCixm = null;
        this.f44354zyhKq = null;
        this.f44365YbLdHgwGPDjtfZsN = null;
        this.f44376tfZsNJMlCixm = false;
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32654zyhKqkFVOX(zznn zznnVar, zzau zzauVar) {
        this.f44369YbLdHgw = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zznp
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo32655oBRSAaY(zznn zznnVar, zzba zzbaVar, zzba zzbaVar2, int i) {
        if (i == 1) {
            this.f44373Cixm = true;
            i = 1;
        }
        this.f44359XoBRSAaYbLdHgw = i;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m40628jtfZsNJMlC(long j, zzv zzvVar, int i) {
        if (Objects.equals(this.f44365YbLdHgwGPDjtfZsN, zzvVar)) {
            return;
        }
        int i2 = this.f44365YbLdHgwGPDjtfZsN == null ? 1 : 0;
        this.f44365YbLdHgwGPDjtfZsN = zzvVar;
        m40617fZsNJMl(2, j, zzvVar, i2);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m40629hKqkFVOX(TrackChangeEvent trackChangeEvent) {
        this.f44358RSAaY.reportTrackChangeEvent(trackChangeEvent);
    }
}
