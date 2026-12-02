package p419rg;

import java.sql.Timestamp;
import java.util.Date;
import p272lg.InterfaceC7544b0;
import p336og.C9673c;

/* JADX INFO: renamed from: rg.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10720d {

    /* JADX INFO: renamed from: a */
    public static final boolean f39741a;

    /* JADX INFO: renamed from: b */
    public static final C9673c.b<? extends Date> f39742b;

    /* JADX INFO: renamed from: c */
    public static final C9673c.b<? extends Date> f39743c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7544b0 f39744d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC7544b0 f39745e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC7544b0 f39746f;

    /* JADX INFO: renamed from: rg.d$a */
    public class a extends C9673c.b<java.sql.Date> {
        public a(Class cls) {
            super(cls);
        }

        @Override // p336og.C9673c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public java.sql.Date mo38724d(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* JADX INFO: renamed from: rg.d$b */
    public class b extends C9673c.b<Timestamp> {
        public b(Class cls) {
            super(cls);
        }

        @Override // p336og.C9673c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp mo38724d(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f39741a = z10;
        if (z10) {
            f39742b = new a(java.sql.Date.class);
            f39743c = new b(Timestamp.class);
            f39744d = C10717a.f39735b;
            f39745e = C10718b.f39737b;
            f39746f = C10719c.f39739b;
            return;
        }
        f39742b = null;
        f39743c = null;
        f39744d = null;
        f39745e = null;
        f39746f = null;
    }
}
