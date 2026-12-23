package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11142EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f11143RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f11144ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f11145zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11146jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Allocation[] f11147qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11148oBRSAaY;

    public DefaultAllocator(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public synchronized Allocation mo11550EcrQTnpuWeUzy() {
        Allocation allocation;
        try {
            this.f11148oBRSAaY++;
            int i = this.f11146jtfZsNJMlC;
            if (i > 0) {
                Allocation[] allocationArr = this.f11147qkFVOXoBRSAaY;
                int i2 = i - 1;
                this.f11146jtfZsNJMlC = i2;
                allocation = (Allocation) Assertions.m8066oBRSAaY(allocationArr[i2]);
                this.f11147qkFVOXoBRSAaY[this.f11146jtfZsNJMlC] = null;
            } else {
                allocation = new Allocation(new byte[this.f11142EcrQTnpuWeUzy], 0);
                int i3 = this.f11148oBRSAaY;
                Allocation[] allocationArr2 = this.f11147qkFVOXoBRSAaY;
                if (i3 > allocationArr2.length) {
                    this.f11147qkFVOXoBRSAaY = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public synchronized void mo11551RSAaYb() {
        try {
            int i = 0;
            int iMax = Math.max(0, Util.m8393YbLdHgwGPDjtfZsN(this.f11143RSAaYb, this.f11142EcrQTnpuWeUzy) - this.f11148oBRSAaY);
            int i2 = this.f11146jtfZsNJMlC;
            if (iMax >= i2) {
                return;
            }
            if (this.f11144ixm != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    Allocation allocation = (Allocation) Assertions.m8066oBRSAaY(this.f11147qkFVOXoBRSAaY[i]);
                    if (allocation.f11119zyhKqkFVOX == this.f11144ixm) {
                        i++;
                    } else {
                        Allocation allocation2 = (Allocation) Assertions.m8066oBRSAaY(this.f11147qkFVOXoBRSAaY[i3]);
                        if (allocation2.f11119zyhKqkFVOX != this.f11144ixm) {
                            i3--;
                        } else {
                            Allocation[] allocationArr = this.f11147qkFVOXoBRSAaY;
                            allocationArr[i] = allocation2;
                            allocationArr[i3] = allocation;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.f11146jtfZsNJMlC) {
                    return;
                }
            }
            Arrays.fill(this.f11147qkFVOXoBRSAaY, iMax, this.f11146jtfZsNJMlC, (Object) null);
            this.f11146jtfZsNJMlC = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized void mo11552ixm(Allocation allocation) {
        Allocation[] allocationArr = this.f11147qkFVOXoBRSAaY;
        int i = this.f11146jtfZsNJMlC;
        this.f11146jtfZsNJMlC = i + 1;
        allocationArr[i] = allocation;
        this.f11148oBRSAaY--;
        notifyAll();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public synchronized void m11566puWeUzyhK(int i) {
        boolean z = i < this.f11143RSAaYb;
        this.f11143RSAaYb = i;
        if (z) {
            mo11551RSAaYb();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public synchronized void mo11553zyhKqkFVOX(Allocator.AllocationNode allocationNode) {
        while (allocationNode != null) {
            try {
                Allocation[] allocationArr = this.f11147qkFVOXoBRSAaY;
                int i = this.f11146jtfZsNJMlC;
                this.f11146jtfZsNJMlC = i + 1;
                allocationArr[i] = allocationNode.mo11063zyhKqkFVOX();
                this.f11148oBRSAaY--;
                allocationNode = allocationNode.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public synchronized int m11567jtfZsNJMlC() {
        return this.f11148oBRSAaY * this.f11142EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized void m11568qkFVOXoBRSAaY() {
        if (this.f11145zyhKqkFVOX) {
            m11566puWeUzyhK(0);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public int mo11554oBRSAaY() {
        return this.f11142EcrQTnpuWeUzy;
    }

    public DefaultAllocator(boolean z, int i, int i2) {
        Assertions.m8063zyhKqkFVOX(i > 0);
        Assertions.m8063zyhKqkFVOX(i2 >= 0);
        this.f11145zyhKqkFVOX = z;
        this.f11142EcrQTnpuWeUzy = i;
        this.f11146jtfZsNJMlC = i2;
        this.f11147qkFVOXoBRSAaY = new Allocation[i2 + 100];
        if (i2 <= 0) {
            this.f11144ixm = null;
            return;
        }
        this.f11144ixm = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.f11147qkFVOXoBRSAaY[i3] = new Allocation(this.f11144ixm, i3 * i);
        }
    }
}
