package gb;

import java.util.Arrays;

/* JADX INFO: renamed from: gb.h1 */
/* JADX INFO: loaded from: classes.dex */
public class C5811h1 extends C5815i1 {

    /* JADX INFO: renamed from: a */
    public Object[] f22868a;

    /* JADX INFO: renamed from: b */
    public int f22869b;

    /* JADX INFO: renamed from: c */
    public boolean f22870c;

    public C5811h1(int i10) {
        C5807g1.m26006a(i10, "initialCapacity");
        this.f22868a = new Object[i10];
        this.f22869b = 0;
    }

    /* JADX INFO: renamed from: b */
    public final C5811h1 m26013b(Object obj) {
        obj.getClass();
        m26014c(1);
        Object[] objArr = this.f22868a;
        int i10 = this.f22869b;
        this.f22869b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m26014c(int i10) {
        int length = this.f22868a.length;
        int iM26021a = C5815i1.m26021a(length, this.f22869b + i10);
        if (iM26021a > length || this.f22870c) {
            this.f22868a = Arrays.copyOf(this.f22868a, iM26021a);
            this.f22870c = false;
        }
    }
}
