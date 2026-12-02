package p121f4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import p094e4.C4063c;
import p148g4.C5628c;

/* JADX INFO: renamed from: f4.c0 */
/* JADX INFO: loaded from: classes.dex */
public class LayoutInflaterFactory2C4889c0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC4908k0 f19674a;

    /* JADX INFO: renamed from: f4.c0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4922r0 f19675a;

        public a(C4922r0 c4922r0) {
            this.f19675a = c4922r0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ComponentCallbacksC4919q componentCallbacksC4919qM23560k = this.f19675a.m23560k();
            this.f19675a.m23562m();
            AbstractC4890c1.m23114u((ViewGroup) componentCallbacksC4919qM23560k.f19911K.getParent(), LayoutInflaterFactory2C4889c0.this.f19674a).m23132q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public LayoutInflaterFactory2C4889c0(AbstractC4908k0 abstractC4908k0) {
        this.f19674a = abstractC4908k0;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        C4922r0 c4922r0M23260A;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f19674a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4063c.f17033a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(C4063c.f17034b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4063c.f17035c, -1);
        String string = typedArrayObtainStyledAttributes.getString(C4063c.f17036d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C4937z.m23690b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        ComponentCallbacksC4919q componentCallbacksC4919qM23337m0 = resourceId != -1 ? this.f19674a.m23337m0(resourceId) : null;
        if (componentCallbacksC4919qM23337m0 == null && string != null) {
            componentCallbacksC4919qM23337m0 = this.f19674a.m23340n0(string);
        }
        if (componentCallbacksC4919qM23337m0 == null && id2 != -1) {
            componentCallbacksC4919qM23337m0 = this.f19674a.m23337m0(id2);
        }
        if (componentCallbacksC4919qM23337m0 == null) {
            componentCallbacksC4919qM23337m0 = this.f19674a.m23370y0().mo23376a(context.getClassLoader(), attributeValue);
            componentCallbacksC4919qM23337m0.f19946p = true;
            componentCallbacksC4919qM23337m0.f19956z = resourceId != 0 ? resourceId : id2;
            componentCallbacksC4919qM23337m0.f19901A = id2;
            componentCallbacksC4919qM23337m0.f19902B = string;
            componentCallbacksC4919qM23337m0.f19947q = true;
            AbstractC4908k0 abstractC4908k0 = this.f19674a;
            componentCallbacksC4919qM23337m0.f19952v = abstractC4908k0;
            componentCallbacksC4919qM23337m0.f19953w = abstractC4908k0.m23261A0();
            componentCallbacksC4919qM23337m0.m23469R0(this.f19674a.m23261A0().getContext(), attributeSet, componentCallbacksC4919qM23337m0.f19929b);
            c4922r0M23260A = this.f19674a.m23333l(componentCallbacksC4919qM23337m0);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Fragment " + componentCallbacksC4919qM23337m0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (componentCallbacksC4919qM23337m0.f19947q) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            componentCallbacksC4919qM23337m0.f19947q = true;
            AbstractC4908k0 abstractC4908k1 = this.f19674a;
            componentCallbacksC4919qM23337m0.f19952v = abstractC4908k1;
            componentCallbacksC4919qM23337m0.f19953w = abstractC4908k1.m23261A0();
            componentCallbacksC4919qM23337m0.m23469R0(this.f19674a.m23261A0().getContext(), attributeSet, componentCallbacksC4919qM23337m0.f19929b);
            c4922r0M23260A = this.f19674a.m23260A(componentCallbacksC4919qM23337m0);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + componentCallbacksC4919qM23337m0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C5628c.m25507g(componentCallbacksC4919qM23337m0, viewGroup);
        componentCallbacksC4919qM23337m0.f19910J = viewGroup;
        c4922r0M23260A.m23562m();
        c4922r0M23260A.m23559j();
        View view2 = componentCallbacksC4919qM23337m0.f19911K;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (componentCallbacksC4919qM23337m0.f19911K.getTag() == null) {
            componentCallbacksC4919qM23337m0.f19911K.setTag(string);
        }
        componentCallbacksC4919qM23337m0.f19911K.addOnAttachStateChangeListener(new a(c4922r0M23260A));
        return componentCallbacksC4919qM23337m0.f19911K;
    }
}
