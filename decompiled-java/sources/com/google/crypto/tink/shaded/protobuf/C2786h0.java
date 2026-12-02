package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2786h0 implements InterfaceC2783g0 {
    /* JADX INFO: renamed from: d */
    public static <E> C2765a0.i<E> m13936d(Object obj, long j10) {
        return (C2765a0.i) C2814q1.m14425C(obj, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2783g0
    /* JADX INFO: renamed from: a */
    public void mo13894a(Object obj, long j10) {
        m13936d(obj, j10).mo13745k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2783g0
    /* JADX INFO: renamed from: b */
    public <E> void mo13895b(Object obj, Object obj2, long j10) {
        C2765a0.i iVarM13936d = m13936d(obj, j10);
        C2765a0.i iVarM13936d2 = m13936d(obj2, j10);
        int size = iVarM13936d.size();
        int size2 = iVarM13936d2.size();
        if (size > 0 && size2 > 0) {
            if (!iVarM13936d.mo13746o()) {
                iVarM13936d = iVarM13936d.mo13747p(size2 + size);
            }
            iVarM13936d.addAll(iVarM13936d2);
        }
        if (size > 0) {
            iVarM13936d2 = iVarM13936d;
        }
        C2814q1.m14440R(obj, j10, iVarM13936d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2783g0
    /* JADX INFO: renamed from: c */
    public <L> List<L> mo13896c(Object obj, long j10) {
        C2765a0.i iVarM13936d = m13936d(obj, j10);
        if (iVarM13936d.mo13746o()) {
            return iVarM13936d;
        }
        int size = iVarM13936d.size();
        C2765a0.i iVarMo13747p = iVarM13936d.mo13747p(size == 0 ? 10 : size * 2);
        C2814q1.m14440R(obj, j10, iVarMo13747p);
        return iVarMo13747p;
    }
}
