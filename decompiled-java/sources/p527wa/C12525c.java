package p527wa;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p457tb.C11296m;
import p525w8.AbstractC12517h;
import p525w8.C12513d;
import p525w8.InterfaceC12510a;

/* JADX INFO: renamed from: wa.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12525c extends AbstractC12517h {

    /* JADX INFO: renamed from: b */
    public final C12562u0 f45865b;

    public C12525c(Context context) {
        this.f45865b = new C12562u0(context);
    }

    @Override // p525w8.AbstractC12517h
    /* JADX INFO: renamed from: a */
    public final Task<Void> mo48084a(InterfaceC12510a interfaceC12510a) {
        return m48092c(interfaceC12510a);
    }

    /* JADX INFO: renamed from: c */
    public final Task m48092c(InterfaceC12510a interfaceC12510a) {
        C12532f0[] c12532f0Arr = new C12532f0[1];
        if (interfaceC12510a != null) {
            if (!(interfaceC12510a instanceof C12532f0)) {
                return C11296m.m44271e(new C12513d("Custom Action objects are not allowed. Please use the 'Actions' or 'ActionBuilder' class for creating Action objects."));
            }
            c12532f0Arr[0] = (C12532f0) interfaceC12510a;
        }
        return this.f45865b.m31207D(new C12558s0(this, c12532f0Arr));
    }
}
