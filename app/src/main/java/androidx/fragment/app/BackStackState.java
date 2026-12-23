package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: androidx.fragment.app.BackStackState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }
    };

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final List f6332EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f6333hKqkFVOX;

    public BackStackState(List list, List list2) {
        this.f6333hKqkFVOX = list;
        this.f6332EcrQTnpuWeUz = list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f6333hKqkFVOX);
        parcel.writeTypedList(this.f6332EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public List m6422zyhKqkFVOX(FragmentManager fragmentManager, Map map) {
        HashMap map2 = new HashMap(this.f6333hKqkFVOX.size());
        for (String str : this.f6333hKqkFVOX) {
            Fragment fragment = (Fragment) map.get(str);
            if (fragment != null) {
                map2.put(fragment.f6449jtfZsNJMlC, fragment);
            } else {
                FragmentState fragmentStateM6891RSAaY = fragmentManager.m6690yhKqkFVOX().m6891RSAaY(str, null);
                if (fragmentStateM6891RSAaY != null) {
                    Fragment fragmentM6857zyhKqkFVOX = fragmentStateM6891RSAaY.m6857zyhKqkFVOX(fragmentManager.m6787Cixm(), fragmentManager.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP().getClassLoader());
                    map2.put(fragmentM6857zyhKqkFVOX.f6449jtfZsNJMlC, fragmentM6857zyhKqkFVOX);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f6332EcrQTnpuWeUz.iterator();
        while (it.hasNext()) {
            arrayList.add(((BackStackRecordState) it.next()).m6418ixm(fragmentManager, map2));
        }
        return arrayList;
    }

    public BackStackState(Parcel parcel) {
        this.f6333hKqkFVOX = parcel.createStringArrayList();
        this.f6332EcrQTnpuWeUz = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
