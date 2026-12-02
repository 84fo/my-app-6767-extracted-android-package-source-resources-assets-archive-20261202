package p283m1;

import android.util.Range;

/* JADX INFO: renamed from: m1.r1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7845r1 extends InterfaceC7809f1 {

    /* JADX INFO: renamed from: m1.r1$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC7845r1 mo32300a(String str);
    }

    /* JADX INFO: renamed from: a */
    boolean mo32288a();

    /* JADX INFO: renamed from: b */
    Range<Integer> mo32289b(int i10);

    /* JADX INFO: renamed from: c */
    int mo32290c();

    /* JADX INFO: renamed from: d */
    boolean mo32291d(int i10, int i11);

    /* JADX INFO: renamed from: e */
    default boolean m32299e(int i10, int i11) {
        if (mo32291d(i10, i11)) {
            return true;
        }
        return mo32288a() && mo32291d(i11, i10);
    }

    /* JADX INFO: renamed from: f */
    int mo32292f();

    /* JADX INFO: renamed from: g */
    Range<Integer> mo32293g();

    /* JADX INFO: renamed from: h */
    Range<Integer> mo32294h(int i10);

    /* JADX INFO: renamed from: i */
    Range<Integer> mo32295i();

    /* JADX INFO: renamed from: j */
    Range<Integer> mo32296j();
}
