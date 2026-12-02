package md;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.C2730a;
import com.google.android.material.textfield.TextInputLayout;
import p580y2.C13025c;
import p580y2.C13038p;

/* JADX INFO: renamed from: md.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8036r {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f30128a;

    /* JADX INFO: renamed from: b */
    public final C2730a f30129b;

    /* JADX INFO: renamed from: c */
    public final Context f30130c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f30131d;

    public AbstractC8036r(@NonNull C2730a c2730a) {
        this.f30128a = c2730a.f10711a;
        this.f30129b = c2730a;
        this.f30130c = c2730a.getContext();
        this.f30131d = c2730a.m13602r();
    }

    /* JADX INFO: renamed from: a */
    public void mo32663a(Editable editable) {
    }

    /* JADX INFO: renamed from: b */
    public void mo32707b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX INFO: renamed from: c */
    public int mo32664c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int mo32665d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo32666e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo32667f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo32668g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public C13025c.a mo32697h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo32698i(int i10) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo32699j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo32700k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo32701l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo32702m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void mo32669n(EditText editText) {
    }

    /* JADX INFO: renamed from: o */
    public void mo32703o(View view, @NonNull C13038p c13038p) {
    }

    /* JADX INFO: renamed from: p */
    public void mo32704p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: q */
    public void mo32670q(boolean z10) {
    }

    /* JADX INFO: renamed from: r */
    public final void m32708r() {
        this.f30129b.m13559L(false);
    }

    /* JADX INFO: renamed from: s */
    public void mo32671s() {
    }

    /* JADX INFO: renamed from: t */
    public boolean mo32705t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public void mo32672u() {
    }
}
