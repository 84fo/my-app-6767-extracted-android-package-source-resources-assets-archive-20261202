package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2445m6 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f9327a;

    /* JADX INFO: renamed from: b */
    public boolean f9328b;

    /* JADX INFO: renamed from: c */
    public Iterator f9329c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2478p6 f9330d;

    public /* synthetic */ C2445m6(C2478p6 c2478p6, C2467o6 c2467o6) {
        Objects.requireNonNull(c2478p6);
        this.f9330d = c2478p6;
        this.f9327a = -1;
    }

    /* JADX INFO: renamed from: b */
    public final Iterator m11973b() {
        if (this.f9329c == null) {
            this.f9329c = this.f9330d.f9359c.entrySet().iterator();
        }
        return this.f9329c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f9327a + 1;
        C2478p6 c2478p6 = this.f9330d;
        if (i10 >= c2478p6.f9358b) {
            return !c2478p6.f9359c.isEmpty() && m11973b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f9328b = true;
        int i10 = this.f9327a + 1;
        this.f9327a = i10;
        C2478p6 c2478p6 = this.f9330d;
        return i10 < c2478p6.f9358b ? (C2423k6) c2478p6.f9357a[i10] : (Map.Entry) m11973b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9328b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f9328b = false;
        C2478p6 c2478p6 = this.f9330d;
        c2478p6.m12041o();
        int i10 = this.f9327a;
        if (i10 >= c2478p6.f9358b) {
            m11973b().remove();
        } else {
            this.f9327a = i10 - 1;
            c2478p6.m12039m(i10);
        }
    }
}
