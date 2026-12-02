package p331ob;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.hc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9335hc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35455b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35456c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9338hf f35457d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9616yc f35458e;

    public RunnableC9335hc(C9616yc c9616yc, AtomicReference atomicReference, String str, String str2, String str3, C9338hf c9338hf) {
        this.f35454a = atomicReference;
        this.f35455b = str2;
        this.f35456c = str3;
        this.f35457d = c9338hf;
        Objects.requireNonNull(c9616yc);
        this.f35458e = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f35454a;
        synchronized (atomicReference2) {
            try {
                try {
                    C9616yc c9616yc = this.f35458e;
                    InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                    if (interfaceC9345i5M38505N == null) {
                        c9616yc.f35744a.mo38001a().m37621o().m38564d("(legacy) Failed to get conditional properties; not connected to service", null, this.f35455b, this.f35456c);
                        atomicReference2.set(Collections.EMPTY_LIST);
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        C9338hf c9338hf = this.f35457d;
                        C9177s.m37507l(c9338hf);
                        atomicReference2.set(interfaceC9345i5M38505N.mo37734l1(this.f35455b, this.f35456c, c9338hf));
                    } else {
                        atomicReference2.set(interfaceC9345i5M38505N.mo37725L(null, this.f35455b, this.f35456c));
                    }
                    c9616yc.m38501J();
                    atomicReference = this.f35454a;
                    atomicReference.notify();
                } catch (RemoteException e10) {
                    this.f35458e.f35744a.mo38001a().m37621o().m38564d("(legacy) Failed to get conditional properties; remote exception", null, this.f35455b, e10);
                    this.f35454a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f35454a;
                }
            } catch (Throwable th2) {
                this.f35454a.notify();
                throw th2;
            }
        }
    }
}
