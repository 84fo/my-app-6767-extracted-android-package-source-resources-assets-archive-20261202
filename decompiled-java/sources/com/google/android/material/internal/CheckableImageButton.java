package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import com.google.mlkit.vision.barcode.common.Barcode;
import p183i.C6366a;
import p407r3.AbstractC10584a;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* JADX INFO: renamed from: g */
    public static final int[] f10383g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d */
    public boolean f10384d;

    /* JADX INFO: renamed from: e */
    public boolean f10385e;

    /* JADX INFO: renamed from: f */
    public boolean f10386f;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a */
    public class C2686a extends C0359a {
        public C2686a() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: f */
        public void mo2040f(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.mo2040f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49770j0(CheckableImageButton.this.m13212a());
            c13038p.m49772k0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b */
    public static class C2687b extends AbstractC10584a {
        public static final Parcelable.Creator<C2687b> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f10388c;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        public class a implements Parcelable.ClassLoaderCreator<C2687b> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2687b createFromParcel(@NonNull Parcel parcel) {
                return new C2687b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2687b createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2687b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2687b[] newArray(int i10) {
                return new C2687b[i10];
            }
        }

        public C2687b(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: f */
        private void m13213f(@NonNull Parcel parcel) {
            this.f10388c = parcel.readInt() == 1;
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10388c ? 1 : 0);
        }

        public C2687b(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m13213f(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24248E);
    }

    /* JADX INFO: renamed from: a */
    public boolean m13212a() {
        return this.f10385e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f10384d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f10384d) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f10383g;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2687b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2687b c2687b = (C2687b) parcelable;
        super.onRestoreInstanceState(c2687b.m41866a());
        setChecked(c2687b.f10388c);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        C2687b c2687b = new C2687b(super.onSaveInstanceState());
        c2687b.f10388c = this.f10384d;
        return c2687b;
    }

    public void setCheckable(boolean z10) {
        if (this.f10385e != z10) {
            this.f10385e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f10385e || this.f10384d == z10) {
            return;
        }
        this.f10384d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(Barcode.FORMAT_PDF417);
    }

    public void setPressable(boolean z10) {
        this.f10386f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f10386f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f10384d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10385e = true;
        this.f10386f = true;
        C0400o0.m2283m0(this, new C2686a());
    }
}
