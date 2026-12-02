package p527wa;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: wa.k */
/* JADX INFO: loaded from: classes.dex */
public final class C12541k {

    /* JADX INFO: renamed from: b */
    public static volatile AbstractC12539j f45884b;

    /* JADX INFO: renamed from: a */
    public static final Object f45883a = new Object();

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f45885c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public static final C12545m f45886d = new C12545m(C12537i.f45879a, null);

    /* JADX INFO: renamed from: e */
    public static final AtomicInteger f45887e = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public static void m48098a(final Context context) {
        if (f45884b == null) {
            Object obj = f45883a;
            synchronized (obj) {
                try {
                    if (f45884b == null) {
                        synchronized (obj) {
                            try {
                                AbstractC12539j abstractC12539j = f45884b;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (abstractC12539j == null || abstractC12539j.mo48095a() != context) {
                                    C12533g.m48097a();
                                    C12543l.m48099a();
                                    f45884b = new C12531f(context, C12559t.m48114a(new InterfaceC12555r() { // from class: wa.h
                                    }));
                                    f45887e.incrementAndGet();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
