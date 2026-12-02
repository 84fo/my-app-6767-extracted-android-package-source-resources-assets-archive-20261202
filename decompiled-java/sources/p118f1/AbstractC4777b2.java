package p118f1;

import p549x2.C12778g;

/* JADX INFO: renamed from: f1.b2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4777b2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC4833u f19131a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4790f1 f19132b;

    /* JADX INFO: renamed from: f1.b2$a */
    public static final class a extends AbstractC4777b2 {

        /* JADX INFO: renamed from: c */
        public final AbstractC4836v f19133c;

        /* JADX INFO: renamed from: d */
        public final int f19134d;

        /* JADX INFO: renamed from: e */
        public final Throwable f19135e;

        public a(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1, AbstractC4836v abstractC4836v, int i10, Throwable th2) {
            super(abstractC4833u, abstractC4790f1);
            this.f19133c = abstractC4836v;
            this.f19134d = i10;
            this.f19135e = th2;
        }

        /* JADX INFO: renamed from: h */
        public static String m22656h(int i10) {
            switch (i10) {
                case 0:
                    return "ERROR_NONE";
                case 1:
                    return "ERROR_UNKNOWN";
                case 2:
                    return "ERROR_FILE_SIZE_LIMIT_REACHED";
                case 3:
                    return "ERROR_INSUFFICIENT_STORAGE";
                case 4:
                    return "ERROR_SOURCE_INACTIVE";
                case 5:
                    return "ERROR_INVALID_OUTPUT_OPTIONS";
                case 6:
                    return "ERROR_ENCODING_FAILED";
                case 7:
                    return "ERROR_RECORDER_ERROR";
                case 8:
                    return "ERROR_NO_VALID_DATA";
                case 9:
                    return "ERROR_DURATION_LIMIT_REACHED";
                case 10:
                    return "ERROR_RECORDING_GARBAGE_COLLECTED";
                default:
                    return "Unknown(" + i10 + ")";
            }
        }

        /* JADX INFO: renamed from: i */
        public Throwable m22657i() {
            return this.f19135e;
        }

        /* JADX INFO: renamed from: j */
        public int m22658j() {
            return this.f19134d;
        }

        /* JADX INFO: renamed from: k */
        public boolean m22659k() {
            return this.f19134d != 0;
        }
    }

    /* JADX INFO: renamed from: f1.b2$b */
    public static final class b extends AbstractC4777b2 {
        public b(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
            super(abstractC4833u, abstractC4790f1);
        }
    }

    /* JADX INFO: renamed from: f1.b2$c */
    public static final class c extends AbstractC4777b2 {
        public c(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
            super(abstractC4833u, abstractC4790f1);
        }
    }

    /* JADX INFO: renamed from: f1.b2$d */
    public static final class d extends AbstractC4777b2 {
        public d(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
            super(abstractC4833u, abstractC4790f1);
        }
    }

    /* JADX INFO: renamed from: f1.b2$e */
    public static final class e extends AbstractC4777b2 {
        public e(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
            super(abstractC4833u, abstractC4790f1);
        }
    }

    public AbstractC4777b2(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
        this.f19131a = (AbstractC4833u) C12778g.m48587g(abstractC4833u);
        this.f19132b = (AbstractC4790f1) C12778g.m48587g(abstractC4790f1);
    }

    /* JADX INFO: renamed from: a */
    public static a m22649a(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1, AbstractC4836v abstractC4836v) {
        return new a(abstractC4833u, abstractC4790f1, abstractC4836v, 0, null);
    }

    /* JADX INFO: renamed from: b */
    public static a m22650b(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1, AbstractC4836v abstractC4836v, int i10, Throwable th2) {
        C12778g.m48582b(i10 != 0, "An error type is required.");
        return new a(abstractC4833u, abstractC4790f1, abstractC4836v, i10, th2);
    }

    /* JADX INFO: renamed from: d */
    public static b m22651d(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
        return new b(abstractC4833u, abstractC4790f1);
    }

    /* JADX INFO: renamed from: e */
    public static c m22652e(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
        return new c(abstractC4833u, abstractC4790f1);
    }

    /* JADX INFO: renamed from: f */
    public static d m22653f(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
        return new d(abstractC4833u, abstractC4790f1);
    }

    /* JADX INFO: renamed from: g */
    public static e m22654g(AbstractC4833u abstractC4833u, AbstractC4790f1 abstractC4790f1) {
        return new e(abstractC4833u, abstractC4790f1);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC4833u m22655c() {
        return this.f19131a;
    }
}
