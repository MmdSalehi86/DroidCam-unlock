package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㘳tⴕâᚘÛᓘf㙆Á㨪à㖫Z㳳èᣚÙᓧs㖥N㸕JᐺÀ㶜ð㒂Mᔢé㱝ú, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2151tfZsNJM implements S1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InterfaceC0213Eh f22749EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC1049p2 f22750ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Enum[] f22751zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㘳tⴕâᚘÛᓘf㙆Á㨪à㖫Z㳳èᣚÙᓧs㖥N㸕JᐺÀ㶜ð㒂Mᔢé㱝ú$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC1004o2 implements gwGPDjtfZ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ String f22752EcrQTnpuWeUz;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(String str) {
            super(0);
            this.f22752EcrQTnpuWeUz = str;
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final InterfaceC0213Eh invoke() {
            InterfaceC0213Eh interfaceC0213Eh = C2151tfZsNJM.this.f22749EcrQTnpuWeUzy;
            return interfaceC0213Eh == null ? C2151tfZsNJM.this.m25075ixm(this.f22752EcrQTnpuWeUz) : interfaceC0213Eh;
        }
    }

    public C2151tfZsNJM(String str, Enum[] enumArr) {
        N.m18278jtfZsNJMlC(str, "serialName");
        N.m18278jtfZsNJMlC(enumArr, "values");
        this.f22751zyhKqkFVOX = enumArr;
        this.f22750ixm = AbstractC1274u2.m21561zyhKqkFVOX(new zyhKqkFVOX(str));
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return (InterfaceC0213Eh) this.f22750ixm.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo17156zyhKqkFVOX() + '>';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Enum deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        int iMo17379hKqkFVOX = puweuzyh.mo17379hKqkFVOX(getDescriptor());
        if (iMo17379hKqkFVOX >= 0) {
            Enum[] enumArr = this.f22751zyhKqkFVOX;
            if (iMo17379hKqkFVOX < enumArr.length) {
                return enumArr[iMo17379hKqkFVOX];
            }
        }
        throw new C0301Ph(iMo17379hKqkFVOX + " is not among valid " + getDescriptor().mo17156zyhKqkFVOX() + " enum values, values size is " + this.f22751zyhKqkFVOX.length);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0213Eh m25075ixm(String str) {
        BRSAaYbLdHgwGPDjt bRSAaYbLdHgwGPDjt = new BRSAaYbLdHgwGPDjt(str, this.f22751zyhKqkFVOX.length);
        for (Enum r0 : this.f22751zyhKqkFVOX) {
            C1337vc.m21647qkFVOXoB(bRSAaYbLdHgwGPDjt, r0.name(), false, 2, null);
        }
        return bRSAaYbLdHgwGPDjt;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Enum r4) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(r4, "value");
        int iM23619eUzyhK = AbstractC1803YbLdHgwGPDjtf.m23619eUzyhK(this.f22751zyhKqkFVOX, r4);
        if (iM23619eUzyhK != -1) {
            interfaceC2499zyhKqkFVOX.mo17506YbLdHgwGPDjtfZsN(getDescriptor(), iM23619eUzyhK);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r4);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().mo17156zyhKqkFVOX());
        sb.append(", must be one of ");
        String string = Arrays.toString(this.f22751zyhKqkFVOX);
        N.m18281oBRSAaY(string, "toString(this)");
        sb.append(string);
        throw new C0301Ph(sb.toString());
    }
}
