package p618zc;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: zc.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13800b {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f50213a;

    /* JADX INFO: renamed from: b */
    public boolean f50214b = false;

    /* JADX INFO: renamed from: c */
    public int f50215c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C13800b(InterfaceC13799a interfaceC13799a) {
        this.f50213a = (View) interfaceC13799a;
    }

    /* JADX INFO: renamed from: a */
    public final void m52315a() {
        ViewParent parent = this.f50213a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m1823f(this.f50213a);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m52316b() {
        return this.f50215c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m52317c() {
        return this.f50214b;
    }

    /* JADX INFO: renamed from: d */
    public void m52318d(@NonNull Bundle bundle) {
        this.f50214b = bundle.getBoolean("expanded", false);
        this.f50215c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f50214b) {
            m52315a();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public Bundle m52319e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f50214b);
        bundle.putInt("expandedComponentIdHint", this.f50215c);
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public void m52320f(int i10) {
        this.f50215c = i10;
    }
}
