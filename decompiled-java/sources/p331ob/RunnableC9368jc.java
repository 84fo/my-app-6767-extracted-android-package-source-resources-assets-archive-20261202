package p331ob;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.jc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9368jc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35557b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35558c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9338hf f35559d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35560e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9616yc f35561f;

    public RunnableC9368jc(C9616yc c9616yc, AtomicReference atomicReference, String str, String str2, String str3, C9338hf c9338hf, boolean z10) {
        this.f35556a = atomicReference;
        this.f35557b = str2;
        this.f35558c = str3;
        this.f35559d = c9338hf;
        this.f35560e = z10;
        Objects.requireNonNull(c9616yc);
        this.f35561f = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f35556a;
        synchronized (atomicReference2) {
            try {
                try {
                    C9616yc c9616yc = this.f35561f;
                    InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                    if (interfaceC9345i5M38505N == null) {
                        c9616yc.f35744a.mo38001a().m37621o().m38564d("(legacy) Failed to get user properties; not connected to service", null, this.f35557b, this.f35558c);
                        atomicReference2.set(Collections.EMPTY_LIST);
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        C9338hf c9338hf = this.f35559d;
                        C9177s.m37507l(c9338hf);
                        atomicReference2.set(interfaceC9345i5M38505N.mo37739x1(this.f35557b, this.f35558c, this.f35560e, c9338hf));
                    } else {
                        atomicReference2.set(interfaceC9345i5M38505N.mo37735o(null, this.f35557b, this.f35558c, this.f35560e));
                    }
                    c9616yc.m38501J();
                    atomicReference = this.f35556a;
                    atomicReference.notify();
                } catch (RemoteException e10) {
                    this.f35561f.f35744a.mo38001a().m37621o().m38564d("(legacy) Failed to get user properties; remote exception", null, this.f35557b, e10);
                    this.f35556a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f35556a;
                }
            } catch (Throwable th2) {
                this.f35556a.notify();
                throw th2;
            }
        }
    }
}
