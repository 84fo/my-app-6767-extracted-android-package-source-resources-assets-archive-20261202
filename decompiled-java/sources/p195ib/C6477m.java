package p195ib;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p291m9.C7936k;
import p292mb.AbstractC7993d;
import p292mb.InterfaceC7995e;

/* JADX INFO: renamed from: ib.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6477m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6484t<InterfaceC6470f> f25077a;

    /* JADX INFO: renamed from: b */
    public final Context f25078b;

    /* JADX INFO: renamed from: c */
    public boolean f25079c = false;

    /* JADX INFO: renamed from: d */
    public final Map<C7936k.a<InterfaceC7995e>, BinderC6476l> f25080d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Map<C7936k.a, BinderC6474j> f25081e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final Map<C7936k.a<AbstractC7993d>, BinderC6473i> f25082f = new HashMap();

    public C6477m(Context context, InterfaceC6484t<InterfaceC6470f> interfaceC6484t) {
        this.f25078b = context;
        this.f25077a = interfaceC6484t;
    }

    /* JADX INFO: renamed from: a */
    public final void m27619a(boolean z10) {
        ((C6487w) this.f25077a).f25103a.checkConnected();
        ((C6487w) this.f25077a).m27628a().mo27613q2(z10);
        this.f25079c = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m27620b() {
        synchronized (this.f25080d) {
            try {
                for (BinderC6476l binderC6476l : this.f25080d.values()) {
                    if (binderC6476l != null) {
                        ((C6487w) this.f25077a).m27628a().mo27612k2(C6482r.m27624a(binderC6476l, null));
                    }
                }
                this.f25080d.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f25082f) {
            try {
                for (BinderC6473i binderC6473i : this.f25082f.values()) {
                    if (binderC6473i != null) {
                        ((C6487w) this.f25077a).m27628a().mo27612k2(C6482r.m27623A3(binderC6473i, null));
                    }
                }
                this.f25082f.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        synchronized (this.f25081e) {
            try {
                for (BinderC6474j binderC6474j : this.f25081e.values()) {
                    if (binderC6474j != null) {
                        ((C6487w) this.f25077a).m27628a().mo27611D1(new C6463a0(2, null, binderC6474j, null));
                    }
                }
                this.f25081e.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27621c() {
        if (this.f25079c) {
            m27619a(false);
        }
    }
}
