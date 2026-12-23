package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.p002lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: androidx.fragment.app.FragmentState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }
    };

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean f6619lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Bundle f6620EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f6621VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f6622RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int f6623XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean f6624zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Bundle f6625eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean f6626ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean f6627Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f6628EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f6629LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String f6630jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f6631hKqkFVOX;

    public FragmentState(Fragment fragment) {
        this.f6631hKqkFVOX = fragment.getClass().getName();
        this.f6628EcrQTnpuWeUz = fragment.f6449jtfZsNJMlC;
        this.f6621VOXoBRSAa = fragment.f6439YbLdHgw;
        this.f6622RSAaY = fragment.f6444ixm;
        this.f6629LdHgwGPDjtfZsNJM = fragment.f6450Cixm;
        this.f6630jtfZsNJMlC = fragment.f6420LdHgwGPDjtfZ;
        this.f6624zyhKqkFVO = fragment.f6403vIEcrQTnpuWeU;
        this.f6619lCixm = fragment.f6425eUzyhK;
        this.f6626ZsNJMlCixm = fragment.f6437YbLdHgwG;
        this.f6620EcrQTnpuWeU = fragment.f6423zyhKqkFVO;
        this.f6627Cixm = fragment.f6451tfZsNJMlCixm;
        this.f6623XoBRSAaYbLdHgw = fragment.f6453oBRSAaYb.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f6631hKqkFVOX);
        sb.append(" (");
        sb.append(this.f6628EcrQTnpuWeUz);
        sb.append(")}:");
        if (this.f6621VOXoBRSAa) {
            sb.append(" fromLayout");
        }
        if (this.f6629LdHgwGPDjtfZsNJM != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6629LdHgwGPDjtfZsNJM));
        }
        String str = this.f6630jtfZsNJMlC;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f6630jtfZsNJMlC);
        }
        if (this.f6624zyhKqkFVO) {
            sb.append(" retainInstance");
        }
        if (this.f6619lCixm) {
            sb.append(" removing");
        }
        if (this.f6626ZsNJMlCixm) {
            sb.append(" detached");
        }
        if (this.f6627Cixm) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6631hKqkFVOX);
        parcel.writeString(this.f6628EcrQTnpuWeUz);
        parcel.writeInt(this.f6621VOXoBRSAa ? 1 : 0);
        parcel.writeInt(this.f6622RSAaY);
        parcel.writeInt(this.f6629LdHgwGPDjtfZsNJM);
        parcel.writeString(this.f6630jtfZsNJMlC);
        parcel.writeInt(this.f6624zyhKqkFVO ? 1 : 0);
        parcel.writeInt(this.f6619lCixm ? 1 : 0);
        parcel.writeInt(this.f6626ZsNJMlCixm ? 1 : 0);
        parcel.writeBundle(this.f6620EcrQTnpuWeU);
        parcel.writeInt(this.f6627Cixm ? 1 : 0);
        parcel.writeBundle(this.f6625eUzyhK);
        parcel.writeInt(this.f6623XoBRSAaYbLdHgw);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Fragment m6857zyhKqkFVOX(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        Fragment fragmentMo6653zyhKqkFVOX = fragmentFactory.mo6653zyhKqkFVOX(classLoader, this.f6631hKqkFVOX);
        Bundle bundle = this.f6620EcrQTnpuWeU;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentMo6653zyhKqkFVOX.m6489x6321fc81(this.f6620EcrQTnpuWeU);
        fragmentMo6653zyhKqkFVOX.f6449jtfZsNJMlC = this.f6628EcrQTnpuWeUz;
        fragmentMo6653zyhKqkFVOX.f6439YbLdHgw = this.f6621VOXoBRSAa;
        fragmentMo6653zyhKqkFVOX.f6413xb13f1487 = true;
        fragmentMo6653zyhKqkFVOX.f6444ixm = this.f6622RSAaY;
        fragmentMo6653zyhKqkFVOX.f6450Cixm = this.f6629LdHgwGPDjtfZsNJM;
        fragmentMo6653zyhKqkFVOX.f6420LdHgwGPDjtfZ = this.f6630jtfZsNJMlC;
        fragmentMo6653zyhKqkFVOX.f6403vIEcrQTnpuWeU = this.f6624zyhKqkFVO;
        fragmentMo6653zyhKqkFVOX.f6425eUzyhK = this.f6619lCixm;
        fragmentMo6653zyhKqkFVOX.f6437YbLdHgwG = this.f6626ZsNJMlCixm;
        fragmentMo6653zyhKqkFVOX.f6451tfZsNJMlCixm = this.f6627Cixm;
        fragmentMo6653zyhKqkFVOX.f6453oBRSAaYb = Lifecycle.State.values()[this.f6623XoBRSAaYbLdHgw];
        Bundle bundle2 = this.f6625eUzyhK;
        if (bundle2 != null) {
            fragmentMo6653zyhKqkFVOX.f6436EcrQTnpuWeUz = bundle2;
            return fragmentMo6653zyhKqkFVOX;
        }
        fragmentMo6653zyhKqkFVOX.f6436EcrQTnpuWeUz = new Bundle();
        return fragmentMo6653zyhKqkFVOX;
    }

    public FragmentState(Parcel parcel) {
        this.f6631hKqkFVOX = parcel.readString();
        this.f6628EcrQTnpuWeUz = parcel.readString();
        this.f6621VOXoBRSAa = parcel.readInt() != 0;
        this.f6622RSAaY = parcel.readInt();
        this.f6629LdHgwGPDjtfZsNJM = parcel.readInt();
        this.f6630jtfZsNJMlC = parcel.readString();
        this.f6624zyhKqkFVO = parcel.readInt() != 0;
        this.f6619lCixm = parcel.readInt() != 0;
        this.f6626ZsNJMlCixm = parcel.readInt() != 0;
        this.f6620EcrQTnpuWeU = parcel.readBundle();
        this.f6627Cixm = parcel.readInt() != 0;
        this.f6625eUzyhK = parcel.readBundle();
        this.f6623XoBRSAaYbLdHgw = parcel.readInt();
    }
}
