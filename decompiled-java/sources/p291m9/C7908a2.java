package p291m9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p121f4.AbstractC4908k0;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;

/* JADX INFO: renamed from: m9.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C7908a2 extends ComponentCallbacksC4919q implements InterfaceC7933j {

    /* JADX INFO: renamed from: g0 */
    public static final WeakHashMap f29888g0 = new WeakHashMap();

    /* JADX INFO: renamed from: f0 */
    public final C7983z1 f29889f0 = new C7983z1();

    /* JADX INFO: renamed from: b2 */
    public static C7908a2 m32423b2(ActivityC4929v activityC4929v) {
        C7908a2 c7908a2;
        AbstractC4908k0 abstractC4908k0M23624l1 = activityC4929v.m23624l1();
        WeakHashMap weakHashMap = f29888g0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activityC4929v);
        if (weakReference != null && (c7908a2 = (C7908a2) weakReference.get()) != null) {
            return c7908a2;
        }
        try {
            C7908a2 c7908a3 = (C7908a2) abstractC4908k0M23624l1.m23340n0("SLifecycleFragmentImpl");
            if (c7908a3 == null || c7908a3.m23533v0()) {
                c7908a3 = new C7908a2();
                abstractC4908k0M23624l1.m23348r().m23601d(c7908a3, "SLifecycleFragmentImpl").mo23080h();
            }
            weakHashMap.put(activityC4929v, new WeakReference(c7908a3));
            return c7908a3;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: A0 */
    public final void mo7007A0(int i10, int i11, Intent intent) {
        super.mo7007A0(i10, i11, intent);
        this.f29889f0.m32621f(i10, i11, intent);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public final void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        this.f29889f0.m32618c(bundle);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: K0 */
    public final void mo7015K0() {
        super.mo7015K0();
        this.f29889f0.m32624i();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public final void mo6969a1() {
        super.mo6969a1();
        this.f29889f0.m32620e();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public final void mo12997b1(Bundle bundle) {
        super.mo12997b1(bundle);
        this.f29889f0.m32622g(bundle);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public final void mo6835c1() {
        super.mo6835c1();
        this.f29889f0.m32619d();
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: d */
    public final <T extends C7930i> T mo32424d(String str, Class<T> cls) {
        return (T) this.f29889f0.m32616a(str, cls);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public final void mo6836d1() {
        super.mo6836d1();
        this.f29889f0.m32623h();
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: f */
    public final void mo32425f(String str, @NonNull C7930i c7930i) {
        this.f29889f0.m32617b(str, c7930i);
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: g */
    public final Activity mo32426g() {
        return m23516p();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: l */
    public final void mo23506l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo23506l(str, fileDescriptor, printWriter, strArr);
        this.f29889f0.m32625j(str, fileDescriptor, printWriter, strArr);
    }
}
