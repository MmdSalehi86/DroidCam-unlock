package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.p002lifecycle.Lifecycle;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new Parcelable.Creator<BackStackRecordState>() { // from class: androidx.fragment.app.BackStackRecordState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i) {
            return new BackStackRecordState[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }
    };

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int f6318lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int f6319EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int[] f6320VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int[] f6321RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final ArrayList f6322XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f6323zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final ArrayList f6324eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final CharSequence f6325ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean f6326OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final CharSequence f6327Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ArrayList f6328EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f6329LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String f6330jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int[] f6331hKqkFVOX;

    public BackStackRecordState(BackStackRecord backStackRecord) {
        int size = backStackRecord.f6673ixm.size();
        this.f6331hKqkFVOX = new int[size * 6];
        if (!backStackRecord.f6669lCixm) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f6328EcrQTnpuWeUz = new ArrayList(size);
        this.f6320VOXoBRSAa = new int[size];
        this.f6321RSAaY = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) backStackRecord.f6673ixm.get(i2);
            int i3 = i + 1;
            this.f6331hKqkFVOX[i] = op.f6688zyhKqkFVOX;
            ArrayList arrayList = this.f6328EcrQTnpuWeUz;
            Fragment fragment = op.f6683EcrQTnpuWeUzy;
            arrayList.add(fragment != null ? fragment.f6449jtfZsNJMlC : null);
            int[] iArr = this.f6331hKqkFVOX;
            iArr[i3] = op.f6686ixm ? 1 : 0;
            iArr[i + 2] = op.f6684RSAaYb;
            iArr[i + 3] = op.f6691oBRSAaY;
            int i4 = i + 5;
            iArr[i + 4] = op.f6689jtfZsNJMlC;
            i += 6;
            iArr[i4] = op.f6690qkFVOXoBRSAaY;
            this.f6320VOXoBRSAa[i2] = op.f6687puWeUzyhK.ordinal();
            this.f6321RSAaY[i2] = op.f6685lCixm.ordinal();
        }
        this.f6329LdHgwGPDjtfZsNJM = backStackRecord.f6674puWeUzyhK;
        this.f6330jtfZsNJMlC = backStackRecord.f6676YbLdHgwGPDjtfZsN;
        this.f6323zyhKqkFVO = backStackRecord.f6317xm;
        this.f6318lCixm = backStackRecord.f6665DjtfZs;
        this.f6325ZsNJMlCixm = backStackRecord.f6672qkFVOXoB;
        this.f6319EcrQTnpuWeU = backStackRecord.f6677zyhKq;
        this.f6327Cixm = backStackRecord.f6671RSAaYbLdHgwGP;
        this.f6322XoBRSAaYbLdHgw = backStackRecord.f6668EcrQTnpuWeU;
        this.f6324eUzyhK = backStackRecord.f6681zyhKqkFVOX;
        this.f6326OXoBRSAa = backStackRecord.f6680OXoBRSAaYbL;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f6331hKqkFVOX);
        parcel.writeStringList(this.f6328EcrQTnpuWeUz);
        parcel.writeIntArray(this.f6320VOXoBRSAa);
        parcel.writeIntArray(this.f6321RSAaY);
        parcel.writeInt(this.f6329LdHgwGPDjtfZsNJM);
        parcel.writeString(this.f6330jtfZsNJMlC);
        parcel.writeInt(this.f6323zyhKqkFVO);
        parcel.writeInt(this.f6318lCixm);
        TextUtils.writeToParcel(this.f6325ZsNJMlCixm, parcel, 0);
        parcel.writeInt(this.f6319EcrQTnpuWeU);
        TextUtils.writeToParcel(this.f6327Cixm, parcel, 0);
        parcel.writeStringList(this.f6322XoBRSAaYbLdHgw);
        parcel.writeStringList(this.f6324eUzyhK);
        parcel.writeInt(this.f6326OXoBRSAa ? 1 : 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public BackStackRecord m6417EcrQTnpuWeUzy(FragmentManager fragmentManager) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        m6419zyhKqkFVOX(backStackRecord);
        backStackRecord.f6317xm = this.f6323zyhKqkFVO;
        for (int i = 0; i < this.f6328EcrQTnpuWeUz.size(); i++) {
            String str = (String) this.f6328EcrQTnpuWeUz.get(i);
            if (str != null) {
                ((FragmentTransaction.Op) backStackRecord.f6673ixm.get(i)).f6683EcrQTnpuWeUzy = fragmentManager.m6727kFVOXoBRSAaY(str);
            }
        }
        backStackRecord.m6403lCixm(1);
        return backStackRecord;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public BackStackRecord m6418ixm(FragmentManager fragmentManager, Map map) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        m6419zyhKqkFVOX(backStackRecord);
        for (int i = 0; i < this.f6328EcrQTnpuWeUz.size(); i++) {
            String str = (String) this.f6328EcrQTnpuWeUz.get(i);
            if (str != null) {
                Fragment fragment = (Fragment) map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f6330jtfZsNJMlC + " failed due to missing saved state for Fragment (" + str + ")");
                }
                ((FragmentTransaction.Op) backStackRecord.f6673ixm.get(i)).f6683EcrQTnpuWeUzy = fragment;
            }
        }
        return backStackRecord;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m6419zyhKqkFVOX(BackStackRecord backStackRecord) {
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f6331hKqkFVOX.length) {
                backStackRecord.f6674puWeUzyhK = this.f6329LdHgwGPDjtfZsNJM;
                backStackRecord.f6676YbLdHgwGPDjtfZsN = this.f6330jtfZsNJMlC;
                backStackRecord.f6669lCixm = true;
                backStackRecord.f6665DjtfZs = this.f6318lCixm;
                backStackRecord.f6672qkFVOXoB = this.f6325ZsNJMlCixm;
                backStackRecord.f6677zyhKq = this.f6319EcrQTnpuWeU;
                backStackRecord.f6671RSAaYbLdHgwGP = this.f6327Cixm;
                backStackRecord.f6668EcrQTnpuWeU = this.f6322XoBRSAaYbLdHgw;
                backStackRecord.f6681zyhKqkFVOX = this.f6324eUzyhK;
                backStackRecord.f6680OXoBRSAaYbL = this.f6326OXoBRSAa;
                return;
            }
            FragmentTransaction.Op op = new FragmentTransaction.Op();
            int i3 = i + 1;
            op.f6688zyhKqkFVOX = this.f6331hKqkFVOX[i];
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "Instantiate " + backStackRecord + " op #" + i2 + SnuEYR.PRRVfXhFSJFoYeY + this.f6331hKqkFVOX[i3]);
            }
            op.f6687puWeUzyhK = Lifecycle.State.values()[this.f6320VOXoBRSAa[i2]];
            op.f6685lCixm = Lifecycle.State.values()[this.f6321RSAaY[i2]];
            int[] iArr = this.f6331hKqkFVOX;
            int i4 = i + 2;
            if (iArr[i3] == 0) {
                z = false;
            }
            op.f6686ixm = z;
            int i5 = iArr[i4];
            op.f6684RSAaYb = i5;
            int i6 = iArr[i + 3];
            op.f6691oBRSAaY = i6;
            int i7 = i + 5;
            int i8 = iArr[i + 4];
            op.f6689jtfZsNJMlC = i8;
            i += 6;
            int i9 = iArr[i7];
            op.f6690qkFVOXoBRSAaY = i9;
            backStackRecord.f6666RSAaYb = i5;
            backStackRecord.f6682oBRSAaY = i6;
            backStackRecord.f6678jtfZsNJMlC = i8;
            backStackRecord.f6679qkFVOXoBRSAaY = i9;
            backStackRecord.m6921jtfZsNJMlC(op);
            i2++;
        }
    }

    public BackStackRecordState(Parcel parcel) {
        this.f6331hKqkFVOX = parcel.createIntArray();
        this.f6328EcrQTnpuWeUz = parcel.createStringArrayList();
        this.f6320VOXoBRSAa = parcel.createIntArray();
        this.f6321RSAaY = parcel.createIntArray();
        this.f6329LdHgwGPDjtfZsNJM = parcel.readInt();
        this.f6330jtfZsNJMlC = parcel.readString();
        this.f6323zyhKqkFVO = parcel.readInt();
        this.f6318lCixm = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f6325ZsNJMlCixm = (CharSequence) creator.createFromParcel(parcel);
        this.f6319EcrQTnpuWeU = parcel.readInt();
        this.f6327Cixm = (CharSequence) creator.createFromParcel(parcel);
        this.f6322XoBRSAaYbLdHgw = parcel.createStringArrayList();
        this.f6324eUzyhK = parcel.createStringArrayList();
        this.f6326OXoBRSAa = parcel.readInt() != 0;
    }
}
