package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Comparator f13972zyhKqkFVOX = new Comparator<Diagonal>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.f13977zyhKqkFVOX - diagonal2.f13977zyhKqkFVOX;
        }
    };

    public static abstract class Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract boolean mo13755EcrQTnpuWeUzy(int i, int i2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract int mo13756RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public Object mo13757ixm(int i, int i2) {
            return null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract boolean mo13758zyhKqkFVOX(int i, int i2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public abstract int mo13759oBRSAaY();
    }

    public static class CenteredArray {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f13973EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int[] f13974zyhKqkFVOX;

        public CenteredArray(int i) {
            int[] iArr = new int[i];
            this.f13974zyhKqkFVOX = iArr;
            this.f13973EcrQTnpuWeUzy = iArr.length / 2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13877EcrQTnpuWeUzy(int i) {
            return this.f13974zyhKqkFVOX[i + this.f13973EcrQTnpuWeUzy];
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13878ixm(int i, int i2) {
            this.f13974zyhKqkFVOX[i + this.f13973EcrQTnpuWeUzy] = i2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int[] m13879zyhKqkFVOX() {
            return this.f13974zyhKqkFVOX;
        }
    }

    public static class Diagonal {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f13975EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f13976ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f13977zyhKqkFVOX;

        public Diagonal(int i, int i2, int i3) {
            this.f13977zyhKqkFVOX = i;
            this.f13975EcrQTnpuWeUzy = i2;
            this.f13976ixm = i3;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13880EcrQTnpuWeUzy() {
            return this.f13975EcrQTnpuWeUzy + this.f13976ixm;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m13881zyhKqkFVOX() {
            return this.f13977zyhKqkFVOX + this.f13976ixm;
        }
    }

    public static class DiffResult {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int[] f13978EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Callback f13979RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int[] f13980ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f13981zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f13982jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean f13983qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f13984oBRSAaY;

        public DiffResult(Callback callback, List list, int[] iArr, int[] iArr2, boolean z) {
            this.f13981zyhKqkFVOX = list;
            this.f13978EcrQTnpuWeUzy = iArr;
            this.f13980ixm = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f13979RSAaYb = callback;
            this.f13984oBRSAaY = callback.mo13759oBRSAaY();
            this.f13982jtfZsNJMlC = callback.mo13756RSAaYb();
            this.f13983qkFVOXoBRSAaY = z;
            m13886zyhKqkFVOX();
            m13884RSAaYb();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static PostponedUpdate m13882jtfZsNJMlC(Collection collection, int i, boolean z) {
            PostponedUpdate postponedUpdate;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    postponedUpdate = null;
                    break;
                }
                postponedUpdate = (PostponedUpdate) it.next();
                if (postponedUpdate.f13987zyhKqkFVOX == i && postponedUpdate.f13986ixm == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate postponedUpdate2 = (PostponedUpdate) it.next();
                if (z) {
                    postponedUpdate2.f13985EcrQTnpuWeUzy--;
                } else {
                    postponedUpdate2.f13985EcrQTnpuWeUzy++;
                }
            }
            return postponedUpdate;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m13883EcrQTnpuWeUzy(ListUpdateCallback listUpdateCallback) {
            int i;
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            int i2 = this.f13984oBRSAaY;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.f13984oBRSAaY;
            int i4 = this.f13982jtfZsNJMlC;
            for (int size = this.f13981zyhKqkFVOX.size() - 1; size >= 0; size--) {
                Diagonal diagonal = (Diagonal) this.f13981zyhKqkFVOX.get(size);
                int iM13881zyhKqkFVOX = diagonal.m13881zyhKqkFVOX();
                int iM13880EcrQTnpuWeUzy = diagonal.m13880EcrQTnpuWeUzy();
                while (true) {
                    if (i3 <= iM13881zyhKqkFVOX) {
                        break;
                    }
                    i3--;
                    int i5 = this.f13978EcrQTnpuWeUzy[i3];
                    if ((i5 & 12) != 0) {
                        int i6 = i5 >> 4;
                        PostponedUpdate postponedUpdateM13882jtfZsNJMlC = m13882jtfZsNJMlC(arrayDeque, i6, false);
                        if (postponedUpdateM13882jtfZsNJMlC != null) {
                            int i7 = (i2 - postponedUpdateM13882jtfZsNJMlC.f13985EcrQTnpuWeUzy) - 1;
                            batchingListUpdateCallback.mo13750zyhKqkFVOX(i3, i7);
                            if ((i5 & 4) != 0) {
                                batchingListUpdateCallback.mo13748RSAaYb(i7, 1, this.f13979RSAaYb.mo13757ixm(i3, i6));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.mo13749ixm(i3, 1);
                        i2--;
                    }
                }
                while (i4 > iM13880EcrQTnpuWeUzy) {
                    i4--;
                    int i8 = this.f13980ixm[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        PostponedUpdate postponedUpdateM13882jtfZsNJMlC2 = m13882jtfZsNJMlC(arrayDeque, i9, true);
                        if (postponedUpdateM13882jtfZsNJMlC2 == null) {
                            arrayDeque.add(new PostponedUpdate(i4, i2 - i3, false));
                        } else {
                            batchingListUpdateCallback.mo13750zyhKqkFVOX((i2 - postponedUpdateM13882jtfZsNJMlC2.f13985EcrQTnpuWeUzy) - 1, i3);
                            if ((i8 & 4) != 0) {
                                batchingListUpdateCallback.mo13748RSAaYb(i3, 1, this.f13979RSAaYb.mo13757ixm(i9, i4));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.mo13747EcrQTnpuWeUzy(i3, 1);
                        i2++;
                    }
                }
                int i10 = diagonal.f13977zyhKqkFVOX;
                int i11 = diagonal.f13975EcrQTnpuWeUzy;
                for (i = 0; i < diagonal.f13976ixm; i++) {
                    if ((this.f13978EcrQTnpuWeUzy[i10] & 15) == 2) {
                        batchingListUpdateCallback.mo13748RSAaYb(i10, 1, this.f13979RSAaYb.mo13757ixm(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = diagonal.f13977zyhKqkFVOX;
                i4 = diagonal.f13975EcrQTnpuWeUzy;
            }
            batchingListUpdateCallback.m13786oBRSAaY();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m13884RSAaYb() {
            for (Diagonal diagonal : this.f13981zyhKqkFVOX) {
                for (int i = 0; i < diagonal.f13976ixm; i++) {
                    int i2 = diagonal.f13977zyhKqkFVOX + i;
                    int i3 = diagonal.f13975EcrQTnpuWeUzy + i;
                    int i4 = this.f13979RSAaYb.mo13758zyhKqkFVOX(i2, i3) ? 1 : 2;
                    this.f13978EcrQTnpuWeUzy[i2] = (i3 << 4) | i4;
                    this.f13980ixm[i3] = (i2 << 4) | i4;
                }
            }
            if (this.f13983qkFVOXoBRSAaY) {
                m13887oBRSAaY();
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m13885ixm(int i) {
            int size = this.f13981zyhKqkFVOX.size();
            int iM13880EcrQTnpuWeUzy = 0;
            for (int i2 = 0; i2 < size; i2++) {
                Diagonal diagonal = (Diagonal) this.f13981zyhKqkFVOX.get(i2);
                while (iM13880EcrQTnpuWeUzy < diagonal.f13975EcrQTnpuWeUzy) {
                    if (this.f13980ixm[iM13880EcrQTnpuWeUzy] == 0 && this.f13979RSAaYb.mo13755EcrQTnpuWeUzy(i, iM13880EcrQTnpuWeUzy)) {
                        int i3 = this.f13979RSAaYb.mo13758zyhKqkFVOX(i, iM13880EcrQTnpuWeUzy) ? 8 : 4;
                        this.f13978EcrQTnpuWeUzy[i] = (iM13880EcrQTnpuWeUzy << 4) | i3;
                        this.f13980ixm[iM13880EcrQTnpuWeUzy] = (i << 4) | i3;
                        return;
                    }
                    iM13880EcrQTnpuWeUzy++;
                }
                iM13880EcrQTnpuWeUzy = diagonal.m13880EcrQTnpuWeUzy();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m13886zyhKqkFVOX() {
            Diagonal diagonal = this.f13981zyhKqkFVOX.isEmpty() ? null : (Diagonal) this.f13981zyhKqkFVOX.get(0);
            if (diagonal == null || diagonal.f13977zyhKqkFVOX != 0 || diagonal.f13975EcrQTnpuWeUzy != 0) {
                this.f13981zyhKqkFVOX.add(0, new Diagonal(0, 0, 0));
            }
            this.f13981zyhKqkFVOX.add(new Diagonal(this.f13984oBRSAaY, this.f13982jtfZsNJMlC, 0));
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m13887oBRSAaY() {
            int iM13881zyhKqkFVOX = 0;
            for (Diagonal diagonal : this.f13981zyhKqkFVOX) {
                while (iM13881zyhKqkFVOX < diagonal.f13977zyhKqkFVOX) {
                    if (this.f13978EcrQTnpuWeUzy[iM13881zyhKqkFVOX] == 0) {
                        m13885ixm(iM13881zyhKqkFVOX);
                    }
                    iM13881zyhKqkFVOX++;
                }
                iM13881zyhKqkFVOX = diagonal.m13881zyhKqkFVOX();
            }
        }
    }

    public static abstract class ItemCallback<T> {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract boolean m13888EcrQTnpuWeUzy(Object obj, Object obj2);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Object m13889ixm(Object obj, Object obj2) {
            return null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean m13890zyhKqkFVOX(Object obj, Object obj2);
    }

    public static class PostponedUpdate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13985EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f13986ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f13987zyhKqkFVOX;

        public PostponedUpdate(int i, int i2, boolean z) {
            this.f13987zyhKqkFVOX = i;
            this.f13985EcrQTnpuWeUzy = i2;
            this.f13986ixm = z;
        }
    }

    public static class Range {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13988EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13989RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13990ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f13991zyhKqkFVOX;

        public Range() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13891EcrQTnpuWeUzy() {
            return this.f13988EcrQTnpuWeUzy - this.f13991zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m13892zyhKqkFVOX() {
            return this.f13989RSAaYb - this.f13990ixm;
        }

        public Range(int i, int i2, int i3, int i4) {
            this.f13991zyhKqkFVOX = i;
            this.f13988EcrQTnpuWeUzy = i2;
            this.f13990ixm = i3;
            this.f13989RSAaYb = i4;
        }
    }

    public static class Snake {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13992EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13993RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13994ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f13995zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f13996oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m13893EcrQTnpuWeUzy() {
            return this.f13993RSAaYb - this.f13992EcrQTnpuWeUzy != this.f13994ixm - this.f13995zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Diagonal m13894RSAaYb() {
            if (!m13893EcrQTnpuWeUzy()) {
                int i = this.f13995zyhKqkFVOX;
                return new Diagonal(i, this.f13992EcrQTnpuWeUzy, this.f13994ixm - i);
            }
            if (this.f13996oBRSAaY) {
                return new Diagonal(this.f13995zyhKqkFVOX, this.f13992EcrQTnpuWeUzy, m13896zyhKqkFVOX());
            }
            return m13895ixm() ? new Diagonal(this.f13995zyhKqkFVOX, this.f13992EcrQTnpuWeUzy + 1, m13896zyhKqkFVOX()) : new Diagonal(this.f13995zyhKqkFVOX + 1, this.f13992EcrQTnpuWeUzy, m13896zyhKqkFVOX());
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m13895ixm() {
            return this.f13993RSAaYb - this.f13992EcrQTnpuWeUzy > this.f13994ixm - this.f13995zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m13896zyhKqkFVOX() {
            return Math.min(this.f13994ixm - this.f13995zyhKqkFVOX, this.f13993RSAaYb - this.f13992EcrQTnpuWeUzy);
        }
    }

    private DiffUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static DiffResult m13871EcrQTnpuWeUzy(Callback callback) {
        return m13873ixm(callback, true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Snake m13872RSAaYb(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
        int iM13877EcrQTnpuWeUzy;
        int i2;
        int i3;
        boolean z = Math.abs(range.m13891EcrQTnpuWeUzy() - range.m13892zyhKqkFVOX()) % 2 == 1;
        int iM13891EcrQTnpuWeUzy = range.m13891EcrQTnpuWeUzy() - range.m13892zyhKqkFVOX();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && centeredArray.m13877EcrQTnpuWeUzy(i5 + 1) > centeredArray.m13877EcrQTnpuWeUzy(i5 - 1))) {
                iM13877EcrQTnpuWeUzy = centeredArray.m13877EcrQTnpuWeUzy(i5 + 1);
                i2 = iM13877EcrQTnpuWeUzy;
            } else {
                iM13877EcrQTnpuWeUzy = centeredArray.m13877EcrQTnpuWeUzy(i5 - 1);
                i2 = iM13877EcrQTnpuWeUzy + 1;
            }
            int i6 = (range.f13990ixm + (i2 - range.f13991zyhKqkFVOX)) - i5;
            int i7 = (i == 0 || i2 != iM13877EcrQTnpuWeUzy) ? i6 : i6 - 1;
            while (i2 < range.f13988EcrQTnpuWeUzy && i6 < range.f13989RSAaYb && callback.mo13755EcrQTnpuWeUzy(i2, i6)) {
                i2++;
                i6++;
            }
            centeredArray.m13878ixm(i5, i2);
            if (z && (i3 = iM13891EcrQTnpuWeUzy - i5) >= i4 + 1 && i3 <= i - 1 && centeredArray2.m13877EcrQTnpuWeUzy(i3) <= i2) {
                Snake snake = new Snake();
                snake.f13995zyhKqkFVOX = iM13877EcrQTnpuWeUzy;
                snake.f13992EcrQTnpuWeUzy = i7;
                snake.f13994ixm = i2;
                snake.f13993RSAaYb = i6;
                snake.f13996oBRSAaY = false;
                return snake;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static DiffResult m13873ixm(Callback callback, boolean z) {
        int iMo13759oBRSAaY = callback.mo13759oBRSAaY();
        int iMo13756RSAaYb = callback.mo13756RSAaYb();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, iMo13759oBRSAaY, 0, iMo13756RSAaYb));
        int i = ((((iMo13759oBRSAaY + iMo13756RSAaYb) + 1) / 2) * 2) + 1;
        CenteredArray centeredArray = new CenteredArray(i);
        CenteredArray centeredArray2 = new CenteredArray(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeM13875oBRSAaY = m13875oBRSAaY(range, callback, centeredArray, centeredArray2);
            if (snakeM13875oBRSAaY != null) {
                if (snakeM13875oBRSAaY.m13896zyhKqkFVOX() > 0) {
                    arrayList.add(snakeM13875oBRSAaY.m13894RSAaYb());
                }
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.f13991zyhKqkFVOX = range.f13991zyhKqkFVOX;
                range2.f13990ixm = range.f13990ixm;
                range2.f13988EcrQTnpuWeUzy = snakeM13875oBRSAaY.f13995zyhKqkFVOX;
                range2.f13989RSAaYb = snakeM13875oBRSAaY.f13992EcrQTnpuWeUzy;
                arrayList2.add(range2);
                range.f13988EcrQTnpuWeUzy = range.f13988EcrQTnpuWeUzy;
                range.f13989RSAaYb = range.f13989RSAaYb;
                range.f13991zyhKqkFVOX = snakeM13875oBRSAaY.f13994ixm;
                range.f13990ixm = snakeM13875oBRSAaY.f13993RSAaYb;
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, f13972zyhKqkFVOX);
        return new DiffResult(callback, arrayList, centeredArray.m13879zyhKqkFVOX(), centeredArray2.m13879zyhKqkFVOX(), z);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Snake m13874zyhKqkFVOX(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
        int iM13877EcrQTnpuWeUzy;
        int i2;
        int i3;
        boolean z = (range.m13891EcrQTnpuWeUzy() - range.m13892zyhKqkFVOX()) % 2 == 0;
        int iM13891EcrQTnpuWeUzy = range.m13891EcrQTnpuWeUzy() - range.m13892zyhKqkFVOX();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && centeredArray2.m13877EcrQTnpuWeUzy(i5 + 1) < centeredArray2.m13877EcrQTnpuWeUzy(i5 - 1))) {
                iM13877EcrQTnpuWeUzy = centeredArray2.m13877EcrQTnpuWeUzy(i5 + 1);
                i2 = iM13877EcrQTnpuWeUzy;
            } else {
                iM13877EcrQTnpuWeUzy = centeredArray2.m13877EcrQTnpuWeUzy(i5 - 1);
                i2 = iM13877EcrQTnpuWeUzy - 1;
            }
            int i6 = range.f13989RSAaYb - ((range.f13988EcrQTnpuWeUzy - i2) - i5);
            int i7 = (i == 0 || i2 != iM13877EcrQTnpuWeUzy) ? i6 : i6 + 1;
            while (i2 > range.f13991zyhKqkFVOX && i6 > range.f13990ixm && callback.mo13755EcrQTnpuWeUzy(i2 - 1, i6 - 1)) {
                i2--;
                i6--;
            }
            centeredArray2.m13878ixm(i5, i2);
            if (z && (i3 = iM13891EcrQTnpuWeUzy - i5) >= i4 && i3 <= i && centeredArray.m13877EcrQTnpuWeUzy(i3) >= i2) {
                Snake snake = new Snake();
                snake.f13995zyhKqkFVOX = i2;
                snake.f13992EcrQTnpuWeUzy = i6;
                snake.f13994ixm = iM13877EcrQTnpuWeUzy;
                snake.f13993RSAaYb = i7;
                snake.f13996oBRSAaY = true;
                return snake;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Snake m13875oBRSAaY(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
        if (range.m13891EcrQTnpuWeUzy() >= 1 && range.m13892zyhKqkFVOX() >= 1) {
            int iM13891EcrQTnpuWeUzy = ((range.m13891EcrQTnpuWeUzy() + range.m13892zyhKqkFVOX()) + 1) / 2;
            centeredArray.m13878ixm(1, range.f13991zyhKqkFVOX);
            centeredArray2.m13878ixm(1, range.f13988EcrQTnpuWeUzy);
            for (int i = 0; i < iM13891EcrQTnpuWeUzy; i++) {
                Snake snakeM13872RSAaYb = m13872RSAaYb(range, callback, centeredArray, centeredArray2, i);
                if (snakeM13872RSAaYb != null) {
                    return snakeM13872RSAaYb;
                }
                Snake snakeM13874zyhKqkFVOX = m13874zyhKqkFVOX(range, callback, centeredArray, centeredArray2, i);
                if (snakeM13874zyhKqkFVOX != null) {
                    return snakeM13874zyhKqkFVOX;
                }
            }
        }
        return null;
    }
}
