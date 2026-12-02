package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2409j3 extends AbstractC2420k3 {

    /* JADX INFO: renamed from: a */
    public int f9222a;

    /* JADX INFO: renamed from: b */
    public final int f9223b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC2508s3 f9224c;

    public C2409j3(AbstractC2508s3 abstractC2508s3) {
        Objects.requireNonNull(abstractC2508s3);
        this.f9224c = abstractC2508s3;
        this.f9222a = 0;
        this.f9223b = abstractC2508s3.mo11966d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9222a < this.f9223b;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2453n3
    public final byte zza() {
        int i10 = this.f9222a;
        if (i10 >= this.f9223b) {
            throw new NoSuchElementException();
        }
        this.f9222a = i10 + 1;
        return this.f9224c.mo11964b(i10);
    }
}
