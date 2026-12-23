package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }
    };

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final List f12165lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final long f12166EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f12167VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f12168RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int f12169XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final long f12170zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int f12171eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean f12172ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f12173Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f12174EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f12175LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f12176jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f12177hKqkFVOX;

    public static final class ComponentSplice {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f12178EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f12179ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12180zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static ComponentSplice m12420zyhKqkFVOX(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m12421EcrQTnpuWeUzy(Parcel parcel) {
            parcel.writeInt(this.f12180zyhKqkFVOX);
            parcel.writeLong(this.f12178EcrQTnpuWeUzy);
            parcel.writeLong(this.f12179ixm);
        }

        public ComponentSplice(int i, long j, long j2) {
            this.f12180zyhKqkFVOX = i;
            this.f12178EcrQTnpuWeUzy = j;
            this.f12179ixm = j2;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static SpliceInsertCommand m12417zyhKqkFVOX(ParsableByteArray parsableByteArray, long j, TimestampAdjuster timestampAdjuster) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iM8236EcrQTnpuWeU;
        int iM8236EcrQTnpuWeU2;
        boolean z5;
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        boolean z6 = (parsableByteArray.m8236EcrQTnpuWeU() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM8239XoBRSAaYbLdHgw2 = -9223372036854775807L;
        if (z6) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iM8236EcrQTnpuWeU = 0;
            iM8236EcrQTnpuWeU2 = 0;
        } else {
            int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
            boolean z7 = (iM8236EcrQTnpuWeU3 & 128) != 0;
            boolean z8 = (iM8236EcrQTnpuWeU3 & 64) != 0;
            boolean z9 = (iM8236EcrQTnpuWeU3 & 32) != 0;
            boolean z10 = (iM8236EcrQTnpuWeU3 & 16) != 0;
            long jM12437EcrQTnpuWeUzy = (!z8 || z10) ? -9223372036854775807L : TimeSignalCommand.m12437EcrQTnpuWeUzy(parsableByteArray, j);
            if (!z8) {
                int iM8236EcrQTnpuWeU4 = parsableByteArray.m8236EcrQTnpuWeU();
                ArrayList arrayList = new ArrayList(iM8236EcrQTnpuWeU4);
                int i2 = 0;
                while (i2 < iM8236EcrQTnpuWeU4) {
                    int iM8236EcrQTnpuWeU5 = parsableByteArray.m8236EcrQTnpuWeU();
                    long jM12437EcrQTnpuWeUzy2 = !z10 ? TimeSignalCommand.m12437EcrQTnpuWeUzy(parsableByteArray, j) : -9223372036854775807L;
                    arrayList.add(new ComponentSplice(iM8236EcrQTnpuWeU5, jM12437EcrQTnpuWeUzy2, timestampAdjuster.m8302EcrQTnpuWeUzy(jM12437EcrQTnpuWeUzy2)));
                    i2++;
                    iM8236EcrQTnpuWeU4 = iM8236EcrQTnpuWeU4;
                }
                list2 = arrayList;
            }
            if (z9) {
                long jM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                boolean z11 = (128 & jM8236EcrQTnpuWeU) != 0;
                jM8239XoBRSAaYbLdHgw2 = ((((jM8236EcrQTnpuWeU & 1) << 32) | parsableByteArray.m8239XoBRSAaYbLdHgw()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
            }
            int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
            long j3 = jM12437EcrQTnpuWeUzy;
            j2 = jM8239XoBRSAaYbLdHgw2;
            jM8239XoBRSAaYbLdHgw2 = j3;
            iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
            iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
            i = iM8233OXoBRS;
            z4 = z5;
            z = z7;
            z2 = z8;
            list = list2;
            z3 = z10;
        }
        return new SpliceInsertCommand(jM8239XoBRSAaYbLdHgw, z6, z, z2, z3, jM8239XoBRSAaYbLdHgw2, timestampAdjuster.m8302EcrQTnpuWeUzy(jM8239XoBRSAaYbLdHgw2), list, z4, j2, i, iM8236EcrQTnpuWeU, iM8236EcrQTnpuWeU2);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f12176jtfZsNJMlC + ", programSplicePlaybackPositionUs= " + this.f12170zyhKqkFVO + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f12177hKqkFVOX);
        parcel.writeByte(this.f12174EcrQTnpuWeUz ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12167VOXoBRSAa ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12168RSAaY ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12175LdHgwGPDjtfZsNJM ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f12176jtfZsNJMlC);
        parcel.writeLong(this.f12170zyhKqkFVO);
        int size = this.f12165lCixm.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ((ComponentSplice) this.f12165lCixm.get(i2)).m12421EcrQTnpuWeUzy(parcel);
        }
        parcel.writeByte(this.f12172ZsNJMlCixm ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f12166EcrQTnpuWeU);
        parcel.writeInt(this.f12173Cixm);
        parcel.writeInt(this.f12169XoBRSAaYbLdHgw);
        parcel.writeInt(this.f12171eUzyhK);
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.f12177hKqkFVOX = j;
        this.f12174EcrQTnpuWeUz = z;
        this.f12167VOXoBRSAa = z2;
        this.f12168RSAaY = z3;
        this.f12175LdHgwGPDjtfZsNJM = z4;
        this.f12176jtfZsNJMlC = j2;
        this.f12170zyhKqkFVO = j3;
        this.f12165lCixm = Collections.unmodifiableList(list);
        this.f12172ZsNJMlCixm = z5;
        this.f12166EcrQTnpuWeU = j4;
        this.f12173Cixm = i;
        this.f12169XoBRSAaYbLdHgw = i2;
        this.f12171eUzyhK = i3;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f12177hKqkFVOX = parcel.readLong();
        this.f12174EcrQTnpuWeUz = parcel.readByte() == 1;
        this.f12167VOXoBRSAa = parcel.readByte() == 1;
        this.f12168RSAaY = parcel.readByte() == 1;
        this.f12175LdHgwGPDjtfZsNJM = parcel.readByte() == 1;
        this.f12176jtfZsNJMlC = parcel.readLong();
        this.f12170zyhKqkFVO = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(ComponentSplice.m12420zyhKqkFVOX(parcel));
        }
        this.f12165lCixm = Collections.unmodifiableList(arrayList);
        this.f12172ZsNJMlCixm = parcel.readByte() == 1;
        this.f12166EcrQTnpuWeU = parcel.readLong();
        this.f12173Cixm = parcel.readInt();
        this.f12169XoBRSAaYbLdHgw = parcel.readInt();
        this.f12171eUzyhK = parcel.readInt();
    }
}
