package p204j;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.C0392l;
import p089e.DialogC3998w;
import p183i.C6366a;
import p319o.AbstractC9063b;

/* JADX INFO: renamed from: j.l */
/* JADX INFO: loaded from: classes.dex */
public class DialogC6700l extends DialogC3998w implements InterfaceC6691c {

    /* JADX INFO: renamed from: e */
    public AbstractC6693e f25807e;

    /* JADX INFO: renamed from: f */
    public final C0392l.a f25808f;

    public DialogC6700l(@NonNull Context context, int i10) {
        super(context, m28455m(context, i10));
        this.f25808f = new C0392l.a() { // from class: j.k
            @Override // androidx.core.view.C0392l.a
            /* JADX INFO: renamed from: D */
            public final boolean mo2182D(KeyEvent keyEvent) {
                return this.f25806a.m28457n(keyEvent);
            }
        };
        AbstractC6693e abstractC6693eM28456l = m28456l();
        abstractC6693eM28456l.mo28335K(m28455m(context, i10));
        abstractC6693eM28456l.mo28348w(null);
    }

    /* JADX INFO: renamed from: m */
    private static int m28455m(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C6366a.f24245B, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: L */
    public void mo28302L(AbstractC9063b abstractC9063b) {
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        m20246h();
        m28456l().mo28337e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m28456l().mo28349x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0392l.m2180e(this.f25808f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        return (T) m28456l().mo28340j(i10);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m28456l().mo28346t();
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public AbstractC6693e m28456l() {
        if (this.f25807e == null) {
            this.f25807e = AbstractC6693e.m28321i(this, this);
        }
        return this.f25807e;
    }

    /* JADX INFO: renamed from: n */
    public boolean m28457n(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: o */
    public boolean m28458o(int i10) {
        return m28456l().mo28330F(i10);
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m28456l().mo28345s();
        super.onCreate(bundle);
        m28456l().mo28348w(bundle);
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void onStop() {
        super.onStop();
        m28456l().mo28329C();
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: s */
    public AbstractC9063b mo28303s(AbstractC9063b.a aVar) {
        return null;
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void setContentView(int i10) {
        m20246h();
        m28456l().mo28331G(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m28456l().mo28336L(charSequence);
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: x */
    public void mo28310x(AbstractC9063b abstractC9063b) {
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void setContentView(@NonNull View view) {
        m20246h();
        m28456l().mo28332H(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        m28456l().mo28336L(getContext().getString(i10));
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        m20246h();
        m28456l().mo28333I(view, layoutParams);
    }
}
