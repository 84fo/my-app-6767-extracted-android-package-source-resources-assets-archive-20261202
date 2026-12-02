package p553x7;

/* JADX INFO: renamed from: x7.e */
/* JADX INFO: loaded from: classes.dex */
public class C12801e {

    /* JADX INFO: renamed from: c */
    public static final C12801e f46576c = new C12801e(null, null);

    /* JADX INFO: renamed from: d */
    public static final C12801e f46577d = new C12801e(a.none, null);

    /* JADX INFO: renamed from: e */
    public static final C12801e f46578e;

    /* JADX INFO: renamed from: f */
    public static final C12801e f46579f;

    /* JADX INFO: renamed from: g */
    public static final C12801e f46580g;

    /* JADX INFO: renamed from: h */
    public static final C12801e f46581h;

    /* JADX INFO: renamed from: i */
    public static final C12801e f46582i;

    /* JADX INFO: renamed from: j */
    public static final C12801e f46583j;

    /* JADX INFO: renamed from: k */
    public static final C12801e f46584k;

    /* JADX INFO: renamed from: a */
    public a f46585a;

    /* JADX INFO: renamed from: b */
    public b f46586b;

    /* JADX INFO: renamed from: x7.e$a */
    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    /* JADX INFO: renamed from: x7.e$b */
    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f46578e = new C12801e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f46579f = new C12801e(aVar2, bVar);
        f46580g = new C12801e(a.xMaxYMax, bVar);
        f46581h = new C12801e(a.xMidYMin, bVar);
        f46582i = new C12801e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f46583j = new C12801e(aVar, bVar2);
        f46584k = new C12801e(aVar2, bVar2);
    }

    public C12801e(a aVar, b bVar) {
        this.f46585a = aVar;
        this.f46586b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public a m48740a() {
        return this.f46585a;
    }

    /* JADX INFO: renamed from: b */
    public b m48741b() {
        return this.f46586b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C12801e c12801e = (C12801e) obj;
        return this.f46585a == c12801e.f46585a && this.f46586b == c12801e.f46586b;
    }

    public String toString() {
        return this.f46585a + " " + this.f46586b;
    }
}
