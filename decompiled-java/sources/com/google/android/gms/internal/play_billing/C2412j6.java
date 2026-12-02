package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2412j6 extends C2478p6 {
    public C2412j6() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.C2478p6
    /* JADX INFO: renamed from: a */
    public final void mo11888a() {
        if (!m12037j()) {
            for (int i10 = 0; i10 < m12033c(); i10++) {
                Map.Entry entryM12036g = m12036g(i10);
                if (((InterfaceC2410j4) ((C2423k6) entryM12036g).m11910a()).zze()) {
                    entryM12036g.setValue(Collections.unmodifiableList((List) entryM12036g.getValue()));
                }
            }
            for (Map.Entry entry : m12034d()) {
                if (((InterfaceC2410j4) entry.getKey()).zze()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo11888a();
    }
}
