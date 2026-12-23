package androidx.media3.exoplayer;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.ShuffleOrder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class PlaylistTimeline extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Timeline[] f9159DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int[] f9160fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f9161lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Object[] f9162qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f9163puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int[] f9164YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final HashMap f9165zyhKq;

    public PlaylistTimeline(Collection collection, ShuffleOrder shuffleOrder) {
        this(m9457ZsNJMlCixm(collection), m9456EcrQTnpuWeU(collection), shuffleOrder);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static Object[] m9456EcrQTnpuWeU(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = ((MediaSourceInfoHolder) it.next()).mo9109zyhKqkFVOX();
            i++;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static Timeline[] m9457ZsNJMlCixm(Collection collection) {
        Timeline[] timelineArr = new Timeline[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            timelineArr[i] = ((MediaSourceInfoHolder) it.next()).mo9107EcrQTnpuWeUzy();
            i++;
        }
        return timelineArr;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public List m9458lCixm() {
        return Arrays.asList(this.f9159DjtfZs);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public int mo7774EcrQTnpuWeU() {
        return this.f9163puWeUzyhK;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo7775lCixm() {
        return this.f9161lCixm;
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo8822VOXoBRSAa(int i) {
        return this.f9164YbLdHgwGPDjtfZsN[i];
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public PlaylistTimeline m9459zyhKqkFVO(ShuffleOrder shuffleOrder) {
        Timeline[] timelineArr = new Timeline[this.f9159DjtfZs.length];
        int i = 0;
        while (true) {
            Timeline[] timelineArr2 = this.f9159DjtfZs;
            if (i >= timelineArr2.length) {
                return new PlaylistTimeline(timelineArr, this.f9162qkFVOXoB, shuffleOrder);
            }
            timelineArr[i] = new ForwardingTimeline(timelineArr2[i]) { // from class: androidx.media3.exoplayer.PlaylistTimeline.1

                /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
                public final Timeline.Window f9166jtfZsNJMlC = new Timeline.Window();

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
                public Timeline.Period mo7781qkFVOXoBRSAaY(int i2, Timeline.Period period, boolean z) {
                    Timeline.Period periodMo7781qkFVOXoBRSAaY = super.mo7781qkFVOXoBRSAaY(i2, period, z);
                    if (super.m7844zyhKq(periodMo7781qkFVOXoBRSAaY.f7796ixm, this.f9166jtfZsNJMlC).m7874jtfZsNJMlC()) {
                        periodMo7781qkFVOXoBRSAaY.m7865xm(period.f7797zyhKqkFVOX, period.f7794EcrQTnpuWeUzy, period.f7796ixm, period.f7795RSAaYb, period.f7800oBRSAaY, AdPlaybackState.f7111qkFVOXoBRSAaY, true);
                        return periodMo7781qkFVOXoBRSAaY;
                    }
                    periodMo7781qkFVOXoBRSAaY.f7798jtfZsNJMlC = true;
                    return periodMo7781qkFVOXoBRSAaY;
                }
            };
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public int mo8824lCixm(int i) {
        return Util.m8408qkFVOXoBRSAaY(this.f9164YbLdHgwGPDjtfZsN, i + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public int mo8825DjtfZsNJMl(Object obj) {
        Integer num = (Integer) this.f9165zyhKq.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public int mo8826ixm(int i) {
        return Util.m8408qkFVOXoBRSAaY(this.f9160fZsNJMl, i + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public int mo8827EcrQTnpuWeUz(int i) {
        return this.f9160fZsNJMl[i];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public Object mo8829AaYbLdHgwGPDjtfZ(int i) {
        return this.f9162qkFVOXoB[i];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public Timeline mo8830jtfZsNJMlC(int i) {
        return this.f9159DjtfZs[i];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistTimeline(Timeline[] timelineArr, Object[] objArr, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i = 0;
        int length = timelineArr.length;
        this.f9159DjtfZs = timelineArr;
        this.f9160fZsNJMl = new int[length];
        this.f9164YbLdHgwGPDjtfZsN = new int[length];
        this.f9162qkFVOXoB = objArr;
        this.f9165zyhKq = new HashMap();
        int length2 = timelineArr.length;
        int iMo7774EcrQTnpuWeU = 0;
        int iMo7775lCixm = 0;
        int i2 = 0;
        while (i < length2) {
            Timeline timeline = timelineArr[i];
            this.f9159DjtfZs[i2] = timeline;
            this.f9164YbLdHgwGPDjtfZsN[i2] = iMo7774EcrQTnpuWeU;
            this.f9160fZsNJMl[i2] = iMo7775lCixm;
            iMo7774EcrQTnpuWeU += timeline.mo7774EcrQTnpuWeU();
            iMo7775lCixm += this.f9159DjtfZs[i2].mo7775lCixm();
            this.f9165zyhKq.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.f9163puWeUzyhK = iMo7774EcrQTnpuWeU;
        this.f9161lCixm = iMo7775lCixm;
    }
}
