package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class SupportErrorDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public Dialog f25161TnpuWeUzyhK;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public Dialog f25162XoBRSAaYbLdH;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public DialogInterface.OnCancelListener f25163npuWeUzy;

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public static SupportErrorDialogFragment m27880Cixm(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        SupportErrorDialogFragment supportErrorDialogFragment = new SupportErrorDialogFragment();
        Dialog dialog2 = (Dialog) Preconditions.m28489zyhKq(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        supportErrorDialogFragment.f25161TnpuWeUzyhK = dialog2;
        if (onCancelListener != null) {
            supportErrorDialogFragment.f25163npuWeUzy = onCancelListener;
        }
        return supportErrorDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f25163npuWeUzy;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS */
    public void mo6463oBRS(FragmentManager fragmentManager, String str) {
        super.mo6463oBRS(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ */
    public Dialog mo471XoB(Bundle bundle) {
        Dialog dialog = this.f25161TnpuWeUzyhK;
        if (dialog != null) {
            return dialog;
        }
        m6451oBRSAaYb(false);
        if (this.f25162XoBRSAaYbLdH == null) {
            this.f25162XoBRSAaYbLdH = new AlertDialog.Builder((Context) Preconditions.m28484qkFVOXoB(m6518lCixm())).create();
        }
        return this.f25162XoBRSAaYbLdH;
    }
}
