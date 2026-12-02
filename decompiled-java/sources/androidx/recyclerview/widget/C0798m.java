package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m */
/* JADX INFO: loaded from: classes.dex */
public class C0798m {

    /* JADX INFO: renamed from: a */
    public final a f3659a;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C0786a.b mo4572a(int i10, int i11, int i12, Object obj);

        /* JADX INFO: renamed from: b */
        void mo4573b(C0786a.b bVar);
    }

    public C0798m(a aVar) {
        this.f3659a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final int m4741a(List<C0786a.b> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f3474a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m4742b(List<C0786a.b> list) {
        while (true) {
            int iM4741a = m4741a(list);
            if (iM4741a == -1) {
                return;
            } else {
                m4744d(list, iM4741a, iM4741a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4743c(List<C0786a.b> list, int i10, C0786a.b bVar, int i11, C0786a.b bVar2) {
        int i12 = bVar.f3477d;
        int i13 = bVar2.f3475b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f3475b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f3475b = i15 + bVar2.f3477d;
        }
        int i16 = bVar2.f3475b;
        if (i16 <= i12) {
            bVar.f3477d = i12 + bVar2.f3477d;
        }
        bVar2.f3475b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m4744d(List<C0786a.b> list, int i10, int i11) {
        C0786a.b bVar = list.get(i10);
        C0786a.b bVar2 = list.get(i11);
        int i12 = bVar2.f3474a;
        if (i12 == 1) {
            m4743c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            m4745e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            m4746f(list, i10, bVar, i11, bVar2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m4745e(List<C0786a.b> list, int i10, C0786a.b bVar, int i11, C0786a.b bVar2) {
        boolean z10;
        int i12 = bVar.f3475b;
        int i13 = bVar.f3477d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f3475b == i12 && bVar2.f3477d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f3475b == i13 + 1 && bVar2.f3477d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f3475b;
        if (i13 < i14) {
            bVar2.f3475b = i14 - 1;
        } else {
            int i15 = bVar2.f3477d;
            if (i13 < i14 + i15) {
                bVar2.f3477d = i15 - 1;
                bVar.f3474a = 2;
                bVar.f3477d = 1;
                if (bVar2.f3477d == 0) {
                    list.remove(i11);
                    this.f3659a.mo4573b(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f3475b;
        int i17 = bVar2.f3475b;
        C0786a.b bVarMo4572a = null;
        if (i16 <= i17) {
            bVar2.f3475b = i17 + 1;
        } else {
            int i18 = bVar2.f3477d;
            if (i16 < i17 + i18) {
                bVarMo4572a = this.f3659a.mo4572a(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f3477d = bVar.f3475b - bVar2.f3475b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f3659a.mo4573b(bVar);
            return;
        }
        if (z10) {
            if (bVarMo4572a != null) {
                int i19 = bVar.f3475b;
                if (i19 > bVarMo4572a.f3475b) {
                    bVar.f3475b = i19 - bVarMo4572a.f3477d;
                }
                int i20 = bVar.f3477d;
                if (i20 > bVarMo4572a.f3475b) {
                    bVar.f3477d = i20 - bVarMo4572a.f3477d;
                }
            }
            int i21 = bVar.f3475b;
            if (i21 > bVar2.f3475b) {
                bVar.f3475b = i21 - bVar2.f3477d;
            }
            int i22 = bVar.f3477d;
            if (i22 > bVar2.f3475b) {
                bVar.f3477d = i22 - bVar2.f3477d;
            }
        } else {
            if (bVarMo4572a != null) {
                int i23 = bVar.f3475b;
                if (i23 >= bVarMo4572a.f3475b) {
                    bVar.f3475b = i23 - bVarMo4572a.f3477d;
                }
                int i24 = bVar.f3477d;
                if (i24 >= bVarMo4572a.f3475b) {
                    bVar.f3477d = i24 - bVarMo4572a.f3477d;
                }
            }
            int i25 = bVar.f3475b;
            if (i25 >= bVar2.f3475b) {
                bVar.f3475b = i25 - bVar2.f3477d;
            }
            int i26 = bVar.f3477d;
            if (i26 >= bVar2.f3475b) {
                bVar.f3477d = i26 - bVar2.f3477d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f3475b != bVar.f3477d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarMo4572a != null) {
            list.add(i10, bVarMo4572a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public void m4746f(List<C0786a.b> list, int i10, C0786a.b bVar, int i11, C0786a.b bVar2) {
        C0786a.b bVarMo4572a;
        int i12;
        int i13;
        int i14;
        int i15 = bVar.f3477d;
        int i16 = bVar2.f3475b;
        C0786a.b bVarMo4572a2 = null;
        if (i15 >= i16) {
            int i17 = bVar2.f3477d;
            if (i15 < i16 + i17) {
                bVar2.f3477d = i17 - 1;
                bVarMo4572a = this.f3659a.mo4572a(4, bVar.f3475b, 1, bVar2.f3476c);
            }
            i12 = bVar.f3475b;
            i13 = bVar2.f3475b;
            if (i12 <= i13) {
                bVar2.f3475b = i13 + 1;
            } else {
                i14 = bVar2.f3477d;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    bVarMo4572a2 = this.f3659a.mo4572a(4, i12 + 1, i18, bVar2.f3476c);
                    bVar2.f3477d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f3477d > 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f3659a.mo4573b(bVar2);
            }
            if (bVarMo4572a != null) {
                list.add(i10, bVarMo4572a);
            }
            if (bVarMo4572a2 != null) {
                list.add(i10, bVarMo4572a2);
            }
        }
        bVar2.f3475b = i16 - 1;
        bVarMo4572a = null;
        i12 = bVar.f3475b;
        i13 = bVar2.f3475b;
        if (i12 <= i13) {
            bVar2.f3475b = i13 + 1;
        } else {
            i14 = bVar2.f3477d;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                bVarMo4572a2 = this.f3659a.mo4572a(4, i12 + 1, i19, bVar2.f3476c);
                bVar2.f3477d -= i19;
            }
        }
        list.set(i11, bVar);
        if (bVar2.f3477d > 0) {
            list.set(i10, bVar2);
        } else {
            list.remove(i10);
            this.f3659a.mo4573b(bVar2);
        }
        if (bVarMo4572a != null) {
            list.add(i10, bVarMo4572a);
        }
        if (bVarMo4572a2 != null) {
            list.add(i10, bVarMo4572a2);
        }
    }
}
