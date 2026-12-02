package p012ab;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p029b9.AbstractC1143b;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;

/* JADX INFO: renamed from: ab.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0149b extends AbstractC1143b {
    public C0149b(Context context) {
        super(context);
    }

    @Override // p029b9.AbstractC1143b
    /* JADX INFO: renamed from: P */
    public final Task<Void> mo443P() {
        return m31207D(AbstractC7966u.m32592c().m32598b(new InterfaceC7954q() { // from class: ab.j
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C0153f) ((C0156i) obj).getService()).m448t2(new BinderC0158k(this.f483a, (C11292k) obj2));
            }
        }).m32600d(C0150c.f479c).m32601e(1567).m32597a());
    }
}
