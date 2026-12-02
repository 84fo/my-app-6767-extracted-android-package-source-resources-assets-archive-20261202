package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.hd */
/* JADX INFO: loaded from: classes.dex */
public final class C1971hd extends C2046ld {
    public C1971hd() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.C2046ld
    /* JADX INFO: renamed from: a */
    public final void mo10652a() {
        if (!m10912b()) {
            for (int i10 = 0; i10 < m10913c(); i10++) {
                Map.Entry entryM10914d = m10914d(i10);
                if (((InterfaceC2296za) ((C1990id) entryM10914d).m10674a()).zzd()) {
                    entryM10914d.setValue(Collections.unmodifiableList((List) entryM10914d.getValue()));
                }
            }
            for (Map.Entry entry : m10915e()) {
                if (((InterfaceC2296za) entry.getKey()).zzd()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo10652a();
    }
}
