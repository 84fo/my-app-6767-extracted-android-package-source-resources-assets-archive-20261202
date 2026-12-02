package p455t9;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicReference;
import p291m9.C7939l;
import p291m9.C7969v;
import p441s9.C10899g;
import p441s9.InterfaceC10893a;
import p457tb.C11292k;

/* JADX INFO: renamed from: t9.t */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC11224t extends BinderC11206b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f41569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f41570b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC10893a f41571c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11226v f41572d;

    public BinderC11224t(C11226v c11226v, AtomicReference atomicReference, C11292k c11292k, InterfaceC10893a interfaceC10893a) {
        this.f41572d = c11226v;
        this.f41569a = atomicReference;
        this.f41570b = c11292k;
        this.f41571c = interfaceC10893a;
    }

    @Override // p455t9.BinderC11206b, p455t9.InterfaceC11212h
    /* JADX INFO: renamed from: O0 */
    public final void mo44138O0(Status status, C10899g c10899g) {
        if (c10899g != null) {
            this.f41569a.set(c10899g);
        }
        C7969v.m32604c(status, null, this.f41570b);
        if (!status.m9749F3() || (c10899g != null && c10899g.m43059B3())) {
            this.f41572d.m31205B(C7939l.m32547c(this.f41571c, InterfaceC10893a.class.getSimpleName()), 27306);
        }
    }
}
