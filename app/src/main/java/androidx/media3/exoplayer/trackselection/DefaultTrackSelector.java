package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AaYbLdHgwGPDj;
import com.dev47apps.obsdroidcam.AbstractC0753ib;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.dev47apps.obsdroidcam.ExecutorC2541xf6e04fed;
import com.dev47apps.obsdroidcam.InterfaceC0363Yc;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTrackSelector extends MappingTrackSelector implements RendererCapabilities.Listener {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final AbstractC0753ib f10966YbLdHgwGPDjtfZsN = AbstractC0753ib.m20466EcrQTnpuWeUzy(new Comparator() { // from class: com.dev47apps.obsdroidcam.㿥Q㚘øベTႱn㸷Ì㴿pᬮu㼏WᓖõᚾeỦU㻀ÈᴢÉ㱠Ú㔶z㓣ûᵈy㛞ÅㄶÃにÄ
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.m11427ixm((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f10967RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public AudioAttributes f10968fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SpatializerWrapperV32 f10969lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Parameters f10970puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ExoTrackSelection.Factory f10971jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f10972qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f10973oBRSAaY;

    public static final class AudioTrackInfo extends TrackInfo<AudioTrackInfo> implements Comparable<AudioTrackInfo> {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final Parameters f10974lCixm;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public final boolean f10975xb13f1487;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public final int f10976OXoBRS;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public final int f10977zyhKq;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final int f10978EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final int f10979XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final String f10980zyhKqkFVO;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final boolean f10981eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final boolean f10982ZsNJMlCixm;

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public final boolean f10983x6428a58a;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public final boolean f10984OXoBRSAa;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public final int f10985YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public final int f10986sNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final int f10987Cixm;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public final int f10988YbLdHgw;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f10989LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public final int f10990VOXoBRSAaYb;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public final boolean f10991Cixm;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final boolean f10992jtfZsNJMlC;

        public AudioTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, boolean z, InterfaceC0363Yc interfaceC0363Yc, int i4) {
            int i5;
            int iM11418zyhKqkFVO;
            int iM11418zyhKqkFVO2;
            super(i, trackGroup, i2);
            this.f10974lCixm = parameters;
            int i6 = parameters.f11021fZsNJMlCixm ? 24 : 16;
            this.f10981eUzyhK = parameters.f11024AaYbLdH && (i4 & i6) != 0;
            this.f10980zyhKqkFVO = DefaultTrackSelector.m11435VOXoBRSAaYb(this.f11075RSAaY.f7248RSAaYb);
            this.f10982ZsNJMlCixm = AbstractC0845kf.m20639zyhKq(i3, false);
            int i7 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i7 >= parameters.f7900zyhKq.size()) {
                    iM11418zyhKqkFVO = 0;
                    i7 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM11418zyhKqkFVO = DefaultTrackSelector.m11418zyhKqkFVO(this.f11075RSAaY, (String) parameters.f7900zyhKq.get(i7), false);
                    if (iM11418zyhKqkFVO > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f10987Cixm = i7;
            this.f10978EcrQTnpuWeU = iM11418zyhKqkFVO;
            this.f10979XoBRSAaYbLdHgw = DefaultTrackSelector.m11415EcrQTnpuWeU(this.f11075RSAaY.f7275jtfZsNJMlC, parameters.f7892RSAaYbLdHgwGP);
            Format format = this.f11075RSAaY;
            int i8 = format.f7275jtfZsNJMlC;
            this.f10984OXoBRSAa = i8 == 0 || (i8 & 1) != 0;
            this.f10975xb13f1487 = (format.f7280oBRSAaY & 1) != 0;
            int i9 = format.f7254RSAaY;
            this.f10990VOXoBRSAaYb = i9;
            this.f10986sNJMlCixm = format.f7272LdHgwGPDjtfZsNJM;
            int i10 = format.f7251lCixm;
            this.f10977zyhKq = i10;
            this.f10992jtfZsNJMlC = (i10 == -1 || i10 <= parameters.f7906zyhKqkFVOX) && (i9 == -1 || i9 <= parameters.f7885EcrQTnpuWeU) && interfaceC0363Yc.apply(format);
            String[] strArrM8321hKqkFVOXoB = Util.m8321hKqkFVOXoB();
            int i11 = 0;
            while (true) {
                if (i11 >= strArrM8321hKqkFVOXoB.length) {
                    iM11418zyhKqkFVO2 = 0;
                    i11 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM11418zyhKqkFVO2 = DefaultTrackSelector.m11418zyhKqkFVO(this.f11075RSAaY, strArrM8321hKqkFVOXoB[i11], false);
                    if (iM11418zyhKqkFVO2 > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f10988YbLdHgw = i11;
            this.f10976OXoBRS = iM11418zyhKqkFVO2;
            for (int i12 = 0; i12 < parameters.f7905OXoBRSAaYbL.size(); i12++) {
                String str = this.f11075RSAaY.f7273zyhKq;
                if (str != null && str.equals(parameters.f7905OXoBRSAaYbL.get(i12))) {
                    i5 = i12;
                    break;
                }
            }
            this.f10985YbLdHgwGPDjtfZsN = i5;
            this.f10991Cixm = AbstractC0845kf.m20632fZsNJMl(i3) == 128;
            this.f10983x6428a58a = AbstractC0845kf.m20630DjtfZs(i3) == 64;
            this.f10989LdHgwGPDjtfZsNJM = m11458YbLdHgwGPDjtfZsN(i3, z, i6);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static TnpuWeUzyhK m11453fZsNJMl(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, boolean z, InterfaceC0363Yc interfaceC0363Yc, int i2) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i3 = 0; i3 < trackGroup.f7842zyhKqkFVOX; i3++) {
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new AudioTrackInfo(i, trackGroup, i3, parameters, iArr[i3], z, interfaceC0363Yc, i2));
            }
            return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static int m11454puWeUzyhK(List list, List list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo11459oBRSAaY(AudioTrackInfo audioTrackInfo) {
            int i;
            String str;
            int i2;
            if (!this.f10974lCixm.f11026xm && ((i2 = this.f11075RSAaY.f7254RSAaY) == -1 || i2 != audioTrackInfo.f11075RSAaY.f7254RSAaY)) {
                return false;
            }
            if (!this.f10981eUzyhK && ((str = this.f11075RSAaY.f7273zyhKq) == null || !TextUtils.equals(str, audioTrackInfo.f11075RSAaY.f7273zyhKq))) {
                return false;
            }
            Parameters parameters = this.f10974lCixm;
            if (!parameters.f11033oBRSAaYb && ((i = this.f11075RSAaY.f7272LdHgwGPDjtfZsNJM) == -1 || i != audioTrackInfo.f11075RSAaY.f7272LdHgwGPDjtfZsNJM)) {
                return false;
            }
            if (parameters.f11027qkFVOXoB) {
                return true;
            }
            return this.f10991Cixm == audioTrackInfo.f10991Cixm && this.f10983x6428a58a == audioTrackInfo.f10983x6428a58a;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int mo11456RSAaYb() {
            return this.f10989LdHgwGPDjtfZsNJM;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            AbstractC0753ib abstractC0753ibMo18359oBRSAaY = (this.f10992jtfZsNJMlC && this.f10982ZsNJMlCixm) ? DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN : DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN.mo18359oBRSAaY();
            AaYbLdHgwGPDj aaYbLdHgwGPDjMo25050jtfZsNJMlC = AaYbLdHgwGPDj.m25044fZsNJMl().mo25051qkFVOXoBRSAaY(this.f10982ZsNJMlCixm, audioTrackInfo.f10982ZsNJMlCixm).mo25050jtfZsNJMlC(Integer.valueOf(this.f10987Cixm), Integer.valueOf(audioTrackInfo.f10987Cixm), AbstractC0753ib.m20467ixm().mo18359oBRSAaY()).mo25047RSAaYb(this.f10978EcrQTnpuWeU, audioTrackInfo.f10978EcrQTnpuWeU).mo25047RSAaYb(this.f10979XoBRSAaYbLdHgw, audioTrackInfo.f10979XoBRSAaYbLdHgw).mo25051qkFVOXoBRSAaY(this.f10975xb13f1487, audioTrackInfo.f10975xb13f1487).mo25051qkFVOXoBRSAaY(this.f10984OXoBRSAa, audioTrackInfo.f10984OXoBRSAa).mo25050jtfZsNJMlC(Integer.valueOf(this.f10988YbLdHgw), Integer.valueOf(audioTrackInfo.f10988YbLdHgw), AbstractC0753ib.m20467ixm().mo18359oBRSAaY()).mo25047RSAaYb(this.f10976OXoBRS, audioTrackInfo.f10976OXoBRS).mo25051qkFVOXoBRSAaY(this.f10992jtfZsNJMlC, audioTrackInfo.f10992jtfZsNJMlC).mo25050jtfZsNJMlC(Integer.valueOf(this.f10985YbLdHgwGPDjtfZsN), Integer.valueOf(audioTrackInfo.f10985YbLdHgwGPDjtfZsN), AbstractC0753ib.m20467ixm().mo18359oBRSAaY());
            if (this.f10974lCixm.f7908hKqkFVOX) {
                aaYbLdHgwGPDjMo25050jtfZsNJMlC = aaYbLdHgwGPDjMo25050jtfZsNJMlC.mo25050jtfZsNJMlC(Integer.valueOf(this.f10977zyhKq), Integer.valueOf(audioTrackInfo.f10977zyhKq), DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN.mo18359oBRSAaY());
            }
            AaYbLdHgwGPDj aaYbLdHgwGPDjMo25050jtfZsNJMlC2 = aaYbLdHgwGPDjMo25050jtfZsNJMlC.mo25051qkFVOXoBRSAaY(this.f10991Cixm, audioTrackInfo.f10991Cixm).mo25051qkFVOXoBRSAaY(this.f10983x6428a58a, audioTrackInfo.f10983x6428a58a).mo25050jtfZsNJMlC(Integer.valueOf(this.f10990VOXoBRSAaYb), Integer.valueOf(audioTrackInfo.f10990VOXoBRSAaYb), abstractC0753ibMo18359oBRSAaY).mo25050jtfZsNJMlC(Integer.valueOf(this.f10986sNJMlCixm), Integer.valueOf(audioTrackInfo.f10986sNJMlCixm), abstractC0753ibMo18359oBRSAaY);
            if (Util.m8380ixm(this.f10980zyhKqkFVO, audioTrackInfo.f10980zyhKqkFVO)) {
                aaYbLdHgwGPDjMo25050jtfZsNJMlC2 = aaYbLdHgwGPDjMo25050jtfZsNJMlC2.mo25050jtfZsNJMlC(Integer.valueOf(this.f10977zyhKq), Integer.valueOf(audioTrackInfo.f10977zyhKq), abstractC0753ibMo18359oBRSAaY);
            }
            return aaYbLdHgwGPDjMo25050jtfZsNJMlC2.mo25048lCixm();
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int m11458YbLdHgwGPDjtfZsN(int i, boolean z, int i2) {
            if (!AbstractC0845kf.m20639zyhKq(i, this.f10974lCixm.f11025HgwGPDjtf)) {
                return 0;
            }
            if (!this.f10992jtfZsNJMlC && !this.f10974lCixm.f11023x30d4d93a) {
                return 0;
            }
            Parameters parameters = this.f10974lCixm;
            if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2 && !DefaultTrackSelector.m11425sNJMlCixm(parameters, i, this.f11075RSAaY)) {
                return 0;
            }
            if (!AbstractC0845kf.m20639zyhKq(i, false) || !this.f10992jtfZsNJMlC || this.f11075RSAaY.f7251lCixm == -1) {
                return 1;
            }
            Parameters parameters2 = this.f10974lCixm;
            if (parameters2.f7896EcrQTnpuWeUz || parameters2.f7908hKqkFVOX) {
                return 1;
            }
            return ((!parameters2.f11019yhKqkFVOXoB && z) || parameters2.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2 || (i & i2) == 0) ? 1 : 2;
        }
    }

    public static final class ImageTrackInfo extends TrackInfo<ImageTrackInfo> implements Comparable<ImageTrackInfo> {

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f10993LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final int f10994jtfZsNJMlC;

        public ImageTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3) {
            super(i, trackGroup, i2);
            this.f10993LdHgwGPDjtfZsNJM = AbstractC0845kf.m20639zyhKq(i3, parameters.f11025HgwGPDjtf) ? 1 : 0;
            this.f10994jtfZsNJMlC = this.f11075RSAaY.m7400RSAaYb();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static TnpuWeUzyhK m11460fZsNJMl(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i2 = 0; i2 < trackGroup.f7842zyhKqkFVOX; i2++) {
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new ImageTrackInfo(i, trackGroup, i2, parameters, iArr[i2]));
            }
            return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static int m11461puWeUzyhK(List list, List list2) {
            return ((ImageTrackInfo) list.get(0)).compareTo((ImageTrackInfo) list2.get(0));
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo11456RSAaYb() {
            return this.f10993LdHgwGPDjtfZsNJM;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(ImageTrackInfo imageTrackInfo) {
            return Integer.compare(this.f10994jtfZsNJMlC, imageTrackInfo.f10994jtfZsNJMlC);
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo11459oBRSAaY(ImageTrackInfo imageTrackInfo) {
            return false;
        }
    }

    public static final class OtherTrackScore implements Comparable<OtherTrackScore> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final boolean f10995EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final boolean f10996hKqkFVOX;

        public OtherTrackScore(Format format, int i) {
            this.f10996hKqkFVOX = (format.f7280oBRSAaY & 1) != 0;
            this.f10995EcrQTnpuWeUz = AbstractC0845kf.m20639zyhKq(i, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(OtherTrackScore otherTrackScore) {
            return AaYbLdHgwGPDj.m25044fZsNJMl().mo25051qkFVOXoBRSAaY(this.f10995EcrQTnpuWeUz, otherTrackScore.f10995EcrQTnpuWeUz).mo25051qkFVOXoBRSAaY(this.f10996hKqkFVOX, otherTrackScore.f10996hKqkFVOX).mo25048lCixm();
        }
    }

    public static final class Parameters extends TrackSelectionParameters {

        /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
        public static final String f10997lCixm;

        /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
        public static final Parameters f10998LdHgwGPDj;

        /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
        public static final String f10999kFVOXoB;

        /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
        public static final String f11000fZsNJMlCix;

        /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
        public static final String f11001JMlC;

        /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
        public static final String f11002puWeUzyh;

        /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
        public static final String f11003tfZsNJ;

        /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
        public static final String f11004TnpuWeUzyhK;

        /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
        public static final String f11005hKqkFVO;

        /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
        public static final String f11006XoBRSAaYbLdH;

        /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
        public static final String f11007zyhKq;

        /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
        public static final String f11008RSAaYbLdHgwGPDjt;

        /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
        public static final String f11009qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
        public static final String f11010EcrQTnpuWeUzyhK;

        /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
        public static final String f11011EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
        public static final String f11012npuWeUzy;

        /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
        public static final String f11013qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
        public static final String f11014Cixm;

        /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
        public static final Parameters f11015HgwGPDjtfZsNJMl;

        /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
        public static final String f11016fZsNJMl;

        /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
        public static final String f11017x9b5a29ab;

        /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
        public final SparseArray f11018yhKqkFVOX;

        /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
        public final boolean f11019yhKqkFVOXoB;

        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
        public final boolean f11020hKqkFVOXoB;

        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
        public final boolean f11021fZsNJMlCixm;

        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
        public final boolean f11022EcrQTnpuW;

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public final boolean f11023x30d4d93a;

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public final boolean f11024AaYbLdH;

        /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
        public final boolean f11025HgwGPDjtf;

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public final boolean f11026xm;

        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
        public final boolean f11027qkFVOXoB;

        /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
        public final boolean f11028sNJMlC;

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public final boolean f11029JMlC;

        /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
        public final boolean f11030Cixm;

        /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
        public final SparseBooleanArray f11031bLdHgwGPDjtfZs;

        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
        public final boolean f11032oBRSAaYbLdHgwGPD;

        /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
        public final boolean f11033oBRSAaYb;

        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
        public final boolean f11034jtfZsNJMl;

        public static final class Builder extends TrackSelectionParameters.Builder {

            /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
            public boolean f11035lCixm;

            /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
            public boolean f11036xb13f1487;

            /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
            public boolean f11037OXoBRS;

            /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
            public final SparseArray f11038zyhKq;

            /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
            public boolean f11039EcrQTnpuWeU;

            /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
            public boolean f11040XoBRSAaYbLdHgw;

            /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
            public boolean f11041zyhKqkFVO;

            /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
            public boolean f11042eUzyhK;

            /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
            public boolean f11043ZsNJMlCixm;

            /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
            public boolean f11044OXoBRSAa;

            /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
            public final SparseBooleanArray f11045YbLdHgwGPDjtfZsN;

            /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
            public boolean f11046sNJMlCixm;

            /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
            public boolean f11047Cixm;

            /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
            public boolean f11048YbLdHgw;

            /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
            public boolean f11049LdHgwGPDjtfZsNJM;

            /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
            public boolean f11050VOXoBRSAaYb;

            /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
            public boolean f11051jtfZsNJMlC;

            /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
            public static SparseArray m11475(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
                }
                return sparseArray2;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Parameters mo7921LdHgwGPDjtfZsNJM() {
                return new Parameters(this);
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Builder mo7917EcrQTnpuWeU(int i, int i2, boolean z) {
                super.mo7917EcrQTnpuWeU(i, i2, z);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Builder mo7919ZsNJMlCixm(Context context) {
                super.mo7919ZsNJMlCixm(context);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Builder mo7920Cixm(Context context, boolean z) {
                super.mo7920Cixm(context, z);
                return this;
            }

            /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
            public Builder m11497SAaYbLdH(boolean z) {
                this.f11048YbLdHgw = z;
                return this;
            }

            /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
            public final void m11498Cixm() {
                this.f11049LdHgwGPDjtfZsNJM = true;
                this.f11051jtfZsNJMlC = false;
                this.f11041zyhKqkFVO = true;
                this.f11035lCixm = false;
                this.f11043ZsNJMlCixm = true;
                this.f11039EcrQTnpuWeU = false;
                this.f11047Cixm = false;
                this.f11040XoBRSAaYbLdHgw = false;
                this.f11042eUzyhK = false;
                this.f11044OXoBRSAa = true;
                this.f11048YbLdHgw = true;
                this.f11037OXoBRS = true;
                this.f11036xb13f1487 = false;
                this.f11050VOXoBRSAaYb = true;
                this.f11046sNJMlCixm = false;
            }

            /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
            public Builder m11499zyhK(boolean z) {
                super.m7916lCixm(z);
                return this;
            }

            /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
            public Builder m11500MlCixm(TrackSelectionParameters trackSelectionParameters) {
                super.m7918zyhKqkFVO(trackSelectionParameters);
                return this;
            }

            @Deprecated
            public Builder() {
                this.f11038zyhKq = new SparseArray();
                this.f11045YbLdHgwGPDjtfZsN = new SparseBooleanArray();
                m11498Cixm();
            }

            public Builder(Context context) {
                super(context);
                this.f11038zyhKq = new SparseArray();
                this.f11045YbLdHgwGPDjtfZsN = new SparseBooleanArray();
                m11498Cixm();
            }

            public Builder(Parameters parameters) {
                super(parameters);
                this.f11049LdHgwGPDjtfZsNJM = parameters.f11029JMlC;
                this.f11051jtfZsNJMlC = parameters.f11022EcrQTnpuW;
                this.f11041zyhKqkFVO = parameters.f11020hKqkFVOXoB;
                this.f11035lCixm = parameters.f11034jtfZsNJMl;
                this.f11043ZsNJMlCixm = parameters.f11023x30d4d93a;
                this.f11039EcrQTnpuWeU = parameters.f11024AaYbLdH;
                this.f11047Cixm = parameters.f11033oBRSAaYb;
                this.f11040XoBRSAaYbLdHgw = parameters.f11026xm;
                this.f11042eUzyhK = parameters.f11027qkFVOXoB;
                this.f11044OXoBRSAa = parameters.f11021fZsNJMlCixm;
                this.f11048YbLdHgw = parameters.f11028sNJMlC;
                this.f11037OXoBRS = parameters.f11025HgwGPDjtf;
                this.f11036xb13f1487 = parameters.f11032oBRSAaYbLdHgwGPD;
                this.f11050VOXoBRSAaYb = parameters.f11019yhKqkFVOXoB;
                this.f11046sNJMlCixm = parameters.f11030Cixm;
                this.f11038zyhKq = m11475(parameters.f11018yhKqkFVOX);
                this.f11045YbLdHgwGPDjtfZsN = parameters.f11031bLdHgwGPDjtfZs.clone();
            }
        }

        static {
            Parameters parametersMo7921LdHgwGPDjtfZsNJM = new Builder().mo7921LdHgwGPDjtfZsNJM();
            f10998LdHgwGPDj = parametersMo7921LdHgwGPDjtfZsNJM;
            f11015HgwGPDjtfZsNJMl = parametersMo7921LdHgwGPDjtfZsNJM;
            f11014Cixm = Util.m8424oBRSAaYbLdHgwGPD(1000);
            f11002puWeUzyh = Util.m8424oBRSAaYbLdHgwGPD(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY);
            f11000fZsNJMlCix = Util.m8424oBRSAaYbLdHgwGPD(1002);
            f11005hKqkFVO = Util.m8424oBRSAaYbLdHgwGPD(1003);
            f11010EcrQTnpuWeUzyhK = Util.m8424oBRSAaYbLdHgwGPD(1004);
            f11017x9b5a29ab = Util.m8424oBRSAaYbLdHgwGPD(WebSocketProtocol.CLOSE_NO_STATUS_CODE);
            f11007zyhKq = Util.m8424oBRSAaYbLdHgwGPD(1006);
            f11001JMlC = Util.m8424oBRSAaYbLdHgwGPD(1007);
            f11013qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(1008);
            f11003tfZsNJ = Util.m8424oBRSAaYbLdHgwGPD(1009);
            f10997lCixm = Util.m8424oBRSAaYbLdHgwGPD(1010);
            f11016fZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(1011);
            f11011EcrQTnpuWeUzy = Util.m8424oBRSAaYbLdHgwGPD(1012);
            f10999kFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(1013);
            f11004TnpuWeUzyhK = Util.m8424oBRSAaYbLdHgwGPD(1014);
            f11012npuWeUzy = Util.m8424oBRSAaYbLdHgwGPD(1015);
            f11006XoBRSAaYbLdH = Util.m8424oBRSAaYbLdHgwGPD(1016);
            f11009qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(1017);
            f11008RSAaYbLdHgwGPDjt = Util.m8424oBRSAaYbLdHgwGPD(1018);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static boolean m11466RSAaYb(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !m11470oBRSAaY((Map) sparseArray.valueAt(i), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static boolean m11467ixm(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Parameters m11469qkFVOXoBRSAaY(Context context) {
            return new Builder(context).mo7921LdHgwGPDjtfZsNJM();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static boolean m11470oBRSAaY(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                TrackGroupArray trackGroupArray = (TrackGroupArray) entry.getKey();
                if (!map2.containsKey(trackGroupArray) || !Util.m8380ixm(entry.getValue(), map2.get(trackGroupArray))) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Parameters.class == obj.getClass()) {
                Parameters parameters = (Parameters) obj;
                if (super.equals(parameters) && this.f11029JMlC == parameters.f11029JMlC && this.f11022EcrQTnpuW == parameters.f11022EcrQTnpuW && this.f11020hKqkFVOXoB == parameters.f11020hKqkFVOXoB && this.f11034jtfZsNJMl == parameters.f11034jtfZsNJMl && this.f11023x30d4d93a == parameters.f11023x30d4d93a && this.f11024AaYbLdH == parameters.f11024AaYbLdH && this.f11033oBRSAaYb == parameters.f11033oBRSAaYb && this.f11026xm == parameters.f11026xm && this.f11027qkFVOXoB == parameters.f11027qkFVOXoB && this.f11021fZsNJMlCixm == parameters.f11021fZsNJMlCixm && this.f11028sNJMlC == parameters.f11028sNJMlC && this.f11025HgwGPDjtf == parameters.f11025HgwGPDjtf && this.f11032oBRSAaYbLdHgwGPD == parameters.f11032oBRSAaYbLdHgwGPD && this.f11019yhKqkFVOXoB == parameters.f11019yhKqkFVOXoB && this.f11030Cixm == parameters.f11030Cixm && m11467ixm(this.f11031bLdHgwGPDjtfZs, parameters.f11031bLdHgwGPDjtfZs) && m11466RSAaYb(this.f11018yhKqkFVOX, parameters.f11018yhKqkFVOX)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f11029JMlC ? 1 : 0)) * 31) + (this.f11022EcrQTnpuW ? 1 : 0)) * 31) + (this.f11020hKqkFVOXoB ? 1 : 0)) * 31) + (this.f11034jtfZsNJMl ? 1 : 0)) * 31) + (this.f11023x30d4d93a ? 1 : 0)) * 31) + (this.f11024AaYbLdH ? 1 : 0)) * 31) + (this.f11033oBRSAaYb ? 1 : 0)) * 31) + (this.f11026xm ? 1 : 0)) * 31) + (this.f11027qkFVOXoB ? 1 : 0)) * 31) + (this.f11021fZsNJMlCixm ? 1 : 0)) * 31) + (this.f11028sNJMlC ? 1 : 0)) * 31) + (this.f11025HgwGPDjtf ? 1 : 0)) * 31) + (this.f11032oBRSAaYbLdHgwGPD ? 1 : 0)) * 31) + (this.f11019yhKqkFVOXoB ? 1 : 0)) * 31) + (this.f11030Cixm ? 1 : 0);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m11471fZsNJMl(int i, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f11018yhKqkFVOX.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public SelectionOverride m11472lCixm(int i, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f11018yhKqkFVOX.get(i);
            if (map != null) {
                return (SelectionOverride) map.get(trackGroupArray);
            }
            return null;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m11473puWeUzyhK(int i) {
            return this.f11031bLdHgwGPDjtfZs.get(i);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m11474jtfZsNJMlC() {
            return new Builder();
        }

        public Parameters(Builder builder) {
            super(builder);
            this.f11029JMlC = builder.f11049LdHgwGPDjtfZsNJM;
            this.f11022EcrQTnpuW = builder.f11051jtfZsNJMlC;
            this.f11020hKqkFVOXoB = builder.f11041zyhKqkFVO;
            this.f11034jtfZsNJMl = builder.f11035lCixm;
            this.f11023x30d4d93a = builder.f11043ZsNJMlCixm;
            this.f11024AaYbLdH = builder.f11039EcrQTnpuWeU;
            this.f11033oBRSAaYb = builder.f11047Cixm;
            this.f11026xm = builder.f11040XoBRSAaYbLdHgw;
            this.f11027qkFVOXoB = builder.f11042eUzyhK;
            this.f11021fZsNJMlCixm = builder.f11044OXoBRSAa;
            this.f11028sNJMlC = builder.f11048YbLdHgw;
            this.f11025HgwGPDjtf = builder.f11037OXoBRS;
            this.f11032oBRSAaYbLdHgwGPD = builder.f11036xb13f1487;
            this.f11019yhKqkFVOXoB = builder.f11050VOXoBRSAaYb;
            this.f11030Cixm = builder.f11046sNJMlCixm;
            this.f11018yhKqkFVOX = builder.f11038zyhKq;
            this.f11031bLdHgwGPDjtfZs = builder.f11045YbLdHgwGPDjtfZsN;
        }
    }

    @Deprecated
    public static final class ParametersBuilder extends TrackSelectionParameters.Builder {

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final Parameters.Builder f11052LdHgwGPDjtfZsNJM = new Parameters.Builder();

        @Deprecated
        public ParametersBuilder() {
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Parameters mo7921LdHgwGPDjtfZsNJM() {
            return this.f11052LdHgwGPDjtfZsNJM.mo7921LdHgwGPDjtfZsNJM();
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ParametersBuilder mo7919ZsNJMlCixm(Context context) {
            this.f11052LdHgwGPDjtfZsNJM.mo7919ZsNJMlCixm(context);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ParametersBuilder mo7917EcrQTnpuWeU(int i, int i2, boolean z) {
            this.f11052LdHgwGPDjtfZsNJM.mo7917EcrQTnpuWeU(i, i2, z);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ParametersBuilder mo7920Cixm(Context context, boolean z) {
            this.f11052LdHgwGPDjtfZsNJM.mo7920Cixm(context, z);
            return this;
        }
    }

    public static final class SelectionOverride {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int[] f11056EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11057ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11058zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final String f11053RSAaYb = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final String f11055oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final String f11054jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(2);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && SelectionOverride.class == obj.getClass()) {
                SelectionOverride selectionOverride = (SelectionOverride) obj;
                if (this.f11058zyhKqkFVOX == selectionOverride.f11058zyhKqkFVOX && Arrays.equals(this.f11056EcrQTnpuWeUzy, selectionOverride.f11056EcrQTnpuWeUzy) && this.f11057ixm == selectionOverride.f11057ixm) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f11058zyhKqkFVOX * 31) + Arrays.hashCode(this.f11056EcrQTnpuWeUzy)) * 31) + this.f11057ixm;
        }
    }

    public static class SpatializerWrapperV32 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f11059EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Spatializer$OnSpatializerStateChangedListener f11060RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Handler f11061ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Spatializer f11062zyhKqkFVOX;

        public SpatializerWrapperV32(Spatializer spatializer) {
            this.f11062zyhKqkFVOX = spatializer;
            this.f11059EcrQTnpuWeUzy = spatializer.getImmersiveAudioLevel() != 0;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static SpatializerWrapperV32 m11505qkFVOXoBRSAaY(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new SpatializerWrapperV32(audioManager.getSpatializer());
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m11506EcrQTnpuWeUzy(final DefaultTrackSelector defaultTrackSelector, Looper looper) {
            if (this.f11060RSAaYb == null && this.f11061ixm == null) {
                this.f11060RSAaYb = new Spatializer$OnSpatializerStateChangedListener() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.SpatializerWrapperV32.1
                    public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
                        defaultTrackSelector.m11439OXoBRS();
                    }

                    public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
                        defaultTrackSelector.m11439OXoBRS();
                    }
                };
                Handler handler = new Handler(looper);
                this.f11061ixm = handler;
                Spatializer spatializer = this.f11062zyhKqkFVOX;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new ExecutorC2541xf6e04fed(handler), this.f11060RSAaYb);
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m11507RSAaYb() {
            return this.f11062zyhKqkFVOX.isEnabled();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m11508ixm() {
            return this.f11062zyhKqkFVOX.isAvailable();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m11509zyhKqkFVOX(AudioAttributes audioAttributes, Format format) {
            int iM8336OXoBRS = Util.m8336OXoBRS(("audio/eac3-joc".equals(format.f7273zyhKq) && format.f7254RSAaY == 16) ? 12 : format.f7254RSAaY);
            if (iM8336OXoBRS == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM8336OXoBRS);
            int i = format.f7272LdHgwGPDjtfZsNJM;
            if (i != -1) {
                channelMask.setSampleRate(i);
            }
            return this.f11062zyhKqkFVOX.canBeSpatialized(audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX, channelMask.build());
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m11510jtfZsNJMlC() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f11060RSAaYb;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f11061ixm == null) {
                return;
            }
            this.f11062zyhKqkFVOX.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) Util.m8338lCixm(this.f11061ixm)).removeCallbacksAndMessages(null);
            this.f11061ixm = null;
            this.f11060RSAaYb = null;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m11511oBRSAaY() {
            return this.f11059EcrQTnpuWeUzy;
        }
    }

    public static final class TextTrackInfo extends TrackInfo<TextTrackInfo> implements Comparable<TextTrackInfo> {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final boolean f11065lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final int f11066EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final int f11067XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final boolean f11068zyhKqkFVO;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final boolean f11069eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final int f11070ZsNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final int f11071Cixm;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f11072LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final boolean f11073jtfZsNJMlC;

        public TextTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, String str) {
            int iM11418zyhKqkFVO;
            super(i, trackGroup, i2);
            int i4 = 0;
            this.f11073jtfZsNJMlC = AbstractC0845kf.m20639zyhKq(i3, false);
            int i5 = this.f11075RSAaY.f7280oBRSAaY & (~parameters.f7903xm);
            this.f11068zyhKqkFVO = (i5 & 1) != 0;
            this.f11065lCixm = (i5 & 2) != 0;
            TnpuWeUzyhK tnpuWeUzyhKM22172hKqkFVOX = parameters.f7894ixm.isEmpty() ? TnpuWeUzyhK.m22172hKqkFVOX("") : parameters.f7894ixm;
            int i6 = 0;
            while (true) {
                if (i6 >= tnpuWeUzyhKM22172hKqkFVOX.size()) {
                    i6 = Integer.MAX_VALUE;
                    iM11418zyhKqkFVO = 0;
                    break;
                } else {
                    iM11418zyhKqkFVO = DefaultTrackSelector.m11418zyhKqkFVO(this.f11075RSAaY, (String) tnpuWeUzyhKM22172hKqkFVOX.get(i6), parameters.f7890sNJMlCixm);
                    if (iM11418zyhKqkFVO > 0) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f11070ZsNJMlCixm = i6;
            this.f11066EcrQTnpuWeU = iM11418zyhKqkFVO;
            int iM11415EcrQTnpuWeU = DefaultTrackSelector.m11415EcrQTnpuWeU(this.f11075RSAaY.f7275jtfZsNJMlC, parameters.f7889lCixm);
            this.f11071Cixm = iM11415EcrQTnpuWeU;
            this.f11069eUzyhK = (this.f11075RSAaY.f7275jtfZsNJMlC & 1088) != 0;
            int iM11418zyhKqkFVO2 = DefaultTrackSelector.m11418zyhKqkFVO(this.f11075RSAaY, str, DefaultTrackSelector.m11435VOXoBRSAaYb(str) == null);
            this.f11067XoBRSAaYbLdHgw = iM11418zyhKqkFVO2;
            boolean z = iM11418zyhKqkFVO > 0 || (parameters.f7894ixm.isEmpty() && iM11415EcrQTnpuWeU > 0) || this.f11068zyhKqkFVO || (this.f11065lCixm && iM11418zyhKqkFVO2 > 0);
            if (AbstractC0845kf.m20639zyhKq(i3, parameters.f11025HgwGPDjtf) && z) {
                i4 = 1;
            }
            this.f11072LdHgwGPDjtfZsNJM = i4;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static TnpuWeUzyhK m11512fZsNJMl(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, String str) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i2 = 0; i2 < trackGroup.f7842zyhKqkFVOX; i2++) {
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new TextTrackInfo(i, trackGroup, i2, parameters, iArr[i2], str));
            }
            return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static int m11513puWeUzyhK(List list, List list2) {
            return ((TextTrackInfo) list.get(0)).compareTo((TextTrackInfo) list2.get(0));
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo11456RSAaYb() {
            return this.f11072LdHgwGPDjtfZsNJM;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(TextTrackInfo textTrackInfo) {
            AaYbLdHgwGPDj aaYbLdHgwGPDjMo25047RSAaYb = AaYbLdHgwGPDj.m25044fZsNJMl().mo25051qkFVOXoBRSAaY(this.f11073jtfZsNJMlC, textTrackInfo.f11073jtfZsNJMlC).mo25050jtfZsNJMlC(Integer.valueOf(this.f11070ZsNJMlCixm), Integer.valueOf(textTrackInfo.f11070ZsNJMlCixm), AbstractC0753ib.m20467ixm().mo18359oBRSAaY()).mo25047RSAaYb(this.f11066EcrQTnpuWeU, textTrackInfo.f11066EcrQTnpuWeU).mo25047RSAaYb(this.f11071Cixm, textTrackInfo.f11071Cixm).mo25051qkFVOXoBRSAaY(this.f11068zyhKqkFVO, textTrackInfo.f11068zyhKqkFVO).mo25050jtfZsNJMlC(Boolean.valueOf(this.f11065lCixm), Boolean.valueOf(textTrackInfo.f11065lCixm), this.f11066EcrQTnpuWeU == 0 ? AbstractC0753ib.m20467ixm() : AbstractC0753ib.m20467ixm().mo18359oBRSAaY()).mo25047RSAaYb(this.f11067XoBRSAaYbLdHgw, textTrackInfo.f11067XoBRSAaYbLdHgw);
            if (this.f11071Cixm == 0) {
                aaYbLdHgwGPDjMo25047RSAaYb = aaYbLdHgwGPDjMo25047RSAaYb.mo25049puWeUzyhK(this.f11069eUzyhK, textTrackInfo.f11069eUzyhK);
            }
            return aaYbLdHgwGPDjMo25047RSAaYb.mo25048lCixm();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo11459oBRSAaY(TextTrackInfo textTrackInfo) {
            return false;
        }
    }

    public static abstract class TrackInfo<T extends TrackInfo<T>> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f11074VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final Format f11075RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final TrackGroup f11076EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f11077hKqkFVOX;

        public interface Factory<T extends TrackInfo<T>> {
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            List mo11516zyhKqkFVOX(int i, TrackGroup trackGroup, int[] iArr);
        }

        public TrackInfo(int i, TrackGroup trackGroup, int i2) {
            this.f11077hKqkFVOX = i;
            this.f11076EcrQTnpuWeUz = trackGroup;
            this.f11074VOXoBRSAa = i2;
            this.f11075RSAaY = trackGroup.m7881zyhKqkFVOX(i2);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract int mo11456RSAaYb();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public abstract boolean mo11459oBRSAaY(TrackInfo trackInfo);
    }

    public static final class VideoTrackInfo extends TrackInfo<VideoTrackInfo> {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final boolean f11078lCixm;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public final boolean f11079xb13f1487;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public final int f11080OXoBRS;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final int f11081EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final int f11082XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final boolean f11083zyhKqkFVO;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final int f11084eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final boolean f11085ZsNJMlCixm;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public final boolean f11086OXoBRSAa;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public final int f11087sNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final int f11088Cixm;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public final boolean f11089YbLdHgw;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final boolean f11090LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public final boolean f11091VOXoBRSAaYb;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final Parameters f11092jtfZsNJMlC;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public VideoTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, int i4, boolean z) {
            boolean z2;
            boolean z3;
            Format format;
            int i5;
            int i6;
            int i7;
            Format format2;
            int i8;
            int i9;
            int i10;
            super(i, trackGroup, i2);
            this.f11092jtfZsNJMlC = parameters;
            int i11 = parameters.f11020hKqkFVOXoB ? 24 : 16;
            this.f11089YbLdHgw = parameters.f11022EcrQTnpuW && (i4 & i11) != 0;
            if (!z || (((i8 = (format2 = this.f11075RSAaY).f7266ixm) != -1 && i8 > parameters.f7898zyhKqkFVOX) || ((i9 = format2.f7257lCixm) != -1 && i9 > parameters.f7881EcrQTnpuWeUzy))) {
                z2 = false;
            } else {
                float f = format2.f7276xm;
                if ((f == -1.0f || f <= parameters.f7895ixm) && ((i10 = format2.f7251lCixm) == -1 || i10 <= parameters.f7883RSAaYb)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            this.f11090LdHgwGPDjtfZsNJM = z2;
            if (!z || (((i5 = (format = this.f11075RSAaY).f7266ixm) != -1 && i5 < parameters.f7907oBRSAaY) || ((i6 = format.f7257lCixm) != -1 && i6 < parameters.f7902jtfZsNJMlC))) {
                z3 = false;
            } else {
                float f2 = format.f7276xm;
                if ((f2 == -1.0f || f2 >= parameters.f7904qkFVOXoBRSAaY) && ((i7 = format.f7251lCixm) == -1 || i7 >= parameters.f7897puWeUzyhK)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.f11083zyhKqkFVO = z3;
            this.f11078lCixm = AbstractC0845kf.m20639zyhKq(i3, false);
            Format format3 = this.f11075RSAaY;
            float f3 = format3.f7276xm;
            this.f11085ZsNJMlCixm = f3 != -1.0f && f3 >= 10.0f;
            this.f11081EcrQTnpuWeU = format3.f7251lCixm;
            this.f11088Cixm = format3.m7400RSAaYb();
            this.f11084eUzyhK = DefaultTrackSelector.m11415EcrQTnpuWeU(this.f11075RSAaY.f7275jtfZsNJMlC, parameters.f7893qkFVOXoB);
            int i12 = this.f11075RSAaY.f7275jtfZsNJMlC;
            this.f11086OXoBRSAa = i12 == 0 || (i12 & 1) != 0;
            int i13 = 0;
            while (true) {
                if (i13 >= parameters.f7882DjtfZs.size()) {
                    i13 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f11075RSAaY.f7273zyhKq;
                if (str != null && str.equals(parameters.f7882DjtfZs.get(i13))) {
                    break;
                } else {
                    i13++;
                }
            }
            this.f11082XoBRSAaYbLdHgw = i13;
            this.f11079xb13f1487 = AbstractC0845kf.m20632fZsNJMl(i3) == 128;
            this.f11091VOXoBRSAaYb = AbstractC0845kf.m20630DjtfZs(i3) == 64;
            this.f11087sNJMlCixm = DefaultTrackSelector.m11426Cixm(this.f11075RSAaY.f7273zyhKq);
            this.f11080OXoBRS = m11523EcrQTnpuWeU(i3, i11);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static int m11517DjtfZs(List list, List list2) {
            return AaYbLdHgwGPDj.m25044fZsNJMl().mo25050jtfZsNJMlC((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11518fZsNJMl((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11518fZsNJMl((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11518fZsNJMl((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo25047RSAaYb(list.size(), list2.size()).mo25050jtfZsNJMlC((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11522YbLdHgwGPDjtfZsN((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11522YbLdHgwGPDjtfZsN((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m11522YbLdHgwGPDjtfZsN((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo25048lCixm();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static int m11518fZsNJMl(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            AaYbLdHgwGPDj aaYbLdHgwGPDjMo25051qkFVOXoBRSAaY = AaYbLdHgwGPDj.m25044fZsNJMl().mo25051qkFVOXoBRSAaY(videoTrackInfo.f11078lCixm, videoTrackInfo2.f11078lCixm).mo25047RSAaYb(videoTrackInfo.f11084eUzyhK, videoTrackInfo2.f11084eUzyhK).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11086OXoBRSAa, videoTrackInfo2.f11086OXoBRSAa).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11085ZsNJMlCixm, videoTrackInfo2.f11085ZsNJMlCixm).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11090LdHgwGPDjtfZsNJM, videoTrackInfo2.f11090LdHgwGPDjtfZsNJM).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11083zyhKqkFVO, videoTrackInfo2.f11083zyhKqkFVO).mo25050jtfZsNJMlC(Integer.valueOf(videoTrackInfo.f11082XoBRSAaYbLdHgw), Integer.valueOf(videoTrackInfo2.f11082XoBRSAaYbLdHgw), AbstractC0753ib.m20467ixm().mo18359oBRSAaY()).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11079xb13f1487, videoTrackInfo2.f11079xb13f1487).mo25051qkFVOXoBRSAaY(videoTrackInfo.f11091VOXoBRSAaYb, videoTrackInfo2.f11091VOXoBRSAaYb);
            if (videoTrackInfo.f11079xb13f1487 && videoTrackInfo.f11091VOXoBRSAaYb) {
                aaYbLdHgwGPDjMo25051qkFVOXoBRSAaY = aaYbLdHgwGPDjMo25051qkFVOXoBRSAaY.mo25047RSAaYb(videoTrackInfo.f11087sNJMlCixm, videoTrackInfo2.f11087sNJMlCixm);
            }
            return aaYbLdHgwGPDjMo25051qkFVOXoBRSAaY.mo25048lCixm();
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static TnpuWeUzyhK m11520qkFVOXoB(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, int i2) {
            int iM11412lCixm = DefaultTrackSelector.m11412lCixm(trackGroup, parameters.f7886lCixm, parameters.f7884fZsNJMl, parameters.f7899YbLdHgwGPDjtfZsN);
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i3 = 0; i3 < trackGroup.f7842zyhKqkFVOX; i3++) {
                int iM7400RSAaYb = trackGroup.m7881zyhKqkFVOX(i3).m7400RSAaYb();
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new VideoTrackInfo(i, trackGroup, i3, parameters, iArr[i3], i2, iM11412lCixm == Integer.MAX_VALUE || (iM7400RSAaYb != -1 && iM7400RSAaYb <= iM11412lCixm)));
            }
            return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static int m11522YbLdHgwGPDjtfZsN(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            AbstractC0753ib abstractC0753ibMo18359oBRSAaY = (videoTrackInfo.f11090LdHgwGPDjtfZsNJM && videoTrackInfo.f11078lCixm) ? DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN : DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN.mo18359oBRSAaY();
            AaYbLdHgwGPDj aaYbLdHgwGPDjM25044fZsNJMl = AaYbLdHgwGPDj.m25044fZsNJMl();
            if (videoTrackInfo.f11092jtfZsNJMlC.f7908hKqkFVOX) {
                aaYbLdHgwGPDjM25044fZsNJMl = aaYbLdHgwGPDjM25044fZsNJMl.mo25050jtfZsNJMlC(Integer.valueOf(videoTrackInfo.f11081EcrQTnpuWeU), Integer.valueOf(videoTrackInfo2.f11081EcrQTnpuWeU), DefaultTrackSelector.f10966YbLdHgwGPDjtfZsN.mo18359oBRSAaY());
            }
            return aaYbLdHgwGPDjM25044fZsNJMl.mo25050jtfZsNJMlC(Integer.valueOf(videoTrackInfo.f11088Cixm), Integer.valueOf(videoTrackInfo2.f11088Cixm), abstractC0753ibMo18359oBRSAaY).mo25050jtfZsNJMlC(Integer.valueOf(videoTrackInfo.f11081EcrQTnpuWeU), Integer.valueOf(videoTrackInfo2.f11081EcrQTnpuWeU), abstractC0753ibMo18359oBRSAaY).mo25048lCixm();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo11456RSAaYb() {
            return this.f11080OXoBRS;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final int m11523EcrQTnpuWeU(int i, int i2) {
            if ((this.f11075RSAaY.f7275jtfZsNJMlC & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !AbstractC0845kf.m20639zyhKq(i, this.f11092jtfZsNJMlC.f11025HgwGPDjtf)) {
                return 0;
            }
            if (!this.f11090LdHgwGPDjtfZsNJM && !this.f11092jtfZsNJMlC.f11029JMlC) {
                return 0;
            }
            if (!AbstractC0845kf.m20639zyhKq(i, false) || !this.f11083zyhKqkFVO || !this.f11090LdHgwGPDjtfZsNJM || this.f11075RSAaY.f7251lCixm == -1) {
                return 1;
            }
            Parameters parameters = this.f11092jtfZsNJMlC;
            return (parameters.f7896EcrQTnpuWeUz || parameters.f7908hKqkFVOX || (i & i2) == 0) ? 1 : 2;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo11459oBRSAaY(VideoTrackInfo videoTrackInfo) {
            if (!this.f11089YbLdHgw && !Util.m8380ixm(this.f11075RSAaY.f7273zyhKq, videoTrackInfo.f11075RSAaY.f7273zyhKq)) {
                return false;
            }
            if (this.f11092jtfZsNJMlC.f11034jtfZsNJMl) {
                return true;
            }
            return this.f11079xb13f1487 == videoTrackInfo.f11079xb13f1487 && this.f11091VOXoBRSAaYb == videoTrackInfo.f11091VOXoBRSAaYb;
        }
    }

    public DefaultTrackSelector(Context context) {
        this(context, new AdaptiveTrackSelection.Factory());
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static int m11412lCixm(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        int i4 = Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            for (int i5 = 0; i5 < trackGroup.f7842zyhKqkFVOX; i5++) {
                Format formatM7881zyhKqkFVOX = trackGroup.m7881zyhKqkFVOX(i5);
                int i6 = formatM7881zyhKqkFVOX.f7266ixm;
                if (i6 > 0 && (i3 = formatM7881zyhKqkFVOX.f7257lCixm) > 0) {
                    Point pointM11421ZsNJMlCixm = m11421ZsNJMlCixm(z, i, i2, i6, i3);
                    int i7 = formatM7881zyhKqkFVOX.f7266ixm;
                    int i8 = formatM7881zyhKqkFVOX.f7257lCixm;
                    int i9 = i7 * i8;
                    if (i7 >= ((int) (pointM11421ZsNJMlCixm.x * 0.98f)) && i8 >= ((int) (pointM11421ZsNJMlCixm.y * 0.98f)) && i9 < i4) {
                        i4 = i9;
                    }
                }
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static boolean m11414zyhKq(int[][] iArr, TrackGroupArray trackGroupArray, ExoTrackSelection exoTrackSelection) {
        if (exoTrackSelection == null) {
            return false;
        }
        int iM11155RSAaYb = trackGroupArray.m11155RSAaYb(exoTrackSelection.mo10972zyhKqkFVOX());
        for (int i = 0; i < exoTrackSelection.length(); i++) {
            if (AbstractC0845kf.m20634qkFVOXoB(iArr[iM11155RSAaYb][exoTrackSelection.mo10974jtfZsNJMlC(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int m11415EcrQTnpuWeU(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m11417RSAaY(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, Parameters parameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM11531RSAaYb = mappedTrackInfo.m11531RSAaYb();
        for (int i = 0; i < iM11531RSAaYb; i++) {
            TrackGroupArray trackGroupArrayM11535jtfZsNJMlC = mappedTrackInfo.m11535jtfZsNJMlC(i);
            if (parameters.m11471fZsNJMl(i, trackGroupArrayM11535jtfZsNJMlC)) {
                SelectionOverride selectionOverrideM11472lCixm = parameters.m11472lCixm(i, trackGroupArrayM11535jtfZsNJMlC);
                definitionArr[i] = (selectionOverrideM11472lCixm == null || selectionOverrideM11472lCixm.f11056EcrQTnpuWeUzy.length == 0) ? null : new ExoTrackSelection.Definition(trackGroupArrayM11535jtfZsNJMlC.m11154EcrQTnpuWeUzy(selectionOverrideM11472lCixm.f11058zyhKqkFVOX), selectionOverrideM11472lCixm.f11056EcrQTnpuWeUzy, selectionOverrideM11472lCixm.f11057ixm);
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m11418zyhKqkFVO(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f7248RSAaYb)) {
            return 4;
        }
        String strM11435VOXoBRSAaYb = m11435VOXoBRSAaYb(str);
        String strM11435VOXoBRSAaYb2 = m11435VOXoBRSAaYb(format.f7248RSAaYb);
        if (strM11435VOXoBRSAaYb2 == null || strM11435VOXoBRSAaYb == null) {
            return (z && strM11435VOXoBRSAaYb2 == null) ? 1 : 0;
        }
        if (strM11435VOXoBRSAaYb2.startsWith(strM11435VOXoBRSAaYb) || strM11435VOXoBRSAaYb.startsWith(strM11435VOXoBRSAaYb2)) {
            return 3;
        }
        return Util.m8407sNJMlCi(strM11435VOXoBRSAaYb2, "-")[0].equals(Util.m8407sNJMlCi(strM11435VOXoBRSAaYb, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static boolean m11420eUzyhK(Format format) {
        String str = format.f7273zyhKq;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static Point m11421ZsNJMlCixm(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i6 = i4 * i2;
        return i5 >= i6 ? new Point(i2, Util.m8393YbLdHgwGPDjtfZsN(i6, i3)) : new Point(Util.m8393YbLdHgwGPDjtfZsN(i5, i4), i);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static void m11424OXoBRSAa(Parameters parameters, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int i = -1;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < mappedTrackInfo.m11531RSAaYb(); i3++) {
            int iM11537oBRSAaY = mappedTrackInfo.m11537oBRSAaY(i3);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (iM11537oBRSAaY != 1 && exoTrackSelection != null) {
                return;
            }
            if (iM11537oBRSAaY == 1 && exoTrackSelection != null && exoTrackSelection.length() == 1) {
                if (m11425sNJMlCixm(parameters, iArr[i3][mappedTrackInfo.m11535jtfZsNJMlC(i3).m11155RSAaYb(exoTrackSelection.mo10972zyhKqkFVOX())][exoTrackSelection.mo10974jtfZsNJMlC(0)], exoTrackSelection.mo10968lCixm())) {
                    i2++;
                    i = i3;
                }
            }
        }
        if (i2 == 1) {
            int i4 = parameters.f7891DjtfZsNJMl.f7913EcrQTnpuWeUzy ? 1 : 2;
            RendererConfiguration rendererConfiguration = rendererConfigurationArr[i];
            if (rendererConfiguration != null && rendererConfiguration.f9169EcrQTnpuWeUzy) {
                z = true;
            }
            rendererConfigurationArr[i] = new RendererConfiguration(i4, z);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static boolean m11425sNJMlCixm(Parameters parameters, int i, Format format) {
        if (AbstractC0845kf.m20633lCixm(i) == 0) {
            return false;
        }
        if (parameters.f7891DjtfZsNJMl.f7914ixm && (AbstractC0845kf.m20633lCixm(i) & 2048) == 0) {
            return false;
        }
        if (parameters.f7891DjtfZsNJMl.f7913EcrQTnpuWeUzy) {
            boolean z = (format.f7256zyhKqkFVO == 0 && format.f7247lCixm == 0) ? false : true;
            boolean z2 = (AbstractC0845kf.m20633lCixm(i) & Segment.SHARE_MINIMUM) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static int m11426Cixm(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static /* synthetic */ int m11427ixm(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m11429YbLdHgw(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        boolean z;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= mappedTrackInfo.m11531RSAaYb()) {
                z = true;
                break;
            }
            int iM11537oBRSAaY = mappedTrackInfo.m11537oBRSAaY(i3);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if ((iM11537oBRSAaY == 1 || iM11537oBRSAaY == 2) && exoTrackSelection != null && m11414zyhKq(iArr[i3], mappedTrackInfo.m11535jtfZsNJMlC(i3), exoTrackSelection)) {
                if (iM11537oBRSAaY == 1) {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i3;
                } else {
                    if (i != -1) {
                        z = false;
                        break;
                    }
                    i = i3;
                }
            }
            i3++;
        }
        if (z && ((i2 == -1 || i == -1) ? false : true)) {
            RendererConfiguration rendererConfiguration = new RendererConfiguration(0, true);
            rendererConfigurationArr[i2] = rendererConfiguration;
            rendererConfigurationArr[i] = rendererConfiguration;
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m11430LdHgwGPDjtfZsNJM(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM11531RSAaYb = mappedTrackInfo.m11531RSAaYb();
        HashMap map = new HashMap();
        for (int i = 0; i < iM11531RSAaYb; i++) {
            m11436jtfZsNJMlC(mappedTrackInfo.m11535jtfZsNJMlC(i), trackSelectionParameters, map);
        }
        m11436jtfZsNJMlC(mappedTrackInfo.m11533puWeUzyhK(), trackSelectionParameters, map);
        for (int i2 = 0; i2 < iM11531RSAaYb; i2++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(mappedTrackInfo.m11537oBRSAaY(i2)));
            if (trackSelectionOverride != null) {
                definitionArr[i2] = (trackSelectionOverride.f7846EcrQTnpuWeUzy.isEmpty() || mappedTrackInfo.m11535jtfZsNJMlC(i2).m11155RSAaYb(trackSelectionOverride.f7847zyhKqkFVOX) == -1) ? null : new ExoTrackSelection.Definition(trackSelectionOverride.f7847zyhKqkFVOX, Q.m18596qkFVOXoB(trackSelectionOverride.f7846EcrQTnpuWeUzy));
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static /* synthetic */ List m11433OXoBRSAaYbL(final DefaultTrackSelector defaultTrackSelector, Parameters parameters, boolean z, int[] iArr, int i, TrackGroup trackGroup, int[] iArr2) {
        defaultTrackSelector.getClass();
        return AudioTrackInfo.m11453fZsNJMl(i, trackGroup, parameters, iArr2, z, new InterfaceC0363Yc() { // from class: com.dev47apps.obsdroidcam.ㅑÑኞaᬎê㩧ã㛸æ㵳YṂÐẼbぱÓ㶹LᚫdṆH㵅ì㟣g㛁wỰáᧉG㵹PⰆDⶕjᦝÇᕀtᮞâ㡭Û㳗fᨳÁ㪆àႠZⰪè
            @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
            public final boolean apply(Object obj) {
                return this.f22404hKqkFVOX.m11442XoBRSAaYbLdHgw((Format) obj);
            }
        }, iArr[i]);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static String m11435VOXoBRSAaYb(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m11436jtfZsNJMlC(TrackGroupArray trackGroupArray, TrackSelectionParameters trackSelectionParameters, Map map) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i = 0; i < trackGroupArray.f10650zyhKqkFVOX; i++) {
            TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) trackSelectionParameters.f7887VOXoBRSAa.get(trackGroupArray.m11154EcrQTnpuWeUzy(i));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(trackSelectionOverride2.m7883zyhKqkFVOX()))) == null || (trackSelectionOverride.f7846EcrQTnpuWeUzy.isEmpty() && !trackSelectionOverride2.f7846EcrQTnpuWeUzy.isEmpty()))) {
                map.put(Integer.valueOf(trackSelectionOverride2.m7883zyhKqkFVOX()), trackSelectionOverride2);
            }
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m11438xb13f1487(Renderer renderer) {
        boolean z;
        synchronized (this.f10967RSAaYb) {
            z = this.f10970puWeUzyhK.f11030Cixm;
        }
        if (z) {
            m11545jtfZsNJMlC(renderer);
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m11439OXoBRS() {
        boolean z;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f10967RSAaYb) {
            try {
                z = this.f10970puWeUzyhK.f11028sNJMlC && !this.f10972qkFVOXoBRSAaY && Util.f8239zyhKqkFVOX >= 32 && (spatializerWrapperV32 = this.f10969lCixm) != null && spatializerWrapperV32.m11511oBRSAaY();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m11546oBRSAaY();
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo11440lCixm() {
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f10967RSAaYb) {
            try {
                if (Util.f8239zyhKqkFVOX >= 32 && (spatializerWrapperV32 = this.f10969lCixm) != null) {
                    spatializerWrapperV32.m11510jtfZsNJMlC();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.mo11440lCixm();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final Pair m11441LdHgwGPDjtfZ(int i, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, TrackInfo.Factory factory, Comparator comparator) {
        int i2;
        RandomAccess randomAccessM22172hKqkFVOX;
        MappingTrackSelector.MappedTrackInfo mappedTrackInfo2 = mappedTrackInfo;
        ArrayList arrayList = new ArrayList();
        int iM11531RSAaYb = mappedTrackInfo2.m11531RSAaYb();
        int i3 = 0;
        while (i3 < iM11531RSAaYb) {
            if (i == mappedTrackInfo2.m11537oBRSAaY(i3)) {
                TrackGroupArray trackGroupArrayM11535jtfZsNJMlC = mappedTrackInfo2.m11535jtfZsNJMlC(i3);
                for (int i4 = 0; i4 < trackGroupArrayM11535jtfZsNJMlC.f10650zyhKqkFVOX; i4++) {
                    TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArrayM11535jtfZsNJMlC.m11154EcrQTnpuWeUzy(i4);
                    List listMo11516zyhKqkFVOX = factory.mo11516zyhKqkFVOX(i3, trackGroupM11154EcrQTnpuWeUzy, iArr[i3][i4]);
                    boolean[] zArr = new boolean[trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX];
                    int i5 = 0;
                    while (i5 < trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX) {
                        TrackInfo trackInfo = (TrackInfo) listMo11516zyhKqkFVOX.get(i5);
                        int iMo11456RSAaYb = trackInfo.mo11456RSAaYb();
                        if (zArr[i5] || iMo11456RSAaYb == 0) {
                            i2 = iM11531RSAaYb;
                        } else {
                            if (iMo11456RSAaYb == 1) {
                                randomAccessM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(trackInfo);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(trackInfo);
                                int i6 = i5 + 1;
                                while (i6 < trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX) {
                                    TrackInfo trackInfo2 = (TrackInfo) listMo11516zyhKqkFVOX.get(i6);
                                    int i7 = iM11531RSAaYb;
                                    if (trackInfo2.mo11456RSAaYb() == 2 && trackInfo.mo11459oBRSAaY(trackInfo2)) {
                                        arrayList2.add(trackInfo2);
                                        zArr[i6] = true;
                                    }
                                    i6++;
                                    iM11531RSAaYb = i7;
                                }
                                randomAccessM22172hKqkFVOX = arrayList2;
                            }
                            i2 = iM11531RSAaYb;
                            arrayList.add(randomAccessM22172hKqkFVOX);
                        }
                        i5++;
                        iM11531RSAaYb = i2;
                    }
                }
            }
            i3++;
            mappedTrackInfo2 = mappedTrackInfo;
            iM11531RSAaYb = iM11531RSAaYb;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((TrackInfo) list.get(i8)).f11074VOXoBRSAa;
        }
        TrackInfo trackInfo3 = (TrackInfo) list.get(0);
        return Pair.create(new ExoTrackSelection.Definition(trackInfo3.f11076EcrQTnpuWeUz, iArr2), Integer.valueOf(trackInfo3.f11077hKqkFVOX));
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m11442XoBRSAaYbLdHgw(Format format) {
        boolean z;
        SpatializerWrapperV32 spatializerWrapperV32;
        SpatializerWrapperV32 spatializerWrapperV33;
        synchronized (this.f10967RSAaYb) {
            try {
                if (this.f10970puWeUzyhK.f11028sNJMlC && !this.f10972qkFVOXoBRSAaY && format.f7254RSAaY > 2 && (!m11420eUzyhK(format) || (Util.f8239zyhKqkFVOX >= 32 && (spatializerWrapperV33 = this.f10969lCixm) != null && spatializerWrapperV33.m11511oBRSAaY()))) {
                    z = Util.f8239zyhKqkFVOX >= 32 && (spatializerWrapperV32 = this.f10969lCixm) != null && spatializerWrapperV32.m11511oBRSAaY() && this.f10969lCixm.m11508ixm() && this.f10969lCixm.m11507RSAaYb() && this.f10969lCixm.m11509zyhKqkFVOX(this.f10968fZsNJMl, format);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Pair m11443x6428a58a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final Parameters parameters) {
        if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2) {
            return null;
        }
        return m11441LdHgwGPDjtfZ(4, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.dev47apps.obsdroidcam.Ⅵr㫏îᘘQữø㩳Tᗈn㗨ÌᔠpⴊuផW㖎õᠫeᅂUᅪÈ㩦ÉᑼÚ㝗zᤌû㲠yᭉÅ
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final List mo11516zyhKqkFVOX(int i, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.ImageTrackInfo.m11460fZsNJMl(i, trackGroup, parameters, iArr2);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.ImageTrackInfo.m11461puWeUzyhK((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ExoTrackSelection.Definition[] m11444YbLdHgwGPDjtfZsN(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, Parameters parameters) {
        int iM11531RSAaYb = mappedTrackInfo.m11531RSAaYb();
        ExoTrackSelection.Definition[] definitionArr = new ExoTrackSelection.Definition[iM11531RSAaYb];
        Pair pairM11452tfZsNJMlCixm = m11452tfZsNJMlCixm(mappedTrackInfo, iArr, iArr2, parameters);
        String str = null;
        Pair pairM11443x6428a58a = (parameters.f7901AaYbLdHgwGPDjtfZ || pairM11452tfZsNJMlCixm == null) ? m11443x6428a58a(mappedTrackInfo, iArr, parameters) : null;
        if (pairM11443x6428a58a != null) {
            definitionArr[((Integer) pairM11443x6428a58a.second).intValue()] = (ExoTrackSelection.Definition) pairM11443x6428a58a.first;
        } else if (pairM11452tfZsNJMlCixm != null) {
            definitionArr[((Integer) pairM11452tfZsNJMlCixm.second).intValue()] = (ExoTrackSelection.Definition) pairM11452tfZsNJMlCixm.first;
        }
        Pair pairM11450Cixm = m11450Cixm(mappedTrackInfo, iArr, iArr2, parameters);
        if (pairM11450Cixm != null) {
            definitionArr[((Integer) pairM11450Cixm.second).intValue()] = (ExoTrackSelection.Definition) pairM11450Cixm.first;
        }
        if (pairM11450Cixm != null) {
            Object obj = pairM11450Cixm.first;
            str = ((ExoTrackSelection.Definition) obj).f11095zyhKqkFVOX.m7881zyhKqkFVOX(((ExoTrackSelection.Definition) obj).f11093EcrQTnpuWeUzy[0]).f7248RSAaYb;
        }
        Pair pairM11451Cixm = m11451Cixm(mappedTrackInfo, iArr, parameters, str);
        if (pairM11451Cixm != null) {
            definitionArr[((Integer) pairM11451Cixm.second).intValue()] = (ExoTrackSelection.Definition) pairM11451Cixm.first;
        }
        for (int i = 0; i < iM11531RSAaYb; i++) {
            int iM11537oBRSAaY = mappedTrackInfo.m11537oBRSAaY(i);
            if (iM11537oBRSAaY != 2 && iM11537oBRSAaY != 1 && iM11537oBRSAaY != 3 && iM11537oBRSAaY != 4) {
                definitionArr[i] = m11448ixm(iM11537oBRSAaY, mappedTrackInfo.m11535jtfZsNJMlC(i), iArr[i], parameters);
            }
        }
        return definitionArr;
    }

    @Override // androidx.media3.exoplayer.trackselection.MappingTrackSelector
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Pair mo11445RSAaYbLdHgwGP(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        Parameters parameters;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f10967RSAaYb) {
            try {
                parameters = this.f10970puWeUzyhK;
                if (parameters.f11028sNJMlC && Util.f8239zyhKqkFVOX >= 32 && (spatializerWrapperV32 = this.f10969lCixm) != null) {
                    spatializerWrapperV32.m11506EcrQTnpuWeUzy(this, (Looper) Assertions.m8060lCixm(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iM11531RSAaYb = mappedTrackInfo.m11531RSAaYb();
        ExoTrackSelection.Definition[] definitionArrM11444YbLdHgwGPDjtfZsN = m11444YbLdHgwGPDjtfZsN(mappedTrackInfo, iArr, iArr2, parameters);
        m11430LdHgwGPDjtfZsNJM(mappedTrackInfo, parameters, definitionArrM11444YbLdHgwGPDjtfZsN);
        m11417RSAaY(mappedTrackInfo, parameters, definitionArrM11444YbLdHgwGPDjtfZsN);
        for (int i = 0; i < iM11531RSAaYb; i++) {
            int iM11537oBRSAaY = mappedTrackInfo.m11537oBRSAaY(i);
            if (parameters.m11473puWeUzyhK(i) || parameters.f7888RSAaY.contains(Integer.valueOf(iM11537oBRSAaY))) {
                definitionArrM11444YbLdHgwGPDjtfZsN[i] = null;
            }
        }
        ExoTrackSelection[] exoTrackSelectionArrMo10579zyhKqkFVOX = this.f10971jtfZsNJMlC.mo10579zyhKqkFVOX(definitionArrM11444YbLdHgwGPDjtfZsN, m11543EcrQTnpuWeUzy(), mediaPeriodId, timeline);
        RendererConfiguration[] rendererConfigurationArr = new RendererConfiguration[iM11531RSAaYb];
        for (int i2 = 0; i2 < iM11531RSAaYb; i2++) {
            rendererConfigurationArr[i2] = (parameters.m11473puWeUzyhK(i2) || parameters.f7888RSAaY.contains(Integer.valueOf(mappedTrackInfo.m11537oBRSAaY(i2))) || (mappedTrackInfo.m11537oBRSAaY(i2) != -2 && exoTrackSelectionArrMo10579zyhKqkFVOX[i2] == null)) ? null : RendererConfiguration.f9168ixm;
        }
        if (parameters.f11032oBRSAaYbLdHgwGPD) {
            m11429YbLdHgw(mappedTrackInfo, iArr, rendererConfigurationArr, exoTrackSelectionArrMo10579zyhKqkFVOX);
        }
        if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX != 0) {
            m11424OXoBRSAa(parameters, mappedTrackInfo, iArr, rendererConfigurationArr, exoTrackSelectionArrMo10579zyhKqkFVOX);
        }
        return Pair.create(rendererConfigurationArr, exoTrackSelectionArrMo10579zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public RendererCapabilities.Listener mo11446ixm() {
        return this;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities.Listener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo9461zyhKqkFVOX(Renderer renderer) {
        m11438xb13f1487(renderer);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo11447YbLdHgwGPDjtfZsN(AudioAttributes audioAttributes) {
        boolean zEquals;
        synchronized (this.f10967RSAaYb) {
            zEquals = this.f10968fZsNJMl.equals(audioAttributes);
            this.f10968fZsNJMl = audioAttributes;
        }
        if (zEquals) {
            return;
        }
        m11439OXoBRS();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public ExoTrackSelection.Definition m11448ixm(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2) {
            return null;
        }
        int i2 = 0;
        TrackGroup trackGroup = null;
        OtherTrackScore otherTrackScore = null;
        for (int i3 = 0; i3 < trackGroupArray.f10650zyhKqkFVOX; i3++) {
            TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArray.m11154EcrQTnpuWeUzy(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX; i4++) {
                if (AbstractC0845kf.m20639zyhKq(iArr2[i4], parameters.f11025HgwGPDjtf)) {
                    OtherTrackScore otherTrackScore2 = new OtherTrackScore(trackGroupM11154EcrQTnpuWeUzy.m7881zyhKqkFVOX(i4), iArr2[i4]);
                    if (otherTrackScore == null || otherTrackScore2.compareTo(otherTrackScore) > 0) {
                        trackGroup = trackGroupM11154EcrQTnpuWeUzy;
                        i2 = i4;
                        otherTrackScore = otherTrackScore2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new ExoTrackSelection.Definition(trackGroup, i2);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean mo11449qkFVOXoBRSAaY() {
        return true;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public Pair m11450Cixm(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        final boolean z = false;
        for (int i = 0; i < mappedTrackInfo.m11531RSAaYb(); i++) {
            if (2 == mappedTrackInfo.m11537oBRSAaY(i) && mappedTrackInfo.m11535jtfZsNJMlC(i).f10650zyhKqkFVOX > 0) {
                z = true;
                break;
            }
        }
        return m11441LdHgwGPDjtfZ(1, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.dev47apps.obsdroidcam.㝍RṞSហAᠨÑ㢻a㹒êᚲã㰐æ㷘YℝÐィb㷯ÓဍLㇸd㚃H㯾ì㜱gᛅw㩉á㻐GᤁP㹮D㟬jឌÇ㝺tᗍâᯌÛᯢf㬈Á㾦à
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final List mo11516zyhKqkFVOX(int i2, TrackGroup trackGroup, int[] iArr3) {
                return DefaultTrackSelector.m11433OXoBRSAaYbL(this.f22928zyhKqkFVOX, parameters, z, iArr2, i2, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.AudioTrackInfo.m11454puWeUzyhK((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public Pair m11451Cixm(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final Parameters parameters, final String str) {
        if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2) {
            return null;
        }
        return m11441LdHgwGPDjtfZ(3, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.dev47apps.obsdroidcam.ṲWᯛõㆃe㧟UᑭÈᄑÉᗢÚᘽzₖûⲇy㔗Å㧯Ã㯋Ä㩣ïᥞÝ㜠h㣒ôᇑK㖌Ï㼐ÂᔑqᣑÍᆚkᰉFỖV㓠ç㫤OỹÕẋØᠬXጚÞᐁö
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final List mo11516zyhKqkFVOX(int i, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.TextTrackInfo.m11512fZsNJMl(i, trackGroup, parameters, iArr2, str);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.TextTrackInfo.m11513puWeUzyhK((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Pair m11452tfZsNJMlCixm(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        if (parameters.f7891DjtfZsNJMl.f7915zyhKqkFVOX == 2) {
            return null;
        }
        return m11441LdHgwGPDjtfZ(2, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.dev47apps.obsdroidcam.㙇UↈÈᴅÉ㕞ÚᘈzᙪûⰠyⰻÅⴾÃᲘÄᓡï㦻Ýᔮh㿋ô㛔KㄞÏ
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final List mo11516zyhKqkFVOX(int i, TrackGroup trackGroup, int[] iArr3) {
                return DefaultTrackSelector.VideoTrackInfo.m11520qkFVOXoB(i, trackGroup, parameters, iArr3, iArr2[i]);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.VideoTrackInfo.m11517DjtfZs((List) obj, (List) obj2);
            }
        });
    }

    public DefaultTrackSelector(Context context, ExoTrackSelection.Factory factory) {
        this(context, Parameters.m11469qkFVOXoBRSAaY(context), factory);
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory) {
        this(trackSelectionParameters, factory, context);
    }

    public DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory, Context context) {
        this.f10967RSAaYb = new Object();
        this.f10973oBRSAaY = context != null ? context.getApplicationContext() : null;
        this.f10971jtfZsNJMlC = factory;
        if (trackSelectionParameters instanceof Parameters) {
            this.f10970puWeUzyhK = (Parameters) trackSelectionParameters;
        } else {
            this.f10970puWeUzyhK = (context == null ? Parameters.f10998LdHgwGPDj : Parameters.m11469qkFVOXoBRSAaY(context)).m11474jtfZsNJMlC().m11500MlCixm(trackSelectionParameters).mo7921LdHgwGPDjtfZsNJM();
        }
        this.f10968fZsNJMl = AudioAttributes.f7141qkFVOXoBRSAaY;
        boolean z = context != null && Util.m8346puWeUzyh(context);
        this.f10972qkFVOXoBRSAaY = z;
        if (!z && context != null && Util.f8239zyhKqkFVOX >= 32) {
            this.f10969lCixm = SpatializerWrapperV32.m11505qkFVOXoBRSAaY(context);
        }
        if (this.f10970puWeUzyhK.f11028sNJMlC && context == null) {
            Log.m8166puWeUzyhK("DefaultTrackSelector", wpHIHuNE.qaLtJIT);
        }
    }
}
