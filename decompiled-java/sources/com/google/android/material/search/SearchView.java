package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import bd.C1187b;
import bd.C1190e;
import bd.C1201p;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import id.C6503h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p074dd.C3702c;
import p074dd.C3705f;
import p074dd.InterfaceC3701b;
import p089e.BackEventCompat;
import p217jc.C6835d;
import p217jc.C6836e;
import p217jc.C6841j;
import p258l.C7397b;
import p374q2.C10220a;
import p407r3.AbstractC10584a;
import p589yc.C13184a;

/* JADX INFO: loaded from: classes2.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC0324b, InterfaceC3701b {

    /* JADX INFO: renamed from: x */
    public static final int f10459x = C6841j.f26537m;

    /* JADX INFO: renamed from: a */
    public final ClippableRoundedCornerLayout f10460a;

    /* JADX INFO: renamed from: b */
    public final View f10461b;

    /* JADX INFO: renamed from: c */
    public final View f10462c;

    /* JADX INFO: renamed from: d */
    public final FrameLayout f10463d;

    /* JADX INFO: renamed from: e */
    public final MaterialToolbar f10464e;

    /* JADX INFO: renamed from: f */
    public final TextView f10465f;

    /* JADX INFO: renamed from: g */
    public final EditText f10466g;

    /* JADX INFO: renamed from: h */
    public final TouchObserverFrameLayout f10467h;

    /* JADX INFO: renamed from: i */
    public final boolean f10468i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final C3702c f10469j;

    /* JADX INFO: renamed from: k */
    public final boolean f10470k;

    /* JADX INFO: renamed from: l */
    public final C13184a f10471l;

    /* JADX INFO: renamed from: m */
    public final Set<InterfaceC2692b> f10472m;

    /* JADX INFO: renamed from: n */
    public SearchBar f10473n;

    /* JADX INFO: renamed from: o */
    public int f10474o;

    /* JADX INFO: renamed from: p */
    public boolean f10475p;

    /* JADX INFO: renamed from: q */
    public boolean f10476q;

    /* JADX INFO: renamed from: r */
    public boolean f10477r;

    /* JADX INFO: renamed from: s */
    public final int f10478s;

    /* JADX INFO: renamed from: t */
    public boolean f10479t;

    /* JADX INFO: renamed from: u */
    public boolean f10480u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public EnumC2693c f10481v;

    /* JADX INFO: renamed from: w */
    public Map<View, Integer> f10482w;

    public static class Behavior extends CoordinatorLayout.AbstractC0325c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo1854l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull SearchView searchView, @NonNull View view) {
            if (searchView.m13258g() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a */
    public static class C2691a extends AbstractC10584a {
        public static final Parcelable.Creator<C2691a> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public String f10483c;

        /* JADX INFO: renamed from: d */
        public int f10484d;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a */
        public class a implements Parcelable.ClassLoaderCreator<C2691a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2691a createFromParcel(Parcel parcel) {
                return new C2691a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2691a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C2691a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2691a[] newArray(int i10) {
                return new C2691a[i10];
            }
        }

        public C2691a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f10483c);
            parcel.writeInt(this.f10484d);
        }

        public C2691a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10483c = parcel.readString();
            this.f10484d = parcel.readInt();
        }

        public C2691a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$b */
    public interface InterfaceC2692b {
        /* JADX INFO: renamed from: a */
        void m13268a(@NonNull SearchView searchView, @NonNull EnumC2693c enumC2693c, @NonNull EnumC2693c enumC2693c2);
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$c */
    public enum EnumC2693c {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    private Window getActivityWindow() {
        Activity activityM6534a = C1187b.m6534a(getContext());
        if (activityM6534a == null) {
            return null;
        }
        return activityM6534a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f10473n;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(C6835d.f26404u);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f10462c.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        C13184a c13184a = this.f10471l;
        if (c13184a == null || this.f10461b == null) {
            return;
        }
        this.f10461b.setBackgroundColor(c13184a.m50383c(this.f10478s, f10));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            m13256e(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f10463d, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.f10462c.getLayoutParams().height != i10) {
            this.f10462c.getLayoutParams().height = i10;
            this.f10462c.requestLayout();
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: a */
    public void mo12498a(@NonNull BackEventCompat backEventCompat) {
        if (!m13257f() && this.f10473n != null && Build.VERSION.SDK_INT >= 34) {
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f10468i) {
            this.f10467h.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: b */
    public void mo12500b() {
        if (!m13257f() && this.f10473n != null && Build.VERSION.SDK_INT >= 34) {
            throw null;
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: c */
    public void mo12503c(@NonNull BackEventCompat backEventCompat) {
        if (!m13257f() && this.f10473n != null) {
            throw null;
        }
    }

    @Override // p074dd.InterfaceC3701b
    /* JADX INFO: renamed from: d */
    public void mo12506d() {
        if (!m13257f()) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m13256e(@NonNull View view) {
        this.f10463d.addView(view);
        this.f10463d.setVisibility(0);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13257f() {
        return this.f10481v.equals(EnumC2693c.HIDDEN) || this.f10481v.equals(EnumC2693c.HIDING);
    }

    /* JADX INFO: renamed from: g */
    public boolean m13258g() {
        return this.f10473n != null;
    }

    public C3705f getBackHelper() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0324b
    @NonNull
    public CoordinatorLayout.AbstractC0325c<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public EnumC2693c getCurrentTransitionState() {
        return this.f10481v;
    }

    public int getDefaultNavigationIconResource() {
        return C6836e.f26411b;
    }

    @NonNull
    public EditText getEditText() {
        return this.f10466g;
    }

    public CharSequence getHint() {
        return this.f10466g.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f10465f;
    }

    public CharSequence getSearchPrefixText() {
        return this.f10465f.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f10474o;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f10466g.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f10464e;
    }

    /* JADX INFO: renamed from: h */
    public final void m13259h(@NonNull EnumC2693c enumC2693c, boolean z10) {
        if (this.f10481v.equals(enumC2693c)) {
            return;
        }
        if (z10) {
            if (enumC2693c == EnumC2693c.SHOWN) {
                setModalForAccessibility(true);
            } else if (enumC2693c == EnumC2693c.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        EnumC2693c enumC2693c2 = this.f10481v;
        this.f10481v = enumC2693c;
        Iterator it = new LinkedHashSet(this.f10472m).iterator();
        while (it.hasNext()) {
            ((InterfaceC2692b) it.next()).m13268a(this, enumC2693c2, enumC2693c);
        }
        m13261j(enumC2693c);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: i */
    public final void m13260i(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f10460a.getId()) != null) {
                    m13260i((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.f10482w.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    C0400o0.m2303w0(childAt, 4);
                } else {
                    Map<View, Integer> map = this.f10482w;
                    if (map != null && map.containsKey(childAt)) {
                        C0400o0.m2303w0(childAt, this.f10482w.get(childAt).intValue());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13261j(@NonNull EnumC2693c enumC2693c) {
        if (this.f10473n == null || !this.f10470k) {
            return;
        }
        if (enumC2693c.equals(EnumC2693c.SHOWN)) {
            this.f10469j.m19231b();
        } else if (enumC2693c.equals(EnumC2693c.HIDDEN)) {
            this.f10469j.m19233d();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m13262k() {
        ImageButton imageButtonM6589d = C1201p.m6589d(this.f10464e);
        if (imageButtonM6589d == null) {
            return;
        }
        int i10 = this.f10460a.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM40954q = C10220a.m40954q(imageButtonM6589d.getDrawable());
        if (drawableM40954q instanceof C7397b) {
            ((C7397b) drawableM40954q).m30929a(i10);
        }
        if (drawableM40954q instanceof C1190e) {
            ((C1190e) drawableM40954q).m6544a(i10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m13263l() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f10474o = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6503h.m27734e(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m13263l();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2691a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2691a c2691a = (C2691a) parcelable;
        super.onRestoreInstanceState(c2691a.m41866a());
        setText(c2691a.f10483c);
        setVisible(c2691a.f10484d == 0);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        C2691a c2691a = new C2691a(super.onSaveInstanceState());
        Editable text = getText();
        c2691a.f10483c = text == null ? null : text.toString();
        c2691a.f10484d = this.f10460a.getVisibility();
        return c2691a;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f10475p = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f10477r = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f10466g.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f10476q = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f10482w = new HashMap(viewGroup.getChildCount());
        }
        m13260i(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f10482w = null;
    }

    public void setOnMenuItemClickListener(Toolbar.InterfaceC0284h interfaceC0284h) {
        this.f10464e.setOnMenuItemClickListener(interfaceC0284h);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f10465f.setText(charSequence);
        this.f10465f.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f10480u = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f10466g.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f10464e.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(@NonNull EnumC2693c enumC2693c) {
        m13259h(enumC2693c, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f10479t = z10;
    }

    public void setVisible(boolean z10) {
        boolean z11 = this.f10460a.getVisibility() == 0;
        this.f10460a.setVisibility(z10 ? 0 : 8);
        m13262k();
        m13259h(z10 ? EnumC2693c.SHOWN : EnumC2693c.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f10473n = searchBar;
        throw null;
    }

    public void setHint(int i10) {
        this.f10466g.setHint(i10);
    }

    public void setText(int i10) {
        this.f10466g.setText(i10);
    }
}
