package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.eh */
/* JADX INFO: loaded from: classes.dex */
public final class C1918eh extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final boolean f8439c;

    /* JADX INFO: renamed from: d */
    public final boolean f8440d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1937fh f8441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1918eh(C1937fh c1937fh, boolean z10, boolean z11) {
        super("log");
        Objects.requireNonNull(c1937fh);
        this.f8441e = c1937fh;
        this.f8439c = z10;
        this.f8440d = z11;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[LOOP:0: B:23:0x0085->B:25:0x008f, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        int i10;
        int i11;
        String strZzc;
        ArrayList arrayList;
        C2291z5.m11498b("log", 1, list);
        if (list.size() == 1) {
            C1937fh c1937fh = this.f8441e;
            c1937fh.m10580j().mo10868a(3, c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc(), Collections.EMPTY_LIST, this.f8439c, this.f8440d);
            return InterfaceC2123q.f8819Co;
        }
        int iM11503g = C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue());
        if (iM11503g != 2) {
            i10 = 3;
            if (iM11503g == 3) {
                i11 = 1;
            } else if (iM11503g == 5) {
                i11 = 5;
            } else if (iM11503g == 6) {
                i11 = 2;
            }
            strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzc();
            if (list.size() == 2) {
                C1937fh c1937fh2 = this.f8441e;
                c1937fh2.m10580j().mo10868a(i11, strZzc, Collections.EMPTY_LIST, this.f8439c, this.f8440d);
                return InterfaceC2123q.f8819Co;
            }
            arrayList = new ArrayList();
            for (int i12 = 2; i12 < Math.min(list.size(), 5); i12++) {
                arrayList.add(c2272y4.m11440a((InterfaceC2123q) list.get(i12)).zzc());
            }
            this.f8441e.m10580j().mo10868a(i11, strZzc, arrayList, this.f8439c, this.f8440d);
            return InterfaceC2123q.f8819Co;
        }
        i10 = 4;
        i11 = i10;
        strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzc();
        if (list.size() == 2) {
            C1937fh c1937fh3 = this.f8441e;
            c1937fh3.m10580j().mo10868a(i11, strZzc, Collections.EMPTY_LIST, this.f8439c, this.f8440d);
            return InterfaceC2123q.f8819Co;
        }
        arrayList = new ArrayList();
        while (i12 < Math.min(list.size(), 5)) {
            arrayList.add(c2272y4.m11440a((InterfaceC2123q) list.get(i12)).zzc());
        }
        this.f8441e.m10580j().mo10868a(i11, strZzc, arrayList, this.f8439c, this.f8440d);
        return InterfaceC2123q.f8819Co;
    }
}
