package com.google.android.material.slider;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e;
import com.dev47apps.obsdroidcam.InterfaceC0959n2;
import com.dev47apps.obsdroidcam.InterfaceC2061NJMlC;

/* JADX INFO: loaded from: classes2.dex */
public class Slider extends AbstractC2136xf6a01a9e {
    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.sliderStyle);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ CharSequence getAccessibilityClassName() {
        return super.getAccessibilityClassName();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getActiveThumbIndex() {
        return super.getActiveThumbIndex();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getFocusedThumbIndex() {
        return super.getFocusedThumbIndex();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getHaloRadius() {
        return super.getHaloRadius();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getHaloTintList() {
        return super.getHaloTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getLabelBehavior() {
        return super.getLabelBehavior();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ float getStepSize() {
        return super.getStepSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ float getThumbElevation() {
        return super.getThumbElevation();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getThumbHeight() {
        return super.getThumbHeight();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getThumbRadius() {
        return super.getThumbRadius();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getThumbStrokeColor() {
        return super.getThumbStrokeColor();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ float getThumbStrokeWidth() {
        return super.getThumbStrokeWidth();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getThumbTintList() {
        return super.getThumbTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getThumbTrackGapSize() {
        return super.getThumbTrackGapSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getThumbWidth() {
        return super.getThumbWidth();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTickActiveRadius() {
        return super.getTickActiveRadius();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTickActiveTintList() {
        return super.getTickActiveTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTickInactiveRadius() {
        return super.getTickInactiveRadius();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTickInactiveTintList() {
        return super.getTickInactiveTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTickTintList() {
        return super.getTickTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTickVisibilityMode() {
        return super.getTickVisibilityMode();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTrackActiveTintList() {
        return super.getTrackActiveTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackCornerSize() {
        return super.getTrackCornerSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackHeight() {
        return super.getTrackHeight();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTrackIconActiveColor() {
        return super.getTrackIconActiveColor();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ Drawable getTrackIconActiveEnd() {
        return super.getTrackIconActiveEnd();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ Drawable getTrackIconActiveStart() {
        return super.getTrackIconActiveStart();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTrackIconInactiveColor() {
        return super.getTrackIconInactiveColor();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ Drawable getTrackIconInactiveEnd() {
        return super.getTrackIconInactiveEnd();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ Drawable getTrackIconInactiveStart() {
        return super.getTrackIconInactiveStart();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackIconSize() {
        return super.getTrackIconSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTrackInactiveTintList() {
        return super.getTrackInactiveTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackInsideCornerSize() {
        return super.getTrackInsideCornerSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackSidePadding() {
        return super.getTrackSidePadding();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackStopIndicatorSize() {
        return super.getTrackStopIndicatorSize();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ ColorStateList getTrackTintList() {
        return super.getTrackTintList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ int getTrackWidth() {
        return super.getTrackWidth();
    }

    public float getValue() {
        return getValues().get(0).floatValue();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ float getValueFrom() {
        return super.getValueFrom();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ float getValueTo() {
        return super.getValueTo();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setCentered(boolean z) {
        super.setCentered(z);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public void setCustomThumbDrawable(int i) {
        super.setCustomThumbDrawable(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setFocusedThumbIndex(int i) {
        super.setFocusedThumbIndex(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setHaloRadius(int i) {
        super.setHaloRadius(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setHaloRadiusResource(int i) {
        super.setHaloRadiusResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setHaloTintList(ColorStateList colorStateList) {
        super.setHaloTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setLabelBehavior(int i) {
        super.setLabelBehavior(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setLabelFormatter(InterfaceC0959n2 interfaceC0959n2) {
        super.setLabelFormatter(interfaceC0959n2);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setOrientation(int i) {
        super.setOrientation(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setStepSize(float f) {
        super.setStepSize(f);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbElevation(float f) {
        super.setThumbElevation(f);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbElevationResource(int i) {
        super.setThumbElevationResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbHeight(int i) {
        super.setThumbHeight(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbHeightResource(int i) {
        super.setThumbHeightResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbRadius(int i) {
        super.setThumbRadius(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbRadiusResource(int i) {
        super.setThumbRadiusResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbStrokeColor(ColorStateList colorStateList) {
        super.setThumbStrokeColor(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbStrokeColorResource(int i) {
        super.setThumbStrokeColorResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbStrokeWidth(float f) {
        super.setThumbStrokeWidth(f);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbStrokeWidthResource(int i) {
        super.setThumbStrokeWidthResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbTintList(ColorStateList colorStateList) {
        super.setThumbTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbTrackGapSize(int i) {
        super.setThumbTrackGapSize(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbWidth(int i) {
        super.setThumbWidth(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setThumbWidthResource(int i) {
        super.setThumbWidthResource(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickActiveRadius(int i) {
        super.setTickActiveRadius(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickActiveTintList(ColorStateList colorStateList) {
        super.setTickActiveTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickInactiveRadius(int i) {
        super.setTickInactiveRadius(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickInactiveTintList(ColorStateList colorStateList) {
        super.setTickInactiveTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickTintList(ColorStateList colorStateList) {
        super.setTickTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTickVisibilityMode(int i) {
        super.setTickVisibilityMode(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    @Deprecated
    public /* bridge */ /* synthetic */ void setTickVisible(boolean z) {
        super.setTickVisible(z);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackActiveTintList(ColorStateList colorStateList) {
        super.setTrackActiveTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackCornerSize(int i) {
        super.setTrackCornerSize(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackHeight(int i) {
        super.setTrackHeight(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconActiveColor(ColorStateList colorStateList) {
        super.setTrackIconActiveColor(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconActiveEnd(int i) {
        super.setTrackIconActiveEnd(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconActiveStart(int i) {
        super.setTrackIconActiveStart(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconInactiveColor(ColorStateList colorStateList) {
        super.setTrackIconInactiveColor(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconInactiveEnd(int i) {
        super.setTrackIconInactiveEnd(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconInactiveStart(int i) {
        super.setTrackIconInactiveStart(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconSize(int i) {
        super.setTrackIconSize(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackInactiveTintList(ColorStateList colorStateList) {
        super.setTrackInactiveTintList(colorStateList);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackInsideCornerSize(int i) {
        super.setTrackInsideCornerSize(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackStopIndicatorSize(int i) {
        super.setTrackStopIndicatorSize(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackTintList(ColorStateList colorStateList) {
        super.setTrackTintList(colorStateList);
    }

    public void setValue(float f) {
        setValues(Float.valueOf(f));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setValueFrom(float f) {
        super.setValueFrom(f);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setValueTo(float f) {
        super.setValueTo(f);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public /* bridge */ /* synthetic */ boolean mo24926fZsNJMlCixm() {
        return super.mo24926fZsNJMlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public /* bridge */ /* synthetic */ boolean mo24935Cixm() {
        return super.mo24935Cixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public /* bridge */ /* synthetic */ void mo24944JMlC() {
        super.mo24944JMlC();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public boolean mo24960hKqkFVO() {
        if (getActiveThumbIndex() != -1) {
            return true;
        }
        setActiveThumbIndex(0);
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public /* bridge */ /* synthetic */ boolean mo24972Cixm() {
        return super.mo24972Cixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public /* bridge */ /* synthetic */ void mo24973qkFVOXoB(InterfaceC2061NJMlC interfaceC2061NJMlC) {
        super.mo24973qkFVOXoB(interfaceC2061NJMlC);
    }

    public Slider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.value});
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setValue(typedArrayObtainStyledAttributes.getFloat(0, 0.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public void setCustomThumbDrawable(Drawable drawable) {
        super.setCustomThumbDrawable(drawable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconActiveEnd(Drawable drawable) {
        super.setTrackIconActiveEnd(drawable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconActiveStart(Drawable drawable) {
        super.setTrackIconActiveStart(drawable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconInactiveEnd(Drawable drawable) {
        super.setTrackIconInactiveEnd(drawable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2136xf6a01a9e
    public /* bridge */ /* synthetic */ void setTrackIconInactiveStart(Drawable drawable) {
        super.setTrackIconInactiveStart(drawable);
    }
}
