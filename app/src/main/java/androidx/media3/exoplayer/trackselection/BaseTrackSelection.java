package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import com.dev47apps.obsdroidcam.AbstractC1983ixm;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTrackSelection implements ExoTrackSelection {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f10959EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f10960RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int[] f10961ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TrackGroup f10962zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long[] f10963jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f10964qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Format[] f10965oBRSAaY;

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ int m11411zyhKq(Format format, Format format2) {
        return format2.f7251lCixm - format.f7251lCixm;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BaseTrackSelection baseTrackSelection = (BaseTrackSelection) obj;
            if (this.f10962zyhKqkFVOX.equals(baseTrackSelection.f10962zyhKqkFVOX) && Arrays.equals(this.f10961ixm, baseTrackSelection.f10961ixm)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f10964qkFVOXoBRSAaY == 0) {
            this.f10964qkFVOXoBRSAaY = (System.identityHashCode(this.f10962zyhKqkFVOX) * 31) + Arrays.hashCode(this.f10961ixm);
        }
        return this.f10964qkFVOXoBRSAaY;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int length() {
        return this.f10961ixm.length;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public /* synthetic */ void mo10965DjtfZs() {
        AbstractC1983ixm.m24363ixm(this);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Format mo10966RSAaYb(int i) {
        return this.f10965oBRSAaY[i];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo10967fZsNJMl(float f) {
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final Format mo10968lCixm() {
        return this.f10965oBRSAaY[mo10578EcrQTnpuWeUzy()];
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final int mo10969qkFVOXoB(int i) {
        for (int i2 = 0; i2 < this.f10959EcrQTnpuWeUzy; i2++) {
            if (this.f10961ixm[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo10970ixm(boolean z) {
        AbstractC1983ixm.m24362EcrQTnpuWeUzy(this, z);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10971puWeUzyhK() {
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final TrackGroup mo10972zyhKqkFVOX() {
        return this.f10962zyhKqkFVOX;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public /* synthetic */ void mo10973YbLdHgwGPDjtfZsN() {
        AbstractC1983ixm.m24364zyhKqkFVOX(this);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo10974jtfZsNJMlC(int i) {
        return this.f10961ixm[i];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo10975qkFVOXoBRSAaY() {
        return this.f10961ixm[mo10578EcrQTnpuWeUzy()];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo10976oBRSAaY() {
    }

    public BaseTrackSelection(TrackGroup trackGroup, int[] iArr, int i) {
        int i2 = 0;
        Assertions.m8065qkFVOXoBRSAaY(iArr.length > 0);
        this.f10960RSAaYb = i;
        this.f10962zyhKqkFVOX = (TrackGroup) Assertions.m8066oBRSAaY(trackGroup);
        int length = iArr.length;
        this.f10959EcrQTnpuWeUzy = length;
        this.f10965oBRSAaY = new Format[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f10965oBRSAaY[i3] = trackGroup.m7881zyhKqkFVOX(iArr[i3]);
        }
        Arrays.sort(this.f10965oBRSAaY, new Comparator() { // from class: com.dev47apps.obsdroidcam.んqῴÍᏻkᶤFᯈVℯçↄO㳄ÕᕟØᒸXᜨÞ㮛öᢁÒ㤾äⵏo㐛Bᖅí㷴ü
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseTrackSelection.m11411zyhKq((Format) obj, (Format) obj2);
            }
        });
        this.f10961ixm = new int[this.f10959EcrQTnpuWeUzy];
        while (true) {
            int i4 = this.f10959EcrQTnpuWeUzy;
            if (i2 >= i4) {
                this.f10963jtfZsNJMlC = new long[i4];
                return;
            } else {
                this.f10961ixm[i2] = trackGroup.m7880EcrQTnpuWeUzy(this.f10965oBRSAaY[i2]);
                i2++;
            }
        }
    }
}
