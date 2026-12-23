package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: loaded from: classes.dex */
class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final FragmentManager f6519hKqkFVOX;

    public FragmentLayoutInflaterFactory(FragmentManager fragmentManager) {
        this.f6519hKqkFVOX = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        final FragmentStateManager fragmentStateManagerM6804hKqkFVOX;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f6519hKqkFVOX);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R.styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !FragmentFactory.m6650EcrQTnpuWeUzy(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM6701EcrQTnpuW = resourceId != -1 ? this.f6519hKqkFVOX.m6701EcrQTnpuW(resourceId) : null;
        if (fragmentM6701EcrQTnpuW == null && string != null) {
            fragmentM6701EcrQTnpuW = this.f6519hKqkFVOX.m6697hKqkFVOXoB(string);
        }
        if (fragmentM6701EcrQTnpuW == null && id != -1) {
            fragmentM6701EcrQTnpuW = this.f6519hKqkFVOX.m6701EcrQTnpuW(id);
        }
        if (fragmentM6701EcrQTnpuW == null) {
            fragmentM6701EcrQTnpuW = this.f6519hKqkFVOX.m6787Cixm().mo6653zyhKqkFVOX(context.getClassLoader(), attributeValue);
            fragmentM6701EcrQTnpuW.f6439YbLdHgw = true;
            fragmentM6701EcrQTnpuW.f6444ixm = resourceId != 0 ? resourceId : id;
            fragmentM6701EcrQTnpuW.f6450Cixm = id;
            fragmentM6701EcrQTnpuW.f6420LdHgwGPDjtfZ = string;
            fragmentM6701EcrQTnpuW.f6415OXoBRS = true;
            FragmentManager fragmentManager = this.f6519hKqkFVOX;
            fragmentM6701EcrQTnpuW.f6417zyhKq = fragmentManager;
            fragmentM6701EcrQTnpuW.f6430YbLdHgwGPDjtfZsN = fragmentManager.m6707LdHgwGPDj();
            fragmentM6701EcrQTnpuW.m6555qkFVOXoBRSAaY(this.f6519hKqkFVOX.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP(), attributeSet, fragmentM6701EcrQTnpuW.f6436EcrQTnpuWeUz);
            fragmentStateManagerM6804hKqkFVOX = this.f6519hKqkFVOX.m6704fZsNJMl(fragmentM6701EcrQTnpuW);
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM6701EcrQTnpuW + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM6701EcrQTnpuW.f6415OXoBRS) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM6701EcrQTnpuW.f6415OXoBRS = true;
            FragmentManager fragmentManager2 = this.f6519hKqkFVOX;
            fragmentM6701EcrQTnpuW.f6417zyhKq = fragmentManager2;
            fragmentM6701EcrQTnpuW.f6430YbLdHgwGPDjtfZsN = fragmentManager2.m6707LdHgwGPDj();
            fragmentM6701EcrQTnpuW.m6555qkFVOXoBRSAaY(this.f6519hKqkFVOX.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP(), attributeSet, fragmentM6701EcrQTnpuW.f6436EcrQTnpuWeUz);
            fragmentStateManagerM6804hKqkFVOX = this.f6519hKqkFVOX.m6804hKqkFVOX(fragmentM6701EcrQTnpuW);
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM6701EcrQTnpuW + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.m7002lCixm(fragmentM6701EcrQTnpuW, viewGroup);
        fragmentM6701EcrQTnpuW.f6440zyhK = viewGroup;
        fragmentStateManagerM6804hKqkFVOX.m6870qkFVOXoB();
        fragmentStateManagerM6804hKqkFVOX.m6863fZsNJMl();
        View view2 = fragmentM6701EcrQTnpuW.f6414Cixm;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM6701EcrQTnpuW.f6414Cixm.getTag() == null) {
            fragmentM6701EcrQTnpuW.f6414Cixm.setTag(string);
        }
        fragmentM6701EcrQTnpuW.f6414Cixm.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentLayoutInflaterFactory.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view3) {
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManagerM6804hKqkFVOX.m6875YbLdHgwGPDjtfZsN();
                fragmentStateManagerM6804hKqkFVOX.m6870qkFVOXoB();
                SpecialEffectsController.m6968zyhKq((ViewGroup) fragmentM6875YbLdHgwGPDjtfZsN.f6414Cixm.getParent(), FragmentLayoutInflaterFactory.this.f6519hKqkFVOX).m6972fZsNJMl();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view3) {
            }
        });
        return fragmentM6701EcrQTnpuW.f6414Cixm;
    }
}
