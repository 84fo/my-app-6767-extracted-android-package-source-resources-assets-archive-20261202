package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p151g7.C5718b;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.C5747p0;
import p151g7.C5748q;
import p151g7.C5753s0;
import p151g7.C5757u0;
import p151g7.C5759v0;
import p151g7.C5761w0;
import p151g7.C5765y0;
import p151g7.C5767z0;
import p151g7.EnumC5716a;
import p151g7.EnumC5733i0;
import p151g7.EnumC5763x0;
import p151g7.InterfaceC5720c;
import p151g7.InterfaceC5739l0;
import p151g7.InterfaceC5743n0;
import p151g7.InterfaceC5745o0;
import p232k.C6936a;
import p289m7.C7894e;
import p371q.C10190q;
import p454t7.C11196e;
import p454t7.C11204m;
import p472u7.C11671b;
import p472u7.C11672c;
import p472u7.InterfaceC11674e;

/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends C10190q {

    /* JADX INFO: renamed from: q */
    public static final String f7271q = "LottieAnimationView";

    /* JADX INFO: renamed from: r */
    public static final InterfaceC5739l0<Throwable> f7272r = new InterfaceC5739l0() { // from class: g7.g
        @Override // p151g7.InterfaceC5739l0
        public final void onResult(Object obj) {
            LottieAnimationView.m9134d((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: d */
    public final InterfaceC5739l0<C5732i> f7273d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5739l0<Throwable> f7274e;

    /* JADX INFO: renamed from: f */
    public InterfaceC5739l0<Throwable> f7275f;

    /* JADX INFO: renamed from: g */
    public int f7276g;

    /* JADX INFO: renamed from: h */
    public final C5731h0 f7277h;

    /* JADX INFO: renamed from: i */
    public String f7278i;

    /* JADX INFO: renamed from: j */
    public int f7279j;

    /* JADX INFO: renamed from: k */
    public boolean f7280k;

    /* JADX INFO: renamed from: l */
    public boolean f7281l;

    /* JADX INFO: renamed from: m */
    public boolean f7282m;

    /* JADX INFO: renamed from: n */
    public final Set<EnumC1686c> f7283n;

    /* JADX INFO: renamed from: o */
    public final Set<InterfaceC5743n0> f7284o;

    /* JADX INFO: renamed from: p */
    public C5753s0<C5732i> f7285p;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public class C1684a<T> extends C11672c<T> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11674e f7286d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LottieAnimationView f7287e;

        public C1684a(LottieAnimationView lottieAnimationView, InterfaceC11674e interfaceC11674e) {
            this.f7286d = interfaceC11674e;
            this.f7287e = lottieAnimationView;
        }

        @Override // p472u7.C11672c
        /* JADX INFO: renamed from: a */
        public T mo9159a(C11671b<T> c11671b) {
            return (T) this.f7286d.mo44656a(c11671b);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public static class C1685b extends View.BaseSavedState {
        public static final Parcelable.Creator<C1685b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f7288a;

        /* JADX INFO: renamed from: b */
        public int f7289b;

        /* JADX INFO: renamed from: c */
        public float f7290c;

        /* JADX INFO: renamed from: d */
        public boolean f7291d;

        /* JADX INFO: renamed from: e */
        public String f7292e;

        /* JADX INFO: renamed from: f */
        public int f7293f;

        /* JADX INFO: renamed from: g */
        public int f7294g;

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$b$a */
        public class a implements Parcelable.Creator<C1685b> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C1685b createFromParcel(Parcel parcel) {
                return new C1685b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C1685b[] newArray(int i10) {
                return new C1685b[i10];
            }
        }

        public /* synthetic */ C1685b(Parcel parcel, C1684a c1684a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f7288a);
            parcel.writeFloat(this.f7290c);
            parcel.writeInt(this.f7291d ? 1 : 0);
            parcel.writeString(this.f7292e);
            parcel.writeInt(this.f7293f);
            parcel.writeInt(this.f7294g);
        }

        public C1685b(Parcelable parcelable) {
            super(parcelable);
        }

        public C1685b(Parcel parcel) {
            super(parcel);
            this.f7288a = parcel.readString();
            this.f7290c = parcel.readFloat();
            this.f7291d = parcel.readInt() == 1;
            this.f7292e = parcel.readString();
            this.f7293f = parcel.readInt();
            this.f7294g = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$c */
    public enum EnumC1686c {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$d */
    public static class C1687d implements InterfaceC5739l0<Throwable> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<LottieAnimationView> f7302a;

        public C1687d(LottieAnimationView lottieAnimationView) {
            this.f7302a = new WeakReference<>(lottieAnimationView);
        }

        @Override // p151g7.InterfaceC5739l0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = this.f7302a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f7276g != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f7276g);
            }
            (lottieAnimationView.f7275f == null ? LottieAnimationView.f7272r : lottieAnimationView.f7275f).onResult(th2);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$e */
    public static class C1688e implements InterfaceC5739l0<C5732i> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<LottieAnimationView> f7303a;

        public C1688e(LottieAnimationView lottieAnimationView) {
            this.f7303a = new WeakReference<>(lottieAnimationView);
        }

        @Override // p151g7.InterfaceC5739l0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(C5732i c5732i) {
            LottieAnimationView lottieAnimationView = this.f7303a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(c5732i);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7273d = new C1688e(this);
        this.f7274e = new C1687d(this);
        this.f7276g = 0;
        this.f7277h = new C5731h0();
        this.f7280k = false;
        this.f7281l = false;
        this.f7282m = true;
        this.f7283n = new HashSet();
        this.f7284o = new HashSet();
        m9151s(attributeSet, C5759v0.f22777a);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C5747p0 m9133c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f7282m ? C5748q.m25915l(lottieAnimationView.getContext(), str) : C5748q.m25916m(lottieAnimationView.getContext(), str, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m9134d(Throwable th2) {
        if (!C11204m.m44125k(th2)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        C11196e.m44057d("Unable to load composition.", th2);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C5747p0 m9135e(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.f7282m ? C5748q.m25927x(lottieAnimationView.getContext(), i10) : C5748q.m25928y(lottieAnimationView.getContext(), i10, null);
    }

    private void setCompositionTask(C5753s0<C5732i> c5753s0) {
        C5747p0<C5732i> c5747p0M25934e = c5753s0.m25934e();
        C5731h0 c5731h0 = this.f7277h;
        if (c5747p0M25934e != null && c5731h0 == getDrawable() && c5731h0.m25786J() == c5747p0M25934e.m25893b()) {
            return;
        }
        this.f7283n.add(EnumC1686c.SET_ANIMATION);
        m9147o();
        m9146n();
        this.f7285p = c5753s0.m25933d(this.f7273d).m25932c(this.f7274e);
    }

    /* JADX INFO: renamed from: A */
    public final void m9139A() {
        boolean zM9152t = m9152t();
        setImageDrawable(null);
        setImageDrawable(this.f7277h);
        if (zM9152t) {
            this.f7277h.m25832o0();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m9140B(float f10, boolean z10) {
        if (z10) {
            this.f7283n.add(EnumC1686c.SET_PROGRESS);
        }
        this.f7277h.m25797O0(f10);
    }

    public EnumC5716a getAsyncUpdates() {
        return this.f7277h.m25776E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f7277h.m25778F();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f7277h.m25782H();
    }

    public boolean getClipToCompositionBounds() {
        return this.f7277h.m25784I();
    }

    public C5732i getComposition() {
        Drawable drawable = getDrawable();
        C5731h0 c5731h0 = this.f7277h;
        if (drawable == c5731h0) {
            return c5731h0.m25786J();
        }
        return null;
    }

    public long getDuration() {
        C5732i composition = getComposition();
        if (composition != null) {
            return (long) composition.m25858d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f7277h.m25792M();
    }

    public String getImageAssetsFolder() {
        return this.f7277h.m25796O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f7277h.m25800Q();
    }

    public float getMaxFrame() {
        return this.f7277h.m25804S();
    }

    public float getMinFrame() {
        return this.f7277h.m25806T();
    }

    public C5757u0 getPerformanceTracker() {
        return this.f7277h.m25808U();
    }

    public float getProgress() {
        return this.f7277h.m25810V();
    }

    public EnumC5763x0 getRenderMode() {
        return this.f7277h.m25812W();
    }

    public int getRepeatCount() {
        return this.f7277h.m25814X();
    }

    public int getRepeatMode() {
        return this.f7277h.m25816Y();
    }

    public float getSpeed() {
        return this.f7277h.m25817Z();
    }

    /* JADX INFO: renamed from: i */
    public void m9141i(Animator.AnimatorListener animatorListener) {
        this.f7277h.m25834q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C5731h0) && ((C5731h0) drawable).m25812W() == EnumC5763x0.SOFTWARE) {
            this.f7277h.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C5731h0 c5731h0 = this.f7277h;
        if (drawable2 == c5731h0) {
            super.invalidateDrawable(c5731h0);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m9142j(@NonNull InterfaceC5743n0 interfaceC5743n0) {
        C5732i composition = getComposition();
        if (composition != null) {
            interfaceC5743n0.mo25891a(composition);
        }
        return this.f7284o.add(interfaceC5743n0);
    }

    /* JADX INFO: renamed from: k */
    public <T> void m9143k(C7894e c7894e, T t8, C11672c<T> c11672c) {
        this.f7277h.m25836r(c7894e, t8, c11672c);
    }

    /* JADX INFO: renamed from: l */
    public <T> void m9144l(C7894e c7894e, T t8, InterfaceC11674e<T> interfaceC11674e) {
        this.f7277h.m25836r(c7894e, t8, new C1684a(this, interfaceC11674e));
    }

    /* JADX INFO: renamed from: m */
    public void m9145m() {
        this.f7281l = false;
        this.f7283n.add(EnumC1686c.PLAY_OPTION);
        this.f7277h.m25842u();
    }

    /* JADX INFO: renamed from: n */
    public final void m9146n() {
        C5753s0<C5732i> c5753s0 = this.f7285p;
        if (c5753s0 != null) {
            c5753s0.m25940k(this.f7273d);
            this.f7285p.m25939j(this.f7274e);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9147o() {
        this.f7277h.m25844v();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f7281l) {
            return;
        }
        this.f7277h.m25827j0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof C1685b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1685b c1685b = (C1685b) parcelable;
        super.onRestoreInstanceState(c1685b.getSuperState());
        this.f7278i = c1685b.f7288a;
        Set<EnumC1686c> set = this.f7283n;
        EnumC1686c enumC1686c = EnumC1686c.SET_ANIMATION;
        if (!set.contains(enumC1686c) && !TextUtils.isEmpty(this.f7278i)) {
            setAnimation(this.f7278i);
        }
        this.f7279j = c1685b.f7289b;
        if (!this.f7283n.contains(enumC1686c) && (i10 = this.f7279j) != 0) {
            setAnimation(i10);
        }
        if (!this.f7283n.contains(EnumC1686c.SET_PROGRESS)) {
            m9140B(c1685b.f7290c, false);
        }
        if (!this.f7283n.contains(EnumC1686c.PLAY_OPTION) && c1685b.f7291d) {
            m9154v();
        }
        if (!this.f7283n.contains(EnumC1686c.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(c1685b.f7292e);
        }
        if (!this.f7283n.contains(EnumC1686c.SET_REPEAT_MODE)) {
            setRepeatMode(c1685b.f7293f);
        }
        if (this.f7283n.contains(EnumC1686c.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(c1685b.f7294g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1685b c1685b = new C1685b(super.onSaveInstanceState());
        c1685b.f7288a = this.f7278i;
        c1685b.f7289b = this.f7279j;
        c1685b.f7290c = this.f7277h.m25810V();
        c1685b.f7291d = this.f7277h.m25822e0();
        c1685b.f7292e = this.f7277h.m25796O();
        c1685b.f7293f = this.f7277h.m25816Y();
        c1685b.f7294g = this.f7277h.m25814X();
        return c1685b;
    }

    /* JADX INFO: renamed from: p */
    public void m9148p(boolean z10) {
        this.f7277h.m25768A(EnumC5733i0.MergePathsApi19, z10);
    }

    /* JADX INFO: renamed from: q */
    public final C5753s0<C5732i> m9149q(final String str) {
        if (isInEditMode()) {
            return new C5753s0<>(new Callable() { // from class: g7.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m9133c(this.f22600a, str);
                }
            }, true);
        }
        return this.f7282m ? C5748q.m25913j(getContext(), str) : C5748q.m25914k(getContext(), str, null);
    }

    /* JADX INFO: renamed from: r */
    public final C5753s0<C5732i> m9150r(final int i10) {
        if (isInEditMode()) {
            return new C5753s0<>(new Callable() { // from class: g7.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m9135e(this.f22606a, i10);
                }
            }, true);
        }
        return this.f7282m ? C5748q.m25925v(getContext(), i10) : C5748q.m25926w(getContext(), i10, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m9151s(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5761w0.f22781a, i10, 0);
        this.f7282m = typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22786f, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C5761w0.f22798r);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C5761w0.f22793m);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C5761w0.f22803w);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C5761w0.f22798r, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C5761w0.f22793m);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C5761w0.f22803w)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C5761w0.f22792l, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22785e, false)) {
            this.f7281l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22796p, false)) {
            this.f7277h.m25801Q0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22801u)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C5761w0.f22801u, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22800t)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C5761w0.f22800t, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22802v)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C5761w0.f22802v, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22788h)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22788h, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22787g)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22787g, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22790j)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(C5761w0.f22790j));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C5761w0.f22795o));
        m9140B(typedArrayObtainStyledAttributes.getFloat(C5761w0.f22797q, 0.0f), typedArrayObtainStyledAttributes.hasValue(C5761w0.f22797q));
        m9148p(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22791k, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22782b, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22783c, true));
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22789i)) {
            m9143k(new C7894e("**"), InterfaceC5745o0.f22711K, new C11672c(new C5765y0(C6936a.m29094a(getContext(), typedArrayObtainStyledAttributes.getResourceId(C5761w0.f22789i, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22799s)) {
            int i11 = C5761w0.f22799s;
            EnumC5763x0 enumC5763x0 = EnumC5763x0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, enumC5763x0.ordinal());
            if (iOrdinal >= EnumC5763x0.values().length) {
                iOrdinal = enumC5763x0.ordinal();
            }
            setRenderMode(EnumC5763x0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22784d)) {
            int i12 = C5761w0.f22784d;
            EnumC5716a enumC5716a = EnumC5716a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, enumC5716a.ordinal());
            if (iOrdinal2 >= EnumC5763x0.values().length) {
                iOrdinal2 = enumC5716a.ordinal();
            }
            setAsyncUpdates(EnumC5716a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22794n, false));
        if (typedArrayObtainStyledAttributes.hasValue(C5761w0.f22804x)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(C5761w0.f22804x, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setAnimation(int i10) {
        this.f7279j = i10;
        this.f7278i = null;
        setCompositionTask(m9150r(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m9158z(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f7282m ? C5748q.m25929z(getContext(), str) : C5748q.m25894A(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f7277h.m25835q0(z10);
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f7277h.m25837r0(z10);
    }

    public void setAsyncUpdates(EnumC5716a enumC5716a) {
        this.f7277h.m25839s0(enumC5716a);
    }

    public void setCacheComposition(boolean z10) {
        this.f7282m = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f7277h.m25841t0(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f7277h.m25843u0(z10);
    }

    public void setComposition(@NonNull C5732i c5732i) {
        if (C5724e.f22587a) {
            Log.v(f7271q, "Set Composition \n" + c5732i);
        }
        this.f7277h.setCallback(this);
        this.f7280k = true;
        boolean zM25845v0 = this.f7277h.m25845v0(c5732i);
        if (this.f7281l) {
            this.f7277h.m25827j0();
        }
        this.f7280k = false;
        if (getDrawable() != this.f7277h || zM25845v0) {
            if (!zM25845v0) {
                m9139A();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<InterfaceC5743n0> it = this.f7284o.iterator();
            while (it.hasNext()) {
                it.next().mo25891a(c5732i);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f7277h.m25847w0(str);
    }

    public void setFailureListener(InterfaceC5739l0<Throwable> interfaceC5739l0) {
        this.f7275f = interfaceC5739l0;
    }

    public void setFallbackResource(int i10) {
        this.f7276g = i10;
    }

    public void setFontAssetDelegate(C5718b c5718b) {
        this.f7277h.m25849x0(c5718b);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f7277h.m25851y0(map);
    }

    public void setFrame(int i10) {
        this.f7277h.m25853z0(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f7277h.m25769A0(z10);
    }

    public void setImageAssetDelegate(InterfaceC5720c interfaceC5720c) {
        this.f7277h.m25771B0(interfaceC5720c);
    }

    public void setImageAssetsFolder(String str) {
        this.f7277h.m25773C0(str);
    }

    @Override // p371q.C10190q, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f7279j = 0;
        this.f7278i = null;
        m9146n();
        super.setImageBitmap(bitmap);
    }

    @Override // p371q.C10190q, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f7279j = 0;
        this.f7278i = null;
        m9146n();
        super.setImageDrawable(drawable);
    }

    @Override // p371q.C10190q, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f7279j = 0;
        this.f7278i = null;
        m9146n();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f7277h.m25775D0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f7277h.m25777E0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f7277h.m25781G0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f7277h.m25785I0(str);
    }

    public void setMinFrame(int i10) {
        this.f7277h.m25787J0(i10);
    }

    public void setMinProgress(float f10) {
        this.f7277h.m25791L0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f7277h.m25793M0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f7277h.m25795N0(z10);
    }

    public void setProgress(float f10) {
        m9140B(f10, true);
    }

    public void setRenderMode(EnumC5763x0 enumC5763x0) {
        this.f7277h.m25799P0(enumC5763x0);
    }

    public void setRepeatCount(int i10) {
        this.f7283n.add(EnumC1686c.SET_REPEAT_COUNT);
        this.f7277h.m25801Q0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f7283n.add(EnumC1686c.SET_REPEAT_MODE);
        this.f7277h.m25803R0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f7277h.m25805S0(z10);
    }

    public void setSpeed(float f10) {
        this.f7277h.m25807T0(f10);
    }

    public void setTextDelegate(C5767z0 c5767z0) {
        this.f7277h.m25809U0(c5767z0);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f7277h.m25811V0(z10);
    }

    /* JADX INFO: renamed from: t */
    public boolean m9152t() {
        return this.f7277h.m25821d0();
    }

    /* JADX INFO: renamed from: u */
    public void m9153u() {
        this.f7281l = false;
        this.f7277h.m25826i0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C5731h0 c5731h0;
        if (!this.f7280k && drawable == (c5731h0 = this.f7277h) && c5731h0.m25821d0()) {
            m9153u();
        } else if (!this.f7280k && (drawable instanceof C5731h0)) {
            C5731h0 c5731h1 = (C5731h0) drawable;
            if (c5731h1.m25821d0()) {
                c5731h1.m25826i0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: v */
    public void m9154v() {
        this.f7283n.add(EnumC1686c.PLAY_OPTION);
        this.f7277h.m25827j0();
    }

    /* JADX INFO: renamed from: w */
    public void m9155w() {
        this.f7277h.m25828k0();
    }

    /* JADX INFO: renamed from: x */
    public void m9156x() {
        this.f7277h.m25829l0();
    }

    /* JADX INFO: renamed from: y */
    public void m9157y(InputStream inputStream, String str) {
        setCompositionTask(C5748q.m25918o(inputStream, str));
    }

    /* JADX INFO: renamed from: z */
    public void m9158z(String str, String str2) {
        m9157y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f7277h.m25779F0(str);
    }

    public void setMinFrame(String str) {
        this.f7277h.m25789K0(str);
    }

    public void setAnimation(String str) {
        this.f7278i = str;
        this.f7279j = 0;
        setCompositionTask(m9149q(str));
    }
}
