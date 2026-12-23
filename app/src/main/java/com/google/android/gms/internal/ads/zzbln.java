package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbln extends RelativeLayout {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final float[] f30656EcrQTnpuWeUz = {5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public AnimationDrawable f30657hKqkFVOX;

    public zzbln(Context context, zzblm zzblmVar, RelativeLayout.LayoutParams layoutParams) {
        super(context);
        Preconditions.m28484qkFVOXoB(zzblmVar);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(f30656EcrQTnpuWeUz, null, null));
        shapeDrawable.getPaint().setColor(zzblmVar.m31493ixm());
        setLayoutParams(layoutParams);
        setBackground(shapeDrawable);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (!TextUtils.isEmpty(zzblmVar.mo31490EcrQTnpuWeUzy())) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            TextView textView = new TextView(context);
            textView.setLayoutParams(layoutParams3);
            textView.setId(1195835393);
            textView.setTypeface(Typeface.DEFAULT);
            textView.setText(zzblmVar.mo31490EcrQTnpuWeUzy());
            textView.setTextColor(zzblmVar.m31491RSAaYb());
            textView.setTextSize(zzblmVar.m31496gwGPDjtfZsNJMl());
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            int iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, 4);
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            textView.setPadding(iM27012oBRSAaY, 0, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, 4), 0);
            addView(textView);
            layoutParams2.addRule(1, textView.getId());
        }
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(layoutParams2);
        imageView.setId(1195835394);
        List listM31495qkFVOXoBRSAaY = zzblmVar.m31495qkFVOXoBRSAaY();
        if (listM31495qkFVOXoBRSAaY != null && listM31495qkFVOXoBRSAaY.size() > 1) {
            this.f30657hKqkFVOX = new AnimationDrawable();
            Iterator it = listM31495qkFVOXoBRSAaY.iterator();
            while (it.hasNext()) {
                try {
                    this.f30657hKqkFVOX.addFrame((Drawable) ObjectWrapper.m28859DjtfZsNJ(((zzblp) it.next()).mo31498EcrQTnpuWeUzy()), zzblmVar.m31492RSAaY());
                } catch (Exception e) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while getting drawable.", e);
                }
            }
            imageView.setBackground(this.f30657hKqkFVOX);
        } else if (listM31495qkFVOXoBRSAaY.size() == 1) {
            try {
                imageView.setImageDrawable((Drawable) ObjectWrapper.m28859DjtfZsNJ(((zzblp) listM31495qkFVOXoBRSAaY.get(0)).mo31498EcrQTnpuWeUzy()));
            } catch (Exception e2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while getting drawable.", e2);
            }
        }
        addView(imageView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnimationDrawable animationDrawable = this.f30657hKqkFVOX;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        super.onAttachedToWindow();
    }
}
