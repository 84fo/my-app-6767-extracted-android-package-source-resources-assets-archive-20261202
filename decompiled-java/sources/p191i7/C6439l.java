package p191i7;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p327o7.C9110j;

/* JADX INFO: renamed from: i7.l */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
public class C6439l implements InterfaceC6440m, InterfaceC6437j {

    /* JADX INFO: renamed from: d */
    public final String f24960d;

    /* JADX INFO: renamed from: f */
    public final C9110j f24962f;

    /* JADX INFO: renamed from: a */
    public final Path f24957a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f24958b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f24959c = new Path();

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC6440m> f24961e = new ArrayList();

    /* JADX INFO: renamed from: i7.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24963a;

        static {
            int[] iArr = new int[C9110j.a.values().length];
            f24963a = iArr;
            try {
                iArr[C9110j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24963a[C9110j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24963a[C9110j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24963a[C9110j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24963a[C9110j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C6439l(C9110j c9110j) {
        this.f24960d = c9110j.m37324c();
        this.f24962f = c9110j;
    }

    /* JADX INFO: renamed from: a */
    public final void m27575a() {
        for (int i10 = 0; i10 < this.f24961e.size(); i10++) {
            this.f24959c.addPath(this.f24961e.get(i10).mo27564x());
        }
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < this.f24961e.size(); i10++) {
            this.f24961e.get(i10).mo27547b(list, list2);
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public final void m27576c(Path.Op op2) {
        this.f24958b.reset();
        this.f24957a.reset();
        for (int size = this.f24961e.size() - 1; size >= 1; size--) {
            InterfaceC6440m interfaceC6440m = this.f24961e.get(size);
            if (interfaceC6440m instanceof C6431d) {
                C6431d c6431d = (C6431d) interfaceC6440m;
                List<InterfaceC6440m> listM27561l = c6431d.m27561l();
                for (int size2 = listM27561l.size() - 1; size2 >= 0; size2--) {
                    Path pathMo27564x = listM27561l.get(size2).mo27564x();
                    pathMo27564x.transform(c6431d.m27562m());
                    this.f24958b.addPath(pathMo27564x);
                }
            } else {
                this.f24958b.addPath(interfaceC6440m.mo27564x());
            }
        }
        InterfaceC6440m interfaceC6440m2 = this.f24961e.get(0);
        if (interfaceC6440m2 instanceof C6431d) {
            C6431d c6431d2 = (C6431d) interfaceC6440m2;
            List<InterfaceC6440m> listM27561l2 = c6431d2.m27561l();
            for (int i10 = 0; i10 < listM27561l2.size(); i10++) {
                Path pathMo27564x2 = listM27561l2.get(i10).mo27564x();
                pathMo27564x2.transform(c6431d2.m27562m());
                this.f24957a.addPath(pathMo27564x2);
            }
        } else {
            this.f24957a.set(interfaceC6440m2.mo27564x());
        }
        this.f24959c.op(this.f24957a, this.f24958b, op2);
    }

    @Override // p191i7.InterfaceC6437j
    /* JADX INFO: renamed from: h */
    public void mo27574h(ListIterator<InterfaceC6430c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC6430c interfaceC6430cPrevious = listIterator.previous();
            if (interfaceC6430cPrevious instanceof InterfaceC6440m) {
                this.f24961e.add((InterfaceC6440m) interfaceC6430cPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        this.f24959c.reset();
        if (this.f24962f.m37325d()) {
            return this.f24959c;
        }
        int i10 = a.f24963a[this.f24962f.m37323b().ordinal()];
        if (i10 == 1) {
            m27575a();
        } else if (i10 == 2) {
            m27576c(Path.Op.UNION);
        } else if (i10 == 3) {
            m27576c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            m27576c(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            m27576c(Path.Op.XOR);
        }
        return this.f24959c;
    }
}
