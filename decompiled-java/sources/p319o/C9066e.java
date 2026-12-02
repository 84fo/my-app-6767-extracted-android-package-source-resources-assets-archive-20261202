package p319o;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: o.e */
/* JADX INFO: loaded from: classes.dex */
public class C9066e extends AbstractC9063b implements C0227e.a {

    /* JADX INFO: renamed from: c */
    public Context f34486c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f34487d;

    /* JADX INFO: renamed from: e */
    public AbstractC9063b.a f34488e;

    /* JADX INFO: renamed from: f */
    public WeakReference<View> f34489f;

    /* JADX INFO: renamed from: g */
    public boolean f34490g;

    /* JADX INFO: renamed from: h */
    public boolean f34491h;

    /* JADX INFO: renamed from: i */
    public C0227e f34492i;

    public C9066e(Context context, ActionBarContextView actionBarContextView, AbstractC9063b.a aVar, boolean z10) {
        this.f34486c = context;
        this.f34487d = actionBarContextView;
        this.f34488e = aVar;
        C0227e c0227eM886T = new C0227e(actionBarContextView.getContext()).m886T(1);
        this.f34492i = c0227eM886T;
        c0227eM886T.mo885S(this);
        this.f34491h = z10;
    }

    @Override // androidx.appcompat.view.menu.C0227e.a
    /* JADX INFO: renamed from: a */
    public boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        return this.f34488e.mo28427c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0227e.a
    /* JADX INFO: renamed from: b */
    public void mo924b(@NonNull C0227e c0227e) {
        mo28517k();
        this.f34487d.m982l();
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: c */
    public void mo28511c() {
        if (this.f34490g) {
            return;
        }
        this.f34490g = true;
        this.f34488e.mo28426b(this);
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: d */
    public View mo28512d() {
        WeakReference<View> weakReference = this.f34489f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: e */
    public Menu mo28513e() {
        return this.f34492i;
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: f */
    public MenuInflater mo28514f() {
        return new C9068g(this.f34487d.getContext());
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: g */
    public CharSequence mo28515g() {
        return this.f34487d.getSubtitle();
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: i */
    public CharSequence mo28516i() {
        return this.f34487d.getTitle();
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: k */
    public void mo28517k() {
        this.f34488e.mo28428d(this, this.f34492i);
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: l */
    public boolean mo28518l() {
        return this.f34487d.m980j();
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: m */
    public void mo28519m(View view) {
        this.f34487d.setCustomView(view);
        this.f34489f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: n */
    public void mo28520n(int i10) {
        mo28521o(this.f34486c.getString(i10));
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: o */
    public void mo28521o(CharSequence charSequence) {
        this.f34487d.setSubtitle(charSequence);
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: q */
    public void mo28522q(int i10) {
        mo28523r(this.f34486c.getString(i10));
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: r */
    public void mo28523r(CharSequence charSequence) {
        this.f34487d.setTitle(charSequence);
    }

    @Override // p319o.AbstractC9063b
    /* JADX INFO: renamed from: s */
    public void mo28524s(boolean z10) {
        super.mo28524s(z10);
        this.f34487d.setTitleOptional(z10);
    }
}
