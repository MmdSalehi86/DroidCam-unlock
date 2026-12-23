package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }
    };

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f12181hKqkFVOX;

    public static final class ComponentSplice {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f12182EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12183zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static ComponentSplice m12428ixm(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m12430RSAaYb(Parcel parcel) {
            parcel.writeInt(this.f12183zyhKqkFVOX);
            parcel.writeLong(this.f12182EcrQTnpuWeUzy);
        }

        public ComponentSplice(int i, long j) {
            this.f12183zyhKqkFVOX = i;
            this.f12182EcrQTnpuWeUzy = j;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static SpliceScheduleCommand m12424zyhKqkFVOX(ParsableByteArray parsableByteArray) {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        ArrayList arrayList = new ArrayList(iM8236EcrQTnpuWeU);
        for (int i = 0; i < iM8236EcrQTnpuWeU; i++) {
            arrayList.add(Event.m12435oBRSAaY(parsableByteArray));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f12181hKqkFVOX.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ((Event) this.f12181hKqkFVOX.get(i2)).m12436jtfZsNJMlC(parcel);
        }
    }

    public SpliceScheduleCommand(List list) {
        this.f12181hKqkFVOX = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(Event.m12432RSAaYb(parcel));
        }
        this.f12181hKqkFVOX = Collections.unmodifiableList(arrayList);
    }

    public static final class Event {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f12184EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f12185RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f12186fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f12187lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f12188ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final long f12189puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f12190zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int f12191YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final List f12192jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean f12193qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final long f12194oBRSAaY;

        public Event(long j, boolean z, boolean z2, boolean z3, List list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f12190zyhKqkFVOX = j;
            this.f12184EcrQTnpuWeUzy = z;
            this.f12188ixm = z2;
            this.f12185RSAaYb = z3;
            this.f12192jtfZsNJMlC = Collections.unmodifiableList(list);
            this.f12194oBRSAaY = j2;
            this.f12193qkFVOXoBRSAaY = z4;
            this.f12189puWeUzyhK = j3;
            this.f12187lCixm = i;
            this.f12186fZsNJMl = i2;
            this.f12191YbLdHgwGPDjtfZsN = i3;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Event m12432RSAaYb(Parcel parcel) {
            return new Event(parcel);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Event m12435oBRSAaY(ParsableByteArray parsableByteArray) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            long j;
            boolean z3;
            long j2;
            int i;
            int i2;
            int iM8236EcrQTnpuWeU;
            boolean z4;
            long jM8239XoBRSAaYbLdHgw;
            long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
            boolean z5 = true;
            if ((parsableByteArray.m8236EcrQTnpuWeU() & 128) == 0) {
                z5 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z5) {
                arrayList = arrayList2;
                z = false;
                z2 = false;
                j = -9223372036854775807L;
                z3 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                iM8236EcrQTnpuWeU = 0;
            } else {
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                boolean z6 = (iM8236EcrQTnpuWeU2 & 128) != 0;
                boolean z7 = (iM8236EcrQTnpuWeU2 & 64) != 0 ? z5 : false;
                boolean z8 = (iM8236EcrQTnpuWeU2 & 32) != 0 ? z5 : false;
                long jM8239XoBRSAaYbLdHgw3 = z7 ? parsableByteArray.m8239XoBRSAaYbLdHgw() : -9223372036854775807L;
                if (!z7) {
                    int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                    ArrayList arrayList3 = new ArrayList(iM8236EcrQTnpuWeU3);
                    int i3 = 0;
                    while (i3 < iM8236EcrQTnpuWeU3) {
                        arrayList3.add(new ComponentSplice(parsableByteArray.m8236EcrQTnpuWeU(), parsableByteArray.m8239XoBRSAaYbLdHgw()));
                        i3++;
                        iM8236EcrQTnpuWeU3 = iM8236EcrQTnpuWeU3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long jM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    boolean z9 = (128 & jM8236EcrQTnpuWeU) != 0;
                    jM8239XoBRSAaYbLdHgw = ((((jM8236EcrQTnpuWeU & 1) << 32) | parsableByteArray.m8239XoBRSAaYbLdHgw()) * 1000) / 90;
                    z4 = z9;
                } else {
                    z4 = false;
                    jM8239XoBRSAaYbLdHgw = -9223372036854775807L;
                }
                int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
                int iM8236EcrQTnpuWeU4 = parsableByteArray.m8236EcrQTnpuWeU();
                boolean z10 = z6;
                z3 = z4;
                z = z10;
                iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                long j3 = jM8239XoBRSAaYbLdHgw3;
                i = iM8233OXoBRS;
                i2 = iM8236EcrQTnpuWeU4;
                long j4 = jM8239XoBRSAaYbLdHgw;
                arrayList = arrayList2;
                z2 = z7;
                j = j3;
                j2 = j4;
            }
            return new Event(jM8239XoBRSAaYbLdHgw2, z5, z, z2, arrayList, j, z3, j2, i, i2, iM8236EcrQTnpuWeU);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m12436jtfZsNJMlC(Parcel parcel) {
            parcel.writeLong(this.f12190zyhKqkFVOX);
            parcel.writeByte(this.f12184EcrQTnpuWeUzy ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f12188ixm ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f12185RSAaYb ? (byte) 1 : (byte) 0);
            int size = this.f12192jtfZsNJMlC.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                ((ComponentSplice) this.f12192jtfZsNJMlC.get(i)).m12430RSAaYb(parcel);
            }
            parcel.writeLong(this.f12194oBRSAaY);
            parcel.writeByte(this.f12193qkFVOXoBRSAaY ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f12189puWeUzyhK);
            parcel.writeInt(this.f12187lCixm);
            parcel.writeInt(this.f12186fZsNJMl);
            parcel.writeInt(this.f12191YbLdHgwGPDjtfZsN);
        }

        public Event(Parcel parcel) {
            this.f12190zyhKqkFVOX = parcel.readLong();
            this.f12184EcrQTnpuWeUzy = parcel.readByte() == 1;
            this.f12188ixm = parcel.readByte() == 1;
            this.f12185RSAaYb = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(ComponentSplice.m12428ixm(parcel));
            }
            this.f12192jtfZsNJMlC = Collections.unmodifiableList(arrayList);
            this.f12194oBRSAaY = parcel.readLong();
            this.f12193qkFVOXoBRSAaY = parcel.readByte() == 1;
            this.f12189puWeUzyhK = parcel.readLong();
            this.f12187lCixm = parcel.readInt();
            this.f12186fZsNJMl = parcel.readInt();
            this.f12191YbLdHgwGPDjtfZsN = parcel.readInt();
        }
    }
}
