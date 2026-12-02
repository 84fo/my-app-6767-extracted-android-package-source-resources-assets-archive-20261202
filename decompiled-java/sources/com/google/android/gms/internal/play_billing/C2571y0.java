package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2571y0 extends AbstractC2505s0 {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC2483q0 f9589c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f9590d;

    /* JADX INFO: renamed from: e */
    public final transient int f9591e;

    public C2571y0(AbstractC2483q0 abstractC2483q0, Object[] objArr, int i10, int i11) {
        this.f9589c = abstractC2483q0;
        this.f9590d = objArr;
        this.f9591e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: a */
    public final int mo11703a(Object[] objArr, int i10) {
        return mo11755d().mo11703a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f9589c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0
    /* JADX INFO: renamed from: h */
    public final AbstractC2450n0 mo11707h() {
        return new C2560x0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo11755d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9591e;
    }
}
