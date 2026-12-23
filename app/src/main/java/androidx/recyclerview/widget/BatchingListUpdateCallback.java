package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ListUpdateCallback f13896hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f13894EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f13892VOXoBRSAa = -1;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f13893RSAaY = -1;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Object f13895LdHgwGPDjtfZsNJM = null;

    public BatchingListUpdateCallback(ListUpdateCallback listUpdateCallback) {
        this.f13896hKqkFVOX = listUpdateCallback;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13747EcrQTnpuWeUzy(int i, int i2) {
        int i3;
        if (this.f13894EcrQTnpuWeUz == 1 && i >= (i3 = this.f13892VOXoBRSAa)) {
            int i4 = this.f13893RSAaY;
            if (i <= i3 + i4) {
                this.f13893RSAaY = i4 + i2;
                this.f13892VOXoBRSAa = Math.min(i, i3);
                return;
            }
        }
        m13786oBRSAaY();
        this.f13892VOXoBRSAa = i;
        this.f13893RSAaY = i2;
        this.f13894EcrQTnpuWeUz = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13748RSAaYb(int i, int i2, Object obj) {
        int i3;
        if (this.f13894EcrQTnpuWeUz == 3) {
            int i4 = this.f13892VOXoBRSAa;
            int i5 = this.f13893RSAaY;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f13895LdHgwGPDjtfZsNJM == obj) {
                this.f13892VOXoBRSAa = Math.min(i, i4);
                this.f13893RSAaY = Math.max(i5 + i4, i3) - this.f13892VOXoBRSAa;
                return;
            }
        }
        m13786oBRSAaY();
        this.f13892VOXoBRSAa = i;
        this.f13893RSAaY = i2;
        this.f13895LdHgwGPDjtfZsNJM = obj;
        this.f13894EcrQTnpuWeUz = 3;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13749ixm(int i, int i2) {
        int i3;
        if (this.f13894EcrQTnpuWeUz == 2 && (i3 = this.f13892VOXoBRSAa) >= i && i3 <= i + i2) {
            this.f13893RSAaY += i2;
            this.f13892VOXoBRSAa = i;
        } else {
            m13786oBRSAaY();
            this.f13892VOXoBRSAa = i;
            this.f13893RSAaY = i2;
            this.f13894EcrQTnpuWeUz = 2;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13750zyhKqkFVOX(int i, int i2) {
        m13786oBRSAaY();
        this.f13896hKqkFVOX.mo13750zyhKqkFVOX(i, i2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m13786oBRSAaY() {
        int i = this.f13894EcrQTnpuWeUz;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.f13896hKqkFVOX.mo13747EcrQTnpuWeUzy(this.f13892VOXoBRSAa, this.f13893RSAaY);
        } else if (i == 2) {
            this.f13896hKqkFVOX.mo13749ixm(this.f13892VOXoBRSAa, this.f13893RSAaY);
        } else if (i == 3) {
            this.f13896hKqkFVOX.mo13748RSAaYb(this.f13892VOXoBRSAa, this.f13893RSAaY, this.f13895LdHgwGPDjtfZsNJM);
        }
        this.f13895LdHgwGPDjtfZsNJM = null;
        this.f13894EcrQTnpuWeUz = 0;
    }
}
