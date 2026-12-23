package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends Fragment implements LifecycleFragment {

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public static final WeakHashMap f25594HgwGPDjtfZsNJMl = new WeakHashMap();

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final zzc f25595LdHgwGPDj = new zzc();

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public static zzd m28331oBRSAaYbL(FragmentActivity fragmentActivity) {
        zzd zzdVar;
        FragmentManager fragmentManagerM6619YbLdHgwGPDjtfZsN = fragmentActivity.m6619YbLdHgwGPDjtfZsN();
        WeakHashMap weakHashMap = f25594HgwGPDjtfZsNJMl;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (zzdVar = (zzd) weakReference.get()) != null) {
            return zzdVar;
        }
        try {
            zzd zzdVar2 = (zzd) fragmentManagerM6619YbLdHgwGPDjtfZsN.m6697hKqkFVOXoB("SLifecycleFragmentImpl");
            if (zzdVar2 == null || zzdVar2.m6486x30d4d93a()) {
                zzdVar2 = new zzd();
                fragmentManagerM6619YbLdHgwGPDjtfZsN.m6706EcrQTnpuWeU().m6925oBRSAaY(zzdVar2, "SLifecycleFragmentImpl").mo6399lCixm();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(zzdVar2));
            return zzdVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final void mo6447GPDjtfZsNJMl() {
        super.mo6447GPDjtfZsNJMl();
        this.f25595LdHgwGPDj.m28325puWeUzyhK();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28063EcrQTnpuWeUzy(String str, LifecycleCallback lifecycleCallback) {
        this.f25595LdHgwGPDj.m28319EcrQTnpuWeUzy(str, lifecycleCallback);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public final void mo6448yhKqkFVOX(Bundle bundle) {
        super.mo6448yhKqkFVOX(bundle);
        this.f25595LdHgwGPDj.m28324ixm(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final LifecycleCallback mo28064RSAaYb(String str, Class cls) {
        return this.f25595LdHgwGPDj.m28326zyhKqkFVOX(str, cls);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public final void mo6508puWeUzyh() {
        super.mo6508puWeUzyh();
        this.f25595LdHgwGPDj.m28323lCixm();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
        super.mo6459RSAaYbLdHgwGPDjt(bundle);
        this.f25595LdHgwGPDj.m28329qkFVOXoBRSAaY(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ */
    public final void mo6545qkFVOXoBRSAaY() {
        super.mo6545qkFVOXoBRSAaY();
        this.f25595LdHgwGPDj.m28330oBRSAaY();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo6552puWeUzyhK(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo6552puWeUzyhK(str, fileDescriptor, printWriter, strArr);
        this.f25595LdHgwGPDj.m28322fZsNJMl(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public final void mo6556sNJMlC(int i, int i2, Intent intent) {
        super.mo6556sNJMlC(i, i2, intent);
        this.f25595LdHgwGPDj.m28328jtfZsNJMlC(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public final void mo6464() {
        super.mo6464();
        this.f25595LdHgwGPDj.m28321RSAaYb();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final Activity mo28065oBRSAaY() {
        return m6538qkFVOXoB();
    }
}
