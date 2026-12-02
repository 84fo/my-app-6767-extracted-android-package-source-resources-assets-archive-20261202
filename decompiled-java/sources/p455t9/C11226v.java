package p455t9;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p046cb.C1531k;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p268l9.C7481b;
import p268l9.InterfaceC7489j;
import p291m9.AbstractC7966u;
import p291m9.C7936k;
import p291m9.C7939l;
import p291m9.C7951p;
import p291m9.InterfaceC7954q;
import p329o9.C9177s;
import p441s9.C10894b;
import p441s9.C10898f;
import p441s9.C10899g;
import p441s9.InterfaceC10893a;
import p441s9.InterfaceC10896d;
import p457tb.C11292k;
import p457tb.C11296m;
import p457tb.InterfaceC11290j;

/* JADX INFO: renamed from: t9.v */
/* JADX INFO: loaded from: classes.dex */
public final class C11226v extends AbstractC7486g implements InterfaceC10896d {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f41574k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.a f41575l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f41576m;

    static {
        C7480a.g gVar = new C7480a.g();
        f41574k = gVar;
        C11221q c11221q = new C11221q();
        f41575l = c11221q;
        f41576m = new C7480a("ModuleInstall.API", c11221q, gVar);
    }

    public C11226v(Context context) {
        super(context, (C7480a<C7480a.d.c>) f41576m, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
    }

    /* JADX INFO: renamed from: P */
    public static final C11205a m44145P(boolean z10, InterfaceC7489j... interfaceC7489jArr) {
        C9177s.m37508m(interfaceC7489jArr, "Requested APIs must not be null.");
        C9177s.m37497b(interfaceC7489jArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (InterfaceC7489j interfaceC7489j : interfaceC7489jArr) {
            C9177s.m37508m(interfaceC7489j, "Requested API must not be null.");
        }
        return C11205a.m44134B3(Arrays.asList(interfaceC7489jArr), z10);
    }

    @Override // p441s9.InterfaceC10896d
    /* JADX INFO: renamed from: h */
    public final Task<C10899g> mo43049h(C10898f c10898f) {
        final C11205a c11205aM44135a = C11205a.m44135a(c10898f);
        final InterfaceC10893a interfaceC10893aM43054b = c10898f.m43054b();
        Executor executorM43055c = c10898f.m43055c();
        if (c11205aM44135a.m44136A3().isEmpty()) {
            return C11296m.m44272f(new C10899g(0));
        }
        if (interfaceC10893aM43054b == null) {
            AbstractC7966u.a aVarM32592c = AbstractC7966u.m32592c();
            aVarM32592c.m32600d(C1531k.f6418a);
            aVarM32592c.m32599c(true);
            aVarM32592c.m32601e(27304);
            aVarM32592c.m32598b(new InterfaceC7954q() { // from class: t9.p
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p291m9.InterfaceC7954q
                public final void accept(Object obj, Object obj2) {
                    ((C11213i) ((C11227w) obj).getService()).m44143v2(new BinderC11223s(this.f41565a, (C11292k) obj2), c11205aM44135a, null);
                }
            });
            return m31222z(aVarM32592c.m32597a());
        }
        C9177s.m37507l(interfaceC10893aM43054b);
        C7936k c7936kM31213J = executorM43055c == null ? m31213J(interfaceC10893aM43054b, InterfaceC10893a.class.getSimpleName()) : C7939l.m32546b(interfaceC10893aM43054b, executorM43055c, InterfaceC10893a.class.getSimpleName());
        final BinderC11208d binderC11208d = new BinderC11208d(c7936kM31213J);
        final AtomicReference atomicReference = new AtomicReference();
        InterfaceC7954q interfaceC7954q = new InterfaceC7954q() { // from class: t9.l
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C11213i) ((C11227w) obj).getService()).m44143v2(new BinderC11224t(this.f41555a, atomicReference, (C11292k) obj2, interfaceC10893aM43054b), c11205aM44135a, binderC11208d);
            }
        };
        InterfaceC7954q interfaceC7954q2 = new InterfaceC7954q() { // from class: t9.m
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C11213i) ((C11227w) obj).getService()).m44144w2(new BinderC11225u(this.f41560a, (C11292k) obj2), binderC11208d);
            }
        };
        C7951p.a aVarM32566a = C7951p.m32566a();
        aVarM32566a.m32575g(c7936kM31213J);
        aVarM32566a.m32572d(C1531k.f6418a);
        aVarM32566a.m32571c(true);
        aVarM32566a.m32570b(interfaceC7954q);
        aVarM32566a.m32574f(interfaceC7954q2);
        aVarM32566a.m32573e(27305);
        return m31204A(aVarM32566a.m32569a()).mo12271o(new InterfaceC11290j() { // from class: t9.n
            @Override // p457tb.InterfaceC11290j
            public final Task then(Object obj) {
                C7480a.g gVar = C11226v.f41574k;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? C11296m.m44272f((C10899g) atomicReference2.get()) : C11296m.m44271e(new C7481b(Status.f7977m));
            }
        });
    }

    @Override // p441s9.InterfaceC10896d
    /* JADX INFO: renamed from: o */
    public final Task<C10894b> mo43050o(InterfaceC7489j... interfaceC7489jArr) {
        final C11205a c11205aM44145P = m44145P(false, interfaceC7489jArr);
        if (c11205aM44145P.m44136A3().isEmpty()) {
            return C11296m.m44272f(new C10894b(true, 0));
        }
        AbstractC7966u.a aVarM32592c = AbstractC7966u.m32592c();
        aVarM32592c.m32600d(C1531k.f6418a);
        aVarM32592c.m32601e(27301);
        aVarM32592c.m32599c(false);
        aVarM32592c.m32598b(new InterfaceC7954q() { // from class: t9.o
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C11213i) ((C11227w) obj).getService()).m44142u2(new BinderC11222r(this.f41563a, (C11292k) obj2), c11205aM44145P);
            }
        });
        return m31222z(aVarM32592c.m32597a());
    }
}
