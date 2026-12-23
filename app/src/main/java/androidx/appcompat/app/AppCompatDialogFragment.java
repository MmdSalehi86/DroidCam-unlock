package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public void mo470TnpuWeUzyh(Dialog dialog, int i) {
        if (!(dialog instanceof AppCompatDialog)) {
            super.mo470TnpuWeUzyh(dialog, i);
            return;
        }
        AppCompatDialog appCompatDialog = (AppCompatDialog) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        appCompatDialog.m469qkFVOXoB(1);
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public Dialog mo471XoB(Bundle bundle) {
        return new AppCompatDialog(m6518lCixm(), m6449YbLdHgwGPDjtfZ());
    }
}
